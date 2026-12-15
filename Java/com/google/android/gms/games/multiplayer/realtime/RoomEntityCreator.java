package com.google.android.gms.games.multiplayer.realtime;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.multiplayer.ParticipantEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RoomEntityCreator implements Parcelable.Creator<RoomEntity> {
    static void zza(RoomEntity roomEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, roomEntity.getRoomId(), false);
        zzb.zzc(parcel, 1000, roomEntity.getVersionCode());
        zzb.zza(parcel, 2, roomEntity.getCreatorId(), false);
        zzb.zza(parcel, 3, roomEntity.getCreationTimestamp());
        zzb.zzc(parcel, 4, roomEntity.getStatus());
        zzb.zza(parcel, 5, roomEntity.getDescription(), false);
        zzb.zzc(parcel, 6, roomEntity.getVariant());
        zzb.zza(parcel, 7, roomEntity.getAutoMatchCriteria(), false);
        zzb.zzc(parcel, 8, roomEntity.getParticipants(), false);
        zzb.zzc(parcel, 9, roomEntity.getAutoMatchWaitEstimateSeconds());
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdh */
    public RoomEntity createFromParcel(Parcel parcel) {
        int iZzg = 0;
        ArrayList arrayListZzc = null;
        int iZzJ = zza.zzJ(parcel);
        long jZzi = 0;
        Bundle bundleZzq = null;
        int iZzg2 = 0;
        String strZzo = null;
        int iZzg3 = 0;
        String strZzo2 = null;
        String strZzo3 = null;
        int iZzg4 = 0;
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
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 7:
                    bundleZzq = zza.zzq(parcel, iZzI);
                    break;
                case 8:
                    arrayListZzc = zza.zzc(parcel, iZzI, ParticipantEntity.CREATOR);
                    break;
                case 9:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                case 1000:
                    iZzg4 = zza.zzg(parcel, iZzI);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new RoomEntity(iZzg4, strZzo3, strZzo2, jZzi, iZzg3, strZzo, iZzg2, bundleZzq, arrayListZzc, iZzg);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeY, reason: merged with bridge method [inline-methods] */
    public RoomEntity[] newArray(int i) {
        return new RoomEntity[i];
    }
}
