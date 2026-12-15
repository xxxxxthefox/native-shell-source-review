package com.google.android.gms.wallet.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.wallet.MaskedWallet;
import com.google.android.gms.wallet.MaskedWalletRequest;

/* JADX INFO: loaded from: classes.dex */
public final class WalletFragmentInitParams implements SafeParcelable {
    public static final Parcelable.Creator<WalletFragmentInitParams> CREATOR = new zza();
    final int zzFG;
    private String zzHg;
    private MaskedWallet zzaEA;
    private int zzaEN;
    private MaskedWalletRequest zzaEz;

    public final class Builder {
        private Builder() {
        }

        public WalletFragmentInitParams build() {
            zzx.zza((WalletFragmentInitParams.this.zzaEA != null && WalletFragmentInitParams.this.zzaEz == null) || (WalletFragmentInitParams.this.zzaEA == null && WalletFragmentInitParams.this.zzaEz != null), "Exactly one of MaskedWallet or MaskedWalletRequest is required");
            zzx.zza(WalletFragmentInitParams.this.zzaEN >= 0, "masked wallet request code is required and must be non-negative");
            return WalletFragmentInitParams.this;
        }

        public Builder setAccountName(String accountName) {
            WalletFragmentInitParams.this.zzHg = accountName;
            return this;
        }

        public Builder setMaskedWallet(MaskedWallet maskedWallet) {
            WalletFragmentInitParams.this.zzaEA = maskedWallet;
            return this;
        }

        public Builder setMaskedWalletRequest(MaskedWalletRequest request) {
            WalletFragmentInitParams.this.zzaEz = request;
            return this;
        }

        public Builder setMaskedWalletRequestCode(int requestCode) {
            WalletFragmentInitParams.this.zzaEN = requestCode;
            return this;
        }
    }

    private WalletFragmentInitParams() {
        this.zzFG = 1;
        this.zzaEN = -1;
    }

    WalletFragmentInitParams(int versionCode, String accountName, MaskedWalletRequest maskedWalletRequest, int maskedWalletRequestCode, MaskedWallet maskedWallet) {
        this.zzFG = versionCode;
        this.zzHg = accountName;
        this.zzaEz = maskedWalletRequest;
        this.zzaEN = maskedWalletRequestCode;
        this.zzaEA = maskedWallet;
    }

    public static Builder newBuilder() {
        WalletFragmentInitParams walletFragmentInitParams = new WalletFragmentInitParams();
        walletFragmentInitParams.getClass();
        return new Builder();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccountName() {
        return this.zzHg;
    }

    public MaskedWallet getMaskedWallet() {
        return this.zzaEA;
    }

    public MaskedWalletRequest getMaskedWalletRequest() {
        return this.zzaEz;
    }

    public int getMaskedWalletRequestCode() {
        return this.zzaEN;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zza.zza(this, dest, flags);
    }
}
