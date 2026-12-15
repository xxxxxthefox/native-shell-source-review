package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzlv;

/* JADX INFO: loaded from: classes.dex */
class zzbd implements zzcc {
    private final long zzEI;
    private final int zzEJ;
    private double zzEK;
    private long zzEL;
    private final Object zzEM = new Object();
    private final long zzazf;
    private final zzlv zzmW;
    private final String zzrc;

    public zzbd(int i, long j, long j2, String str, zzlv zzlvVar) {
        this.zzEJ = i;
        this.zzEK = this.zzEJ;
        this.zzEI = j;
        this.zzazf = j2;
        this.zzrc = str;
        this.zzmW = zzlvVar;
    }

    @Override // com.google.android.gms.tagmanager.zzcc
    public boolean zzgv() {
        boolean z = false;
        synchronized (this.zzEM) {
            long jCurrentTimeMillis = this.zzmW.currentTimeMillis();
            if (jCurrentTimeMillis - this.zzEL < this.zzazf) {
                zzbf.zzac("Excessive " + this.zzrc + " detected; call ignored.");
            } else {
                if (this.zzEK < this.zzEJ) {
                    double d = (jCurrentTimeMillis - this.zzEL) / this.zzEI;
                    if (d > 0.0d) {
                        this.zzEK = Math.min(this.zzEJ, d + this.zzEK);
                    }
                }
                this.zzEL = jCurrentTimeMillis;
                if (this.zzEK >= 1.0d) {
                    this.zzEK -= 1.0d;
                    z = true;
                } else {
                    zzbf.zzac("Excessive " + this.zzrc + " detected; call ignored.");
                }
            }
        }
        return z;
    }
}
