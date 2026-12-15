package com.google.android.gms.drive.internal;

import com.google.android.gms.internal.zzwq;
import com.google.android.gms.internal.zzwr;
import com.google.android.gms.internal.zzws;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzam extends zzws<zzam> {
    public int versionCode;
    public long zzUF;
    public long zzUG;
    public long zzUH;

    public zzam() {
        zzkJ();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzam)) {
            return false;
        }
        zzam zzamVar = (zzam) o;
        if (this.versionCode == zzamVar.versionCode && this.zzUF == zzamVar.zzUF && this.zzUG == zzamVar.zzUG && this.zzUH == zzamVar.zzUH) {
            return zza(zzamVar);
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.versionCode + 527) * 31) + ((int) (this.zzUF ^ (this.zzUF >>> 32)))) * 31) + ((int) (this.zzUG ^ (this.zzUG >>> 32)))) * 31) + ((int) (this.zzUH ^ (this.zzUH >>> 32)))) * 31) + zzvL();
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    public void zza(zzwr zzwrVar) throws IOException {
        zzwrVar.zzy(1, this.versionCode);
        zzwrVar.zzc(2, this.zzUF);
        zzwrVar.zzc(3, this.zzUG);
        zzwrVar.zzc(4, this.zzUH);
        super.zza(zzwrVar);
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    protected int zzc() {
        return super.zzc() + zzwr.zzA(1, this.versionCode) + zzwr.zze(2, this.zzUF) + zzwr.zze(3, this.zzUG) + zzwr.zze(4, this.zzUH);
    }

    public zzam zzkJ() {
        this.versionCode = 1;
        this.zzUF = -1L;
        this.zzUG = -1L;
        this.zzUH = -1L;
        this.zzaHB = null;
        this.zzaHM = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzwy
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public zzam zzb(zzwq zzwqVar) throws IOException {
        while (true) {
            int iZzvu = zzwqVar.zzvu();
            switch (iZzvu) {
                case 0:
                    break;
                case 8:
                    this.versionCode = zzwqVar.zzvx();
                    break;
                case 16:
                    this.zzUF = zzwqVar.zzvA();
                    break;
                case 24:
                    this.zzUG = zzwqVar.zzvA();
                    break;
                case 32:
                    this.zzUH = zzwqVar.zzvA();
                    break;
                default:
                    if (!zza(zzwqVar, iZzvu)) {
                    }
                    break;
            }
        }
        return this;
    }
}
