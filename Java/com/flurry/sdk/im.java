package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class im {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f272a;

    public im() {
    }

    public im(byte[] bArr) {
        this.f272a = bArr;
    }

    public byte[] a() {
        return this.f272a;
    }

    public static class a implements kx<im> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, im imVar) throws IOException {
            if (outputStream != null && imVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.im.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                dataOutputStream.writeShort(imVar.f272a.length);
                dataOutputStream.write(imVar.f272a);
                dataOutputStream.writeShort(0);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public im b(InputStream inputStream) throws IOException {
            DataInputStream dataInputStream;
            int i;
            im imVar = null;
            if (inputStream != null && (i = (dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.im.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            }).readShort()) != 0) {
                imVar = new im();
                imVar.f272a = new byte[i];
                dataInputStream.readFully(imVar.f272a);
                if (dataInputStream.readUnsignedShort() == 0) {
                }
            }
            return imVar;
        }
    }
}
