package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public final class Field implements SafeParcelable {
    public static final int FORMAT_FLOAT = 2;
    public static final int FORMAT_INT32 = 1;
    private final String mName;
    private final int zzFG;
    private final int zzZE;
    public static final Field FIELD_ACTIVITY = zzbJ("activity");
    public static final Field FIELD_CONFIDENCE = zzbK("confidence");
    public static final Field FIELD_STEPS = zzbJ("steps");
    public static final Field FIELD_DURATION = zzbJ("duration");
    public static final Field FIELD_BPM = zzbK("bpm");
    public static final Field FIELD_LATITUDE = zzbK("latitude");
    public static final Field FIELD_LONGITUDE = zzbK("longitude");
    public static final Field FIELD_ACCURACY = zzbK("accuracy");
    public static final Field FIELD_ALTITUDE = zzbK("altitude");
    public static final Field FIELD_DISTANCE = zzbK("distance");
    public static final Field FIELD_HEIGHT = zzbK("height");
    public static final Field FIELD_WEIGHT = zzbK("weight");
    public static final Field FIELD_CIRCUMFERENCE = zzbK("circumference");
    public static final Field FIELD_PERCENTAGE = zzbK("percentage");
    public static final Field FIELD_SPEED = zzbK("speed");
    public static final Field FIELD_RPM = zzbK("rpm");
    public static final Field FIELD_REVOLUTIONS = zzbJ("revolutions");
    public static final Field FIELD_CALORIES = zzbK("calories");
    public static final Field FIELD_WATTS = zzbK("watts");
    public static final Field zzZi = zzbJ("meal_type");
    public static final Field zzZj = zzbK("fat.total");
    public static final Field zzZk = zzbK("fat.saturated");
    public static final Field zzZl = zzbK("fat.polyunsaturated");
    public static final Field zzZm = zzbK("fat.monounsaturated");
    public static final Field zzZn = zzbK("fat.trans");
    public static final Field zzZo = zzbK("cholesterol");
    public static final Field zzZp = zzbK("sodium");
    public static final Field zzZq = zzbK("potassium");
    public static final Field zzZr = zzbK("carbs.total");
    public static final Field zzZs = zzbK("dietary_fiber");
    public static final Field zzZt = zzbK("sugar");
    public static final Field zzZu = zzbK("protein");
    public static final Field zzZv = zzbK("vitamin_a");
    public static final Field zzZw = zzbK("vitamin_c");
    public static final Field zzZx = zzbK("calcium");
    public static final Field zzZy = zzbK("iron");
    public static final Field zzZz = zzbJ("num_segments");
    public static final Field FIELD_AVERAGE = zzbK("average");
    public static final Field FIELD_MAX = zzbK("max");
    public static final Field FIELD_MIN = zzbK("min");
    public static final Field FIELD_LOW_LATITUDE = zzbK("low_latitude");
    public static final Field FIELD_LOW_LONGITUDE = zzbK("low_longitude");
    public static final Field FIELD_HIGH_LATITUDE = zzbK("high_latitude");
    public static final Field FIELD_HIGH_LONGITUDE = zzbK("high_longitude");
    public static final Field zzZA = zzbJ("edge_type");
    public static final Field zzZB = zzbK("x");
    public static final Field zzZC = zzbK("y");
    public static final Field zzZD = zzbK("z");
    public static final Parcelable.Creator<Field> CREATOR = new zzj();

    Field(int versionCode, String name, int format) {
        this.zzFG = versionCode;
        this.mName = (String) zzx.zzl(name);
        this.zzZE = format;
    }

    private Field(String name, int format) {
        this(1, name, format);
    }

    private boolean zza(Field field) {
        return this.mName.equals(field.mName) && this.zzZE == field.zzZE;
    }

    private static Field zzbJ(String str) {
        return new Field(str, 1);
    }

    private static Field zzbK(String str) {
        return new Field(str, 2);
    }

    public static Field zzn(String str, int i) {
        switch (str) {
            case "accuracy":
                return FIELD_ACCURACY;
            case "activity":
                return FIELD_ACTIVITY;
            case "altitude":
                return FIELD_ALTITUDE;
            case "average":
                return FIELD_AVERAGE;
            case "bpm":
                return FIELD_BPM;
            case "calcium":
                return zzZx;
            case "calories":
                return FIELD_CALORIES;
            case "cholesterol":
                return zzZo;
            case "circumference":
                return FIELD_CIRCUMFERENCE;
            case "confidence":
                return FIELD_CONFIDENCE;
            case "dietary_fiber":
                return zzZs;
            case "distance":
                return FIELD_DISTANCE;
            case "duration":
                return FIELD_DURATION;
            case "edge_type":
                return zzZA;
            case "height":
                return FIELD_HEIGHT;
            case "high_latitude":
                return FIELD_HIGH_LATITUDE;
            case "high_longitude":
                return FIELD_HIGH_LONGITUDE;
            case "iron":
                return zzZy;
            case "latitude":
                return FIELD_LATITUDE;
            case "longitude":
                return FIELD_LONGITUDE;
            case "low_latitude":
                return FIELD_LOW_LATITUDE;
            case "low_longitude":
                return FIELD_LOW_LONGITUDE;
            case "max":
                return FIELD_MAX;
            case "meal_type":
                return zzZi;
            case "min":
                return FIELD_MIN;
            case "fat.monounsaturated":
                return zzZm;
            case "num_segments":
                return zzZz;
            case "percentage":
                return FIELD_PERCENTAGE;
            case "fat.polyunsaturated":
                return zzZl;
            case "potassium":
                return zzZq;
            case "protein":
                return zzZu;
            case "revolutions":
                return FIELD_REVOLUTIONS;
            case "rpm":
                return FIELD_RPM;
            case "fat.saturated":
                return zzZk;
            case "sodium":
                return zzZp;
            case "speed":
                return FIELD_SPEED;
            case "sugar":
                return zzZt;
            case "carbs.total":
                return zzZr;
            case "fat.total":
                return zzZj;
            case "fat.trans":
                return zzZn;
            case "vitamin_a":
                return zzZv;
            case "vitamin_c":
                return zzZw;
            case "watts":
                return FIELD_WATTS;
            case "weight":
                return FIELD_WEIGHT;
            case "x":
                return zzZB;
            case "y":
                return zzZC;
            case "z":
                return zzZD;
            default:
                return new Field(str, i);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof Field) && zza((Field) that));
    }

    public int getFormat() {
        return this.zzZE;
    }

    public String getName() {
        return this.mName;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return this.mName.hashCode();
    }

    public String toString() {
        Object[] objArr = new Object[2];
        objArr[0] = this.mName;
        objArr[1] = this.zzZE == 1 ? "i" : "f";
        return String.format("%s(%s)", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzj.zza(this, dest, flags);
    }
}
