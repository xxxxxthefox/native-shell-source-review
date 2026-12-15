package com.google.android.gms.games.quest;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class MilestoneEntityCreator implements Parcelable.Creator<MilestoneEntity> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(MilestoneEntity milestoneEntity, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zza(parcel, 1, milestoneEntity.getMilestoneId(), false);
        zzb.zzc(parcel, 1000, milestoneEntity.getVersionCode());
        zzb.zza(parcel, 2, milestoneEntity.getCurrentProgress());
        zzb.zza(parcel, 3, milestoneEntity.getTargetProgress());
        zzb.zza(parcel, 4, milestoneEntity.getCompletionRewardData(), false);
        zzb.zzc(parcel, 5, milestoneEntity.getState());
        zzb.zza(parcel, 6, milestoneEntity.getEventId(), false);
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public MilestoneEntity createFromParcel(Parcel parcel) {
        long jZzi = 0;
        int iZzg = 0;
        String strZzo = null;
        int iZzJ = zza.zzJ(parcel);
        byte[] bArrZzr = null;
        long jZzi2 = 0;
        String strZzo2 = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    jZzi2 = zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    bArrZzr = zza.zzr(parcel, iZzI);
                    break;
                case 5:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                case 6:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                case 1000:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new MilestoneEntity(iZzg2, strZzo2, jZzi2, jZzi, bArrZzr, iZzg, strZzo);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public MilestoneEntity[] newArray(int size) {
        return new MilestoneEntity[size];
    }
}
