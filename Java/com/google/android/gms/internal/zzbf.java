package com.google.android.gms.internal;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class zzbf extends zzbl.zza {
    private Object zznh = new Object();
    private final Random zzpl = new Random();
    private long zzpm;

    public zzbf() {
        zzbG();
    }

    @Override // com.google.android.gms.internal.zzbl
    public long getValue() {
        return this.zzpm;
    }

    public void zzbG() {
        synchronized (this.zznh) {
            int i = 3;
            long jNextInt = 0;
            while (true) {
                i--;
                if (i <= 0) {
                    break;
                }
                jNextInt = ((long) this.zzpl.nextInt()) + 2147483648L;
                if (jNextInt != this.zzpm && jNextInt != 0) {
                    break;
                }
            }
            this.zzpm = jNextInt;
        }
    }
}
