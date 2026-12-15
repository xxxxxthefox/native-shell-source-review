package com.google.android.gms.drive.query.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public class FullTextSearchFilter extends AbstractFilter {
    public static final zzg CREATOR = new zzg();
    final String mValue;
    final int zzFG;

    FullTextSearchFilter(int versionCode, String value) {
        this.zzFG = versionCode;
        this.mValue = value;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzg.zza(this, out, flags);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public <F> F zza(zzf<F> zzfVar) {
        return zzfVar.zzbE(this.mValue);
    }
}
