package com.native.client;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Debug;
import android.os.Process;
import com.flurry.android.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class OfflineSampleLauncher {
    private static final String ASSET_PATH = "places/offline-large-ground.rbxlx";
    private static final String BUNDLED_MODEL_ASSET = "places/2011-natural-disasters-survival.rbxm";
    private static final String BUNDLED_MODEL_FILENAME = "2011-natural-disasters-survival.rbxm";
    private static final String BUNDLED_MODEL_SHA256 = "b96a654131cb8453a51b12997b7330c66257f66c248093dfed8657f574c9d491";
    private static final long BUNDLED_MODEL_SIZE = 22044870;
    private static final long MAX_BUNDLED_MODEL_BYTES = 67108864;
    public static final long MAX_LOCAL_PLACE_BYTES = 134217728;
    private static final String NO_AUDIO_MARKER = "native_test_no_audio_backend";
    private static final String NO_AUDIO_MESSAGE = "مكتبة FMOD المضمّنة نسخة اختبار صامتة وليست مكتبة FMOD أصلية؛ أوقفت تشغيل العينة.";
    private static final String SAMPLE_FILENAME = "offline-large-ground.rbxlx";
    private static final String SAMPLE_SHA256 = "5d31c5e38b4f1642adc634d2f57ac303516f5dd46e094cd4e88d03fe93a7f796";
    private static final long SAMPLE_SIZE = 1450;

    private OfflineSampleLauncher() {
    }

    public static void launch(Activity activity) throws Throwable {
        launch(activity, false, null);
    }

    public static void launchWithModel(Activity activity, File modelFile) throws Throwable {
        launch(activity, false, modelFile);
    }

    public static void launchWithPlace(Activity activity, File placeFile, boolean diagnosticsEnabled) throws Throwable {
        StartupDiagnostics.beginSession(activity, "تشغيل ملف مكان RBXL محلي كامل");
        if (placeFile == null || !placeFile.isFile() || !placeFile.canRead()) {
            showError(activity, "ملف المكان المحلي غير موجود أو غير قابل للقراءة.");
            return;
        }
        String lowerName = placeFile.getName().toLowerCase(Locale.US);
        boolean supportedExtension = lowerName.endsWith(".rbxl") || lowerName.endsWith(".rbxlx");
        long bytes = placeFile.length();
        if (!supportedExtension || bytes <= 0 || bytes > MAX_LOCAL_PLACE_BYTES) {
            StartupDiagnostics.record("LOCAL_PLACE_VALIDATION_FAILED", "name=" + placeFile.getName() + ", bytes=" + bytes + ", extensionSupported=" + supportedExtension);
            showError(activity, "اختر ملف مكان \u200e.rbxl أو \u200e.rbxlx غير فارغ وأقل من 128 ميغابايت.");
            return;
        }
        StartupDiagnostics.record("LOCAL_PLACE_VALIDATED", "bytes=" + bytes + ", path=" + placeFile.getAbsolutePath());
        String runtimeProblem = getRuntimeProblem(activity);
        if (runtimeProblem != null) {
            StartupDiagnostics.record("RUNTIME_CHECK", "فشل فحص المتطلبات: " + runtimeProblem);
            if (NO_AUDIO_MESSAGE.equals(runtimeProblem) && isDebuggable(activity)) {
                showNoAudioTestConfirmation(activity, placeFile, diagnosticsEnabled, null, true);
                return;
            } else {
                showError(activity, runtimeProblem);
                return;
            }
        }
        launchSample(activity, placeFile, false, diagnosticsEnabled, null);
    }

    public static void launchBundledConvertedModel(Activity activity) throws Throwable {
        File model = new File(activity.getFilesDir(), BUNDLED_MODEL_FILENAME);
        StartupDiagnostics.beginSession(activity, "المستخدم اختار تشغيل نموذج الكوارث المضمّن للتحقق من تحميل RBXM");
        StartupDiagnostics.record("LOCAL_MODEL", "بدء تجهيز نموذج RBXM المضمّن: places/2011-natural-disasters-survival.rbxm");
        try {
            copyAndVerifyAsset(activity, BUNDLED_MODEL_ASSET, model, BUNDLED_MODEL_SIZE, BUNDLED_MODEL_SHA256);
            StartupDiagnostics.record("LOCAL_MODEL_SELECTED", "asset=places/2011-natural-disasters-survival.rbxm, path=" + model.getAbsolutePath() + ", bytes=" + model.length() + ", sha256=" + BUNDLED_MODEL_SHA256);
            launch(activity, true, model);
        } catch (IOException e) {
            StartupDiagnostics.recordException("LOCAL_MODEL_COPY_FAILED", e);
            showError(activity, "تعذّر تجهيز ملف النموذج المضمّن والتحقق منه.");
        } catch (NoSuchAlgorithmException e2) {
            StartupDiagnostics.recordException("LOCAL_MODEL_HASH_FAILED", e2);
            showError(activity, "تعذّر التحقق من سلامة ملف النموذج المضمّن.");
        }
    }

    public static void launchWithDiagnostics(Activity activity) throws Throwable {
        StartupDiagnostics.beginSession(activity, "المستخدم اختار تشخيص تشغيل العينة المحلية");
        launch(activity, true, null);
    }

    private static void launch(Activity activity, boolean diagnosticsEnabled, File modelFile) throws Throwable {
        File target = new File(activity.getFilesDir(), SAMPLE_FILENAME);
        StartupDiagnostics.record("SAMPLE", "بدء نسخ العينة المضمّنة والتحقق منها: places/offline-large-ground.rbxlx");
        try {
            copyAndVerifySample(activity, target);
            StartupDiagnostics.record("SAMPLE", "تم التحقق من العينة؛ bytes=" + target.length() + ", readable=" + target.canRead() + ", path=" + target.getAbsolutePath());
            String runtimeProblem = getRuntimeProblem(activity);
            if (runtimeProblem != null) {
                StartupDiagnostics.record("RUNTIME_CHECK", "فشل فحص المتطلبات: " + runtimeProblem);
                if (NO_AUDIO_MESSAGE.equals(runtimeProblem) && isDebuggable(activity)) {
                    showNoAudioTestConfirmation(activity, target, diagnosticsEnabled, modelFile, false);
                    return;
                } else {
                    showError(activity, runtimeProblem);
                    return;
                }
            }
            launchSample(activity, target, false, diagnosticsEnabled, modelFile);
        } catch (IOException e) {
            StartupDiagnostics.recordException("SAMPLE_COPY_FAILED", e);
            showError(activity, "تعذّر تجهيز ملف العينة المحلية والتحقق منه.");
        } catch (NoSuchAlgorithmException e2) {
            StartupDiagnostics.recordException("SAMPLE_HASH_FAILED", e2);
            showError(activity, "تعذّر التحقق من سلامة ملف العينة.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void launchSample(Activity activity, File target, boolean allowNoAudioGraphicsTest, boolean diagnosticsEnabled, File modelFile) throws Throwable {
        String playerName;
        if (modelFile != null && (!modelFile.isFile() || !modelFile.canRead() || !modelFile.getName().toLowerCase(Locale.US).endsWith(".rbxm"))) {
            StartupDiagnostics.record("LOCAL_MODEL_VALIDATION_FAILED", "path=" + modelFile.getAbsolutePath() + ", exists=" + modelFile.isFile() + ", readable=" + modelFile.canRead() + ", rbxmExtension=" + modelFile.getName().toLowerCase(Locale.US).endsWith(".rbxm"));
            showError(activity, "ملف نموذج \u200e.rbxm المحلي غير موجود أو غير قابل للقراءة.");
            return;
        }
        StartupDiagnostics.record("LAUNCH", "بدء ActivityGlView للعينة المحلية؛ diagnostics=" + diagnosticsEnabled + ", allowNoAudioGraphicsTest=" + allowNoAudioGraphicsTest + ", localModel=" + (modelFile == null ? "<none>" : modelFile.getAbsolutePath()));
        Intent intent = new Intent(activity, (Class<?>) ActivityGlView.class);
        intent.setFlags(335544320);
        SharedPreferences profile = activity.getSharedPreferences(ActivityOfflineDemo.PREFERENCES_NAME, 0);
        String playerName2 = profile.getString(ActivityOfflineDemo.KEY_PLAYER_NAME, "Player");
        if (playerName2 == null || playerName2.trim().length() == 0) {
            playerName = "Player";
        } else {
            playerName = playerName2.trim();
        }
        if (playerName.length() > 20) {
            playerName = playerName.substring(0, 20);
        }
        intent.putExtra("native_placeId", 0);
        intent.putExtra("native_userId", 0);
        intent.putExtra("native_accessCode", "");
        intent.putExtra("native_gameId", "");
        intent.putExtra("native_joinRequestType", -1);
        intent.putExtra("native_local_place_path", target.getAbsolutePath());
        intent.putExtra("native_local_model_path", modelFile == null ? "" : modelFile.getAbsolutePath());
        intent.putExtra("native_local_player_name", playerName);
        intent.putExtra("native_local_avatar_preset", profile.getInt(ActivityOfflineDemo.KEY_AVATAR_PRESET, 0));
        intent.putExtra("native_launcher_pid", Process.myPid());
        intent.putExtra("native_launcher_debugger_attached", Debug.isDebuggerConnected());
        intent.putExtra("native_offline_demo", true);
        intent.putExtra("native_allow_no_audio_graphics_test", allowNoAudioGraphicsTest);
        intent.putExtra("native_diagnostics_enabled", diagnosticsEnabled);
        activity.startActivity(intent);
    }

    public static String getRuntimeProblem(Context context) {
        return getRuntimeProblem(context, false);
    }

    public static String getRuntimeProblem(Context context, boolean allowNoAudioGraphicsTest) {
        File libraryDirectory = new File(context.getApplicationInfo().nativeLibraryDir);
        File engine = new File(libraryDirectory, "libnative.so");
        StartupDiagnostics.record("RUNTIME_CHECK", "libnative.so exists=" + engine.isFile() + ", bytes=" + (engine.isFile() ? engine.length() : 0L));
        if (!engine.isFile()) {
            return "ملف محرك Native الأصلي libnative.so غير موجود في هذا البناء.";
        }
        File fmod = new File(libraryDirectory, "libfmod.so");
        File fmodLogging = new File(libraryDirectory, "libfmodL.so");
        File selectedLibrary = fmod.isFile() ? fmod : fmodLogging;
        StartupDiagnostics.record("RUNTIME_CHECK", "libfmod.so exists=" + fmod.isFile() + ", libfmodL.so exists=" + fmodLogging.isFile() + ", selected=" + selectedLibrary.getName());
        if (!selectedLibrary.isFile()) {
            return "مكتبة FMOD الأصلية المطلوبة لتشغيل المحرك غير موجودة.";
        }
        try {
            boolean hasNoAudioMarker = containsNoAudioMarker(selectedLibrary);
            StartupDiagnostics.record("RUNTIME_CHECK", "اختبار مكتبة الصوت: noAudioMarker=" + hasNoAudioMarker + ", debuggable=" + isDebuggable(context));
            if (hasNoAudioMarker && (!allowNoAudioGraphicsTest || !isDebuggable(context))) {
                return NO_AUDIO_MESSAGE;
            }
            return null;
        } catch (IOException e) {
            StartupDiagnostics.recordException("FMOD_LIBRARY_CHECK_FAILED", e);
            return "تعذّر فحص مكتبة FMOD المضمّنة قبل تشغيل العينة.";
        }
    }

    private static boolean isDebuggable(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    private static void showNoAudioTestConfirmation(final Activity activity, final File target, final boolean diagnosticsEnabled, final File modelFile, boolean selectedLocalPlace) throws Throwable {
        if (!activity.isFinishing()) {
            StartupDiagnostics.record("CONFIRMATION", "العينة ستعمل في اختبار رسومي صامت؛ بانتظار اختيار المستخدم.");
            new AlertDialog.Builder(activity).setTitle("اختبار رسومي بلا صوت").setMessage(selectedLocalPlace ? "مكتبة الصوت المضمّنة اختبارية وليست FMOD. المتابعة ستشغّل ملف المكان المحلي الذي اخترته لاختبار الرسوميات فقط، من دون صوت." : "مكتبة الصوت المضمّنة shim اختبارية وليست FMOD. المتابعة ستشغّل ساحة Starfall المحلية لاختبار الرسوميات فقط، من دون صوت؛ هذا ليس بناءً نهائيًا.").setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton("متابعة الاختبار", new DialogInterface.OnClickListener() { // from class: com.native.client.OfflineSampleLauncher.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) throws Throwable {
                    if (!activity.isFinishing()) {
                        StartupDiagnostics.record("CONFIRMATION", "وافق المستخدم على متابعة الاختبار الرسومي الصامت.");
                        OfflineSampleLauncher.launchSample(activity, target, true, diagnosticsEnabled, modelFile);
                    }
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.native.client.OfflineSampleLauncher.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialog) throws Throwable {
                    StartupDiagnostics.record("CONFIRMATION", "أُلغي الاختبار قبل تشغيل المحرك.");
                }
            }).show();
        }
    }

    private static void copyAndVerifySample(Activity activity, File target) throws Throwable {
        StartupDiagnostics.record("SAMPLE_COPY", "فتح الملف المضمّن: places/offline-large-ground.rbxlx");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        File temporary = new File(target.getParentFile(), "offline-large-ground.rbxlx.tmp");
        InputStream input = null;
        FileOutputStream output = null;
        long total = 0;
        try {
            input = activity.getAssets().open(ASSET_PATH);
            FileOutputStream output2 = new FileOutputStream(temporary, false);
            try {
                byte[] buffer = new byte[8192];
                while (true) {
                    int count = input.read(buffer);
                    if (count == -1) {
                        break;
                    }
                    output2.write(buffer, 0, count);
                    digest.update(buffer, 0, count);
                    total += (long) count;
                }
                output2.flush();
                output2.getFD().sync();
                if (input != null) {
                    try {
                        input.close();
                    } catch (IOException e) {
                    }
                }
                if (output2 != null) {
                    try {
                        output2.close();
                    } catch (IOException e2) {
                    }
                }
                if (total != SAMPLE_SIZE || !SAMPLE_SHA256.equals(toHex(digest.digest()))) {
                    StartupDiagnostics.record("SAMPLE_COPY", "فشل التحقق: actualBytes=" + total);
                    temporary.delete();
                    throw new IOException("Local sample SHA-256 verification failed");
                }
                if (target.exists() && !target.delete()) {
                    temporary.delete();
                    throw new IOException("Could not replace old local sample");
                }
                if (temporary.renameTo(target)) {
                    StartupDiagnostics.record("SAMPLE_COPY", "اكتمل النسخ والتحقق؛ bytes=" + total + ", sha256=" + SAMPLE_SHA256);
                } else {
                    temporary.delete();
                    throw new IOException("Could not install verified local sample");
                }
            } catch (Throwable th) {
                th = th;
                output = output2;
                if (input != null) {
                    try {
                        input.close();
                    } catch (IOException e3) {
                    }
                }
                if (output == null) {
                    throw th;
                }
                try {
                    output.close();
                    throw th;
                } catch (IOException e4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void copyAndVerifyAsset(Context context, String assetPath, File target, long expectedSize, String expectedSha256) throws Throwable {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        File temporary = new File(target.getParentFile(), target.getName() + ".tmp");
        InputStream input = null;
        FileOutputStream output = null;
        long total = 0;
        try {
            try {
                input = context.getAssets().open(assetPath);
                FileOutputStream output2 = new FileOutputStream(temporary, false);
                try {
                    byte[] buffer = new byte[8192];
                    while (true) {
                        int count = input.read(buffer);
                        if (count == -1) {
                            output2.flush();
                            output2.getFD().sync();
                            if (input != null) {
                                try {
                                    input.close();
                                } catch (IOException e) {
                                }
                            }
                            if (output2 != null) {
                                try {
                                    output2.close();
                                } catch (IOException e2) {
                                }
                            }
                            if (total != expectedSize || !expectedSha256.equals(toHex(digest.digest()))) {
                                temporary.delete();
                                throw new IOException("Bundled model SHA-256 verification failed");
                            }
                            if (target.exists() && !target.delete()) {
                                temporary.delete();
                                throw new IOException("Could not replace the previous bundled model");
                            }
                            if (temporary.renameTo(target)) {
                                StartupDiagnostics.record("LOCAL_MODEL_COPY", "اكتمل نسخ النموذج والتحقق؛ bytes=" + total + ", sha256=" + expectedSha256);
                                return;
                            } else {
                                temporary.delete();
                                throw new IOException("Could not install the verified bundled model");
                            }
                        }
                        total += (long) count;
                        if (total > MAX_BUNDLED_MODEL_BYTES) {
                            throw new IOException("The bundled model exceeds the 64 MB limit");
                        }
                        output2.write(buffer, 0, count);
                        digest.update(buffer, 0, count);
                    }
                } catch (IOException e3) {
                    e = e3;
                    output = output2;
                    temporary.delete();
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    output = output2;
                    if (input != null) {
                        try {
                            input.close();
                        } catch (IOException e4) {
                        }
                    }
                    if (output == null) {
                        throw th;
                    }
                    try {
                        output.close();
                        throw th;
                    } catch (IOException e5) {
                        throw th;
                    }
                }
            } catch (IOException e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean containsNoAudioMarker(File library) throws IOException {
        byte[] pattern = NO_AUDIO_MARKER.getBytes("US-ASCII");
        int[] prefix = buildPrefixTable(pattern);
        int matched = 0;
        InputStream input = new FileInputStream(library);
        try {
            byte[] buffer = new byte[4096];
            while (true) {
                int count = input.read(buffer);
                if (count != -1) {
                    for (int i = 0; i < count; i++) {
                        byte value = buffer[i];
                        while (matched > 0 && value != pattern[matched]) {
                            matched = prefix[matched - 1];
                        }
                        if (value == pattern[matched] && (matched = matched + 1) == pattern.length) {
                            return true;
                        }
                    }
                } else {
                    return false;
                }
            }
        } finally {
            input.close();
        }
    }

    private static int[] buildPrefixTable(byte[] pattern) {
        int[] prefix = new int[pattern.length];
        int matched = 0;
        for (int i = 1; i < pattern.length; i++) {
            while (matched > 0 && pattern[i] != pattern[matched]) {
                matched = prefix[matched - 1];
            }
            if (pattern[i] == pattern[matched]) {
                matched++;
            }
            prefix[i] = matched;
        }
        return prefix;
    }

    private static String toHex(byte[] bytes) {
        char[] digits = "0123456789abcdef".toCharArray();
        StringBuilder result = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) {
            int unsigned = value & Constants.UNKNOWN;
            result.append(digits[unsigned >>> 4]);
            result.append(digits[unsigned & 15]);
        }
        return result.toString();
    }

    private static void showError(Activity activity, String message) throws Throwable {
        StartupDiagnostics.record("STARTUP_STOPPED", message);
        if (!activity.isFinishing()) {
            new AlertDialog.Builder(activity).setTitle("تعذّر تشغيل العينة المحلية").setMessage(message).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null).show();
        }
    }
}
