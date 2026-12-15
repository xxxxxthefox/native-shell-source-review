package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzxd {

    public static final class zza extends zzwy {
        public long zzaIq;
        public long zzaIr;
        public int zzaIs;
        public zzxe.zza zzaIt;
        public int zzaIu;
        public zzc[] zzaIv;
        public int zzaIw;
        public boolean zzaIx;
        public zzxc.zzb[] zzaIy;

        public zza() {
            zzwi();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (this.zzaIq == zzaVar.zzaIq && this.zzaIr == zzaVar.zzaIr && this.zzaIs == zzaVar.zzaIs) {
                if (this.zzaIt == null) {
                    if (zzaVar.zzaIt != null) {
                        return false;
                    }
                } else if (!this.zzaIt.equals(zzaVar.zzaIt)) {
                    return false;
                }
                return this.zzaIu == zzaVar.zzaIu && zzww.equals(this.zzaIv, zzaVar.zzaIv) && this.zzaIw == zzaVar.zzaIw && this.zzaIx == zzaVar.zzaIx && zzww.equals(this.zzaIy, zzaVar.zzaIy);
            }
            return false;
        }

        public int hashCode() {
            return (((this.zzaIx ? 1231 : 1237) + (((((((((this.zzaIt == null ? 0 : this.zzaIt.hashCode()) + ((((((((int) (this.zzaIq ^ (this.zzaIq >>> 32))) + 527) * 31) + ((int) (this.zzaIr ^ (this.zzaIr >>> 32)))) * 31) + this.zzaIs) * 31)) * 31) + this.zzaIu) * 31) + zzww.hashCode(this.zzaIv)) * 31) + this.zzaIw) * 31)) * 31) + zzww.hashCode(this.zzaIy);
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzG, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzaIq = zzwqVar.zzvw();
                        break;
                    case 16:
                        this.zzaIr = zzwqVar.zzvw();
                        break;
                    case 24:
                        this.zzaIs = zzwqVar.zzvx();
                        break;
                    case 34:
                        if (this.zzaIt == null) {
                            this.zzaIt = new zzxe.zza();
                        }
                        zzwqVar.zza(this.zzaIt);
                        break;
                    case 40:
                        this.zzaIu = zzwqVar.zzvx();
                        break;
                    case 50:
                        int iZzc = zzxb.zzc(zzwqVar, 50);
                        int length = this.zzaIv == null ? 0 : this.zzaIv.length;
                        zzc[] zzcVarArr = new zzc[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzaIv, 0, zzcVarArr, 0, length);
                        }
                        while (length < zzcVarArr.length - 1) {
                            zzcVarArr[length] = new zzc();
                            zzwqVar.zza(zzcVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzcVarArr[length] = new zzc();
                        zzwqVar.zza(zzcVarArr[length]);
                        this.zzaIv = zzcVarArr;
                        break;
                    case 56:
                        int iZzvx = zzwqVar.zzvx();
                        switch (iZzvx) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                this.zzaIw = iZzvx;
                                break;
                        }
                        break;
                    case 64:
                        this.zzaIx = zzwqVar.zzvy();
                        break;
                    case 74:
                        int iZzc2 = zzxb.zzc(zzwqVar, 74);
                        int length2 = this.zzaIy == null ? 0 : this.zzaIy.length;
                        zzxc.zzb[] zzbVarArr = new zzxc.zzb[iZzc2 + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzaIy, 0, zzbVarArr, 0, length2);
                        }
                        while (length2 < zzbVarArr.length - 1) {
                            zzbVarArr[length2] = new zzxc.zzb();
                            zzwqVar.zza(zzbVarArr[length2]);
                            zzwqVar.zzvu();
                            length2++;
                        }
                        zzbVarArr[length2] = new zzxc.zzb();
                        zzwqVar.zza(zzbVarArr[length2]);
                        this.zzaIy = zzbVarArr;
                        break;
                    default:
                        if (!zzxb.zzb(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaIq != 0) {
                zzwrVar.zzb(1, this.zzaIq);
            }
            if (this.zzaIr != 0) {
                zzwrVar.zzb(2, this.zzaIr);
            }
            if (this.zzaIs != 0) {
                zzwrVar.zzy(3, this.zzaIs);
            }
            if (this.zzaIt != null) {
                zzwrVar.zza(4, this.zzaIt);
            }
            if (this.zzaIu != 0) {
                zzwrVar.zzy(5, this.zzaIu);
            }
            if (this.zzaIv != null && this.zzaIv.length > 0) {
                for (int i = 0; i < this.zzaIv.length; i++) {
                    zzc zzcVar = this.zzaIv[i];
                    if (zzcVar != null) {
                        zzwrVar.zza(6, zzcVar);
                    }
                }
            }
            if (this.zzaIw != 0) {
                zzwrVar.zzy(7, this.zzaIw);
            }
            if (this.zzaIx) {
                zzwrVar.zzb(8, this.zzaIx);
            }
            if (this.zzaIy != null && this.zzaIy.length > 0) {
                for (int i2 = 0; i2 < this.zzaIy.length; i2++) {
                    zzxc.zzb zzbVar = this.zzaIy[i2];
                    if (zzbVar != null) {
                        zzwrVar.zza(9, zzbVar);
                    }
                }
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzaIq != 0) {
                iZzc += zzwr.zzd(1, this.zzaIq);
            }
            if (this.zzaIr != 0) {
                iZzc += zzwr.zzd(2, this.zzaIr);
            }
            if (this.zzaIs != 0) {
                iZzc += zzwr.zzA(3, this.zzaIs);
            }
            if (this.zzaIt != null) {
                iZzc += zzwr.zzc(4, this.zzaIt);
            }
            if (this.zzaIu != 0) {
                iZzc += zzwr.zzA(5, this.zzaIu);
            }
            if (this.zzaIv != null && this.zzaIv.length > 0) {
                int iZzc2 = iZzc;
                for (int i = 0; i < this.zzaIv.length; i++) {
                    zzc zzcVar = this.zzaIv[i];
                    if (zzcVar != null) {
                        iZzc2 += zzwr.zzc(6, zzcVar);
                    }
                }
                iZzc = iZzc2;
            }
            if (this.zzaIw != 0) {
                iZzc += zzwr.zzA(7, this.zzaIw);
            }
            if (this.zzaIx) {
                iZzc += zzwr.zzc(8, this.zzaIx);
            }
            if (this.zzaIy != null && this.zzaIy.length > 0) {
                for (int i2 = 0; i2 < this.zzaIy.length; i2++) {
                    zzxc.zzb zzbVar = this.zzaIy[i2];
                    if (zzbVar != null) {
                        iZzc += zzwr.zzc(9, zzbVar);
                    }
                }
            }
            return iZzc;
        }

        public zza zzwi() {
            this.zzaIq = 0L;
            this.zzaIr = 0L;
            this.zzaIs = 0;
            this.zzaIt = null;
            this.zzaIu = 0;
            this.zzaIv = zzc.zzwl();
            this.zzaIw = 0;
            this.zzaIx = false;
            this.zzaIy = zzxc.zzb.zzwa();
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzb extends zzwy {
        private static volatile zzb[] zzaIz;
        public long zzaIA;
        public long zzaIB;
        public zzxc.zzf[] zzaIC;
        public int zzaID;
        public zzxc.zzb zzaIE;
        public int zzaIF;
        public zzxc.zzb zzaIG;
        public long zzaIH;
        public long zzaII;

        public zzb() {
            zzwk();
        }

        public static zzb[] zzwj() {
            if (zzaIz == null) {
                synchronized (zzww.zzaHL) {
                    if (zzaIz == null) {
                        zzaIz = new zzb[0];
                    }
                }
            }
            return zzaIz;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) o;
            if (this.zzaIA == zzbVar.zzaIA && this.zzaIB == zzbVar.zzaIB && zzww.equals(this.zzaIC, zzbVar.zzaIC) && this.zzaID == zzbVar.zzaID) {
                if (this.zzaIE == null) {
                    if (zzbVar.zzaIE != null) {
                        return false;
                    }
                } else if (!this.zzaIE.equals(zzbVar.zzaIE)) {
                    return false;
                }
                if (this.zzaIF != zzbVar.zzaIF) {
                    return false;
                }
                if (this.zzaIG == null) {
                    if (zzbVar.zzaIG != null) {
                        return false;
                    }
                } else if (!this.zzaIG.equals(zzbVar.zzaIG)) {
                    return false;
                }
                return this.zzaIH == zzbVar.zzaIH && this.zzaII == zzbVar.zzaII;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((this.zzaIE == null ? 0 : this.zzaIE.hashCode()) + ((((((((((int) (this.zzaIA ^ (this.zzaIA >>> 32))) + 527) * 31) + ((int) (this.zzaIB ^ (this.zzaIB >>> 32)))) * 31) + zzww.hashCode(this.zzaIC)) * 31) + this.zzaID) * 31)) * 31) + this.zzaIF) * 31) + (this.zzaIG != null ? this.zzaIG.hashCode() : 0)) * 31) + ((int) (this.zzaIH ^ (this.zzaIH >>> 32)))) * 31) + ((int) (this.zzaII ^ (this.zzaII >>> 32)));
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzH, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzaIA = zzwqVar.zzvw();
                        break;
                    case 16:
                        this.zzaIB = zzwqVar.zzvw();
                        break;
                    case 26:
                        int iZzc = zzxb.zzc(zzwqVar, 26);
                        int length = this.zzaIC == null ? 0 : this.zzaIC.length;
                        zzxc.zzf[] zzfVarArr = new zzxc.zzf[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzaIC, 0, zzfVarArr, 0, length);
                        }
                        while (length < zzfVarArr.length - 1) {
                            zzfVarArr[length] = new zzxc.zzf();
                            zzwqVar.zza(zzfVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzfVarArr[length] = new zzxc.zzf();
                        zzwqVar.zza(zzfVarArr[length]);
                        this.zzaIC = zzfVarArr;
                        break;
                    case 32:
                        this.zzaID = zzwqVar.zzvx();
                        break;
                    case 42:
                        if (this.zzaIE == null) {
                            this.zzaIE = new zzxc.zzb();
                        }
                        zzwqVar.zza(this.zzaIE);
                        break;
                    case 48:
                        this.zzaIF = zzwqVar.zzvx();
                        break;
                    case 58:
                        if (this.zzaIG == null) {
                            this.zzaIG = new zzxc.zzb();
                        }
                        zzwqVar.zza(this.zzaIG);
                        break;
                    case 64:
                        this.zzaIH = zzwqVar.zzvw();
                        break;
                    case 72:
                        this.zzaII = zzwqVar.zzvw();
                        break;
                    default:
                        if (!zzxb.zzb(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaIA != 0) {
                zzwrVar.zzb(1, this.zzaIA);
            }
            if (this.zzaIB != 0) {
                zzwrVar.zzb(2, this.zzaIB);
            }
            if (this.zzaIC != null && this.zzaIC.length > 0) {
                for (int i = 0; i < this.zzaIC.length; i++) {
                    zzxc.zzf zzfVar = this.zzaIC[i];
                    if (zzfVar != null) {
                        zzwrVar.zza(3, zzfVar);
                    }
                }
            }
            if (this.zzaID != 0) {
                zzwrVar.zzy(4, this.zzaID);
            }
            if (this.zzaIE != null) {
                zzwrVar.zza(5, this.zzaIE);
            }
            if (this.zzaIF != 0) {
                zzwrVar.zzy(6, this.zzaIF);
            }
            if (this.zzaIG != null) {
                zzwrVar.zza(7, this.zzaIG);
            }
            if (this.zzaIH != 0) {
                zzwrVar.zzb(8, this.zzaIH);
            }
            if (this.zzaII != 0) {
                zzwrVar.zzb(9, this.zzaII);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzaIA != 0) {
                iZzc += zzwr.zzd(1, this.zzaIA);
            }
            if (this.zzaIB != 0) {
                iZzc += zzwr.zzd(2, this.zzaIB);
            }
            if (this.zzaIC != null && this.zzaIC.length > 0) {
                int iZzc2 = iZzc;
                for (int i = 0; i < this.zzaIC.length; i++) {
                    zzxc.zzf zzfVar = this.zzaIC[i];
                    if (zzfVar != null) {
                        iZzc2 += zzwr.zzc(3, zzfVar);
                    }
                }
                iZzc = iZzc2;
            }
            if (this.zzaID != 0) {
                iZzc += zzwr.zzA(4, this.zzaID);
            }
            if (this.zzaIE != null) {
                iZzc += zzwr.zzc(5, this.zzaIE);
            }
            if (this.zzaIF != 0) {
                iZzc += zzwr.zzA(6, this.zzaIF);
            }
            if (this.zzaIG != null) {
                iZzc += zzwr.zzc(7, this.zzaIG);
            }
            if (this.zzaIH != 0) {
                iZzc += zzwr.zzd(8, this.zzaIH);
            }
            return this.zzaII != 0 ? iZzc + zzwr.zzd(9, this.zzaII) : iZzc;
        }

        public zzb zzwk() {
            this.zzaIA = 0L;
            this.zzaIB = 0L;
            this.zzaIC = zzxc.zzf.zzwg();
            this.zzaID = 0;
            this.zzaIE = null;
            this.zzaIF = 0;
            this.zzaIG = null;
            this.zzaIH = 0L;
            this.zzaII = 0L;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzc extends zzwy {
        private static volatile zzc[] zzaIJ;
        public int zzaID;
        public zzxc.zzb zzaIE;
        public zzb[] zzaIK;
        public boolean zzaIx;

        public zzc() {
            zzwm();
        }

        public static zzc[] zzwl() {
            if (zzaIJ == null) {
                synchronized (zzww.zzaHL) {
                    if (zzaIJ == null) {
                        zzaIJ = new zzc[0];
                    }
                }
            }
            return zzaIJ;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) o;
            if (this.zzaID != zzcVar.zzaID) {
                return false;
            }
            if (this.zzaIE == null) {
                if (zzcVar.zzaIE != null) {
                    return false;
                }
            } else if (!this.zzaIE.equals(zzcVar.zzaIE)) {
                return false;
            }
            return zzww.equals(this.zzaIK, zzcVar.zzaIK) && this.zzaIx == zzcVar.zzaIx;
        }

        public int hashCode() {
            return (this.zzaIx ? 1231 : 1237) + (((((this.zzaIE == null ? 0 : this.zzaIE.hashCode()) + ((this.zzaID + 527) * 31)) * 31) + zzww.hashCode(this.zzaIK)) * 31);
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzI, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzaID = zzwqVar.zzvx();
                        break;
                    case 18:
                        if (this.zzaIE == null) {
                            this.zzaIE = new zzxc.zzb();
                        }
                        zzwqVar.zza(this.zzaIE);
                        break;
                    case 26:
                        int iZzc = zzxb.zzc(zzwqVar, 26);
                        int length = this.zzaIK == null ? 0 : this.zzaIK.length;
                        zzb[] zzbVarArr = new zzb[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzaIK, 0, zzbVarArr, 0, length);
                        }
                        while (length < zzbVarArr.length - 1) {
                            zzbVarArr[length] = new zzb();
                            zzwqVar.zza(zzbVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzbVarArr[length] = new zzb();
                        zzwqVar.zza(zzbVarArr[length]);
                        this.zzaIK = zzbVarArr;
                        break;
                    case 32:
                        this.zzaIx = zzwqVar.zzvy();
                        break;
                    default:
                        if (!zzxb.zzb(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaID != 0) {
                zzwrVar.zzy(1, this.zzaID);
            }
            if (this.zzaIE != null) {
                zzwrVar.zza(2, this.zzaIE);
            }
            if (this.zzaIK != null && this.zzaIK.length > 0) {
                for (int i = 0; i < this.zzaIK.length; i++) {
                    zzb zzbVar = this.zzaIK[i];
                    if (zzbVar != null) {
                        zzwrVar.zza(3, zzbVar);
                    }
                }
            }
            if (this.zzaIx) {
                zzwrVar.zzb(4, this.zzaIx);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzaID != 0) {
                iZzc += zzwr.zzA(1, this.zzaID);
            }
            if (this.zzaIE != null) {
                iZzc += zzwr.zzc(2, this.zzaIE);
            }
            if (this.zzaIK != null && this.zzaIK.length > 0) {
                int iZzc2 = iZzc;
                for (int i = 0; i < this.zzaIK.length; i++) {
                    zzb zzbVar = this.zzaIK[i];
                    if (zzbVar != null) {
                        iZzc2 += zzwr.zzc(3, zzbVar);
                    }
                }
                iZzc = iZzc2;
            }
            return this.zzaIx ? iZzc + zzwr.zzc(4, this.zzaIx) : iZzc;
        }

        public zzc zzwm() {
            this.zzaID = 0;
            this.zzaIE = null;
            this.zzaIK = zzb.zzwj();
            this.zzaIx = false;
            this.zzaHM = -1;
            return this;
        }
    }
}
