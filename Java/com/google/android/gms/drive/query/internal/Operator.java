package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class Operator implements SafeParcelable {
    public static final Parcelable.Creator<Operator> CREATOR = new zzm();
    public static final Operator zzWM = new Operator("=");
    public static final Operator zzWN = new Operator("<");
    public static final Operator zzWO = new Operator("<=");
    public static final Operator zzWP = new Operator(">");
    public static final Operator zzWQ = new Operator(">=");
    public static final Operator zzWR = new Operator("and");
    public static final Operator zzWS = new Operator("or");
    public static final Operator zzWT = new Operator("not");
    public static final Operator zzWU = new Operator("contains");
    final String mTag;
    final int zzFG;

    Operator(int versionCode, String tag) {
        this.zzFG = versionCode;
        this.mTag = tag;
    }

    private Operator(String tag) {
        this(1, tag);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Operator operator = (Operator) obj;
            if (this.mTag == null) {
                return operator.mTag == null;
            }
            return this.mTag.equals(operator.mTag);
        }
        return false;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return (this.mTag == null ? 0 : this.mTag.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzm.zza(this, out, flags);
    }
}
