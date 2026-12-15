package com.flurry.sdk;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class kv<ObjectType> extends ku<ObjectType> {
    public kv(kx<ObjectType> kxVar) {
        super(kxVar);
    }

    @Override // com.flurry.sdk.ku, com.flurry.sdk.kx
    public void a(OutputStream outputStream, ObjectType objecttype) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        if (outputStream != null) {
            try {
                gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    super.a(gZIPOutputStream, objecttype);
                    lp.a(gZIPOutputStream);
                } catch (Throwable th) {
                    th = th;
                    lp.a(gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        }
    }

    @Override // com.flurry.sdk.ku, com.flurry.sdk.kx
    public ObjectType b(InputStream inputStream) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        ObjectType objecttype = null;
        if (inputStream != null) {
            try {
                gZIPInputStream = new GZIPInputStream(inputStream);
                try {
                    objecttype = (ObjectType) super.b(gZIPInputStream);
                    lp.a((Closeable) gZIPInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    lp.a((Closeable) gZIPInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                gZIPInputStream = null;
                th = th3;
            }
        }
        return objecttype;
    }
}
