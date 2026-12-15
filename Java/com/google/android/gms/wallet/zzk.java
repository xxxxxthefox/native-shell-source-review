package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzls;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzk implements Parcelable.Creator<LoyaltyWalletObject> {
    static void zza(LoyaltyWalletObject loyaltyWalletObject, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, loyaltyWalletObject.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, loyaltyWalletObject.zzfl, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, loyaltyWalletObject.zzaDx, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, loyaltyWalletObject.zzaDy, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, loyaltyWalletObject.zzaDz, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, loyaltyWalletObject.zzapd, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, loyaltyWalletObject.zzaDA, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, loyaltyWalletObject.zzaDB, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, loyaltyWalletObject.zzaDC, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, loyaltyWalletObject.zzaDD, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, loyaltyWalletObject.zzaDE, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 12, loyaltyWalletObject.state);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 13, loyaltyWalletObject.zzaDF, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, (Parcelable) loyaltyWalletObject.zzaDG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 15, loyaltyWalletObject.zzaDH, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 17, loyaltyWalletObject.zzaDJ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, loyaltyWalletObject.zzaDI, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 19, loyaltyWalletObject.zzaDL);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 18, loyaltyWalletObject.zzaDK, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 21, loyaltyWalletObject.zzaDN, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 20, loyaltyWalletObject.zzaDM, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 23, (Parcelable) loyaltyWalletObject.zzaDP, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 22, loyaltyWalletObject.zzaDO, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeX, reason: merged with bridge method [inline-methods] */
    public LoyaltyWalletObject createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        String strZzo6 = null;
        String strZzo7 = null;
        String strZzo8 = null;
        String strZzo9 = null;
        String strZzo10 = null;
        int iZzg2 = 0;
        ArrayList arrayListZzkb = zzls.zzkb();
        com.google.android.gms.wallet.wobs.zzl zzlVar = null;
        ArrayList arrayListZzkb2 = zzls.zzkb();
        String strZzo11 = null;
        String strZzo12 = null;
        ArrayList arrayListZzkb3 = zzls.zzkb();
        boolean zZzc = false;
        ArrayList arrayListZzkb4 = zzls.zzkb();
        ArrayList arrayListZzkb5 = zzls.zzkb();
        ArrayList arrayListZzkb6 = zzls.zzkb();
        com.google.android.gms.wallet.wobs.zzf zzfVar = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    strZzo7 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    strZzo8 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    strZzo9 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 11:
                    strZzo10 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 12:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 13:
                    arrayListZzkb = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, com.google.android.gms.wallet.wobs.zzp.CREATOR);
                    break;
                case 14:
                    zzlVar = (com.google.android.gms.wallet.wobs.zzl) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, com.google.android.gms.wallet.wobs.zzl.CREATOR);
                    break;
                case 15:
                    arrayListZzkb2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, LatLng.CREATOR);
                    break;
                case 16:
                    strZzo11 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 17:
                    strZzo12 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 18:
                    arrayListZzkb3 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, com.google.android.gms.wallet.wobs.zzd.CREATOR);
                    break;
                case 19:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 20:
                    arrayListZzkb4 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, com.google.android.gms.wallet.wobs.zzn.CREATOR);
                    break;
                case 21:
                    arrayListZzkb5 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, com.google.android.gms.wallet.wobs.zzj.CREATOR);
                    break;
                case 22:
                    arrayListZzkb6 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, com.google.android.gms.wallet.wobs.zzn.CREATOR);
                    break;
                case 23:
                    zzfVar = (com.google.android.gms.wallet.wobs.zzf) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, com.google.android.gms.wallet.wobs.zzf.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new LoyaltyWalletObject(iZzg, strZzo, strZzo2, strZzo3, strZzo4, strZzo5, strZzo6, strZzo7, strZzo8, strZzo9, strZzo10, iZzg2, arrayListZzkb, zzlVar, arrayListZzkb2, strZzo11, strZzo12, arrayListZzkb3, zZzc, arrayListZzkb4, arrayListZzkb5, arrayListZzkb6, zzfVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhu, reason: merged with bridge method [inline-methods] */
    public LoyaltyWalletObject[] newArray(int i) {
        return new LoyaltyWalletObject[i];
    }
}
