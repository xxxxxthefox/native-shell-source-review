package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class zzwv implements Cloneable {
    private zzwt<?, ?> zzaHI;
    private Object zzaHJ;
    private List<zzxa> zzaHK = new ArrayList();

    zzwv() {
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzc()];
        zza(zzwr.zzu(bArr));
        return bArr;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzwv)) {
            return false;
        }
        zzwv zzwvVar = (zzwv) o;
        if (this.zzaHJ == null || zzwvVar.zzaHJ == null) {
            if (this.zzaHK != null && zzwvVar.zzaHK != null) {
                return this.zzaHK.equals(zzwvVar.zzaHK);
            }
            try {
                return Arrays.equals(toByteArray(), zzwvVar.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (this.zzaHI != zzwvVar.zzaHI) {
            return false;
        }
        if (!this.zzaHI.zzaHC.isArray()) {
            return this.zzaHJ.equals(zzwvVar.zzaHJ);
        }
        if (this.zzaHJ instanceof byte[]) {
            return Arrays.equals((byte[]) this.zzaHJ, (byte[]) zzwvVar.zzaHJ);
        }
        if (this.zzaHJ instanceof int[]) {
            return Arrays.equals((int[]) this.zzaHJ, (int[]) zzwvVar.zzaHJ);
        }
        if (this.zzaHJ instanceof long[]) {
            return Arrays.equals((long[]) this.zzaHJ, (long[]) zzwvVar.zzaHJ);
        }
        if (this.zzaHJ instanceof float[]) {
            return Arrays.equals((float[]) this.zzaHJ, (float[]) zzwvVar.zzaHJ);
        }
        if (this.zzaHJ instanceof double[]) {
            return Arrays.equals((double[]) this.zzaHJ, (double[]) zzwvVar.zzaHJ);
        }
        return this.zzaHJ instanceof boolean[] ? Arrays.equals((boolean[]) this.zzaHJ, (boolean[]) zzwvVar.zzaHJ) : Arrays.deepEquals((Object[]) this.zzaHJ, (Object[]) zzwvVar.zzaHJ);
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void zza(zzwr zzwrVar) throws IOException {
        if (this.zzaHJ != null) {
            this.zzaHI.zza(this.zzaHJ, zzwrVar);
            return;
        }
        Iterator<zzxa> it = this.zzaHK.iterator();
        while (it.hasNext()) {
            it.next().zza(zzwrVar);
        }
    }

    void zza(zzxa zzxaVar) {
        this.zzaHK.add(zzxaVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T zzb(zzwt<?, T> zzwtVar) {
        if (this.zzaHJ == null) {
            this.zzaHI = zzwtVar;
            this.zzaHJ = zzwtVar.zzx(this.zzaHK);
            this.zzaHK = null;
        } else if (this.zzaHI != zzwtVar) {
            throw new IllegalStateException("Tried to getExtension with a differernt Extension.");
        }
        return (T) this.zzaHJ;
    }

    int zzc() {
        int iZzc = 0;
        if (this.zzaHJ != null) {
            return this.zzaHI.zzF(this.zzaHJ);
        }
        Iterator<zzxa> it = this.zzaHK.iterator();
        while (true) {
            int i = iZzc;
            if (!it.hasNext()) {
                return i;
            }
            iZzc = it.next().zzc() + i;
        }
    }

    /* JADX INFO: renamed from: zzvP, reason: merged with bridge method [inline-methods] */
    public final zzwv clone() {
        zzwv zzwvVar = new zzwv();
        try {
            zzwvVar.zzaHI = this.zzaHI;
            if (this.zzaHK == null) {
                zzwvVar.zzaHK = null;
            } else {
                zzwvVar.zzaHK.addAll(this.zzaHK);
            }
            if (this.zzaHJ != null) {
                if (this.zzaHJ instanceof zzwy) {
                    zzwvVar.zzaHJ = ((zzwy) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof byte[]) {
                    zzwvVar.zzaHJ = ((byte[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) this.zzaHJ;
                    byte[][] bArr2 = new byte[bArr.length][];
                    zzwvVar.zzaHJ = bArr2;
                    for (int i = 0; i < bArr.length; i++) {
                        bArr2[i] = (byte[]) bArr[i].clone();
                    }
                } else if (this.zzaHJ instanceof boolean[]) {
                    zzwvVar.zzaHJ = ((boolean[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof int[]) {
                    zzwvVar.zzaHJ = ((int[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof long[]) {
                    zzwvVar.zzaHJ = ((long[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof float[]) {
                    zzwvVar.zzaHJ = ((float[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof double[]) {
                    zzwvVar.zzaHJ = ((double[]) this.zzaHJ).clone();
                } else if (this.zzaHJ instanceof zzwy[]) {
                    zzwy[] zzwyVarArr = (zzwy[]) this.zzaHJ;
                    zzwy[] zzwyVarArr2 = new zzwy[zzwyVarArr.length];
                    zzwvVar.zzaHJ = zzwyVarArr2;
                    for (int i2 = 0; i2 < zzwyVarArr.length; i2++) {
                        zzwyVarArr2[i2] = zzwyVarArr[i2].clone();
                    }
                }
            }
            return zzwvVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
