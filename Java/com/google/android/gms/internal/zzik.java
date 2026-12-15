package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzik implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<zzik> CREATOR = new Parcelable.Creator<zzik>() { // from class: com.google.android.gms.internal.zzik.1
        @Override // android.os.Parcelable.Creator
        @Deprecated
        /* JADX INFO: renamed from: zzO, reason: merged with bridge method [inline-methods] */
        public zzik[] newArray(int i) {
            return new zzik[i];
        }

        @Override // android.os.Parcelable.Creator
        @Deprecated
        /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
        public zzik createFromParcel(Parcel parcel) {
            return new zzik(parcel);
        }
    };
    private String mValue;
    private String zzFA;
    private String zzFB;

    @Deprecated
    public zzik() {
    }

    @Deprecated
    zzik(Parcel parcel) {
        readFromParcel(parcel);
    }

    public zzik(String str, String str2, String str3) {
        this.zzFA = str;
        this.zzFB = str2;
        this.mValue = str3;
    }

    @Deprecated
    private void readFromParcel(Parcel in) {
        this.zzFA = in.readString();
        this.zzFB = in.readString();
        this.mValue = in.readString();
    }

    @Override // android.os.Parcelable
    @Deprecated
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.zzFA;
    }

    public String getValue() {
        return this.mValue;
    }

    @Override // android.os.Parcelable
    @Deprecated
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.zzFA);
        out.writeString(this.zzFB);
        out.writeString(this.mValue);
    }
}
