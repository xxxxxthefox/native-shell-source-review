package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class iz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f310a = iz.class.getSimpleName();
    private boolean b;
    private long c;
    private final List<iw> d = new ArrayList();

    public static class a implements kx<iz> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, iz izVar) throws IOException {
            throw new UnsupportedOperationException("Serialization not supported");
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public iz b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.iz.a.1
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            iz izVar = new iz();
            dataInputStream.readUTF();
            dataInputStream.readUTF();
            izVar.b = dataInputStream.readBoolean();
            izVar.c = dataInputStream.readLong();
            while (true) {
                int unsignedShort = dataInputStream.readUnsignedShort();
                if (unsignedShort != 0) {
                    byte[] bArr = new byte[unsignedShort];
                    dataInputStream.readFully(bArr);
                    izVar.d.add(0, new iw(bArr));
                } else {
                    return izVar;
                }
            }
        }
    }

    public boolean a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }

    public List<iw> c() {
        return Collections.unmodifiableList(this.d);
    }
}
