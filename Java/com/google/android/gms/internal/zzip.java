package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzip implements SafeParcelable {
    public static final zziq CREATOR = new zziq();
    final int zzFG;
    final String zzFO;
    final String zzFP;
    final String zzFQ;

    zzip(int i, String str, String str2, String str3) {
        this.zzFG = i;
        this.zzFO = str;
        this.zzFP = str2;
        this.zzFQ = str3;
    }

    public zzip(String str, String str2, String str3) {
        this(1, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zziq zziqVar = CREATOR;
        return 0;
    }

    public String toString() {
        return String.format("DocumentId[packageName=%s, corpusName=%s, uri=%s]", this.zzFO, this.zzFP, this.zzFQ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zziq zziqVar = CREATOR;
        zziq.zza(this, dest, flags);
    }
}
