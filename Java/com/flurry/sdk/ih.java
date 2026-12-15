package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ih {
    private static final String m = ih.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f254a;
    public long b;
    public long c;
    public boolean d;
    public String g;
    public int h;
    public long i;
    public boolean j;
    public ig l;
    public long k = 0;
    public int e = 0;
    public ii f = ii.PENDING_COMPLETION;

    public ih(ig igVar, long j, long j2, int i) {
        this.l = igVar;
        this.b = j;
        this.c = j2;
        this.f254a = i;
    }

    public void a() {
        this.l.a(this);
        if (this.d) {
            this.l.a(true);
        }
    }

    public boolean b() {
        return this.l.c();
    }

    public boolean c() {
        return this.l.a(this.h);
    }

    public void a(int i) {
        if (i >= 0) {
            this.k += (long) i;
        } else if (this.k <= 0) {
            this.k = 0L;
        }
    }

    public String d() {
        return this.l.m();
    }

    public String e() {
        return this.l.i();
    }

    public String f() {
        return this.l.t();
    }

    public void a(String str) {
        this.l.c(str);
    }

    public void g() {
        this.l.b();
    }

    public static class a implements kx<ih> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, ih ihVar) throws IOException {
            if (outputStream != null && ihVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ih.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                dataOutputStream.writeInt(ihVar.f254a);
                dataOutputStream.writeLong(ihVar.b);
                dataOutputStream.writeLong(ihVar.c);
                dataOutputStream.writeBoolean(ihVar.d);
                dataOutputStream.writeInt(ihVar.e);
                dataOutputStream.writeInt(ihVar.f.a());
                if (ihVar.g != null) {
                    dataOutputStream.writeUTF(ihVar.g);
                } else {
                    dataOutputStream.writeUTF("");
                }
                dataOutputStream.writeInt(ihVar.h);
                dataOutputStream.writeLong(ihVar.i);
                dataOutputStream.writeBoolean(ihVar.j);
                dataOutputStream.writeLong(ihVar.k);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ih b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.ih.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            int i = dataInputStream.readInt();
            long j = dataInputStream.readLong();
            long j2 = dataInputStream.readLong();
            boolean z = dataInputStream.readBoolean();
            int i2 = dataInputStream.readInt();
            ii iiVarA = ii.a(dataInputStream.readInt());
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            long j3 = dataInputStream.readLong();
            boolean z2 = dataInputStream.readBoolean();
            long j4 = dataInputStream.readLong();
            ih ihVar = new ih(null, j, j2, i);
            ihVar.d = z;
            ihVar.e = i2;
            ihVar.f = iiVarA;
            ihVar.g = utf;
            ihVar.h = i3;
            ihVar.i = j3;
            ihVar.j = z2;
            ihVar.k = j4;
            return ihVar;
        }
    }
}
