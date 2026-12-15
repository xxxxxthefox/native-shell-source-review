package com.google.android.gms.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzgp implements Parcelable.Creator<zzgo> {
    static void zza(zzgo zzgoVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzgoVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzgoVar.zzwm, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzgoVar.zzwn, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzgoVar.zzlV, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzgoVar.zzlM, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, (Parcelable) zzgoVar.applicationInfo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, (Parcelable) zzgoVar.zzwo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzgoVar.zzwp, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzgoVar.zzwq, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, zzgoVar.zzwr, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, (Parcelable) zzgoVar.zzlP, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzgoVar.zzws, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 13, zzgoVar.zzwt);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 14, zzgoVar.zzmf, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, zzgoVar.zzwu, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 17, (Parcelable) zzgoVar.zzww, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zzgoVar.zzwv);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 19, zzgoVar.zzwy);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 18, zzgoVar.zzwx);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 21, zzgoVar.zzwA, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 20, zzgoVar.zzwz);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 23, zzgoVar.zzwC);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 22, zzgoVar.zzwB);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 25, zzgoVar.zzwE);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 24, zzgoVar.zzwD, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 26, zzgoVar.zzwF, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public zzgo createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        Bundle bundleZzq = null;
        zzax zzaxVar = null;
        zzba zzbaVar = null;
        String strZzo = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        zzhy zzhyVar = null;
        Bundle bundleZzq2 = null;
        int iZzg2 = 0;
        ArrayList<String> arrayListZzC = null;
        Bundle bundleZzq3 = null;
        boolean zZzc = false;
        Messenger messenger = null;
        int iZzg3 = 0;
        int iZzg4 = 0;
        float fZzl = 0.0f;
        String strZzo5 = null;
        boolean zZzc2 = false;
        int iZzg5 = 0;
        String strZzo6 = null;
        long jZzi = 0;
        String strZzo7 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    bundleZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 3:
                    zzaxVar = (zzax) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzax.CREATOR);
                    break;
                case 4:
                    zzbaVar = (zzba) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzba.CREATOR);
                    break;
                case 5:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, PackageInfo.CREATOR);
                    break;
                case 8:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 11:
                    zzhyVar = (zzhy) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzhy.CREATOR);
                    break;
                case 12:
                    bundleZzq2 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 13:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 14:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 15:
                    bundleZzq3 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 16:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 17:
                    messenger = (Messenger) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Messenger.CREATOR);
                    break;
                case 18:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 19:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 20:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, iZzI);
                    break;
                case 21:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 22:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 23:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 24:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 25:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 26:
                    strZzo7 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzgo(iZzg, bundleZzq, zzaxVar, zzbaVar, strZzo, applicationInfo, packageInfo, strZzo2, strZzo3, strZzo4, zzhyVar, bundleZzq2, iZzg2, arrayListZzC, bundleZzq3, zZzc, messenger, iZzg3, iZzg4, fZzl, strZzo5, zZzc2, iZzg5, strZzo6, jZzi, strZzo7);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public zzgo[] newArray(int i) {
        return new zzgo[i];
    }
}
