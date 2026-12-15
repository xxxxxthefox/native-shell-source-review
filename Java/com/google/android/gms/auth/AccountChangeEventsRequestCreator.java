package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class AccountChangeEventsRequestCreator implements Parcelable.Creator<AccountChangeEventsRequest> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(AccountChangeEventsRequest accountChangeEventsRequest, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, accountChangeEventsRequest.zzHe);
        zzb.zzc(parcel, 2, accountChangeEventsRequest.zzHi);
        zzb.zza(parcel, 3, accountChangeEventsRequest.zzHg, false);
        zzb.zza(parcel, 4, (Parcelable) accountChangeEventsRequest.zzFN, i, false);
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AccountChangeEventsRequest createFromParcel(Parcel parcel) {
        Account account = null;
        int iZzg = 0;
        int iZzJ = zza.zzJ(parcel);
        String strZzo = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    account = (Account) zza.zza(parcel, iZzI, Account.CREATOR);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new AccountChangeEventsRequest(iZzg2, iZzg, strZzo, account);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AccountChangeEventsRequest[] newArray(int size) {
        return new AccountChangeEventsRequest[size];
    }
}
