package com.google.android.gms.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class zzwu implements Cloneable {
    private static final zzwv zzaHE = new zzwv();
    private int mSize;
    private boolean zzaHF;
    private int[] zzaHG;
    private zzwv[] zzaHH;

    public zzwu() {
        this(10);
    }

    public zzwu(int i) {
        this.zzaHF = false;
        int iIdealIntArraySize = idealIntArraySize(i);
        this.zzaHG = new int[iIdealIntArraySize];
        this.zzaHH = new zzwv[iIdealIntArraySize];
        this.mSize = 0;
    }

    private void gc() {
        int i = this.mSize;
        int[] iArr = this.zzaHG;
        zzwv[] zzwvVarArr = this.zzaHH;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            zzwv zzwvVar = zzwvVarArr[i3];
            if (zzwvVar != zzaHE) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    zzwvVarArr[i2] = zzwvVar;
                    zzwvVarArr[i3] = null;
                }
                i2++;
            }
        }
        this.zzaHF = false;
        this.mSize = i2;
    }

    private int idealByteArraySize(int need) {
        for (int i = 4; i < 32; i++) {
            if (need <= (1 << i) - 12) {
                return (1 << i) - 12;
            }
        }
        return need;
    }

    private int idealIntArraySize(int need) {
        return idealByteArraySize(need * 4) / 4;
    }

    private boolean zza(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean zza(zzwv[] zzwvVarArr, zzwv[] zzwvVarArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!zzwvVarArr[i2].equals(zzwvVarArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private int zziG(int i) {
        int i2 = 0;
        int i3 = this.mSize - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int i5 = this.zzaHG[i4];
            if (i5 < i) {
                i2 = i4 + 1;
            } else {
                if (i5 <= i) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return i2 ^ (-1);
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzwu)) {
            return false;
        }
        zzwu zzwuVar = (zzwu) o;
        if (size() != zzwuVar.size()) {
            return false;
        }
        return zza(this.zzaHG, zzwuVar.zzaHG, this.mSize) && zza(this.zzaHH, zzwuVar.zzaHH, this.mSize);
    }

    public int hashCode() {
        if (this.zzaHF) {
            gc();
        }
        int iHashCode = 17;
        for (int i = 0; i < this.mSize; i++) {
            iHashCode = (((iHashCode * 31) + this.zzaHG[i]) * 31) + this.zzaHH[i].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int size() {
        if (this.zzaHF) {
            gc();
        }
        return this.mSize;
    }

    public void zza(int i, zzwv zzwvVar) {
        int iZziG = zziG(i);
        if (iZziG >= 0) {
            this.zzaHH[iZziG] = zzwvVar;
            return;
        }
        int iZziG2 = iZziG ^ (-1);
        if (iZziG2 < this.mSize && this.zzaHH[iZziG2] == zzaHE) {
            this.zzaHG[iZziG2] = i;
            this.zzaHH[iZziG2] = zzwvVar;
            return;
        }
        if (this.zzaHF && this.mSize >= this.zzaHG.length) {
            gc();
            iZziG2 = zziG(i) ^ (-1);
        }
        if (this.mSize >= this.zzaHG.length) {
            int iIdealIntArraySize = idealIntArraySize(this.mSize + 1);
            int[] iArr = new int[iIdealIntArraySize];
            zzwv[] zzwvVarArr = new zzwv[iIdealIntArraySize];
            System.arraycopy(this.zzaHG, 0, iArr, 0, this.zzaHG.length);
            System.arraycopy(this.zzaHH, 0, zzwvVarArr, 0, this.zzaHH.length);
            this.zzaHG = iArr;
            this.zzaHH = zzwvVarArr;
        }
        if (this.mSize - iZziG2 != 0) {
            System.arraycopy(this.zzaHG, iZziG2, this.zzaHG, iZziG2 + 1, this.mSize - iZziG2);
            System.arraycopy(this.zzaHH, iZziG2, this.zzaHH, iZziG2 + 1, this.mSize - iZziG2);
        }
        this.zzaHG[iZziG2] = i;
        this.zzaHH[iZziG2] = zzwvVar;
        this.mSize++;
    }

    public zzwv zziE(int i) {
        int iZziG = zziG(i);
        if (iZziG < 0 || this.zzaHH[iZziG] == zzaHE) {
            return null;
        }
        return this.zzaHH[iZziG];
    }

    public zzwv zziF(int i) {
        if (this.zzaHF) {
            gc();
        }
        return this.zzaHH[i];
    }

    /* JADX INFO: renamed from: zzvO, reason: merged with bridge method [inline-methods] */
    public final zzwu clone() {
        int size = size();
        zzwu zzwuVar = new zzwu(size);
        System.arraycopy(this.zzaHG, 0, zzwuVar.zzaHG, 0, size);
        for (int i = 0; i < size; i++) {
            if (this.zzaHH[i] != null) {
                zzwuVar.zzaHH[i] = this.zzaHH[i].clone();
            }
        }
        zzwuVar.mSize = size;
        return zzwuVar;
    }
}
