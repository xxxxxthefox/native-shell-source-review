package com.google.android.gms.games.appcontent;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppContentSectionEntityCreator implements Parcelable.Creator<AppContentSectionEntity> {
    static void zza(AppContentSectionEntity appContentSectionEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, appContentSectionEntity.getActions(), false);
        zzb.zzc(parcel, 1000, appContentSectionEntity.getVersionCode());
        zzb.zzc(parcel, 3, appContentSectionEntity.zznd(), false);
        zzb.zza(parcel, 4, appContentSectionEntity.zzmJ(), false);
        zzb.zza(parcel, 5, appContentSectionEntity.getExtras(), false);
        zzb.zza(parcel, 6, appContentSectionEntity.zzmV(), false);
        zzb.zza(parcel, 7, appContentSectionEntity.getTitle(), false);
        zzb.zza(parcel, 8, appContentSectionEntity.getType(), false);
        zzb.zza(parcel, 9, appContentSectionEntity.getId(), false);
        zzb.zza(parcel, 10, appContentSectionEntity.zzne(), false);
        zzb.zzc(parcel, 14, appContentSectionEntity.zzmT(), false);
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcV, reason: merged with bridge method [inline-methods] */
    public AppContentSectionEntity createFromParcel(Parcel parcel) {
        ArrayList arrayListZzc = null;
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        Bundle bundleZzq = null;
        String strZzo6 = null;
        ArrayList arrayListZzc2 = null;
        ArrayList arrayListZzc3 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    arrayListZzc3 = zza.zzc(parcel, iZzI, AppContentActionEntity.CREATOR);
                    break;
                case 3:
                    arrayListZzc2 = zza.zzc(parcel, iZzI, AppContentCardEntity.CREATOR);
                    break;
                case 4:
                    strZzo6 = zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    bundleZzq = zza.zzq(parcel, iZzI);
                    break;
                case 6:
                    strZzo5 = zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo4 = zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 14:
                    arrayListZzc = zza.zzc(parcel, iZzI, AppContentAnnotationEntity.CREATOR);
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
        return new AppContentSectionEntity(iZzg, arrayListZzc3, arrayListZzc2, strZzo6, bundleZzq, strZzo5, strZzo4, strZzo3, strZzo2, strZzo, arrayListZzc);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzev, reason: merged with bridge method [inline-methods] */
    public AppContentSectionEntity[] newArray(int i) {
        return new AppContentSectionEntity[i];
    }
}
