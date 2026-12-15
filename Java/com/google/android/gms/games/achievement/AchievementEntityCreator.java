package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.PlayerEntity;

/* JADX INFO: loaded from: classes.dex */
public class AchievementEntityCreator implements Parcelable.Creator<AchievementEntity> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(AchievementEntity achievementEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, achievementEntity.getAchievementId(), false);
        zzb.zzc(parcel, 2, achievementEntity.getType());
        zzb.zza(parcel, 3, achievementEntity.getName(), false);
        zzb.zza(parcel, 4, achievementEntity.getDescription(), false);
        zzb.zza(parcel, 5, (Parcelable) achievementEntity.getUnlockedImageUri(), i, false);
        zzb.zza(parcel, 6, achievementEntity.getUnlockedImageUrl(), false);
        zzb.zza(parcel, 7, (Parcelable) achievementEntity.getRevealedImageUri(), i, false);
        zzb.zza(parcel, 8, achievementEntity.getRevealedImageUrl(), false);
        zzb.zzc(parcel, 9, achievementEntity.getTotalSteps());
        zzb.zza(parcel, 10, achievementEntity.getFormattedTotalSteps(), false);
        zzb.zza(parcel, 11, (Parcelable) achievementEntity.getPlayer(), i, false);
        zzb.zzc(parcel, 12, achievementEntity.getState());
        zzb.zzc(parcel, 13, achievementEntity.getCurrentSteps());
        zzb.zza(parcel, 14, achievementEntity.getFormattedCurrentSteps(), false);
        zzb.zza(parcel, 15, achievementEntity.getLastUpdatedTimestamp());
        zzb.zza(parcel, 16, achievementEntity.getXpValue());
        zzb.zzc(parcel, 1000, achievementEntity.getVersionCode());
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AchievementEntity createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        int iZzg2 = 0;
        String strZzo2 = null;
        String strZzo3 = null;
        Uri uri = null;
        String strZzo4 = null;
        Uri uri2 = null;
        String strZzo5 = null;
        int iZzg3 = 0;
        String strZzo6 = null;
        PlayerEntity playerEntity = null;
        int iZzg4 = 0;
        int iZzg5 = 0;
        String strZzo7 = null;
        long jZzi = 0;
        long jZzi2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo3 = zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    uri = (Uri) zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 6:
                    strZzo4 = zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    uri2 = (Uri) zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 8:
                    strZzo5 = zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                case 10:
                    strZzo6 = zza.zzo(parcel, iZzI);
                    break;
                case 11:
                    playerEntity = (PlayerEntity) zza.zza(parcel, iZzI, PlayerEntity.CREATOR);
                    break;
                case 12:
                    iZzg4 = zza.zzg(parcel, iZzI);
                    break;
                case 13:
                    iZzg5 = zza.zzg(parcel, iZzI);
                    break;
                case 14:
                    strZzo7 = zza.zzo(parcel, iZzI);
                    break;
                case 15:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 16:
                    jZzi2 = zza.zzi(parcel, iZzI);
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
        return new AchievementEntity(iZzg, strZzo, iZzg2, strZzo2, strZzo3, uri, strZzo4, uri2, strZzo5, iZzg3, strZzo6, playerEntity, iZzg4, iZzg5, strZzo7, jZzi, jZzi2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AchievementEntity[] newArray(int size) {
        return new AchievementEntity[size];
    }
}
