package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zzwn extends zzws<zzwn> {
    public zza[] zzaGS;

    public static final class zza extends zzws<zza> {
        private static volatile zza[] zzaGT;
        public String name;
        public C0146zza zzaGU;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzwn$zza$zza, reason: collision with other inner class name */
        public static final class C0146zza extends zzws<C0146zza> {
            private static volatile C0146zza[] zzaGV;
            public int type;
            public C0147zza zzaGW;

            /* JADX INFO: renamed from: com.google.android.gms.internal.zzwn$zza$zza$zza, reason: collision with other inner class name */
            public static final class C0147zza extends zzws<C0147zza> {
                public byte[] zzaGX;
                public String zzaGY;
                public double zzaGZ;
                public float zzaHa;
                public long zzaHb;
                public int zzaHc;
                public int zzaHd;
                public boolean zzaHe;
                public zza[] zzaHf;
                public C0146zza[] zzaHg;
                public String[] zzaHh;
                public long[] zzaHi;
                public float[] zzaHj;
                public long zzaHk;

                public C0147zza() {
                    zzvs();
                }

                public boolean equals(Object o) {
                    if (o == this) {
                        return true;
                    }
                    if (!(o instanceof C0147zza)) {
                        return false;
                    }
                    C0147zza c0147zza = (C0147zza) o;
                    if (!Arrays.equals(this.zzaGX, c0147zza.zzaGX)) {
                        return false;
                    }
                    if (this.zzaGY == null) {
                        if (c0147zza.zzaGY != null) {
                            return false;
                        }
                    } else if (!this.zzaGY.equals(c0147zza.zzaGY)) {
                        return false;
                    }
                    if (Double.doubleToLongBits(this.zzaGZ) == Double.doubleToLongBits(c0147zza.zzaGZ) && Float.floatToIntBits(this.zzaHa) == Float.floatToIntBits(c0147zza.zzaHa) && this.zzaHb == c0147zza.zzaHb && this.zzaHc == c0147zza.zzaHc && this.zzaHd == c0147zza.zzaHd && this.zzaHe == c0147zza.zzaHe && zzww.equals(this.zzaHf, c0147zza.zzaHf) && zzww.equals(this.zzaHg, c0147zza.zzaHg) && zzww.equals(this.zzaHh, c0147zza.zzaHh) && zzww.equals(this.zzaHi, c0147zza.zzaHi) && zzww.equals(this.zzaHj, c0147zza.zzaHj) && this.zzaHk == c0147zza.zzaHk) {
                        return zza(c0147zza);
                    }
                    return false;
                }

                public int hashCode() {
                    int iHashCode = (Arrays.hashCode(this.zzaGX) + 527) * 31;
                    int iHashCode2 = this.zzaGY == null ? 0 : this.zzaGY.hashCode();
                    long jDoubleToLongBits = Double.doubleToLongBits(this.zzaGZ);
                    return (((((((((((((((this.zzaHe ? 1231 : 1237) + ((((((((((((iHashCode2 + iHashCode) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + Float.floatToIntBits(this.zzaHa)) * 31) + ((int) (this.zzaHb ^ (this.zzaHb >>> 32)))) * 31) + this.zzaHc) * 31) + this.zzaHd) * 31)) * 31) + zzww.hashCode(this.zzaHf)) * 31) + zzww.hashCode(this.zzaHg)) * 31) + zzww.hashCode(this.zzaHh)) * 31) + zzww.hashCode(this.zzaHi)) * 31) + zzww.hashCode(this.zzaHj)) * 31) + ((int) (this.zzaHk ^ (this.zzaHk >>> 32)))) * 31) + zzvL();
                }

                @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
                public void zza(zzwr zzwrVar) throws IOException {
                    if (!Arrays.equals(this.zzaGX, zzxb.zzaHV)) {
                        zzwrVar.zza(1, this.zzaGX);
                    }
                    if (!this.zzaGY.equals("")) {
                        zzwrVar.zzb(2, this.zzaGY);
                    }
                    if (Double.doubleToLongBits(this.zzaGZ) != Double.doubleToLongBits(0.0d)) {
                        zzwrVar.zza(3, this.zzaGZ);
                    }
                    if (Float.floatToIntBits(this.zzaHa) != Float.floatToIntBits(0.0f)) {
                        zzwrVar.zzb(4, this.zzaHa);
                    }
                    if (this.zzaHb != 0) {
                        zzwrVar.zzb(5, this.zzaHb);
                    }
                    if (this.zzaHc != 0) {
                        zzwrVar.zzy(6, this.zzaHc);
                    }
                    if (this.zzaHd != 0) {
                        zzwrVar.zzz(7, this.zzaHd);
                    }
                    if (this.zzaHe) {
                        zzwrVar.zzb(8, this.zzaHe);
                    }
                    if (this.zzaHf != null && this.zzaHf.length > 0) {
                        for (int i = 0; i < this.zzaHf.length; i++) {
                            zza zzaVar = this.zzaHf[i];
                            if (zzaVar != null) {
                                zzwrVar.zza(9, zzaVar);
                            }
                        }
                    }
                    if (this.zzaHg != null && this.zzaHg.length > 0) {
                        for (int i2 = 0; i2 < this.zzaHg.length; i2++) {
                            C0146zza c0146zza = this.zzaHg[i2];
                            if (c0146zza != null) {
                                zzwrVar.zza(10, c0146zza);
                            }
                        }
                    }
                    if (this.zzaHh != null && this.zzaHh.length > 0) {
                        for (int i3 = 0; i3 < this.zzaHh.length; i3++) {
                            String str = this.zzaHh[i3];
                            if (str != null) {
                                zzwrVar.zzb(11, str);
                            }
                        }
                    }
                    if (this.zzaHi != null && this.zzaHi.length > 0) {
                        for (int i4 = 0; i4 < this.zzaHi.length; i4++) {
                            zzwrVar.zzb(12, this.zzaHi[i4]);
                        }
                    }
                    if (this.zzaHk != 0) {
                        zzwrVar.zzb(13, this.zzaHk);
                    }
                    if (this.zzaHj != null && this.zzaHj.length > 0) {
                        for (int i5 = 0; i5 < this.zzaHj.length; i5++) {
                            zzwrVar.zzb(14, this.zzaHj[i5]);
                        }
                    }
                    super.zza(zzwrVar);
                }

                @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
                protected int zzc() {
                    int iZzc = super.zzc();
                    if (!Arrays.equals(this.zzaGX, zzxb.zzaHV)) {
                        iZzc += zzwr.zzb(1, this.zzaGX);
                    }
                    if (!this.zzaGY.equals("")) {
                        iZzc += zzwr.zzj(2, this.zzaGY);
                    }
                    if (Double.doubleToLongBits(this.zzaGZ) != Double.doubleToLongBits(0.0d)) {
                        iZzc += zzwr.zzb(3, this.zzaGZ);
                    }
                    if (Float.floatToIntBits(this.zzaHa) != Float.floatToIntBits(0.0f)) {
                        iZzc += zzwr.zzc(4, this.zzaHa);
                    }
                    if (this.zzaHb != 0) {
                        iZzc += zzwr.zzd(5, this.zzaHb);
                    }
                    if (this.zzaHc != 0) {
                        iZzc += zzwr.zzA(6, this.zzaHc);
                    }
                    if (this.zzaHd != 0) {
                        iZzc += zzwr.zzB(7, this.zzaHd);
                    }
                    if (this.zzaHe) {
                        iZzc += zzwr.zzc(8, this.zzaHe);
                    }
                    if (this.zzaHf != null && this.zzaHf.length > 0) {
                        int iZzc2 = iZzc;
                        for (int i = 0; i < this.zzaHf.length; i++) {
                            zza zzaVar = this.zzaHf[i];
                            if (zzaVar != null) {
                                iZzc2 += zzwr.zzc(9, zzaVar);
                            }
                        }
                        iZzc = iZzc2;
                    }
                    if (this.zzaHg != null && this.zzaHg.length > 0) {
                        int iZzc3 = iZzc;
                        for (int i2 = 0; i2 < this.zzaHg.length; i2++) {
                            C0146zza c0146zza = this.zzaHg[i2];
                            if (c0146zza != null) {
                                iZzc3 += zzwr.zzc(10, c0146zza);
                            }
                        }
                        iZzc = iZzc3;
                    }
                    if (this.zzaHh != null && this.zzaHh.length > 0) {
                        int iZzdM = 0;
                        int i3 = 0;
                        for (int i4 = 0; i4 < this.zzaHh.length; i4++) {
                            String str = this.zzaHh[i4];
                            if (str != null) {
                                i3++;
                                iZzdM += zzwr.zzdM(str);
                            }
                        }
                        iZzc = iZzc + iZzdM + (i3 * 1);
                    }
                    if (this.zzaHi != null && this.zzaHi.length > 0) {
                        int iZzN = 0;
                        for (int i5 = 0; i5 < this.zzaHi.length; i5++) {
                            iZzN += zzwr.zzN(this.zzaHi[i5]);
                        }
                        iZzc = iZzc + iZzN + (this.zzaHi.length * 1);
                    }
                    if (this.zzaHk != 0) {
                        iZzc += zzwr.zzd(13, this.zzaHk);
                    }
                    return (this.zzaHj == null || this.zzaHj.length <= 0) ? iZzc : iZzc + (this.zzaHj.length * 4) + (this.zzaHj.length * 1);
                }

                public C0147zza zzvs() {
                    this.zzaGX = zzxb.zzaHV;
                    this.zzaGY = "";
                    this.zzaGZ = 0.0d;
                    this.zzaHa = 0.0f;
                    this.zzaHb = 0L;
                    this.zzaHc = 0;
                    this.zzaHd = 0;
                    this.zzaHe = false;
                    this.zzaHf = zza.zzvo();
                    this.zzaHg = C0146zza.zzvq();
                    this.zzaHh = zzxb.zzaHT;
                    this.zzaHi = zzxb.zzaHP;
                    this.zzaHj = zzxb.zzaHQ;
                    this.zzaHk = 0L;
                    this.zzaHB = null;
                    this.zzaHM = -1;
                    return this;
                }

                @Override // com.google.android.gms.internal.zzwy
                /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
                public C0147zza zzb(zzwq zzwqVar) throws IOException {
                    while (true) {
                        int iZzvu = zzwqVar.zzvu();
                        switch (iZzvu) {
                            case 0:
                                break;
                            case 10:
                                this.zzaGX = zzwqVar.readBytes();
                                break;
                            case 18:
                                this.zzaGY = zzwqVar.readString();
                                break;
                            case 25:
                                this.zzaGZ = zzwqVar.readDouble();
                                break;
                            case 37:
                                this.zzaHa = zzwqVar.readFloat();
                                break;
                            case 40:
                                this.zzaHb = zzwqVar.zzvw();
                                break;
                            case 48:
                                this.zzaHc = zzwqVar.zzvx();
                                break;
                            case 56:
                                this.zzaHd = zzwqVar.zzvz();
                                break;
                            case 64:
                                this.zzaHe = zzwqVar.zzvy();
                                break;
                            case 74:
                                int iZzc = zzxb.zzc(zzwqVar, 74);
                                int length = this.zzaHf == null ? 0 : this.zzaHf.length;
                                zza[] zzaVarArr = new zza[iZzc + length];
                                if (length != 0) {
                                    System.arraycopy(this.zzaHf, 0, zzaVarArr, 0, length);
                                }
                                while (length < zzaVarArr.length - 1) {
                                    zzaVarArr[length] = new zza();
                                    zzwqVar.zza(zzaVarArr[length]);
                                    zzwqVar.zzvu();
                                    length++;
                                }
                                zzaVarArr[length] = new zza();
                                zzwqVar.zza(zzaVarArr[length]);
                                this.zzaHf = zzaVarArr;
                                break;
                            case 82:
                                int iZzc2 = zzxb.zzc(zzwqVar, 82);
                                int length2 = this.zzaHg == null ? 0 : this.zzaHg.length;
                                C0146zza[] c0146zzaArr = new C0146zza[iZzc2 + length2];
                                if (length2 != 0) {
                                    System.arraycopy(this.zzaHg, 0, c0146zzaArr, 0, length2);
                                }
                                while (length2 < c0146zzaArr.length - 1) {
                                    c0146zzaArr[length2] = new C0146zza();
                                    zzwqVar.zza(c0146zzaArr[length2]);
                                    zzwqVar.zzvu();
                                    length2++;
                                }
                                c0146zzaArr[length2] = new C0146zza();
                                zzwqVar.zza(c0146zzaArr[length2]);
                                this.zzaHg = c0146zzaArr;
                                break;
                            case 90:
                                int iZzc3 = zzxb.zzc(zzwqVar, 90);
                                int length3 = this.zzaHh == null ? 0 : this.zzaHh.length;
                                String[] strArr = new String[iZzc3 + length3];
                                if (length3 != 0) {
                                    System.arraycopy(this.zzaHh, 0, strArr, 0, length3);
                                }
                                while (length3 < strArr.length - 1) {
                                    strArr[length3] = zzwqVar.readString();
                                    zzwqVar.zzvu();
                                    length3++;
                                }
                                strArr[length3] = zzwqVar.readString();
                                this.zzaHh = strArr;
                                break;
                            case 96:
                                int iZzc4 = zzxb.zzc(zzwqVar, 96);
                                int length4 = this.zzaHi == null ? 0 : this.zzaHi.length;
                                long[] jArr = new long[iZzc4 + length4];
                                if (length4 != 0) {
                                    System.arraycopy(this.zzaHi, 0, jArr, 0, length4);
                                }
                                while (length4 < jArr.length - 1) {
                                    jArr[length4] = zzwqVar.zzvw();
                                    zzwqVar.zzvu();
                                    length4++;
                                }
                                jArr[length4] = zzwqVar.zzvw();
                                this.zzaHi = jArr;
                                break;
                            case 98:
                                int iZzip = zzwqVar.zzip(zzwqVar.zzvB());
                                int position = zzwqVar.getPosition();
                                int i = 0;
                                while (zzwqVar.zzvG() > 0) {
                                    zzwqVar.zzvw();
                                    i++;
                                }
                                zzwqVar.zzir(position);
                                int length5 = this.zzaHi == null ? 0 : this.zzaHi.length;
                                long[] jArr2 = new long[i + length5];
                                if (length5 != 0) {
                                    System.arraycopy(this.zzaHi, 0, jArr2, 0, length5);
                                }
                                while (length5 < jArr2.length) {
                                    jArr2[length5] = zzwqVar.zzvw();
                                    length5++;
                                }
                                this.zzaHi = jArr2;
                                zzwqVar.zziq(iZzip);
                                break;
                            case 104:
                                this.zzaHk = zzwqVar.zzvw();
                                break;
                            case 114:
                                int iZzvB = zzwqVar.zzvB();
                                int iZzip2 = zzwqVar.zzip(iZzvB);
                                int i2 = iZzvB / 4;
                                int length6 = this.zzaHj == null ? 0 : this.zzaHj.length;
                                float[] fArr = new float[i2 + length6];
                                if (length6 != 0) {
                                    System.arraycopy(this.zzaHj, 0, fArr, 0, length6);
                                }
                                while (length6 < fArr.length) {
                                    fArr[length6] = zzwqVar.readFloat();
                                    length6++;
                                }
                                this.zzaHj = fArr;
                                zzwqVar.zziq(iZzip2);
                                break;
                            case 117:
                                int iZzc5 = zzxb.zzc(zzwqVar, 117);
                                int length7 = this.zzaHj == null ? 0 : this.zzaHj.length;
                                float[] fArr2 = new float[iZzc5 + length7];
                                if (length7 != 0) {
                                    System.arraycopy(this.zzaHj, 0, fArr2, 0, length7);
                                }
                                while (length7 < fArr2.length - 1) {
                                    fArr2[length7] = zzwqVar.readFloat();
                                    zzwqVar.zzvu();
                                    length7++;
                                }
                                fArr2[length7] = zzwqVar.readFloat();
                                this.zzaHj = fArr2;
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

            public C0146zza() {
                zzvr();
            }

            public static C0146zza[] zzvq() {
                if (zzaGV == null) {
                    synchronized (zzww.zzaHL) {
                        if (zzaGV == null) {
                            zzaGV = new C0146zza[0];
                        }
                    }
                }
                return zzaGV;
            }

            public boolean equals(Object o) {
                if (o == this) {
                    return true;
                }
                if (!(o instanceof C0146zza)) {
                    return false;
                }
                C0146zza c0146zza = (C0146zza) o;
                if (this.type != c0146zza.type) {
                    return false;
                }
                if (this.zzaGW == null) {
                    if (c0146zza.zzaGW != null) {
                        return false;
                    }
                } else if (!this.zzaGW.equals(c0146zza.zzaGW)) {
                    return false;
                }
                return zza(c0146zza);
            }

            public int hashCode() {
                return (((this.zzaGW == null ? 0 : this.zzaGW.hashCode()) + ((this.type + 527) * 31)) * 31) + zzvL();
            }

            @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
            public void zza(zzwr zzwrVar) throws IOException {
                zzwrVar.zzy(1, this.type);
                if (this.zzaGW != null) {
                    zzwrVar.zza(2, this.zzaGW);
                }
                super.zza(zzwrVar);
            }

            @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
            protected int zzc() {
                int iZzc = super.zzc() + zzwr.zzA(1, this.type);
                return this.zzaGW != null ? iZzc + zzwr.zzc(2, this.zzaGW) : iZzc;
            }

            public C0146zza zzvr() {
                this.type = 1;
                this.zzaGW = null;
                this.zzaHB = null;
                this.zzaHM = -1;
                return this;
            }

            @Override // com.google.android.gms.internal.zzwy
            /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
            public C0146zza zzb(zzwq zzwqVar) throws IOException {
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
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    this.type = iZzvx;
                                    break;
                            }
                            break;
                        case 18:
                            if (this.zzaGW == null) {
                                this.zzaGW = new C0147zza();
                            }
                            zzwqVar.zza(this.zzaGW);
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

        public zza() {
            zzvp();
        }

        public static zza[] zzvo() {
            if (zzaGT == null) {
                synchronized (zzww.zzaHL) {
                    if (zzaGT == null) {
                        zzaGT = new zza[0];
                    }
                }
            }
            return zzaGT;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (this.name == null) {
                if (zzaVar.name != null) {
                    return false;
                }
            } else if (!this.name.equals(zzaVar.name)) {
                return false;
            }
            if (this.zzaGU == null) {
                if (zzaVar.zzaGU != null) {
                    return false;
                }
            } else if (!this.zzaGU.equals(zzaVar.zzaGU)) {
                return false;
            }
            return zza(zzaVar);
        }

        public int hashCode() {
            return (((((this.name == null ? 0 : this.name.hashCode()) + 527) * 31) + (this.zzaGU != null ? this.zzaGU.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            zzwrVar.zzb(1, this.name);
            if (this.zzaGU != null) {
                zzwrVar.zza(2, this.zzaGU);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc() + zzwr.zzj(1, this.name);
            return this.zzaGU != null ? iZzc + zzwr.zzc(2, this.zzaGU) : iZzc;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        this.name = zzwqVar.readString();
                        break;
                    case 18:
                        if (this.zzaGU == null) {
                            this.zzaGU = new C0146zza();
                        }
                        zzwqVar.zza(this.zzaGU);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        public zza zzvp() {
            this.name = "";
            this.zzaGU = null;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public zzwn() {
        zzvn();
    }

    public static zzwn zzq(byte[] bArr) throws zzwx {
        return (zzwn) zzwy.zza(new zzwn(), bArr);
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzwn)) {
            return false;
        }
        zzwn zzwnVar = (zzwn) o;
        if (zzww.equals(this.zzaGS, zzwnVar.zzaGS)) {
            return zza(zzwnVar);
        }
        return false;
    }

    public int hashCode() {
        return ((zzww.hashCode(this.zzaGS) + 527) * 31) + zzvL();
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    public void zza(zzwr zzwrVar) throws IOException {
        if (this.zzaGS != null && this.zzaGS.length > 0) {
            for (int i = 0; i < this.zzaGS.length; i++) {
                zza zzaVar = this.zzaGS[i];
                if (zzaVar != null) {
                    zzwrVar.zza(1, zzaVar);
                }
            }
        }
        super.zza(zzwrVar);
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    protected int zzc() {
        int iZzc = super.zzc();
        if (this.zzaGS != null && this.zzaGS.length > 0) {
            for (int i = 0; i < this.zzaGS.length; i++) {
                zza zzaVar = this.zzaGS[i];
                if (zzaVar != null) {
                    iZzc += zzwr.zzc(1, zzaVar);
                }
            }
        }
        return iZzc;
    }

    @Override // com.google.android.gms.internal.zzwy
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public zzwn zzb(zzwq zzwqVar) throws IOException {
        while (true) {
            int iZzvu = zzwqVar.zzvu();
            switch (iZzvu) {
                case 0:
                    break;
                case 10:
                    int iZzc = zzxb.zzc(zzwqVar, 10);
                    int length = this.zzaGS == null ? 0 : this.zzaGS.length;
                    zza[] zzaVarArr = new zza[iZzc + length];
                    if (length != 0) {
                        System.arraycopy(this.zzaGS, 0, zzaVarArr, 0, length);
                    }
                    while (length < zzaVarArr.length - 1) {
                        zzaVarArr[length] = new zza();
                        zzwqVar.zza(zzaVarArr[length]);
                        zzwqVar.zzvu();
                        length++;
                    }
                    zzaVarArr[length] = new zza();
                    zzwqVar.zza(zzaVarArr[length]);
                    this.zzaGS = zzaVarArr;
                    break;
                default:
                    if (!zza(zzwqVar, iZzvu)) {
                    }
                    break;
            }
        }
        return this;
    }

    public zzwn zzvn() {
        this.zzaGS = zza.zzvo();
        this.zzaHB = null;
        this.zzaHM = -1;
        return this;
    }
}
