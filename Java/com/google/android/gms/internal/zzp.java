package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class zzp implements zzn {
    private zzwr zzlb;
    private byte[] zzlc;
    private final int zzld;

    public zzp(int i) {
        this.zzld = i;
        reset();
    }

    @Override // com.google.android.gms.internal.zzn
    public void reset() {
        this.zzlc = new byte[this.zzld];
        this.zzlb = zzwr.zzu(this.zzlc);
    }

    @Override // com.google.android.gms.internal.zzn
    public byte[] zzD() throws IOException {
        int iZzvJ = this.zzlb.zzvJ();
        if (iZzvJ < 0) {
            throw new IOException();
        }
        if (iZzvJ == 0) {
            return this.zzlc;
        }
        byte[] bArr = new byte[this.zzlc.length - iZzvJ];
        System.arraycopy(this.zzlc, 0, bArr, 0, bArr.length);
        return bArr;
    }

    @Override // com.google.android.gms.internal.zzn
    public void zzb(int i, long j) throws IOException {
        this.zzlb.zzb(i, j);
    }

    @Override // com.google.android.gms.internal.zzn
    public void zzb(int i, String str) throws IOException {
        this.zzlb.zzb(i, str);
    }
}
