package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class kz<T> implements kx<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f409a;
    private final int b;
    private final la<T> c;

    public kz(String str, int i, la<T> laVar) {
        this.f409a = str;
        this.b = i;
        this.c = laVar;
    }

    @Override // com.flurry.sdk.kx
    public void a(OutputStream outputStream, T t) throws IOException {
        if (outputStream != null && this.c != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.kz.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            dataOutputStream.writeUTF(this.f409a);
            dataOutputStream.writeInt(this.b);
            kx<T> kxVarA = this.c.a(this.b);
            if (kxVarA == null) {
                throw new IOException("No serializer for version: " + this.b);
            }
            kxVarA.a(dataOutputStream, t);
            dataOutputStream.flush();
        }
    }

    @Override // com.flurry.sdk.kx
    public T b(InputStream inputStream) throws IOException {
        if (inputStream == null || this.c == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.kz.2
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        };
        String utf = dataInputStream.readUTF();
        if (!this.f409a.equals(utf)) {
            throw new IOException("Signature: " + utf + " is invalid");
        }
        int i = dataInputStream.readInt();
        kx<T> kxVarA = this.c.a(i);
        if (kxVarA == null) {
            throw new IOException("No serializer for version: " + i);
        }
        return kxVarA.b(dataInputStream);
    }
}
