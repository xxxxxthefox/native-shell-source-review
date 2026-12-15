package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
public class zzwp {
    private final byte[] zzaHo = new byte[256];
    private int zzaHp;
    private int zzaHq;

    public zzwp(byte[] bArr) {
        for (int i = 0; i < 256; i++) {
            this.zzaHo[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            i2 = (i2 + this.zzaHo[i3] + bArr[i3 % bArr.length]) & 255;
            byte b = this.zzaHo[i3];
            this.zzaHo[i3] = this.zzaHo[i2];
            this.zzaHo[i2] = b;
        }
        this.zzaHp = 0;
        this.zzaHq = 0;
    }

    public void zzs(byte[] bArr) {
        int i = this.zzaHp;
        int i2 = this.zzaHq;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            i2 = (i2 + this.zzaHo[i]) & 255;
            byte b = this.zzaHo[i];
            this.zzaHo[i] = this.zzaHo[i2];
            this.zzaHo[i2] = b;
            bArr[i3] = (byte) (bArr[i3] ^ this.zzaHo[(this.zzaHo[i] + this.zzaHo[i2]) & 255]);
        }
        this.zzaHp = i;
        this.zzaHq = i2;
    }
}
