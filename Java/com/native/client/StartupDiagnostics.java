package com.native.client;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class StartupDiagnostics {
    private static final String ENGINE_LOG_FILENAME = "diagnostics_engine.txt";
    private static final int LIVE_TAIL_BYTES = 65536;
    private static final Object LOCK = new Object();
    private static final String LOG_FILENAME = "startup-diagnostics.txt";
    private static final int MAX_REPORT_CHARS = 409600;
    private static final String SESSION_MARKER_FILENAME = "startup-diagnostics-start.txt";
    private static final String TAG = "NativeDiagnostics";
    private static Context appContext;
    private static boolean crashHandlerInstalled;
    private static volatile boolean enabled;
    private static volatile long sessionStartedAt;

    private StartupDiagnostics() {
    }

    public static void beginSession(Context context, String reason) throws Throwable {
        appContext = context.getApplicationContext();
        sessionStartedAt = System.currentTimeMillis();
        enabled = true;
        installCrashHandler();
        writeSessionMarker();
        synchronized (LOCK) {
            FileOutputStream output = null;
            try {
                try {
                    try {
                        FileOutputStream output2 = new FileOutputStream(getLogFile(), false);
                        try {
                            String header = "NATIVE OFFLINE GAMEPLAY DIAGNOSTICS\nStarted: " + timestamp() + "\nReason: " + safeLine(reason) + "\nDevice: " + safeLine(Build.MANUFACTURER + " " + Build.MODEL) + "\nAndroid: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\nBuild: " + safeLine(Build.BRAND + "/" + Build.DEVICE + " / " + Build.HARDWARE) + "\nABI: " + safeLine(Build.CPU_ABI) + "\nPackage: " + context.getPackageName() + "\n\n";
                            output2.write(header.getBytes("UTF-8"));
                            output2.flush();
                            try {
                                close(output2);
                            } catch (Throwable th) {
                                th = th;
                                output = output2;
                                throw th;
                            }
                        } catch (Exception e) {
                            error = e;
                            output = output2;
                            Log.e(TAG, "Could not start diagnostic log", error);
                            close(output);
                        } catch (Throwable th2) {
                            th = th2;
                            output = output2;
                            close(output);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e2) {
                    error = e2;
                }
                record("SESSION", "بدأت جلسة تشخيص جديدة؛ سجلات الجلسة السابقة استُبدلت.");
                record("RUNTIME", "SDK=" + Build.VERSION.SDK_INT + ", release=" + Build.VERSION.RELEASE + ", model=" + safeLine(Build.MODEL) + ", manufacturer=" + safeLine(Build.MANUFACTURER) + ", ABI=" + safeLine(Build.CPU_ABI));
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static void attach(Context context, boolean captureEnabled) throws Throwable {
        appContext = context.getApplicationContext();
        enabled = captureEnabled;
        if (captureEnabled) {
            installCrashHandler();
            record("PROCESS", "تم تفعيل التسجيل داخل عملية اللعبة.");
        }
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void record(String step, String detail) throws Throwable {
        if (!enabled || appContext == null) {
            return;
        }
        String line = timestamp() + " [APP] path=" + callerPath() + " event=" + safeLine(step) + " detail=" + safeLine(detail) + "\n";
        synchronized (LOCK) {
            FileOutputStream output = null;
            try {
                try {
                    try {
                        FileOutputStream output2 = new FileOutputStream(getLogFile(), true);
                        try {
                            output2.write(line.getBytes("UTF-8"));
                            output2.flush();
                            try {
                                close(output2);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Exception e) {
                            error = e;
                            output = output2;
                            Log.e(TAG, "Could not append diagnostic log", error);
                            close(output);
                        } catch (Throwable th2) {
                            th = th2;
                            output = output2;
                            close(output);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e2) {
                    error = e2;
                }
                Log.i(TAG, step + ": " + detail);
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static void recordException(String step, Throwable error) throws Throwable {
        if (error == null) {
            record(step, "حدث خطأ غير محدد.");
            return;
        }
        StringWriter buffer = new StringWriter();
        PrintWriter writer = new PrintWriter(buffer);
        error.printStackTrace(writer);
        writer.flush();
        record(step, error.getClass().getName() + ": " + safeLine(error.getMessage()) + "\n" + buffer.toString());
    }

    public static String buildReport(Context context) throws Throwable {
        Context source = context == null ? appContext : context.getApplicationContext();
        StringBuilder report = new StringBuilder();
        report.append("تشخيص محلي اختياري: يسجل أحداث التطبيق، أخطاء Java/Lua، رسائل المحرك،").append(" ولمسات أزرار الاختبار وحالة الحركة. لا يسجل نصوص الكتابة أو بيانات الحساب.").append(" الرسائل التي يصنفها المحرك حساسة تُحجب قبل حفظها.\n\n");
        if (source == null) {
            report.append("لا يوجد سياق تطبيق لقراءة التقرير.\n");
            return report.toString();
        }
        appendFile(report, "أحداث التطبيق والأخطاء", getLogFile(source), MAX_REPORT_CHARS);
        File engineLog = getEngineLogFile(source);
        appendFile(report, "رسائل المحرك وأخطاء السكربت", engineLog, Math.max(0, MAX_REPORT_CHARS - report.length()));
        if (report.length() == 0) {
            report.append("لم يُسجّل اختبار تشخيص بعد. اضغط زر بدء الاختبار أولًا.");
        }
        return report.toString();
    }

    public static String getLatestLiveStatus(Context context) throws Throwable {
        String string;
        Context source = context == null ? appContext : context.getApplicationContext();
        if (source == null) {
            return "بانتظار معلومات اللعبة…";
        }
        File log = getEngineLogFile(source);
        if (!log.isFile()) {
            return "الإطارات: بانتظار المحرك\nاللمس: —  | الشخصية: بانتظار الظهور";
        }
        RandomAccessFile input = null;
        String latestScriptStatus = null;
        String latestNativeFrames = null;
        try {
            try {
                RandomAccessFile input2 = new RandomAccessFile(log, "r");
                try {
                    long length = input2.length();
                    long start = Math.max(0L, length - 65536);
                    input2.seek(start);
                    if (start > 0) {
                        input2.readLine();
                    }
                    while (true) {
                        String line = input2.readLine();
                        if (line == null) {
                            break;
                        }
                        int statusAt = line.indexOf("[OFFLINE_DIAG_STATUS]");
                        if (statusAt >= 0) {
                            latestScriptStatus = line.substring("[OFFLINE_DIAG_STATUS]".length() + statusAt).trim();
                        }
                        int framesAt = line.indexOf("Offline render loop:");
                        if (framesAt >= 0) {
                            latestNativeFrames = line.substring("Offline render loop:".length() + framesAt).trim();
                        }
                    }
                    if (input2 != null) {
                        try {
                            input2.close();
                        } catch (IOException e) {
                        }
                    }
                    StringBuilder status = new StringBuilder();
                    if (latestNativeFrames != null) {
                        status.append("المحرك: ").append(latestNativeFrames);
                    }
                    if (latestScriptStatus != null) {
                        if (status.length() > 0) {
                            status.append('\n');
                        }
                        status.append(latestScriptStatus);
                    }
                    string = status.length() == 0 ? "الإطارات: بانتظار أول تحديث\nاللمس: —  | الشخصية: بانتظار الظهور" : status.toString();
                } catch (Exception e2) {
                    error = e2;
                    input = input2;
                    string = "تعذرت قراءة الحالة الحية: " + error.getClass().getSimpleName();
                    if (input != null) {
                        try {
                            input.close();
                        } catch (IOException e3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    input = input2;
                    if (input != null) {
                        try {
                            input.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            error = e5;
        }
        return string;
    }

    private static void appendFile(StringBuilder report, String title, File file, int remainingChars) throws Throwable {
        report.append("\n========== ").append(title).append(" ==========\n");
        if (!file.isFile()) {
            report.append("[لم يُنشأ الملف بعد.]\n");
            return;
        }
        BufferedReader reader = null;
        try {
            try {
                BufferedReader reader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
                try {
                    char[] buffer = new char[4096];
                    int remaining = Math.max(0, (remainingChars - title.length()) - 40);
                    while (remaining > 0) {
                        int count = reader2.read(buffer, 0, Math.min(buffer.length, remaining));
                        if (count == -1) {
                            break;
                        }
                        report.append(buffer, 0, count);
                        remaining -= count;
                    }
                    if (reader2.read() != -1) {
                        report.append("\n[اقتُطع هذا الملف عند حد حجم التقرير.]\n");
                    }
                    if (reader2 != null) {
                        try {
                            reader2.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (IOException e2) {
                    error = e2;
                    reader = reader2;
                    report.append("[تعذّرت قراءة الملف: ").append(error.toString()).append("]\n");
                    if (reader != null) {
                        try {
                            reader.close();
                        } catch (IOException e3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    reader = reader2;
                    if (reader != null) {
                        try {
                            reader.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                error = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static File getLogFile() {
        return getLogFile(appContext);
    }

    private static File getLogFile(Context context) {
        return new File(context.getFilesDir(), LOG_FILENAME);
    }

    private static File getEngineLogFile(Context context) {
        return new File(new File(context.getCacheDir(), "Log"), ENGINE_LOG_FILENAME);
    }

    private static void writeSessionMarker() throws Throwable {
        FileOutputStream output = null;
        try {
            try {
                FileOutputStream output2 = new FileOutputStream(new File(appContext.getFilesDir(), SESSION_MARKER_FILENAME), false);
                try {
                    output2.write(Long.toString(sessionStartedAt).getBytes("UTF-8"));
                    output2.flush();
                    close(output2);
                } catch (Exception e) {
                    error = e;
                    output = output2;
                    Log.e(TAG, "Could not write diagnostic session marker", error);
                    close(output);
                } catch (Throwable th) {
                    th = th;
                    output = output2;
                    close(output);
                    throw th;
                }
            } catch (Exception e2) {
                error = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String timestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date());
    }

    private static String callerPath() {
        StackTraceElement[] frames = Thread.currentThread().getStackTrace();
        String diagnosticsClass = StartupDiagnostics.class.getName();
        for (StackTraceElement frame : frames) {
            String className = frame.getClassName();
            if (!className.equals(diagnosticsClass) && !className.equals(Thread.class.getName())) {
                String fileName = frame.getFileName();
                StringBuilder sb = new StringBuilder();
                if (fileName == null) {
                    fileName = className.replace('.', '/');
                }
                return sb.append(fileName).append(":").append(frame.getLineNumber()).toString();
            }
        }
        return "Android/unknown";
    }

    private static String safeLine(String value) {
        return value == null ? "(null)" : value.replace('\r', ' ').replace("\n", "\\n").replace((char) 0, ' ');
    }

    private static void close(FileOutputStream output) {
        if (output != null) {
            try {
                output.close();
            } catch (IOException e) {
            }
        }
    }

    private static synchronized void installCrashHandler() {
        if (!crashHandlerInstalled) {
            final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.native.client.StartupDiagnostics.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable error) throws Throwable {
                    if (StartupDiagnostics.enabled) {
                        StartupDiagnostics.recordException("UNCAUGHT_JAVA_CRASH thread=" + thread.getName(), error);
                    }
                    if (previous != null) {
                        previous.uncaughtException(thread, error);
                    } else {
                        Process.killProcess(Process.myPid());
                        System.exit(10);
                    }
                }
            });
            crashHandlerInstalled = true;
        }
    }
}
