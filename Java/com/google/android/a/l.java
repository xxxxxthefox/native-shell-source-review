package com.google.android.a;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.c.a.a f602a;
    private byte[] b;
    private final int c;

    public l(int i) {
        this.c = i;
        a();
    }

    @Override // com.google.android.a.j
    public void a() {
        this.b = new byte[this.c];
        this.f602a = com.google.c.a.a.a(this.b);
    }

    @Override // com.google.android.a.j
    public void a(int i, long j) throws IOException {
        this.f602a.a(i, j);
    }

    @Override // com.google.android.a.j
    public void a(int i, String str) throws IOException {
        this.f602a.a(i, str);
    }

    @Override // com.google.android.a.j
    public byte[] b() throws IOException {
        int iA = this.f602a.a();
        if (iA < 0) {
            throw new IOException();
        }
        if (iA == 0) {
            return this.b;
        }
        byte[] bArr = new byte[this.b.length - iA];
        System.arraycopy(this.b, 0, bArr, 0, bArr.length);
        return bArr;
    }
}
