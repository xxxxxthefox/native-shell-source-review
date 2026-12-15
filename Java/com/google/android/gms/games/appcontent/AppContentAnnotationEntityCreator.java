package com.google.android.gms.games.appcontent;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class AppContentAnnotationEntityCreator implements Parcelable.Creator<AppContentAnnotationEntity> {
    static void zza(AppContentAnnotationEntity appContentAnnotationEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, appContentAnnotationEntity.getDescription(), false);
        zzb.zzc(parcel, 1000, appContentAnnotationEntity.getVersionCode());
        zzb.zza(parcel, 2, (Parcelable) appContentAnnotationEntity.zzmO(), i, false);
        zzb.zza(parcel, 3, appContentAnnotationEntity.getTitle(), false);
        zzb.zza(parcel, 5, appContentAnnotationEntity.getId(), false);
        zzb.zza(parcel, 6, appContentAnnotationEntity.zzmR(), false);
        zzb.zza(parcel, 7, appContentAnnotationEntity.zzmM(), false);
        zzb.zzc(parcel, 8, appContentAnnotationEntity.zzmN());
        zzb.zzc(parcel, 9, appContentAnnotationEntity.zzmQ());
        zzb.zza(parcel, 10, appContentAnnotationEntity.zzmP(), false);
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcS, reason: merged with bridge method [inline-methods] */
    public AppContentAnnotationEntity createFromParcel(Parcel parcel) {
        int iZzg = 0;
        Bundle bundleZzq = null;
        int iZzJ = zza.zzJ(parcel);
        int iZzg2 = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        Uri uri = null;
        String strZzo5 = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    strZzo5 = zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    uri = (Uri) zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 3:
                    strZzo4 = zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 9:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                case 10:
                    bundleZzq = zza.zzq(parcel, iZzI);
                    break;
                case 1000:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new AppContentAnnotationEntity(iZzg3, strZzo5, uri, strZzo4, strZzo3, strZzo2, strZzo, iZzg2, iZzg, bundleZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzes, reason: merged with bridge method [inline-methods] */
    public AppContentAnnotationEntity[] newArray(int i) {
        return new AppContentAnnotationEntity[i];
    }
}
