package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzwy {
    protected volatile int zzaHM = -1;

    public static final <T extends zzwy> T zza(T t, byte[] bArr) throws zzwx {
        return (T) zzb(t, bArr, 0, bArr.length);
    }

    public static final void zza(zzwy zzwyVar, byte[] bArr, int i, int i2) {
        try {
            zzwr zzwrVarZzb = zzwr.zzb(bArr, i, i2);
            zzwyVar.zza(zzwrVarZzb);
            zzwrVarZzb.zzvK();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static final <T extends zzwy> T zzb(T t, byte[] bArr, int i, int i2) throws zzwx {
        try {
            zzwq zzwqVarZza = zzwq.zza(bArr, i, i2);
            t.zzb(zzwqVarZza);
            zzwqVarZza.zzim(0);
            return t;
        } catch (zzwx e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final byte[] zzf(zzwy zzwyVar) {
        byte[] bArr = new byte[zzwyVar.zzvY()];
        zza(zzwyVar, bArr, 0, bArr.length);
        return bArr;
    }

    public String toString() {
        return zzwz.zzg(this);
    }

    public void zza(zzwr zzwrVar) throws IOException {
    }

    public abstract zzwy zzb(zzwq zzwqVar) throws IOException;

    protected int zzc() {
        return 0;
    }

    @Override // 
    /* JADX INFO: renamed from: zzvN, reason: merged with bridge method [inline-methods] */
    public zzwy clone() throws CloneNotSupportedException {
        return (zzwy) super.clone();
    }

    public int zzvX() {
        if (this.zzaHM < 0) {
            zzvY();
        }
        return this.zzaHM;
    }

    public int zzvY() {
        int iZzc = zzc();
        this.zzaHM = iZzc;
        return iZzc;
    }
}
