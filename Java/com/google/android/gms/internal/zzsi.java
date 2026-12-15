package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzsi implements SafeParcelable {
    public static final Parcelable.Creator<zzsi> CREATOR = new zzsj();
    private String mimeType;
    private String type;
    private final int versionCode;
    private int zzato;
    private String zzatp;
    private String zzatq;
    private byte[] zzatr;

    private zzsi() {
        this.versionCode = 1;
    }

    zzsi(int i, int i2, String str, String str2, String str3, String str4, byte[] bArr) {
        this.versionCode = i;
        this.zzato = i2;
        this.zzatp = str;
        this.mimeType = str2;
        this.zzatq = str3;
        this.type = str4;
        this.zzatr = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof zzsi)) {
            return false;
        }
        zzsi zzsiVar = (zzsi) o;
        return com.google.android.gms.common.internal.zzw.equal(Integer.valueOf(this.zzato), Integer.valueOf(zzsiVar.zzato)) && com.google.android.gms.common.internal.zzw.equal(this.zzatp, zzsiVar.zzatp) && com.google.android.gms.common.internal.zzw.equal(this.mimeType, zzsiVar.mimeType) && com.google.android.gms.common.internal.zzw.equal(this.zzatq, zzsiVar.zzatq) && com.google.android.gms.common.internal.zzw.equal(this.type, zzsiVar.type) && com.google.android.gms.common.internal.zzw.equal(this.zzatr, zzsiVar.zzatr);
    }

    public int getContentType() {
        return this.zzato;
    }

    public String getDomain() {
        return this.zzatq;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public byte[] getPayload() {
        return this.zzatr;
    }

    public String getType() {
        return this.type;
    }

    public String getUri() {
        return this.zzatp;
    }

    int getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(Integer.valueOf(this.zzato), this.zzatp, this.mimeType, this.zzatq, this.type, this.zzatr);
    }

    public String toString() {
        return "ShardContent[uri=" + this.zzatp + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzsj.zza(this, dest, flags);
    }
}
