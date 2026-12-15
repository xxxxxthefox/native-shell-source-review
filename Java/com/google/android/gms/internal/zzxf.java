package com.google.android.gms.internal;

import android.support.v4.media.TransportMediator;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface zzxf {

    public static final class zza extends zzws<zza> {
        public String[] zzaIP;
        public String[] zzaIQ;
        public int[] zzaIR;

        public zza() {
            zzwo();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (zzww.equals(this.zzaIP, zzaVar.zzaIP) && zzww.equals(this.zzaIQ, zzaVar.zzaIQ) && zzww.equals(this.zzaIR, zzaVar.zzaIR)) {
                return zza(zzaVar);
            }
            return false;
        }

        public int hashCode() {
            return ((((((zzww.hashCode(this.zzaIP) + 527) * 31) + zzww.hashCode(this.zzaIQ)) * 31) + zzww.hashCode(this.zzaIR)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzK, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        int iZzc = zzxb.zzc(zzwqVar, 10);
                        int length = this.zzaIP == null ? 0 : this.zzaIP.length;
                        String[] strArr = new String[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzaIP, 0, strArr, 0, length);
                        }
                        while (length < strArr.length - 1) {
                            strArr[length] = zzwqVar.readString();
                            zzwqVar.zzvu();
                            length++;
                        }
                        strArr[length] = zzwqVar.readString();
                        this.zzaIP = strArr;
                        break;
                    case 18:
                        int iZzc2 = zzxb.zzc(zzwqVar, 18);
                        int length2 = this.zzaIQ == null ? 0 : this.zzaIQ.length;
                        String[] strArr2 = new String[iZzc2 + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzaIQ, 0, strArr2, 0, length2);
                        }
                        while (length2 < strArr2.length - 1) {
                            strArr2[length2] = zzwqVar.readString();
                            zzwqVar.zzvu();
                            length2++;
                        }
                        strArr2[length2] = zzwqVar.readString();
                        this.zzaIQ = strArr2;
                        break;
                    case 24:
                        int iZzc3 = zzxb.zzc(zzwqVar, 24);
                        int length3 = this.zzaIR == null ? 0 : this.zzaIR.length;
                        int[] iArr = new int[iZzc3 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.zzaIR, 0, iArr, 0, length3);
                        }
                        while (length3 < iArr.length - 1) {
                            iArr[length3] = zzwqVar.zzvx();
                            zzwqVar.zzvu();
                            length3++;
                        }
                        iArr[length3] = zzwqVar.zzvx();
                        this.zzaIR = iArr;
                        break;
                    case 26:
                        int iZzip = zzwqVar.zzip(zzwqVar.zzvB());
                        int position = zzwqVar.getPosition();
                        int i = 0;
                        while (zzwqVar.zzvG() > 0) {
                            zzwqVar.zzvx();
                            i++;
                        }
                        zzwqVar.zzir(position);
                        int length4 = this.zzaIR == null ? 0 : this.zzaIR.length;
                        int[] iArr2 = new int[i + length4];
                        if (length4 != 0) {
                            System.arraycopy(this.zzaIR, 0, iArr2, 0, length4);
                        }
                        while (length4 < iArr2.length) {
                            iArr2[length4] = zzwqVar.zzvx();
                            length4++;
                        }
                        this.zzaIR = iArr2;
                        zzwqVar.zziq(iZzip);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaIP != null && this.zzaIP.length > 0) {
                for (int i = 0; i < this.zzaIP.length; i++) {
                    String str = this.zzaIP[i];
                    if (str != null) {
                        zzwrVar.zzb(1, str);
                    }
                }
            }
            if (this.zzaIQ != null && this.zzaIQ.length > 0) {
                for (int i2 = 0; i2 < this.zzaIQ.length; i2++) {
                    String str2 = this.zzaIQ[i2];
                    if (str2 != null) {
                        zzwrVar.zzb(2, str2);
                    }
                }
            }
            if (this.zzaIR != null && this.zzaIR.length > 0) {
                for (int i3 = 0; i3 < this.zzaIR.length; i3++) {
                    zzwrVar.zzy(3, this.zzaIR[i3]);
                }
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int i;
            int iZzc = super.zzc();
            if (this.zzaIP == null || this.zzaIP.length <= 0) {
                i = iZzc;
            } else {
                int iZzdM = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < this.zzaIP.length; i3++) {
                    String str = this.zzaIP[i3];
                    if (str != null) {
                        i2++;
                        iZzdM += zzwr.zzdM(str);
                    }
                }
                i = iZzc + iZzdM + (i2 * 1);
            }
            if (this.zzaIQ != null && this.zzaIQ.length > 0) {
                int iZzdM2 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < this.zzaIQ.length; i5++) {
                    String str2 = this.zzaIQ[i5];
                    if (str2 != null) {
                        i4++;
                        iZzdM2 += zzwr.zzdM(str2);
                    }
                }
                i = i + iZzdM2 + (i4 * 1);
            }
            if (this.zzaIR == null || this.zzaIR.length <= 0) {
                return i;
            }
            int iZziw = 0;
            for (int i6 = 0; i6 < this.zzaIR.length; i6++) {
                iZziw += zzwr.zziw(this.zzaIR[i6]);
            }
            return i + iZziw + (this.zzaIR.length * 1);
        }

        public zza zzwo() {
            this.zzaIP = zzxb.zzaHT;
            this.zzaIQ = zzxb.zzaHT;
            this.zzaIR = zzxb.zzaHO;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzb extends zzws<zzb> {
        public String version;
        public int zzaIS;
        public String zzaIT;

        public zzb() {
            zzwp();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) o;
            if (this.zzaIS != zzbVar.zzaIS) {
                return false;
            }
            if (this.zzaIT == null) {
                if (zzbVar.zzaIT != null) {
                    return false;
                }
            } else if (!this.zzaIT.equals(zzbVar.zzaIT)) {
                return false;
            }
            if (this.version == null) {
                if (zzbVar.version != null) {
                    return false;
                }
            } else if (!this.version.equals(zzbVar.version)) {
                return false;
            }
            return zza(zzbVar);
        }

        public int hashCode() {
            return (((((this.zzaIT == null ? 0 : this.zzaIT.hashCode()) + ((this.zzaIS + 527) * 31)) * 31) + (this.version != null ? this.version.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzL, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        int iZzvx = zzwqVar.zzvx();
                        switch (iZzvx) {
                            case 0:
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
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                                this.zzaIS = iZzvx;
                                break;
                        }
                        break;
                    case 18:
                        this.zzaIT = zzwqVar.readString();
                        break;
                    case 26:
                        this.version = zzwqVar.readString();
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaIS != 0) {
                zzwrVar.zzy(1, this.zzaIS);
            }
            if (!this.zzaIT.equals("")) {
                zzwrVar.zzb(2, this.zzaIT);
            }
            if (!this.version.equals("")) {
                zzwrVar.zzb(3, this.version);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzaIS != 0) {
                iZzc += zzwr.zzA(1, this.zzaIS);
            }
            if (!this.zzaIT.equals("")) {
                iZzc += zzwr.zzj(2, this.zzaIT);
            }
            return !this.version.equals("") ? iZzc + zzwr.zzj(3, this.version) : iZzc;
        }

        public zzb zzwp() {
            this.zzaIS = 0;
            this.zzaIT = "";
            this.version = "";
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzc extends zzws<zzc> {
        public byte[] zzaIU;
        public byte[][] zzaIV;
        public boolean zzaIW;

        public zzc() {
            zzwq();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) o;
            if (Arrays.equals(this.zzaIU, zzcVar.zzaIU) && zzww.zza(this.zzaIV, zzcVar.zzaIV) && this.zzaIW == zzcVar.zzaIW) {
                return zza(zzcVar);
            }
            return false;
        }

        public int hashCode() {
            return (((this.zzaIW ? 1231 : 1237) + ((((Arrays.hashCode(this.zzaIU) + 527) * 31) + zzww.zza(this.zzaIV)) * 31)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzM, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        this.zzaIU = zzwqVar.readBytes();
                        break;
                    case 18:
                        int iZzc = zzxb.zzc(zzwqVar, 18);
                        int length = this.zzaIV == null ? 0 : this.zzaIV.length;
                        byte[][] bArr = new byte[iZzc + length][];
                        if (length != 0) {
                            System.arraycopy(this.zzaIV, 0, bArr, 0, length);
                        }
                        while (length < bArr.length - 1) {
                            bArr[length] = zzwqVar.readBytes();
                            zzwqVar.zzvu();
                            length++;
                        }
                        bArr[length] = zzwqVar.readBytes();
                        this.zzaIV = bArr;
                        break;
                    case 24:
                        this.zzaIW = zzwqVar.zzvy();
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (!Arrays.equals(this.zzaIU, zzxb.zzaHV)) {
                zzwrVar.zza(1, this.zzaIU);
            }
            if (this.zzaIV != null && this.zzaIV.length > 0) {
                for (int i = 0; i < this.zzaIV.length; i++) {
                    byte[] bArr = this.zzaIV[i];
                    if (bArr != null) {
                        zzwrVar.zza(2, bArr);
                    }
                }
            }
            if (this.zzaIW) {
                zzwrVar.zzb(3, this.zzaIW);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (!Arrays.equals(this.zzaIU, zzxb.zzaHV)) {
                iZzc += zzwr.zzb(1, this.zzaIU);
            }
            if (this.zzaIV != null && this.zzaIV.length > 0) {
                int iZzw = 0;
                int i = 0;
                for (int i2 = 0; i2 < this.zzaIV.length; i2++) {
                    byte[] bArr = this.zzaIV[i2];
                    if (bArr != null) {
                        i++;
                        iZzw += zzwr.zzw(bArr);
                    }
                }
                iZzc = iZzc + iZzw + (i * 1);
            }
            return this.zzaIW ? iZzc + zzwr.zzc(3, this.zzaIW) : iZzc;
        }

        public zzc zzwq() {
            this.zzaIU = zzxb.zzaHV;
            this.zzaIV = zzxb.zzaHU;
            this.zzaIW = false;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzd extends zzws<zzd> {
        public String tag;
        public long zzaIX;
        public int zzaIY;
        public int zzaIZ;
        public boolean zzaJa;
        public zze[] zzaJb;
        public zzb zzaJc;
        public byte[] zzaJd;
        public byte[] zzaJe;
        public byte[] zzaJf;
        public zza zzaJg;
        public String zzaJh;
        public long zzaJi;
        public zzc zzaJj;

        public zzd() {
            zzwr();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzd)) {
                return false;
            }
            zzd zzdVar = (zzd) o;
            if (this.zzaIX != zzdVar.zzaIX) {
                return false;
            }
            if (this.tag == null) {
                if (zzdVar.tag != null) {
                    return false;
                }
            } else if (!this.tag.equals(zzdVar.tag)) {
                return false;
            }
            if (this.zzaIY != zzdVar.zzaIY || this.zzaIZ != zzdVar.zzaIZ || this.zzaJa != zzdVar.zzaJa || !zzww.equals(this.zzaJb, zzdVar.zzaJb)) {
                return false;
            }
            if (this.zzaJc == null) {
                if (zzdVar.zzaJc != null) {
                    return false;
                }
            } else if (!this.zzaJc.equals(zzdVar.zzaJc)) {
                return false;
            }
            if (!Arrays.equals(this.zzaJd, zzdVar.zzaJd) || !Arrays.equals(this.zzaJe, zzdVar.zzaJe) || !Arrays.equals(this.zzaJf, zzdVar.zzaJf)) {
                return false;
            }
            if (this.zzaJg == null) {
                if (zzdVar.zzaJg != null) {
                    return false;
                }
            } else if (!this.zzaJg.equals(zzdVar.zzaJg)) {
                return false;
            }
            if (this.zzaJh == null) {
                if (zzdVar.zzaJh != null) {
                    return false;
                }
            } else if (!this.zzaJh.equals(zzdVar.zzaJh)) {
                return false;
            }
            if (this.zzaJi != zzdVar.zzaJi) {
                return false;
            }
            if (this.zzaJj == null) {
                if (zzdVar.zzaJj != null) {
                    return false;
                }
            } else if (!this.zzaJj.equals(zzdVar.zzaJj)) {
                return false;
            }
            return zza(zzdVar);
        }

        public int hashCode() {
            return (((((((this.zzaJh == null ? 0 : this.zzaJh.hashCode()) + (((this.zzaJg == null ? 0 : this.zzaJg.hashCode()) + (((((((((this.zzaJc == null ? 0 : this.zzaJc.hashCode()) + (((((this.zzaJa ? 1231 : 1237) + (((((((this.tag == null ? 0 : this.tag.hashCode()) + ((((int) (this.zzaIX ^ (this.zzaIX >>> 32))) + 527) * 31)) * 31) + this.zzaIY) * 31) + this.zzaIZ) * 31)) * 31) + zzww.hashCode(this.zzaJb)) * 31)) * 31) + Arrays.hashCode(this.zzaJd)) * 31) + Arrays.hashCode(this.zzaJe)) * 31) + Arrays.hashCode(this.zzaJf)) * 31)) * 31)) * 31) + ((int) (this.zzaJi ^ (this.zzaJi >>> 32)))) * 31) + (this.zzaJj != null ? this.zzaJj.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzN, reason: merged with bridge method [inline-methods] */
        public zzd zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzaIX = zzwqVar.zzvw();
                        break;
                    case 18:
                        this.tag = zzwqVar.readString();
                        break;
                    case 26:
                        int iZzc = zzxb.zzc(zzwqVar, 26);
                        int length = this.zzaJb == null ? 0 : this.zzaJb.length;
                        zze[] zzeVarArr = new zze[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzaJb, 0, zzeVarArr, 0, length);
                        }
                        while (length < zzeVarArr.length - 1) {
                            zzeVarArr[length] = new zze();
                            zzwqVar.zza(zzeVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzeVarArr[length] = new zze();
                        zzwqVar.zza(zzeVarArr[length]);
                        this.zzaJb = zzeVarArr;
                        break;
                    case 50:
                        this.zzaJd = zzwqVar.readBytes();
                        break;
                    case 58:
                        if (this.zzaJg == null) {
                            this.zzaJg = new zza();
                        }
                        zzwqVar.zza(this.zzaJg);
                        break;
                    case 66:
                        this.zzaJe = zzwqVar.readBytes();
                        break;
                    case 74:
                        if (this.zzaJc == null) {
                            this.zzaJc = new zzb();
                        }
                        zzwqVar.zza(this.zzaJc);
                        break;
                    case 80:
                        this.zzaJa = zzwqVar.zzvy();
                        break;
                    case 88:
                        this.zzaIY = zzwqVar.zzvx();
                        break;
                    case 96:
                        this.zzaIZ = zzwqVar.zzvx();
                        break;
                    case 106:
                        this.zzaJf = zzwqVar.readBytes();
                        break;
                    case 114:
                        this.zzaJh = zzwqVar.readString();
                        break;
                    case 120:
                        this.zzaJi = zzwqVar.zzvA();
                        break;
                    case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                        if (this.zzaJj == null) {
                            this.zzaJj = new zzc();
                        }
                        zzwqVar.zza(this.zzaJj);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzaIX != 0) {
                zzwrVar.zzb(1, this.zzaIX);
            }
            if (!this.tag.equals("")) {
                zzwrVar.zzb(2, this.tag);
            }
            if (this.zzaJb != null && this.zzaJb.length > 0) {
                for (int i = 0; i < this.zzaJb.length; i++) {
                    zze zzeVar = this.zzaJb[i];
                    if (zzeVar != null) {
                        zzwrVar.zza(3, zzeVar);
                    }
                }
            }
            if (!Arrays.equals(this.zzaJd, zzxb.zzaHV)) {
                zzwrVar.zza(6, this.zzaJd);
            }
            if (this.zzaJg != null) {
                zzwrVar.zza(7, this.zzaJg);
            }
            if (!Arrays.equals(this.zzaJe, zzxb.zzaHV)) {
                zzwrVar.zza(8, this.zzaJe);
            }
            if (this.zzaJc != null) {
                zzwrVar.zza(9, this.zzaJc);
            }
            if (this.zzaJa) {
                zzwrVar.zzb(10, this.zzaJa);
            }
            if (this.zzaIY != 0) {
                zzwrVar.zzy(11, this.zzaIY);
            }
            if (this.zzaIZ != 0) {
                zzwrVar.zzy(12, this.zzaIZ);
            }
            if (!Arrays.equals(this.zzaJf, zzxb.zzaHV)) {
                zzwrVar.zza(13, this.zzaJf);
            }
            if (!this.zzaJh.equals("")) {
                zzwrVar.zzb(14, this.zzaJh);
            }
            if (this.zzaJi != 180000) {
                zzwrVar.zzc(15, this.zzaJi);
            }
            if (this.zzaJj != null) {
                zzwrVar.zza(16, this.zzaJj);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzaIX != 0) {
                iZzc += zzwr.zzd(1, this.zzaIX);
            }
            if (!this.tag.equals("")) {
                iZzc += zzwr.zzj(2, this.tag);
            }
            if (this.zzaJb != null && this.zzaJb.length > 0) {
                int iZzc2 = iZzc;
                for (int i = 0; i < this.zzaJb.length; i++) {
                    zze zzeVar = this.zzaJb[i];
                    if (zzeVar != null) {
                        iZzc2 += zzwr.zzc(3, zzeVar);
                    }
                }
                iZzc = iZzc2;
            }
            if (!Arrays.equals(this.zzaJd, zzxb.zzaHV)) {
                iZzc += zzwr.zzb(6, this.zzaJd);
            }
            if (this.zzaJg != null) {
                iZzc += zzwr.zzc(7, this.zzaJg);
            }
            if (!Arrays.equals(this.zzaJe, zzxb.zzaHV)) {
                iZzc += zzwr.zzb(8, this.zzaJe);
            }
            if (this.zzaJc != null) {
                iZzc += zzwr.zzc(9, this.zzaJc);
            }
            if (this.zzaJa) {
                iZzc += zzwr.zzc(10, this.zzaJa);
            }
            if (this.zzaIY != 0) {
                iZzc += zzwr.zzA(11, this.zzaIY);
            }
            if (this.zzaIZ != 0) {
                iZzc += zzwr.zzA(12, this.zzaIZ);
            }
            if (!Arrays.equals(this.zzaJf, zzxb.zzaHV)) {
                iZzc += zzwr.zzb(13, this.zzaJf);
            }
            if (!this.zzaJh.equals("")) {
                iZzc += zzwr.zzj(14, this.zzaJh);
            }
            if (this.zzaJi != 180000) {
                iZzc += zzwr.zze(15, this.zzaJi);
            }
            return this.zzaJj != null ? iZzc + zzwr.zzc(16, this.zzaJj) : iZzc;
        }

        public zzd zzwr() {
            this.zzaIX = 0L;
            this.tag = "";
            this.zzaIY = 0;
            this.zzaIZ = 0;
            this.zzaJa = false;
            this.zzaJb = zze.zzws();
            this.zzaJc = null;
            this.zzaJd = zzxb.zzaHV;
            this.zzaJe = zzxb.zzaHV;
            this.zzaJf = zzxb.zzaHV;
            this.zzaJg = null;
            this.zzaJh = "";
            this.zzaJi = 180000L;
            this.zzaJj = null;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zze extends zzws<zze> {
        private static volatile zze[] zzaJk;
        public String value;
        public String zzfv;

        public zze() {
            zzwt();
        }

        public static zze[] zzws() {
            if (zzaJk == null) {
                synchronized (zzww.zzaHL) {
                    if (zzaJk == null) {
                        zzaJk = new zze[0];
                    }
                }
            }
            return zzaJk;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zze)) {
                return false;
            }
            zze zzeVar = (zze) o;
            if (this.zzfv == null) {
                if (zzeVar.zzfv != null) {
                    return false;
                }
            } else if (!this.zzfv.equals(zzeVar.zzfv)) {
                return false;
            }
            if (this.value == null) {
                if (zzeVar.value != null) {
                    return false;
                }
            } else if (!this.value.equals(zzeVar.value)) {
                return false;
            }
            return zza(zzeVar);
        }

        public int hashCode() {
            return (((((this.zzfv == null ? 0 : this.zzfv.hashCode()) + 527) * 31) + (this.value != null ? this.value.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzO, reason: merged with bridge method [inline-methods] */
        public zze zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        this.zzfv = zzwqVar.readString();
                        break;
                    case 18:
                        this.value = zzwqVar.readString();
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (!this.zzfv.equals("")) {
                zzwrVar.zzb(1, this.zzfv);
            }
            if (!this.value.equals("")) {
                zzwrVar.zzb(2, this.value);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (!this.zzfv.equals("")) {
                iZzc += zzwr.zzj(1, this.zzfv);
            }
            return !this.value.equals("") ? iZzc + zzwr.zzj(2, this.value) : iZzc;
        }

        public zze zzwt() {
            this.zzfv = "";
            this.value = "";
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }
}
