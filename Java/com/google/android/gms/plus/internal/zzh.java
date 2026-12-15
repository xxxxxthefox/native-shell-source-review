package com.google.android.gms.plus.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class zzh implements SafeParcelable {
    public static final zzi CREATOR = new zzi();
    private final int zzFG;
    private final String zzHg;
    private final String[] zzauA;
    private final String[] zzauB;
    private final String[] zzauC;
    private final String zzauD;
    private final String zzauE;
    private final String zzauF;
    private final String zzauG;
    private final PlusCommonExtras zzauH;

    zzh(int i, String str, String[] strArr, String[] strArr2, String[] strArr3, String str2, String str3, String str4, String str5, PlusCommonExtras plusCommonExtras) {
        this.zzFG = i;
        this.zzHg = str;
        this.zzauA = strArr;
        this.zzauB = strArr2;
        this.zzauC = strArr3;
        this.zzauD = str2;
        this.zzauE = str3;
        this.zzauF = str4;
        this.zzauG = str5;
        this.zzauH = plusCommonExtras;
    }

    public zzh(String str, String[] strArr, String[] strArr2, String[] strArr3, String str2, String str3, String str4, PlusCommonExtras plusCommonExtras) {
        this.zzFG = 1;
        this.zzHg = str;
        this.zzauA = strArr;
        this.zzauB = strArr2;
        this.zzauC = strArr3;
        this.zzauD = str2;
        this.zzauE = str3;
        this.zzauF = str4;
        this.zzauG = null;
        this.zzauH = plusCommonExtras;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.zzFG == zzhVar.zzFG && zzw.equal(this.zzHg, zzhVar.zzHg) && Arrays.equals(this.zzauA, zzhVar.zzauA) && Arrays.equals(this.zzauB, zzhVar.zzauB) && Arrays.equals(this.zzauC, zzhVar.zzauC) && zzw.equal(this.zzauD, zzhVar.zzauD) && zzw.equal(this.zzauE, zzhVar.zzauE) && zzw.equal(this.zzauF, zzhVar.zzauF) && zzw.equal(this.zzauG, zzhVar.zzauG) && zzw.equal(this.zzauH, zzhVar.zzauH);
    }

    public String getAccountName() {
        return this.zzHg;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(Integer.valueOf(this.zzFG), this.zzHg, this.zzauA, this.zzauB, this.zzauC, this.zzauD, this.zzauE, this.zzauF, this.zzauG, this.zzauH);
    }

    public String toString() {
        return zzw.zzk(this).zza("versionCode", Integer.valueOf(this.zzFG)).zza("accountName", this.zzHg).zza("requestedScopes", this.zzauA).zza("visibleActivities", this.zzauB).zza("requiredFeatures", this.zzauC).zza("packageNameForAuth", this.zzauD).zza("callingPackageName", this.zzauE).zza("applicationName", this.zzauF).zza("extra", this.zzauH.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzi.zza(this, out, flags);
    }

    public String[] zzrS() {
        return this.zzauA;
    }

    public String[] zzrT() {
        return this.zzauB;
    }

    public String[] zzrU() {
        return this.zzauC;
    }

    public String zzrV() {
        return this.zzauD;
    }

    public String zzrW() {
        return this.zzauE;
    }

    public String zzrX() {
        return this.zzauF;
    }

    public String zzrY() {
        return this.zzauG;
    }

    public PlusCommonExtras zzrZ() {
        return this.zzauH;
    }

    public Bundle zzsa() {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(PlusCommonExtras.class.getClassLoader());
        this.zzauH.zzu(bundle);
        return bundle;
    }
}
