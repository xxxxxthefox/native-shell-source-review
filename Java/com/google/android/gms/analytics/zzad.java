package com.google.android.gms.analytics;

/* JADX INFO: loaded from: classes.dex */
class zzad implements zzah {
    private final long zzEI;
    private final int zzEJ;
    private double zzEK;
    private long zzEL;
    private final Object zzEM;
    private final String zzrc;

    public zzad(int i, long j, String str) {
        this.zzEM = new Object();
        this.zzEJ = i;
        this.zzEK = this.zzEJ;
        this.zzEI = j;
        this.zzrc = str;
    }

    public zzad(String str) {
        this(60, 2000L, str);
    }

    @Override // com.google.android.gms.analytics.zzah
    public boolean zzgv() {
        boolean z;
        synchronized (this.zzEM) {
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                zzae.zzac("Excessive " + this.zzrc + " detected; call ignored.");
                z = false;
            }
        }
        return z;
    }
}
