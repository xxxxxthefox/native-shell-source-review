package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class zzom implements SafeParcelable {
    public static final Parcelable.Creator<zzom> CREATOR = new zzon();
    private final int zzFG;
    private final DataSource zzYp;

    zzom(int i, DataSource dataSource) {
        this.zzFG = i;
        this.zzYp = dataSource;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DataSource getDataSource() {
        return this.zzYp;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        return String.format("ApplicationUnregistrationRequest{%s}", this.zzYp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzon.zza(this, parcel, flags);
    }
}
