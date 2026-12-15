package com.google.android.gms.games.request;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.PlayerEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GameRequestEntityCreator implements Parcelable.Creator<GameRequestEntity> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(GameRequestEntity gameRequestEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, (Parcelable) gameRequestEntity.getGame(), i, false);
        zzb.zzc(parcel, 1000, gameRequestEntity.getVersionCode());
        zzb.zza(parcel, 2, (Parcelable) gameRequestEntity.getSender(), i, false);
        zzb.zza(parcel, 3, gameRequestEntity.getData(), false);
        zzb.zza(parcel, 4, gameRequestEntity.getRequestId(), false);
        zzb.zzc(parcel, 5, gameRequestEntity.getRecipients(), false);
        zzb.zzc(parcel, 7, gameRequestEntity.getType());
        zzb.zza(parcel, 9, gameRequestEntity.getCreationTimestamp());
        zzb.zza(parcel, 10, gameRequestEntity.getExpirationTimestamp());
        zzb.zza(parcel, 11, gameRequestEntity.zzpb(), false);
        zzb.zzc(parcel, 12, gameRequestEntity.getStatus());
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public GameRequestEntity createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        GameEntity gameEntity = null;
        PlayerEntity playerEntity = null;
        byte[] bArrZzr = null;
        String strZzo = null;
        ArrayList arrayListZzc = null;
        int iZzg2 = 0;
        long jZzi = 0;
        long jZzi2 = 0;
        Bundle bundleZzq = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    gameEntity = (GameEntity) zza.zza(parcel, iZzI, GameEntity.CREATOR);
                    break;
                case 2:
                    playerEntity = (PlayerEntity) zza.zza(parcel, iZzI, PlayerEntity.CREATOR);
                    break;
                case 3:
                    bArrZzr = zza.zzr(parcel, iZzI);
                    break;
                case 4:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    arrayListZzc = zza.zzc(parcel, iZzI, PlayerEntity.CREATOR);
                    break;
                case 7:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 9:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 10:
                    jZzi2 = zza.zzi(parcel, iZzI);
                    break;
                case 11:
                    bundleZzq = zza.zzq(parcel, iZzI);
                    break;
                case 12:
                    iZzg3 = zza.zzg(parcel, iZzI);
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
        return new GameRequestEntity(iZzg, gameEntity, playerEntity, bArrZzr, strZzo, arrayListZzc, iZzg2, jZzi, jZzi2, bundleZzq, iZzg3);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public GameRequestEntity[] newArray(int size) {
        return new GameRequestEntity[size];
    }
}
