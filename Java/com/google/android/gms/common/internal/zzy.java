package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzy implements SafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new zzz();
    final int zzFG;
    private final Account zzFN;
    private final int zzQs;

    zzy(int i, Account account, int i2) {
        this.zzFG = i;
        this.zzFN = account;
        this.zzQs = i2;
    }

    public zzy(Account account, int i) {
        this(1, account, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Account getAccount() {
        return this.zzFN;
    }

    public int getSessionId() {
        return this.zzQs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzz.zza(this, dest, flags);
    }
}
