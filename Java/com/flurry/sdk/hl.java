package com.flurry.sdk;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f214a = hl.class.getSimpleName();

    public static iz a(File file) throws Throwable {
        FileInputStream fileInputStream;
        DataInputStream dataInputStream;
        iz izVar;
        if (file == null || !file.exists()) {
            return null;
        }
        iz.a aVar = new iz.a();
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    dataInputStream = new DataInputStream(fileInputStream);
                    try {
                        if (dataInputStream.readUnsignedShort() != 46586) {
                            kc.a(3, f214a, "Unexpected file type");
                            lp.a((Closeable) dataInputStream);
                            lp.a((Closeable) fileInputStream);
                            return null;
                        }
                        int unsignedShort = dataInputStream.readUnsignedShort();
                        if (unsignedShort != 2) {
                            kc.a(6, f214a, "Unknown agent file version: " + unsignedShort);
                            lp.a((Closeable) dataInputStream);
                            lp.a((Closeable) fileInputStream);
                            return null;
                        }
                        izVar = (iz) aVar.b(dataInputStream);
                        lp.a((Closeable) dataInputStream);
                        lp.a((Closeable) fileInputStream);
                        return izVar;
                    } catch (Exception e) {
                        e = e;
                        kc.a(3, f214a, "Error loading legacy agent data.", e);
                        lp.a((Closeable) dataInputStream);
                        lp.a((Closeable) fileInputStream);
                        izVar = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    lp.a((Closeable) 0);
                    lp.a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            dataInputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }
}
