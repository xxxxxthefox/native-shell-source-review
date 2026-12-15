package com.google.android.gms.games.internal.game;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedGameEntityCreator implements Parcelable.Creator<ExtendedGameEntity> {
    static void zza(ExtendedGameEntity extendedGameEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, (Parcelable) extendedGameEntity.getGame(), i, false);
        zzb.zzc(parcel, 1000, extendedGameEntity.getVersionCode());
        zzb.zzc(parcel, 2, extendedGameEntity.zzoi());
        zzb.zza(parcel, 3, extendedGameEntity.zzoj());
        zzb.zzc(parcel, 4, extendedGameEntity.zzok());
        zzb.zza(parcel, 5, extendedGameEntity.zzol());
        zzb.zza(parcel, 6, extendedGameEntity.zzom());
        zzb.zza(parcel, 7, extendedGameEntity.zzon(), false);
        zzb.zza(parcel, 8, extendedGameEntity.zzoo());
        zzb.zza(parcel, 9, extendedGameEntity.zzop(), false);
        zzb.zzc(parcel, 10, extendedGameEntity.zzoh(), false);
        zzb.zza(parcel, 11, (Parcelable) extendedGameEntity.zzoq(), i, false);
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcZ */
    public ExtendedGameEntity createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        GameEntity gameEntity = null;
        int iZzg2 = 0;
        boolean zZzc = false;
        int iZzg3 = 0;
        long jZzi = 0;
        long jZzi2 = 0;
        String strZzo = null;
        long jZzi3 = 0;
        String strZzo2 = null;
        ArrayList arrayListZzc = null;
        SnapshotMetadataEntity snapshotMetadataEntity = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    gameEntity = (GameEntity) zza.zza(parcel, iZzI, GameEntity.CREATOR);
                    break;
                case 2:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    zZzc = zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 6:
                    jZzi2 = zza.zzi(parcel, iZzI);
                    break;
                case 7:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    jZzi3 = zza.zzi(parcel, iZzI);
                    break;
                case 9:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    arrayListZzc = zza.zzc(parcel, iZzI, GameBadgeEntity.CREATOR);
                    break;
                case 11:
                    snapshotMetadataEntity = (SnapshotMetadataEntity) zza.zza(parcel, iZzI, SnapshotMetadataEntity.CREATOR);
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
        return new ExtendedGameEntity(iZzg, gameEntity, iZzg2, zZzc, iZzg3, jZzi, jZzi2, strZzo, jZzi3, strZzo2, arrayListZzc, snapshotMetadataEntity);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeL, reason: merged with bridge method [inline-methods] */
    public ExtendedGameEntity[] newArray(int i) {
        return new ExtendedGameEntity[i];
    }
}
