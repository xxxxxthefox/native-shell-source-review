package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f402a;

    public static class a implements kx<ks> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, ks ksVar) throws IOException {
            if (outputStream != null && ksVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ks.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                dataOutputStream.writeUTF(ksVar.f402a);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ks b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.ks.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            ks ksVar = new ks();
            ksVar.f402a = dataInputStream.readUTF();
            return ksVar;
        }
    }

    private ks() {
    }

    public ks(String str) {
        this.f402a = str;
    }

    public String a() {
        return this.f402a;
    }
}
