package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zziz implements SafeParcelable {
    public static final zzja CREATOR = new zzja();
    public final String name;
    public final int weight;
    final int zzFG;
    public final String zzGh;
    public final boolean zzGi;
    public final boolean zzGj;
    public final String zzGk;
    public final zzit[] zzGl;
    final int[] zzGm;
    public final String zzGn;

    public static final class zza {
        private final String mName;
        private String zzGo;
        private boolean zzGp;
        private boolean zzGr;
        private String zzGs;
        private BitSet zzGu;
        private String zzGv;
        private int zzGq = 1;
        private final List<zzit> zzGt = new ArrayList();

        public zza(String str) {
            this.mName = str;
        }

        public zza zzI(boolean z) {
            this.zzGp = z;
            return this;
        }

        public zza zzJ(boolean z) {
            this.zzGr = z;
            return this;
        }

        public zza zzW(int i) {
            if (this.zzGu == null) {
                this.zzGu = new BitSet();
            }
            this.zzGu.set(i);
            return this;
        }

        public zza zzaA(String str) {
            this.zzGv = str;
            return this;
        }

        public zza zzaz(String str) {
            this.zzGo = str;
            return this;
        }

        public zziz zzgX() {
            int i = 0;
            int[] iArr = null;
            if (this.zzGu != null) {
                iArr = new int[this.zzGu.cardinality()];
                int iNextSetBit = this.zzGu.nextSetBit(0);
                while (iNextSetBit >= 0) {
                    iArr[i] = iNextSetBit;
                    iNextSetBit = this.zzGu.nextSetBit(iNextSetBit + 1);
                    i++;
                }
            }
            return new zziz(this.mName, this.zzGo, this.zzGp, this.zzGq, this.zzGr, this.zzGs, (zzit[]) this.zzGt.toArray(new zzit[this.zzGt.size()]), iArr, this.zzGv);
        }
    }

    zziz(int i, String str, String str2, boolean z, int i2, boolean z2, String str3, zzit[] zzitVarArr, int[] iArr, String str4) {
        this.zzFG = i;
        this.name = str;
        this.zzGh = str2;
        this.zzGi = z;
        this.weight = i2;
        this.zzGj = z2;
        this.zzGk = str3;
        this.zzGl = zzitVarArr;
        this.zzGm = iArr;
        this.zzGn = str4;
    }

    zziz(String str, String str2, boolean z, int i, boolean z2, String str3, zzit[] zzitVarArr, int[] iArr, String str4) {
        this(2, str, str2, z, i, z2, str3, zzitVarArr, iArr, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzja zzjaVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (!(object instanceof zziz)) {
            return false;
        }
        zziz zzizVar = (zziz) object;
        return this.name.equals(zzizVar.name) && this.zzGh.equals(zzizVar.zzGh) && this.zzGi == zzizVar.zzGi;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzja zzjaVar = CREATOR;
        zzja.zza(this, out, flags);
    }
}
