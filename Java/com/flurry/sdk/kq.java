package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class kq {
    private static final String b = kq.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f391a;
    private byte[] c;

    public static class a implements kx<kq> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, kq kqVar) throws IOException {
            if (outputStream != null && kqVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.kq.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                dataOutputStream.writeShort(kqVar.c.length);
                dataOutputStream.write(kqVar.c);
                dataOutputStream.writeShort(0);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public kq b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.kq.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            kq kqVar = new kq();
            int i = dataInputStream.readShort();
            if (i == 0) {
                return null;
            }
            kqVar.c = new byte[i];
            dataInputStream.readFully(kqVar.c);
            if (dataInputStream.readUnsignedShort() == 0) {
            }
            return kqVar;
        }
    }

    private kq() {
        this.f391a = null;
        this.c = null;
    }

    public kq(byte[] bArr) {
        this.f391a = null;
        this.c = null;
        this.f391a = UUID.randomUUID().toString();
        this.c = bArr;
    }

    public String a() {
        return this.f391a;
    }

    public byte[] b() {
        return this.c;
    }

    public static String a(String str) {
        return ".yflurrydatasenderblock." + str;
    }
}
