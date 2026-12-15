package com.google.android.gms.games.quest;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.GameEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class QuestEntityCreator implements Parcelable.Creator<QuestEntity> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(QuestEntity questEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, (Parcelable) questEntity.getGame(), i, false);
        zzb.zza(parcel, 2, questEntity.getQuestId(), false);
        zzb.zza(parcel, 3, questEntity.getAcceptedTimestamp());
        zzb.zza(parcel, 4, (Parcelable) questEntity.getBannerImageUri(), i, false);
        zzb.zza(parcel, 5, questEntity.getBannerImageUrl(), false);
        zzb.zza(parcel, 6, questEntity.getDescription(), false);
        zzb.zza(parcel, 7, questEntity.getEndTimestamp());
        zzb.zza(parcel, 8, questEntity.getLastUpdatedTimestamp());
        zzb.zza(parcel, 9, (Parcelable) questEntity.getIconImageUri(), i, false);
        zzb.zza(parcel, 10, questEntity.getIconImageUrl(), false);
        zzb.zza(parcel, 12, questEntity.getName(), false);
        zzb.zza(parcel, 13, questEntity.zzpa());
        zzb.zza(parcel, 14, questEntity.getStartTimestamp());
        zzb.zzc(parcel, 15, questEntity.getState());
        zzb.zzc(parcel, 17, questEntity.zzoZ(), false);
        zzb.zzc(parcel, 16, questEntity.getType());
        zzb.zzc(parcel, 1000, questEntity.getVersionCode());
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public QuestEntity createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        GameEntity gameEntity = null;
        String strZzo = null;
        long jZzi = 0;
        Uri uri = null;
        String strZzo2 = null;
        String strZzo3 = null;
        long jZzi2 = 0;
        long jZzi3 = 0;
        Uri uri2 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        long jZzi4 = 0;
        long jZzi5 = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        ArrayList arrayListZzc = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    gameEntity = (GameEntity) zza.zza(parcel, iZzI, GameEntity.CREATOR);
                    break;
                case 2:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    uri = (Uri) zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 5:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    jZzi2 = zza.zzi(parcel, iZzI);
                    break;
                case 8:
                    jZzi3 = zza.zzi(parcel, iZzI);
                    break;
                case 9:
                    uri2 = (Uri) zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 10:
                    strZzo4 = zza.zzo(parcel, iZzI);
                    break;
                case 12:
                    strZzo5 = zza.zzo(parcel, iZzI);
                    break;
                case 13:
                    jZzi4 = zza.zzi(parcel, iZzI);
                    break;
                case 14:
                    jZzi5 = zza.zzi(parcel, iZzI);
                    break;
                case 15:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 16:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                case 17:
                    arrayListZzc = zza.zzc(parcel, iZzI, MilestoneEntity.CREATOR);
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
        return new QuestEntity(iZzg, gameEntity, strZzo, jZzi, uri, strZzo2, strZzo3, jZzi2, jZzi3, uri2, strZzo4, strZzo5, jZzi4, jZzi5, iZzg2, iZzg3, arrayListZzc);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public QuestEntity[] newArray(int size) {
        return new QuestEntity[size];
    }
}
