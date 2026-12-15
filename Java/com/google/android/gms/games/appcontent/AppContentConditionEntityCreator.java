package com.google.android.gms.games.appcontent;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class AppContentConditionEntityCreator implements Parcelable.Creator<AppContentConditionEntity> {
    static void zza(AppContentConditionEntity appContentConditionEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, appContentConditionEntity.zzmY(), false);
        zzb.zzc(parcel, 1000, appContentConditionEntity.getVersionCode());
        zzb.zza(parcel, 2, appContentConditionEntity.zzmZ(), false);
        zzb.zza(parcel, 3, appContentConditionEntity.zzna(), false);
        zzb.zza(parcel, 4, appContentConditionEntity.zznb(), false);
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcU, reason: merged with bridge method [inline-methods] */
    public AppContentConditionEntity createFromParcel(Parcel parcel) {
        Bundle bundleZzq = null;
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    bundleZzq = zza.zzq(parcel, iZzI);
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
        return new AppContentConditionEntity(iZzg, strZzo3, strZzo2, strZzo, bundleZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeu, reason: merged with bridge method [inline-methods] */
    public AppContentConditionEntity[] newArray(int i) {
        return new AppContentConditionEntity[i];
    }
}
