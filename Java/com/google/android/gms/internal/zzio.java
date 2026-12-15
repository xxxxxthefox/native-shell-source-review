package com.google.android.gms.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzio implements Parcelable.Creator<zzin> {
    static void zza(zzin zzinVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable[]) zzinVar.zzFH, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzinVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzinVar.zzFI, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzinVar.zzFJ);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzinVar.account, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzP, reason: merged with bridge method [inline-methods] */
    public zzin[] newArray(int i) {
        return new zzin[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public zzin createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        Account account = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        String strZzo = null;
        zzir[] zzirVarArr = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    zzirVarArr = (zzir[]) com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI, zzir.CREATOR);
                    break;
                case 2:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Account.CREATOR);
                    break;
                case 1000:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzin(iZzg, zzirVarArr, strZzo, zZzc, account);
    }
}
