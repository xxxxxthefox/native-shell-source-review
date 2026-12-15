package com.google.android.gms.games.appcontent;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppContentActionEntityCreator implements Parcelable.Creator<AppContentActionEntity> {
    static void zza(AppContentActionEntity appContentActionEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, appContentActionEntity.zzmI(), false);
        zzb.zzc(parcel, 1000, appContentActionEntity.getVersionCode());
        zzb.zza(parcel, 2, appContentActionEntity.zzmJ(), false);
        zzb.zza(parcel, 3, appContentActionEntity.getExtras(), false);
        zzb.zza(parcel, 6, appContentActionEntity.getType(), false);
        zzb.zza(parcel, 7, appContentActionEntity.getId(), false);
        zzb.zza(parcel, 8, (Parcelable) appContentActionEntity.zzmH(), i, false);
        zzb.zza(parcel, 9, appContentActionEntity.zzmK(), false);
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcR, reason: merged with bridge method [inline-methods] */
    public AppContentActionEntity createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        AppContentAnnotationEntity appContentAnnotationEntity = null;
        String strZzo2 = null;
        String strZzo3 = null;
        Bundle bundleZzq = null;
        String strZzo4 = null;
        ArrayList arrayListZzc = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    arrayListZzc = zza.zzc(parcel, iZzI, AppContentConditionEntity.CREATOR);
                    break;
                case 2:
                    strZzo4 = zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    bundleZzq = zza.zzq(parcel, iZzI);
                    break;
                case 6:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    appContentAnnotationEntity = (AppContentAnnotationEntity) zza.zza(parcel, iZzI, AppContentAnnotationEntity.CREATOR);
                    break;
                case 9:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 1000:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new AppContentActionEntity(iZzg, arrayListZzc, strZzo4, bundleZzq, strZzo3, strZzo2, appContentAnnotationEntity, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzer, reason: merged with bridge method [inline-methods] */
    public AppContentActionEntity[] newArray(int i) {
        return new AppContentActionEntity[i];
    }
}
