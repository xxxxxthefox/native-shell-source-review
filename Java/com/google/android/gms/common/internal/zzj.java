package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public class zzj implements Parcelable.Creator<zzi> {
    static void zza(zzi zziVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zziVar.version);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zziVar.zzPz);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, zziVar.zzPA);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zziVar.zzPB, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zziVar.zzPC, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, (Parcelable[]) zziVar.zzPD, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zziVar.zzPE, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, (Parcelable) zziVar.zzPF, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzE, reason: merged with bridge method [inline-methods] */
    public zzi createFromParcel(Parcel parcel) {
        int iZzg = 0;
        Account account = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        Bundle bundleZzq = null;
        Scope[] scopeArr = null;
        IBinder iBinderZzp = null;
        String strZzo = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 6:
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI, Scope.CREATOR);
                    break;
                case 7:
                    bundleZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 8:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Account.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzi(iZzg3, iZzg2, iZzg, strZzo, iBinderZzp, scopeArr, bundleZzq, account);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaH, reason: merged with bridge method [inline-methods] */
    public zzi[] newArray(int i) {
        return new zzi[i];
    }
}
