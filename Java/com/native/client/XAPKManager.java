package com.native.client;

import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class XAPKManager {
    private static String TAG = "native.xapkmanager";
    private static String ASSET_CONTAINER_FILENAME = "main.1.com.native.client.obb";
    private static String FINGERPRINT_FILENAME = "fingerprint.txt";
    private static int BUFFER_SIZE = 8192;
    private static final Lock mLock = new ReentrantLock();
    private static String mCachedAssetPath = null;

    public static void unpackAssetsAsync(final Context context) {
        Runnable runnable = new Runnable() { // from class: com.native.client.XAPKManager.1
            @Override // java.lang.Runnable
            public void run() {
                XAPKManager.unpackAssets(context);
            }
        };
        new Thread(runnable).start();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x01cd A[Catch: all -> 0x0242, TRY_ENTER, TryCatch #0 {all -> 0x0242, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0019, B:11:0x003c, B:13:0x0075, B:15:0x007b, B:17:0x00a0, B:19:0x00b3, B:22:0x00be, B:24:0x00cb, B:29:0x00e5, B:31:0x00f3, B:33:0x00f9, B:35:0x012f, B:37:0x013c, B:40:0x0153, B:45:0x019d, B:47:0x01a7, B:49:0x01b5, B:43:0x0185, B:51:0x01cd, B:53:0x01e7, B:54:0x021e, B:56:0x0227, B:26:0x00d5), top: B:61:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01e7 A[Catch: all -> 0x0242, TryCatch #0 {all -> 0x0242, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0019, B:11:0x003c, B:13:0x0075, B:15:0x007b, B:17:0x00a0, B:19:0x00b3, B:22:0x00be, B:24:0x00cb, B:29:0x00e5, B:31:0x00f3, B:33:0x00f9, B:35:0x012f, B:37:0x013c, B:40:0x0153, B:45:0x019d, B:47:0x01a7, B:49:0x01b5, B:43:0x0185, B:51:0x01cd, B:53:0x01e7, B:54:0x021e, B:56:0x0227, B:26:0x00d5), top: B:61:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0227 A[Catch: all -> 0x0242, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0242, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0019, B:11:0x003c, B:13:0x0075, B:15:0x007b, B:17:0x00a0, B:19:0x00b3, B:22:0x00be, B:24:0x00cb, B:29:0x00e5, B:31:0x00f3, B:33:0x00f9, B:35:0x012f, B:37:0x013c, B:40:0x0153, B:45:0x019d, B:47:0x01a7, B:49:0x01b5, B:43:0x0185, B:51:0x01cd, B:53:0x01e7, B:54:0x021e, B:56:0x0227, B:26:0x00d5), top: B:61:0x0008 }] */
    public static String unpackAssets(Context context) {
        String str = null;
        mLock.lock();
        try {
            if (mCachedAssetPath == null || !new File(mCachedAssetPath).isDirectory()) {
                mCachedAssetPath = null;
                File baseAssetPath = context.getDir("assets", 0);
                StartupDiagnostics.record("OBB", "مسار الأصول الخاص=" + baseAssetPath.getAbsolutePath() + ", exists=" + baseAssetPath.isDirectory());
                if (baseAssetPath.isDirectory() || baseAssetPath.mkdirs()) {
                    String obbFingerprint = readOBBFingerprint(context);
                    StartupDiagnostics.record("OBB", "قراءة بصمة OBB المضمّن: present=" + (obbFingerprint != null && obbFingerprint.trim().length() > 0));
                    if (obbFingerprint == null || obbFingerprint.trim().length() == 0) {
                        Log.e(TAG, "Packaged OBB fingerprint is missing or empty");
                    } else {
                        String assetsFingerprint = readAssetsFingerprint(baseAssetPath.toString());
                        boolean assetsReady = obbFingerprint.equals(assetsFingerprint) && hasValidAssetTree(baseAssetPath);
                        StartupDiagnostics.record("OBB", "cacheFingerprintMatches=" + obbFingerprint.equals(assetsFingerprint) + ", requiredAssetsValid=" + hasValidAssetTree(baseAssetPath) + ", reuseCache=" + assetsReady);
                        if (assetsReady) {
                            mCachedAssetPath = new File(baseAssetPath, "content").getAbsolutePath();
                            if (new File(mCachedAssetPath).isDirectory()) {
                                StartupDiagnostics.record("OBB", "الأصول جاهزة في " + mCachedAssetPath);
                            } else {
                                Log.e(TAG, "Extracted content directory is unavailable: " + mCachedAssetPath);
                                StartupDiagnostics.record("OBB", "مجلد content غير متاح بعد الاستخراج: " + mCachedAssetPath);
                                mCachedAssetPath = null;
                            }
                            str = mCachedAssetPath;
                        } else {
                            StartupDiagnostics.record("OBB", "سيُعاد فك OBB لأن البصمة أو ملفات المحرك المطلوبة غير مطابقة.");
                            if (clearDirectory(baseAssetPath)) {
                                boolean unpacked = unzipContainer(context, baseAssetPath.toString());
                                boolean requiredAssetsValid = hasValidAssetTree(baseAssetPath);
                                StartupDiagnostics.record("OBB", "انتهى فك OBB؛ unpacked=" + unpacked + ", requiredAssetsValid=" + requiredAssetsValid);
                                if (!unpacked || !requiredAssetsValid) {
                                    Log.e(TAG, "OBB extraction failed or required content assets are missing");
                                    StartupDiagnostics.record("OBB", "فشل فك OBB أو غابت ملفات المحتوى الأساسية.");
                                    clearDirectory(baseAssetPath);
                                } else if (writeFingerprint(obbFingerprint, baseAssetPath.toString()) && obbFingerprint.equals(readAssetsFingerprint(baseAssetPath.toString()))) {
                                    mCachedAssetPath = new File(baseAssetPath, "content").getAbsolutePath();
                                    if (new File(mCachedAssetPath).isDirectory()) {
                                        Log.e(TAG, "Extracted content directory is unavailable: " + mCachedAssetPath);
                                        StartupDiagnostics.record("OBB", "مجلد content غير متاح بعد الاستخراج: " + mCachedAssetPath);
                                        mCachedAssetPath = null;
                                    } else {
                                        StartupDiagnostics.record("OBB", "الأصول جاهزة في " + mCachedAssetPath);
                                    }
                                    str = mCachedAssetPath;
                                } else {
                                    Log.e(TAG, "Unable to persist the extracted OBB fingerprint");
                                    StartupDiagnostics.record("OBB", "تعذّر حفظ بصمة OBB بعد فك المحتوى.");
                                    clearDirectory(baseAssetPath);
                                }
                            } else {
                                Log.e(TAG, "Unable to clear stale extracted assets");
                                StartupDiagnostics.record("OBB", "تعذّر تنظيف الملفات المستخرجة القديمة.");
                            }
                        }
                    }
                } else {
                    Log.e(TAG, "Unable to create private asset directory: " + baseAssetPath);
                    StartupDiagnostics.record("OBB", "تعذّر إنشاء مجلد الأصول الخاص.");
                }
            } else {
                StartupDiagnostics.record("OBB", "استخدام مسار الأصول المحفوظ في الذاكرة: " + mCachedAssetPath);
                str = mCachedAssetPath;
            }
            return str;
        } finally {
            mLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #2 {IOException -> 0x0070, blocks: (B:14:0x0052, B:16:0x0057), top: B:37:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[Catch: IOException -> 0x006b, TRY_LEAVE, TryCatch #6 {IOException -> 0x006b, blocks: (B:20:0x0060, B:22:0x0065), top: B:43:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0028 A[Catch: IOException -> 0x0075, TRY_LEAVE, TryCatch #0 {IOException -> 0x0075, blocks: (B:6:0x0023, B:8:0x0028), top: B:35:0x0023 }] */
    private static String readOBBFingerprint(Context context) throws Throwable {
        String fingerprint = null;
        InputStream inputStream = null;
        BufferedReader bufferReader = null;
        try {
            try {
                inputStream = context.getAssets().open(FINGERPRINT_FILENAME);
                BufferedReader bufferReader2 = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    fingerprint = bufferReader2.readLine();
                    bufferReader2.close();
                    inputStream.close();
                    if (bufferReader2 != null) {
                        try {
                            bufferReader2.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException e) {
                        }
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                    bufferReader = null;
                    inputStream = null;
                } catch (IOException e2) {
                    e = e2;
                    bufferReader = bufferReader2;
                    Log.e(TAG, "Exception: " + e.getMessage());
                    StartupDiagnostics.recordException("OBB_FINGERPRINT_READ_FAILED", e);
                    if (bufferReader != null) {
                        try {
                            bufferReader.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException e3) {
                            bufferReader = null;
                            inputStream = null;
                            return fingerprint;
                        }
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                    bufferReader = null;
                    inputStream = null;
                } catch (Throwable th) {
                    th = th;
                    bufferReader = bufferReader2;
                    if (bufferReader != null) {
                        try {
                            bufferReader.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException e4) {
                            throw th;
                        }
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
        return fingerprint;
    }

    private static String readAssetsFingerprint(String baseAssetPath) throws Throwable {
        String fingerprint = "";
        File file = new File(baseAssetPath, FINGERPRINT_FILENAME);
        BufferedReader reader = null;
        try {
            BufferedReader reader2 = new BufferedReader(new FileReader(file));
            try {
                fingerprint = reader2.readLine();
                if (reader2 != null) {
                    try {
                        reader2.close();
                    } catch (IOException e) {
                    }
                }
            } catch (IOException e2) {
                reader = reader2;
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
        } catch (Throwable th2) {
            th = th2;
        }
        return fingerprint;
    }

    private static boolean hasValidAssetTree(File baseAssetPath) {
        File contentPath = new File(baseAssetPath, "content");
        File arialFont = new File(contentPath, "fonts/Arial.font");
        File texturesPath = new File(contentPath, "textures");
        File glslEsShaderPack = new File(baseAssetPath, "shaders/shaders_glsles.pack");
        return contentPath.isDirectory() && arialFont.isFile() && arialFont.length() > 0 && texturesPath.isDirectory() && glslEsShaderPack.isFile() && glslEsShaderPack.length() > 0;
    }

    private static boolean clearDirectory(File directory) {
        if (!directory.exists()) {
            return directory.mkdirs();
        }
        if (!directory.isDirectory()) {
            return directory.delete() && directory.mkdirs();
        }
        File[] children = directory.listFiles();
        if (children == null) {
            return false;
        }
        for (File child : children) {
            if (child.isDirectory()) {
                if (!clearDirectory(child) || !child.delete()) {
                    return false;
                }
            } else if (!child.delete()) {
                return false;
            }
        }
        return true;
    }

    private static boolean unzipContainer(Context context, String baseAssetPath) throws Throwable {
        boolean z;
        byte[] buffer = new byte[BUFFER_SIZE];
        InputStream inputStream = null;
        ZipInputStream zin = null;
        try {
            try {
                File root = new File(baseAssetPath).getCanonicalFile();
                String rootPath = root.getPath() + File.separator;
                InputStream inputStream2 = new BufferedInputStream(context.getAssets().open(ASSET_CONTAINER_FILENAME));
                try {
                    ZipInputStream zin2 = new ZipInputStream(inputStream2);
                    int entries = 0;
                    while (true) {
                        try {
                            ZipEntry ze = zin2.getNextEntry();
                            if (ze == null) {
                                StartupDiagnostics.record("OBB_EXTRACT", "اكتمل فك ملف OBB؛ entries=" + entries + ", root=" + rootPath);
                                z = entries > 0;
                                if (zin2 != null) {
                                    try {
                                        zin2.close();
                                    } catch (IOException e) {
                                    }
                                } else if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (IOException e2) {
                                    }
                                }
                                break;
                            }
                            entries++;
                            File unzipFile = new File(root, ze.getName()).getCanonicalFile();
                            if (!unzipFile.getPath().startsWith(rootPath)) {
                                throw new IOException("Unsafe OBB entry path: " + ze.getName());
                            }
                            if (!ze.isDirectory()) {
                                File parentDir = unzipFile.getParentFile();
                                if (parentDir != null && !parentDir.isDirectory() && !parentDir.mkdirs()) {
                                    throw new IOException("Unable to create OBB parent directory: " + parentDir);
                                }
                                BufferedOutputStream fout = new BufferedOutputStream(new FileOutputStream(unzipFile, false), BUFFER_SIZE);
                                while (true) {
                                    try {
                                        int size = zin2.read(buffer, 0, BUFFER_SIZE);
                                        if (size == -1) {
                                            break;
                                        }
                                        fout.write(buffer, 0, size);
                                    } catch (Throwable th) {
                                        fout.close();
                                        throw th;
                                    }
                                }
                                fout.close();
                            } else if (!unzipFile.isDirectory() && !unzipFile.mkdirs()) {
                                throw new IOException("Unable to create OBB directory: " + unzipFile);
                            }
                            zin2.closeEntry();
                        } catch (Exception e3) {
                            e = e3;
                            zin = zin2;
                            inputStream = inputStream2;
                            Log.e(TAG, "Unzip exception", e);
                            StartupDiagnostics.recordException("OBB_EXTRACTION_FAILED", e);
                            z = false;
                            if (zin != null) {
                                try {
                                    zin.close();
                                } catch (IOException e4) {
                                }
                            } else if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            zin = zin2;
                            inputStream = inputStream2;
                            if (zin != null) {
                                try {
                                    zin.close();
                                } catch (IOException e6) {
                                }
                            } else if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e7) {
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    inputStream = inputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStream2;
                }
            } catch (Exception e9) {
                e = e9;
            }
            return z;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private static boolean writeFingerprint(String fingerprint, String baseAssetPath) throws Throwable {
        OutputStream out = null;
        boolean success = false;
        try {
            try {
                OutputStream out2 = new FileOutputStream(new File(baseAssetPath, FINGERPRINT_FILENAME));
                try {
                    out2.write(fingerprint.getBytes());
                    out2.flush();
                    success = true;
                    if (out2 != null) {
                        try {
                            out2.close();
                            out = out2;
                        } catch (Exception e) {
                            success = false;
                            out = out2;
                        }
                    } else {
                        out = out2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    out = out2;
                    Log.e(TAG, "Unable to write extracted asset fingerprint", e);
                    StartupDiagnostics.recordException("OBB_FINGERPRINT_WRITE_FAILED", e);
                    if (out != null) {
                        try {
                            out.close();
                        } catch (Exception e3) {
                            success = false;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    out = out2;
                    if (out != null) {
                        try {
                            out.close();
                        } catch (Exception e4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
        return success;
    }
}
