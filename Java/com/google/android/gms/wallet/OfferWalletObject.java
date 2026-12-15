package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

/* JADX INFO: loaded from: classes.dex */
public final class OfferWalletObject implements SafeParcelable {
    public static final Parcelable.Creator<OfferWalletObject> CREATOR = new zzo();
    private final int zzFG;
    CommonWalletObject zzaDk;
    String zzaEh;
    String zzfl;

    OfferWalletObject() {
        this.zzFG = 3;
    }

    OfferWalletObject(int versionCode, String id, String redemptionCode, CommonWalletObject commonWalletObject) {
        this.zzFG = versionCode;
        this.zzaEh = redemptionCode;
        if (versionCode < 3) {
            this.zzaDk = CommonWalletObject.zzuV().zzdJ(id).zzuW();
        } else {
            this.zzaDk = commonWalletObject;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.zzaDk.getId();
    }

    public String getRedemptionCode() {
        return this.zzaEh;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzo.zza(this, dest, flags);
    }
}
