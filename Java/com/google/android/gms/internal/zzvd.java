package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzvd {

    public static final class zza extends zzws<zza> {
        public long zzaBK;
        public zzc.zzj zzaBL;
        public zzc.zzf zzgs;

        public zza() {
            zzug();
        }

        public static zza zzm(byte[] bArr) throws zzwx {
            return (zza) zzwy.zza(new zza(), bArr);
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (this.zzaBK != zzaVar.zzaBK) {
                return false;
            }
            if (this.zzgs == null) {
                if (zzaVar.zzgs != null) {
                    return false;
                }
            } else if (!this.zzgs.equals(zzaVar.zzgs)) {
                return false;
            }
            if (this.zzaBL == null) {
                if (zzaVar.zzaBL != null) {
                    return false;
                }
            } else if (!this.zzaBL.equals(zzaVar.zzaBL)) {
                return false;
            }
            return zza(zzaVar);
        }

        public int hashCode() {
            return (((((this.zzgs == null ? 0 : this.zzgs.hashCode()) + ((((int) (this.zzaBK ^ (this.zzaBK >>> 32))) + 527) * 31)) * 31) + (this.zzaBL != null ? this.zzaBL.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            zzwrVar.zzb(1, this.zzaBK);
            if (this.zzgs != null) {
                zzwrVar.zza(2, this.zzgs);
            }
            if (this.zzaBL != null) {
                zzwrVar.zza(3, this.zzaBL);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc() + zzwr.zzd(1, this.zzaBK);
            if (this.zzgs != null) {
                iZzc += zzwr.zzc(2, this.zzgs);
            }
            return this.zzaBL != null ? iZzc + zzwr.zzc(3, this.zzaBL) : iZzc;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzaBK = zzwqVar.zzvw();
                        break;
                    case 18:
                        if (this.zzgs == null) {
                            this.zzgs = new zzc.zzf();
                        }
                        zzwqVar.zza(this.zzgs);
                        break;
                    case 26:
                        if (this.zzaBL == null) {
                            this.zzaBL = new zzc.zzj();
                        }
                        zzwqVar.zza(this.zzaBL);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        public zza zzug() {
            this.zzaBK = 0L;
            this.zzgs = null;
            this.zzaBL = null;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }
}
