package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzd implements SafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();
    private final int zzFG;
    LoyaltyWalletObject zzaCV;
    OfferWalletObject zzaCW;
    GiftCardWalletObject zzaCX;

    zzd() {
        this.zzFG = 3;
    }

    zzd(int i, LoyaltyWalletObject loyaltyWalletObject, OfferWalletObject offerWalletObject, GiftCardWalletObject giftCardWalletObject) {
        this.zzFG = i;
        this.zzaCV = loyaltyWalletObject;
        this.zzaCW = offerWalletObject;
        this.zzaCX = giftCardWalletObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zze.zza(this, dest, flags);
    }
}
