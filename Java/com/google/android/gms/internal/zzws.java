package com.google.android.gms.internal;

import com.google.android.gms.internal.zzws;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzws<M extends zzws<M>> extends zzwy {
    protected zzwu zzaHB;

    public final <T> T zza(zzwt<M, T> zzwtVar) {
        zzwv zzwvVarZziE;
        if (this.zzaHB == null || (zzwvVarZziE = this.zzaHB.zziE(zzxb.zziI(zzwtVar.tag))) == null) {
            return null;
        }
        return (T) zzwvVarZziE.zzb(zzwtVar);
    }

    @Override // com.google.android.gms.internal.zzwy
    public void zza(zzwr zzwrVar) throws IOException {
        if (this.zzaHB == null) {
            return;
        }
        for (int i = 0; i < this.zzaHB.size(); i++) {
            this.zzaHB.zziF(i).zza(zzwrVar);
        }
    }

    protected final boolean zza(zzwq zzwqVar, int i) throws IOException {
        int position = zzwqVar.getPosition();
        if (!zzwqVar.zzin(i)) {
            return false;
        }
        int iZziI = zzxb.zziI(i);
        zzxa zzxaVar = new zzxa(i, zzwqVar.zzx(position, zzwqVar.getPosition() - position));
        zzwv zzwvVarZziE = null;
        if (this.zzaHB == null) {
            this.zzaHB = new zzwu();
        } else {
            zzwvVarZziE = this.zzaHB.zziE(iZziI);
        }
        if (zzwvVarZziE == null) {
            zzwvVarZziE = new zzwv();
            this.zzaHB.zza(iZziI, zzwvVarZziE);
        }
        zzwvVarZziE.zza(zzxaVar);
        return true;
    }

    protected final boolean zza(M m) {
        if (this.zzaHB == null || this.zzaHB.isEmpty()) {
            return m.zzaHB == null || m.zzaHB.isEmpty();
        }
        return this.zzaHB.equals(m.zzaHB);
    }

    @Override // com.google.android.gms.internal.zzwy
    protected int zzc() {
        if (this.zzaHB == null) {
            return 0;
        }
        int iZzc = 0;
        for (int i = 0; i < this.zzaHB.size(); i++) {
            iZzc += this.zzaHB.zziF(i).zzc();
        }
        return iZzc;
    }

    protected final int zzvL() {
        if (this.zzaHB == null || this.zzaHB.isEmpty()) {
            return 0;
        }
        return this.zzaHB.hashCode();
    }

    @Override // com.google.android.gms.internal.zzwy
    /* JADX INFO: renamed from: zzvM, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzww.zza(this, m);
        return m;
    }
}
