package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class OnListEntriesResponse extends com.google.android.gms.drive.zzk implements SafeParcelable {
    public static final Parcelable.Creator<OnListEntriesResponse> CREATOR = new zzaw();
    final int zzFG;
    final boolean zzTB;
    final DataHolder zzUY;

    OnListEntriesResponse(int versionCode, DataHolder entries, boolean moreEntriesMayExist) {
        this.zzFG = versionCode;
        this.zzUY = entries;
        this.zzTB = moreEntriesMayExist;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.drive.zzk
    protected void zzI(Parcel parcel, int i) {
        zzaw.zza(this, parcel, i);
    }

    public DataHolder zzkR() {
        return this.zzUY;
    }

    public boolean zzkS() {
        return this.zzTB;
    }
}
