package com.google.android.gms.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zztg {
    private final ArrayList<zza> zzatP;
    private int zzatQ;

    public static class zza {
        public final zztj zzatR;
        public final zztf zzatS;
        public final zzxf.zzd zzatT;

        private zza(zztj zztjVar, zztf zztfVar) {
            this.zzatR = (zztj) com.google.android.gms.common.internal.zzx.zzl(zztjVar);
            this.zzatS = (zztf) com.google.android.gms.common.internal.zzx.zzl(zztfVar);
            this.zzatT = null;
        }
    }

    public zztg() {
        this(100);
    }

    public zztg(int i) {
        this.zzatP = new ArrayList<>();
        this.zzatQ = i;
    }

    private void zzrH() {
        while (getSize() > getCapacity()) {
            this.zzatP.remove(0);
        }
    }

    public void clear() {
        this.zzatP.clear();
    }

    public int getCapacity() {
        return this.zzatQ;
    }

    public int getSize() {
        return this.zzatP.size();
    }

    public boolean isEmpty() {
        return this.zzatP.isEmpty();
    }

    public void zza(zztj zztjVar, zztf zztfVar) {
        this.zzatP.add(new zza(zztjVar, zztfVar));
        zzrH();
    }

    public ArrayList<zza> zzrG() {
        return this.zzatP;
    }
}
