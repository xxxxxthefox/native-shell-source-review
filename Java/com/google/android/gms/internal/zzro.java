package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzro implements SafeParcelable {
    public static final zzrp CREATOR = new zzrp();
    private final byte[] content;
    private final String type;
    final int versionCode;

    zzro(int i, byte[] bArr, String str) {
        com.google.android.gms.common.internal.zzx.zzb(bArr.length <= 1000, "Content length(%d) must not exceed MAX_CONTENT_SIZE_BYTES(%d)", Integer.valueOf(bArr.length), 1000);
        this.versionCode = i;
        this.content = (byte[]) com.google.android.gms.common.internal.zzx.zzl(bArr);
        this.type = (String) com.google.android.gms.common.internal.zzx.zzl(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzrp zzrpVar = CREATOR;
        return 0;
    }

    public String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzrp zzrpVar = CREATOR;
        zzrp.zza(this, out, flags);
    }

    public byte[] zzro() {
        return this.content;
    }
}
