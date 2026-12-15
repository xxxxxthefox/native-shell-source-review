package com.flurry.sdk;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class jv<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f346a = jv.class.getSimpleName();
    private final File b;
    private final kx<T> c;

    public jv(File file, String str, int i, la<T> laVar) {
        this.b = file;
        this.c = new kv(new kz(str, i, laVar));
    }

    public T a() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        T tB = null;
        if (this.b != null) {
            if (!this.b.exists()) {
                kc.a(5, f346a, "No data to read for file:" + this.b.getName());
            } else {
                boolean z = false;
                try {
                    try {
                        fileInputStream = new FileInputStream(this.b);
                        try {
                            tB = this.c.b(fileInputStream);
                            lp.a((Closeable) fileInputStream);
                        } catch (Exception e) {
                            e = e;
                            kc.a(3, f346a, "Error reading data file:" + this.b.getName(), e);
                            z = true;
                            lp.a((Closeable) fileInputStream);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        lp.a((Closeable) fileInputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th3) {
                    fileInputStream = null;
                    th = th3;
                    lp.a((Closeable) fileInputStream);
                    throw th;
                }
                if (z) {
                    kc.a(3, f346a, "Deleting data file:" + this.b.getName());
                    this.b.delete();
                }
            }
        }
        return tB;
    }

    public void a(T t) throws Throwable {
        boolean z = false;
        FileOutputStream fileOutputStream = null;
        try {
            if (t == null) {
                kc.a(3, f346a, "No data to write for file:" + this.b.getName());
                z = true;
            } else {
                try {
                    if (!lo.a(this.b)) {
                        throw new IOException("Cannot create parent directory!");
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(this.b);
                    try {
                        this.c.a(fileOutputStream2, t);
                        lp.a(fileOutputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        kc.a(3, f346a, "Error writing data file:" + this.b.getName(), e);
                        lp.a(fileOutputStream);
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        lp.a(fileOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            if (z) {
                kc.a(3, f346a, "Deleting data file:" + this.b.getName());
                this.b.delete();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean b() {
        if (this.b == null) {
            return false;
        }
        return this.b.delete();
    }
}
