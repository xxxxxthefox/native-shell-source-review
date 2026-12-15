package com.flurry.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class lo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f430a = lo.class.getSimpleName();

    public static File a(boolean z) {
        File externalFilesDir = null;
        Context contextC = jo.a().c();
        if (z && "mounted".equals(Environment.getExternalStorageState()) && (Build.VERSION.SDK_INT >= 19 || contextC.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
            externalFilesDir = contextC.getExternalFilesDir(null);
        }
        if (externalFilesDir == null) {
            return contextC.getFilesDir();
        }
        return externalFilesDir;
    }

    public static File b(boolean z) {
        Context contextC = jo.a().c();
        File externalCacheDir = null;
        if (z && "mounted".equals(Environment.getExternalStorageState()) && (Build.VERSION.SDK_INT >= 19 || contextC.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
            externalCacheDir = contextC.getExternalCacheDir();
        }
        if (externalCacheDir == null) {
            return contextC.getCacheDir();
        }
        return externalCacheDir;
    }

    public static boolean a(File file) {
        if (file == null || file.getAbsoluteFile() == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return true;
        }
        if (parentFile.mkdirs() || parentFile.isDirectory()) {
            return true;
        }
        kc.a(6, f430a, "Unable to create persistent dir: " + parentFile);
        return false;
    }

    public static boolean b(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!b(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    @Deprecated
    public static String c(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        StringBuilder sb;
        if (file == null || !file.exists()) {
            kc.a(4, f430a, "Persistent file doesn't exist.");
            return null;
        }
        kc.a(4, f430a, "Loading persistent data: " + file.getAbsolutePath());
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    sb = new StringBuilder();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        sb.append(new String(bArr, 0, i));
                    }
                    lp.a((Closeable) fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    kc.a(6, f430a, "Error when loading persistent file", th);
                    lp.a((Closeable) fileInputStream);
                    sb = null;
                }
            } catch (Throwable th3) {
                th = th3;
                lp.a((Closeable) fileInputStream);
                throw th;
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            lp.a((Closeable) fileInputStream);
            throw th;
        }
        if (sb != null) {
            return sb.toString();
        }
        return null;
    }

    @Deprecated
    public static void a(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null) {
            kc.a(4, f430a, "No persistent file specified.");
            return;
        }
        if (str == null) {
            kc.a(4, f430a, "No data specified; deleting persistent file: " + file.getAbsolutePath());
            file.delete();
            return;
        }
        kc.a(4, f430a, "Writing persistent data: " + file.getAbsolutePath());
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    fileOutputStream.write(str.getBytes());
                    lp.a(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    kc.a(6, f430a, "Error writing persistent file", th);
                    lp.a(fileOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                lp.a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            lp.a(fileOutputStream);
            throw th;
        }
    }
}
