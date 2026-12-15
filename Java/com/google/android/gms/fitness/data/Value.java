package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.fitness.FitnessActivities;

/* JADX INFO: loaded from: classes.dex */
public final class Value implements SafeParcelable {
    public static final Parcelable.Creator<Value> CREATOR = new zzu();
    private final int zzFG;
    private final int zzZE;
    private boolean zzZS;
    private float zzZT;

    public Value(int format) {
        this(1, format, false, 0.0f);
    }

    Value(int versionCode, int format, boolean isSet, float value) {
        this.zzFG = versionCode;
        this.zzZE = format;
        this.zzZS = isSet;
        this.zzZT = value;
    }

    private boolean zza(Value value) {
        if (this.zzZE != value.zzZE || this.zzZS != value.zzZS) {
            return false;
        }
        switch (this.zzZE) {
            case 1:
                return asInt() == value.asInt();
            case 2:
                return asFloat() == value.asFloat();
            default:
                return this.zzZT == value.zzZT;
        }
    }

    public String asActivity() {
        return FitnessActivities.getName(asInt());
    }

    public float asFloat() {
        zzx.zza(this.zzZE == 2, "Value is not in float format");
        return this.zzZT;
    }

    public int asInt() {
        zzx.zza(this.zzZE == 1, "Value is not in int format");
        return Float.floatToRawIntBits(this.zzZT);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return this == o || ((o instanceof Value) && zza((Value) o));
    }

    public int getFormat() {
        return this.zzZE;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(Float.valueOf(this.zzZT), Integer.valueOf(this.zzZE), Boolean.valueOf(this.zzZS));
    }

    public boolean isSet() {
        return this.zzZS;
    }

    public void setActivity(String activity) {
        setInt(FitnessActivities.zzbG(activity));
    }

    public void setFloat(float value) {
        zzx.zza(this.zzZE == 2, "Attempting to set an float value to a field that is not in FLOAT format.  Please check the data type definition and use the right format.");
        this.zzZS = true;
        this.zzZT = value;
    }

    public void setInt(int value) {
        zzx.zza(this.zzZE == 1, "Attempting to set an int value to a field that is not in INT32 format.  Please check the data type definition and use the right format.");
        this.zzZS = true;
        this.zzZT = Float.intBitsToFloat(value);
    }

    public String toString() {
        if (!this.zzZS) {
            return "unset";
        }
        switch (this.zzZE) {
            case 1:
                return Integer.toString(asInt());
            case 2:
                return Float.toString(asFloat());
            default:
                return "unknown";
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzu.zza(this, dest, flags);
    }

    float zzlL() {
        return this.zzZT;
    }
}
