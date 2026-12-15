package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes.dex */
class zzcr implements zzcc {
    private final long zzEI;
    private final int zzEJ;
    private double zzEK;
    private final Object zzEM;
    private long zzaAu;

    public zzcr() {
        this(60, 2000L);
    }

    public zzcr(int i, long j) {
        this.zzEM = new Object();
        this.zzEJ = i;
        this.zzEK = this.zzEJ;
        this.zzEI = j;
    }

    @Override // com.google.android.gms.tagmanager.zzcc
    public boolean zzgv() {
        boolean z;
        synchronized (this.zzEM) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.zzEK < this.zzEJ) {
                double d = (jCurrentTimeMillis - this.zzaAu) / this.zzEI;
                if (d > 0.0d) {
                    this.zzEK = Math.min(this.zzEJ, d + this.zzEK);
                }
            }
            this.zzaAu = jCurrentTimeMillis;
            if (this.zzEK >= 1.0d) {
                this.zzEK -= 1.0d;
                z = true;
            } else {
                zzbf.zzac("No more tokens available.");
                z = false;
            }
        }
        return z;
    }
}
