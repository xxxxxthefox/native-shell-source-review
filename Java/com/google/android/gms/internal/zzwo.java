package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzwo extends zzws<zzwo> {
    public String[] zzaHl;
    public int[] zzaHm;
    public byte[][] zzaHn;

    public zzwo() {
        zzvt();
    }

    public static zzwo zzr(byte[] bArr) throws zzwx {
        return (zzwo) zzwy.zza(new zzwo(), bArr);
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzwo)) {
            return false;
        }
        zzwo zzwoVar = (zzwo) o;
        if (zzww.equals(this.zzaHl, zzwoVar.zzaHl) && zzww.equals(this.zzaHm, zzwoVar.zzaHm) && zzww.zza(this.zzaHn, zzwoVar.zzaHn)) {
            return zza(zzwoVar);
        }
        return false;
    }

    public int hashCode() {
        return ((((((zzww.hashCode(this.zzaHl) + 527) * 31) + zzww.hashCode(this.zzaHm)) * 31) + zzww.zza(this.zzaHn)) * 31) + zzvL();
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    public void zza(zzwr zzwrVar) throws IOException {
        if (this.zzaHl != null && this.zzaHl.length > 0) {
            for (int i = 0; i < this.zzaHl.length; i++) {
                String str = this.zzaHl[i];
                if (str != null) {
                    zzwrVar.zzb(1, str);
                }
            }
        }
        if (this.zzaHm != null && this.zzaHm.length > 0) {
            for (int i2 = 0; i2 < this.zzaHm.length; i2++) {
                zzwrVar.zzy(2, this.zzaHm[i2]);
            }
        }
        if (this.zzaHn != null && this.zzaHn.length > 0) {
            for (int i3 = 0; i3 < this.zzaHn.length; i3++) {
                byte[] bArr = this.zzaHn[i3];
                if (bArr != null) {
                    zzwrVar.zza(3, bArr);
                }
            }
        }
        super.zza(zzwrVar);
    }

    @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
    protected int zzc() {
        int length;
        int iZzc = super.zzc();
        if (this.zzaHl == null || this.zzaHl.length <= 0) {
            length = iZzc;
        } else {
            int iZzdM = 0;
            int i = 0;
            for (int i2 = 0; i2 < this.zzaHl.length; i2++) {
                String str = this.zzaHl[i2];
                if (str != null) {
                    i++;
                    iZzdM += zzwr.zzdM(str);
                }
            }
            length = iZzc + iZzdM + (i * 1);
        }
        if (this.zzaHm != null && this.zzaHm.length > 0) {
            int iZziw = 0;
            for (int i3 = 0; i3 < this.zzaHm.length; i3++) {
                iZziw += zzwr.zziw(this.zzaHm[i3]);
            }
            length = length + iZziw + (this.zzaHm.length * 1);
        }
        if (this.zzaHn == null || this.zzaHn.length <= 0) {
            return length;
        }
        int iZzw = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzaHn.length; i5++) {
            byte[] bArr = this.zzaHn[i5];
            if (bArr != null) {
                i4++;
                iZzw += zzwr.zzw(bArr);
            }
        }
        return length + iZzw + (i4 * 1);
    }

    public zzwo zzvt() {
        this.zzaHl = zzxb.zzaHT;
        this.zzaHm = zzxb.zzaHO;
        this.zzaHn = zzxb.zzaHU;
        this.zzaHB = null;
        this.zzaHM = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzwy
    /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
    public zzwo zzb(zzwq zzwqVar) throws IOException {
        while (true) {
            int iZzvu = zzwqVar.zzvu();
            switch (iZzvu) {
                case 0:
                    break;
                case 10:
                    int iZzc = zzxb.zzc(zzwqVar, 10);
                    int length = this.zzaHl == null ? 0 : this.zzaHl.length;
                    String[] strArr = new String[iZzc + length];
                    if (length != 0) {
                        System.arraycopy(this.zzaHl, 0, strArr, 0, length);
                    }
                    while (length < strArr.length - 1) {
                        strArr[length] = zzwqVar.readString();
                        zzwqVar.zzvu();
                        length++;
                    }
                    strArr[length] = zzwqVar.readString();
                    this.zzaHl = strArr;
                    break;
                case 16:
                    int iZzc2 = zzxb.zzc(zzwqVar, 16);
                    int length2 = this.zzaHm == null ? 0 : this.zzaHm.length;
                    int[] iArr = new int[iZzc2 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzaHm, 0, iArr, 0, length2);
                    }
                    while (length2 < iArr.length - 1) {
                        iArr[length2] = zzwqVar.zzvx();
                        zzwqVar.zzvu();
                        length2++;
                    }
                    iArr[length2] = zzwqVar.zzvx();
                    this.zzaHm = iArr;
                    break;
                case 18:
                    int iZzip = zzwqVar.zzip(zzwqVar.zzvB());
                    int position = zzwqVar.getPosition();
                    int i = 0;
                    while (zzwqVar.zzvG() > 0) {
                        zzwqVar.zzvx();
                        i++;
                    }
                    zzwqVar.zzir(position);
                    int length3 = this.zzaHm == null ? 0 : this.zzaHm.length;
                    int[] iArr2 = new int[i + length3];
                    if (length3 != 0) {
                        System.arraycopy(this.zzaHm, 0, iArr2, 0, length3);
                    }
                    while (length3 < iArr2.length) {
                        iArr2[length3] = zzwqVar.zzvx();
                        length3++;
                    }
                    this.zzaHm = iArr2;
                    zzwqVar.zziq(iZzip);
                    break;
                case 26:
                    int iZzc3 = zzxb.zzc(zzwqVar, 26);
                    int length4 = this.zzaHn == null ? 0 : this.zzaHn.length;
                    byte[][] bArr = new byte[iZzc3 + length4][];
                    if (length4 != 0) {
                        System.arraycopy(this.zzaHn, 0, bArr, 0, length4);
                    }
                    while (length4 < bArr.length - 1) {
                        bArr[length4] = zzwqVar.readBytes();
                        zzwqVar.zzvu();
                        length4++;
                    }
                    bArr[length4] = zzwqVar.readBytes();
                    this.zzaHn = bArr;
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
