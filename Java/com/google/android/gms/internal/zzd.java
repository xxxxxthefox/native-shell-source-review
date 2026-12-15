package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzd {

    public static final class zza extends zzws<zza> {
        private static volatile zza[] zzgu;
        public int type;
        public String zzgA;
        public long zzgB;
        public boolean zzgC;
        public zza[] zzgD;
        public int[] zzgE;
        public boolean zzgF;
        public String zzgv;
        public zza[] zzgw;
        public zza[] zzgx;
        public zza[] zzgy;
        public String zzgz;

        public zza() {
            zzs();
        }

        public static zza[] zzr() {
            if (zzgu == null) {
                synchronized (zzww.zzaHL) {
                    if (zzgu == null) {
                        zzgu = new zza[0];
                    }
                }
            }
            return zzgu;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (this.type != zzaVar.type) {
                return false;
            }
            if (this.zzgv == null) {
                if (zzaVar.zzgv != null) {
                    return false;
                }
            } else if (!this.zzgv.equals(zzaVar.zzgv)) {
                return false;
            }
            if (!zzww.equals(this.zzgw, zzaVar.zzgw) || !zzww.equals(this.zzgx, zzaVar.zzgx) || !zzww.equals(this.zzgy, zzaVar.zzgy)) {
                return false;
            }
            if (this.zzgz == null) {
                if (zzaVar.zzgz != null) {
                    return false;
                }
            } else if (!this.zzgz.equals(zzaVar.zzgz)) {
                return false;
            }
            if (this.zzgA == null) {
                if (zzaVar.zzgA != null) {
                    return false;
                }
            } else if (!this.zzgA.equals(zzaVar.zzgA)) {
                return false;
            }
            if (this.zzgB == zzaVar.zzgB && this.zzgC == zzaVar.zzgC && zzww.equals(this.zzgD, zzaVar.zzgD) && zzww.equals(this.zzgE, zzaVar.zzgE) && this.zzgF == zzaVar.zzgF) {
                return zza(zzaVar);
            }
            return false;
        }

        public int hashCode() {
            return (((((((((this.zzgC ? 1231 : 1237) + (((((((this.zzgz == null ? 0 : this.zzgz.hashCode()) + (((((((((this.zzgv == null ? 0 : this.zzgv.hashCode()) + ((this.type + 527) * 31)) * 31) + zzww.hashCode(this.zzgw)) * 31) + zzww.hashCode(this.zzgx)) * 31) + zzww.hashCode(this.zzgy)) * 31)) * 31) + (this.zzgA != null ? this.zzgA.hashCode() : 0)) * 31) + ((int) (this.zzgB ^ (this.zzgB >>> 32)))) * 31)) * 31) + zzww.hashCode(this.zzgD)) * 31) + zzww.hashCode(this.zzgE)) * 31) + (this.zzgF ? 1231 : 1237)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            zzwrVar.zzy(1, this.type);
            if (!this.zzgv.equals("")) {
                zzwrVar.zzb(2, this.zzgv);
            }
            if (this.zzgw != null && this.zzgw.length > 0) {
                for (int i = 0; i < this.zzgw.length; i++) {
                    zza zzaVar = this.zzgw[i];
                    if (zzaVar != null) {
                        zzwrVar.zza(3, zzaVar);
                    }
                }
            }
            if (this.zzgx != null && this.zzgx.length > 0) {
                for (int i2 = 0; i2 < this.zzgx.length; i2++) {
                    zza zzaVar2 = this.zzgx[i2];
                    if (zzaVar2 != null) {
                        zzwrVar.zza(4, zzaVar2);
                    }
                }
            }
            if (this.zzgy != null && this.zzgy.length > 0) {
                for (int i3 = 0; i3 < this.zzgy.length; i3++) {
                    zza zzaVar3 = this.zzgy[i3];
                    if (zzaVar3 != null) {
                        zzwrVar.zza(5, zzaVar3);
                    }
                }
            }
            if (!this.zzgz.equals("")) {
                zzwrVar.zzb(6, this.zzgz);
            }
            if (!this.zzgA.equals("")) {
                zzwrVar.zzb(7, this.zzgA);
            }
            if (this.zzgB != 0) {
                zzwrVar.zzb(8, this.zzgB);
            }
            if (this.zzgF) {
                zzwrVar.zzb(9, this.zzgF);
            }
            if (this.zzgE != null && this.zzgE.length > 0) {
                for (int i4 = 0; i4 < this.zzgE.length; i4++) {
                    zzwrVar.zzy(10, this.zzgE[i4]);
                }
            }
            if (this.zzgD != null && this.zzgD.length > 0) {
                for (int i5 = 0; i5 < this.zzgD.length; i5++) {
                    zza zzaVar4 = this.zzgD[i5];
                    if (zzaVar4 != null) {
                        zzwrVar.zza(11, zzaVar4);
                    }
                }
            }
            if (this.zzgC) {
                zzwrVar.zzb(12, this.zzgC);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc() + zzwr.zzA(1, this.type);
            if (!this.zzgv.equals("")) {
                iZzc += zzwr.zzj(2, this.zzgv);
            }
            if (this.zzgw != null && this.zzgw.length > 0) {
                int iZzc2 = iZzc;
                for (int i = 0; i < this.zzgw.length; i++) {
                    zza zzaVar = this.zzgw[i];
                    if (zzaVar != null) {
                        iZzc2 += zzwr.zzc(3, zzaVar);
                    }
                }
                iZzc = iZzc2;
            }
            if (this.zzgx != null && this.zzgx.length > 0) {
                int iZzc3 = iZzc;
                for (int i2 = 0; i2 < this.zzgx.length; i2++) {
                    zza zzaVar2 = this.zzgx[i2];
                    if (zzaVar2 != null) {
                        iZzc3 += zzwr.zzc(4, zzaVar2);
                    }
                }
                iZzc = iZzc3;
            }
            if (this.zzgy != null && this.zzgy.length > 0) {
                int iZzc4 = iZzc;
                for (int i3 = 0; i3 < this.zzgy.length; i3++) {
                    zza zzaVar3 = this.zzgy[i3];
                    if (zzaVar3 != null) {
                        iZzc4 += zzwr.zzc(5, zzaVar3);
                    }
                }
                iZzc = iZzc4;
            }
            if (!this.zzgz.equals("")) {
                iZzc += zzwr.zzj(6, this.zzgz);
            }
            if (!this.zzgA.equals("")) {
                iZzc += zzwr.zzj(7, this.zzgA);
            }
            if (this.zzgB != 0) {
                iZzc += zzwr.zzd(8, this.zzgB);
            }
            if (this.zzgF) {
                iZzc += zzwr.zzc(9, this.zzgF);
            }
            if (this.zzgE != null && this.zzgE.length > 0) {
                int iZziw = 0;
                for (int i4 = 0; i4 < this.zzgE.length; i4++) {
                    iZziw += zzwr.zziw(this.zzgE[i4]);
                }
                iZzc = iZzc + iZziw + (this.zzgE.length * 1);
            }
            if (this.zzgD != null && this.zzgD.length > 0) {
                for (int i5 = 0; i5 < this.zzgD.length; i5++) {
                    zza zzaVar4 = this.zzgD[i5];
                    if (zzaVar4 != null) {
                        iZzc += zzwr.zzc(11, zzaVar4);
                    }
                }
            }
            return this.zzgC ? iZzc + zzwr.zzc(12, this.zzgC) : iZzc;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            int i;
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        int iZzvx = zzwqVar.zzvx();
                        switch (iZzvx) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.type = iZzvx;
                                break;
                        }
                        break;
                    case 18:
                        this.zzgv = zzwqVar.readString();
                        break;
                    case 26:
                        int iZzc = zzxb.zzc(zzwqVar, 26);
                        int length = this.zzgw == null ? 0 : this.zzgw.length;
                        zza[] zzaVarArr = new zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzgw, 0, zzaVarArr, 0, length);
                        }
                        while (length < zzaVarArr.length - 1) {
                            zzaVarArr[length] = new zza();
                            zzwqVar.zza(zzaVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzaVarArr[length] = new zza();
                        zzwqVar.zza(zzaVarArr[length]);
                        this.zzgw = zzaVarArr;
                        break;
                    case 34:
                        int iZzc2 = zzxb.zzc(zzwqVar, 34);
                        int length2 = this.zzgx == null ? 0 : this.zzgx.length;
                        zza[] zzaVarArr2 = new zza[iZzc2 + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzgx, 0, zzaVarArr2, 0, length2);
                        }
                        while (length2 < zzaVarArr2.length - 1) {
                            zzaVarArr2[length2] = new zza();
                            zzwqVar.zza(zzaVarArr2[length2]);
                            zzwqVar.zzvu();
                            length2++;
                        }
                        zzaVarArr2[length2] = new zza();
                        zzwqVar.zza(zzaVarArr2[length2]);
                        this.zzgx = zzaVarArr2;
                        break;
                    case 42:
                        int iZzc3 = zzxb.zzc(zzwqVar, 42);
                        int length3 = this.zzgy == null ? 0 : this.zzgy.length;
                        zza[] zzaVarArr3 = new zza[iZzc3 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.zzgy, 0, zzaVarArr3, 0, length3);
                        }
                        while (length3 < zzaVarArr3.length - 1) {
                            zzaVarArr3[length3] = new zza();
                            zzwqVar.zza(zzaVarArr3[length3]);
                            zzwqVar.zzvu();
                            length3++;
                        }
                        zzaVarArr3[length3] = new zza();
                        zzwqVar.zza(zzaVarArr3[length3]);
                        this.zzgy = zzaVarArr3;
                        break;
                    case 50:
                        this.zzgz = zzwqVar.readString();
                        break;
                    case 58:
                        this.zzgA = zzwqVar.readString();
                        break;
                    case 64:
                        this.zzgB = zzwqVar.zzvw();
                        break;
                    case 72:
                        this.zzgF = zzwqVar.zzvy();
                        break;
                    case 80:
                        int iZzc4 = zzxb.zzc(zzwqVar, 80);
                        int[] iArr = new int[iZzc4];
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < iZzc4) {
                            if (i2 != 0) {
                                zzwqVar.zzvu();
                            }
                            int iZzvx2 = zzwqVar.zzvx();
                            switch (iZzvx2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                    i = i3 + 1;
                                    iArr[i3] = iZzvx2;
                                    break;
                                default:
                                    i = i3;
                                    break;
                            }
                            i2++;
                            i3 = i;
                        }
                        if (i3 != 0) {
                            int length4 = this.zzgE == null ? 0 : this.zzgE.length;
                            if (length4 == 0 && i3 == iArr.length) {
                                this.zzgE = iArr;
                            } else {
                                int[] iArr2 = new int[length4 + i3];
                                if (length4 != 0) {
                                    System.arraycopy(this.zzgE, 0, iArr2, 0, length4);
                                }
                                System.arraycopy(iArr, 0, iArr2, length4, i3);
                                this.zzgE = iArr2;
                            }
                        }
                        break;
                    case 82:
                        int iZzip = zzwqVar.zzip(zzwqVar.zzvB());
                        int position = zzwqVar.getPosition();
                        int i4 = 0;
                        while (zzwqVar.zzvG() > 0) {
                            switch (zzwqVar.zzvx()) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                    i4++;
                                    break;
                            }
                        }
                        if (i4 != 0) {
                            zzwqVar.zzir(position);
                            int length5 = this.zzgE == null ? 0 : this.zzgE.length;
                            int[] iArr3 = new int[i4 + length5];
                            if (length5 != 0) {
                                System.arraycopy(this.zzgE, 0, iArr3, 0, length5);
                            }
                            while (zzwqVar.zzvG() > 0) {
                                int iZzvx3 = zzwqVar.zzvx();
                                switch (iZzvx3) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        iArr3[length5] = iZzvx3;
                                        length5++;
                                        break;
                                }
                            }
                            this.zzgE = iArr3;
                        }
                        zzwqVar.zziq(iZzip);
                        break;
                    case 90:
                        int iZzc5 = zzxb.zzc(zzwqVar, 90);
                        int length6 = this.zzgD == null ? 0 : this.zzgD.length;
                        zza[] zzaVarArr4 = new zza[iZzc5 + length6];
                        if (length6 != 0) {
                            System.arraycopy(this.zzgD, 0, zzaVarArr4, 0, length6);
                        }
                        while (length6 < zzaVarArr4.length - 1) {
                            zzaVarArr4[length6] = new zza();
                            zzwqVar.zza(zzaVarArr4[length6]);
                            zzwqVar.zzvu();
                            length6++;
                        }
                        zzaVarArr4[length6] = new zza();
                        zzwqVar.zza(zzaVarArr4[length6]);
                        this.zzgD = zzaVarArr4;
                        break;
                    case 96:
                        this.zzgC = zzwqVar.zzvy();
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        public zza zzs() {
            this.type = 1;
            this.zzgv = "";
            this.zzgw = zzr();
            this.zzgx = zzr();
            this.zzgy = zzr();
            this.zzgz = "";
            this.zzgA = "";
            this.zzgB = 0L;
            this.zzgC = false;
            this.zzgD = zzr();
            this.zzgE = zzxb.zzaHO;
            this.zzgF = false;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }
}
