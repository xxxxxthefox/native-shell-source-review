package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public class zza implements Parcelable.Creator<GoogleMapOptions> {
    static void zza(GoogleMapOptions googleMapOptions, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, googleMapOptions.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, googleMapOptions.zzqh());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, googleMapOptions.zzqi());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, googleMapOptions.getMapType());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, (Parcelable) googleMapOptions.getCamera(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, googleMapOptions.zzqj());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, googleMapOptions.zzqk());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, googleMapOptions.zzql());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, googleMapOptions.zzqm());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, googleMapOptions.zzqn());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, googleMapOptions.zzqo());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, googleMapOptions.zzqp());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, googleMapOptions.zzqq());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdP, reason: merged with bridge method [inline-methods] */
    public GoogleMapOptions createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        byte bZze = 0;
        byte bZze2 = 0;
        int iZzg2 = 0;
        CameraPosition cameraPosition = null;
        byte bZze3 = 0;
        byte bZze4 = 0;
        byte bZze5 = 0;
        byte bZze6 = 0;
        byte bZze7 = 0;
        byte bZze8 = 0;
        byte bZze9 = 0;
        byte bZze10 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    bZze = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 3:
                    bZze2 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, CameraPosition.CREATOR);
                    break;
                case 6:
                    bZze3 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 7:
                    bZze4 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 8:
                    bZze5 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 9:
                    bZze6 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 10:
                    bZze7 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 11:
                    bZze8 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 12:
                    bZze9 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 13:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 14:
                    bZze10 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new GoogleMapOptions(iZzg, bZze, bZze2, iZzg2, cameraPosition, bZze3, bZze4, bZze5, bZze6, bZze7, bZze8, bZze9, bZze10);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfS, reason: merged with bridge method [inline-methods] */
    public GoogleMapOptions[] newArray(int i) {
        return new GoogleMapOptions[i];
    }
}
