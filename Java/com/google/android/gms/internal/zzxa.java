package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzxa {
    final int tag;
    final byte[] zzaHN;

    zzxa(int i, byte[] bArr) {
        this.tag = i;
        this.zzaHN = bArr;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzxa)) {
            return false;
        }
        zzxa zzxaVar = (zzxa) o;
        return this.tag == zzxaVar.tag && Arrays.equals(this.zzaHN, zzxaVar.zzaHN);
    }

    public int hashCode() {
        return ((this.tag + 527) * 31) + Arrays.hashCode(this.zzaHN);
    }

    void zza(zzwr zzwrVar) throws IOException {
        zzwrVar.zziA(this.tag);
        zzwrVar.zzx(this.zzaHN);
    }

    int zzc() {
        return 0 + zzwr.zziB(this.tag) + this.zzaHN.length;
    }
}
