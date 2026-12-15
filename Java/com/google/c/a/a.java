package com.google.c.a;

import android.support.v4.media.TransportMediator;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f604a;
    private final int b;
    private int c;

    private a(byte[] bArr, int i, int i2) {
        this.f604a = bArr;
        this.c = i;
        this.b = i + i2;
    }

    public static a a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static a a(byte[] bArr, int i, int i2) {
        return new a(bArr, i, i2);
    }

    public void a(int i, long j) throws IOException {
        a(i, 0);
        a(j);
    }

    public void a(int i, String str) throws IOException {
        a(i, 2);
        a(str);
    }

    public void a(long j) throws IOException {
        b(j);
    }

    public void a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        b(bytes.length);
        b(bytes);
    }

    public int a() {
        return this.b - this.c;
    }

    /* JADX INFO: renamed from: com.google.c.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IMASDK */
    public static class C0201a extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        C0201a(int i, int i2) {
            String strValueOf = String.valueOf(String.valueOf("CodedOutputStream was writing to a flat byte array and ran out of space (pos "));
            super(new StringBuilder(strValueOf.length() + 31).append(strValueOf).append(i).append(" limit ").append(i2).append(").").toString());
        }
    }

    public void a(byte b) throws IOException {
        if (this.c == this.b) {
            throw new C0201a(this.c, this.b);
        }
        byte[] bArr = this.f604a;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = b;
    }

    public void a(int i) throws IOException {
        a((byte) i);
    }

    public void b(byte[] bArr) throws IOException {
        b(bArr, 0, bArr.length);
    }

    public void b(byte[] bArr, int i, int i2) throws IOException {
        if (this.b - this.c >= i2) {
            System.arraycopy(bArr, i, this.f604a, this.c, i2);
            this.c += i2;
            return;
        }
        throw new C0201a(this.c, this.b);
    }

    public void a(int i, int i2) throws IOException {
        b(b.a(i, i2));
    }

    public void b(int i) throws IOException {
        while ((i & (-128)) != 0) {
            a((i & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            i >>>= 7;
        }
        a(i);
    }

    public void b(long j) throws IOException {
        while (((-128) & j) != 0) {
            a((((int) j) & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            j >>>= 7;
        }
        a((int) j);
    }
}
