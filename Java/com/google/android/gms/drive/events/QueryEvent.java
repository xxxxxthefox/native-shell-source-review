package com.google.android.gms.drive.events;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public class QueryEvent implements DriveEvent {
    public static final zze CREATOR = new zze();
    final int zzFG;

    public QueryEvent() {
        this(1);
    }

    QueryEvent(int versionCode) {
        this.zzFG = versionCode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public int getType() {
        return 3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zze.zza(this, dest, flags);
    }
}
