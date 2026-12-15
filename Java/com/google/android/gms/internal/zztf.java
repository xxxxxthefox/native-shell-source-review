package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zztf implements SafeParcelable {
    public static final zzth CREATOR = new zzth();
    public final String tag;
    public final int versionCode;
    public final long zzatM;
    public final byte[] zzatN;
    public final Bundle zzatO;

    zztf(int i, long j, String str, byte[] bArr, Bundle bundle) {
        this.versionCode = i;
        this.zzatM = j;
        this.tag = str;
        this.zzatN = bArr;
        this.zzatO = bundle;
    }

    public zztf(long j, String str, byte[] bArr, String... strArr) {
        this.versionCode = 1;
        this.zzatM = j;
        this.tag = str;
        this.zzatN = bArr;
        this.zzatO = zze(strArr);
    }

    private static Bundle zze(String... strArr) {
        Bundle bundle = null;
        if (strArr != null) {
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("extras must have an even number of elements");
            }
            int length = strArr.length / 2;
            if (length != 0) {
                bundle = new Bundle(length);
                for (int i = 0; i < length; i++) {
                    bundle.putString(strArr[i * 2], strArr[(i * 2) + 1]);
                }
            }
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("tag=").append(this.tag).append(",");
        sb.append("eventTime=").append(this.zzatM).append(",");
        if (this.zzatO != null && !this.zzatO.isEmpty()) {
            sb.append("keyValues=");
            for (String str : this.zzatO.keySet()) {
                sb.append("(").append(str).append(",");
                sb.append(this.zzatO.getString(str)).append(")");
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzth.zza(this, out, flags);
    }
}
