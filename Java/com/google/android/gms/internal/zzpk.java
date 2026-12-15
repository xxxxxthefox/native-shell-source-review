package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class zzpk implements SafeParcelable, Geofence {
    public static final zzpl CREATOR = new zzpl();
    private final int zzFG;
    private final int zzalN;
    private final short zzalP;
    private final double zzalQ;
    private final double zzalR;
    private final float zzalS;
    private final int zzalT;
    private final int zzalU;
    private final long zzanp;
    private final String zzxv;

    public zzpk(int i, String str, int i2, short s, double d, double d2, float f, long j, int i3, int i4) {
        zzcl(str);
        zzb(f);
        zza(d, d2);
        int iZzfw = zzfw(i2);
        this.zzFG = i;
        this.zzalP = s;
        this.zzxv = str;
        this.zzalQ = d;
        this.zzalR = d2;
        this.zzalS = f;
        this.zzanp = j;
        this.zzalN = iZzfw;
        this.zzalT = i3;
        this.zzalU = i4;
    }

    public zzpk(String str, int i, short s, double d, double d2, float f, long j, int i2, int i3) {
        this(1, str, i, s, d, d2, f, j, i2, i3);
    }

    private static void zza(double d, double d2) {
        if (d > 90.0d || d < -90.0d) {
            throw new IllegalArgumentException("invalid latitude: " + d);
        }
        if (d2 > 180.0d || d2 < -180.0d) {
            throw new IllegalArgumentException("invalid longitude: " + d2);
        }
    }

    private static void zzb(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("invalid radius: " + f);
        }
    }

    private static void zzcl(String str) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: " + str);
        }
    }

    private static int zzfw(int i) {
        int i2 = i & 7;
        if (i2 == 0) {
            throw new IllegalArgumentException("No supported transition specified: " + i);
        }
        return i2;
    }

    private static String zzfx(int i) {
        switch (i) {
            case 1:
                return "CIRCLE";
            default:
                return null;
        }
    }

    public static zzpk zzi(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        zzpk zzpkVarCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return zzpkVarCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzpl zzplVar = CREATOR;
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzpk)) {
            zzpk zzpkVar = (zzpk) obj;
            return this.zzalS == zzpkVar.zzalS && this.zzalQ == zzpkVar.zzalQ && this.zzalR == zzpkVar.zzalR && this.zzalP == zzpkVar.zzalP;
        }
        return false;
    }

    public long getExpirationTime() {
        return this.zzanp;
    }

    public double getLatitude() {
        return this.zzalQ;
    }

    public double getLongitude() {
        return this.zzalR;
    }

    public int getNotificationResponsiveness() {
        return this.zzalT;
    }

    @Override // com.google.android.gms.location.Geofence
    public String getRequestId() {
        return this.zzxv;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zzalQ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.zzalR);
        return (((((((i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.zzalS)) * 31) + this.zzalP) * 31) + this.zzalN;
    }

    public String toString() {
        return String.format(Locale.US, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", zzfx(this.zzalP), this.zzxv, Integer.valueOf(this.zzalN), Double.valueOf(this.zzalQ), Double.valueOf(this.zzalR), Float.valueOf(this.zzalS), Integer.valueOf(this.zzalT / 1000), Integer.valueOf(this.zzalU), Long.valueOf(this.zzanp));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzpl zzplVar = CREATOR;
        zzpl.zza(this, parcel, flags);
    }

    public short zzpB() {
        return this.zzalP;
    }

    public float zzpC() {
        return this.zzalS;
    }

    public int zzpD() {
        return this.zzalN;
    }

    public int zzpE() {
        return this.zzalU;
    }
}
