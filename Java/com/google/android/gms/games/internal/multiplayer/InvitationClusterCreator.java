package com.google.android.gms.games.internal.multiplayer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.games.multiplayer.InvitationEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InvitationClusterCreator implements Parcelable.Creator<ZInvitationCluster> {
    static void zza(ZInvitationCluster zInvitationCluster, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, zInvitationCluster.zzoz(), false);
        zzb.zzc(parcel, 1000, zInvitationCluster.getVersionCode());
        zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdb, reason: merged with bridge method [inline-methods] */
    public ZInvitationCluster createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        ArrayList arrayListZzc = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    arrayListZzc = zza.zzc(parcel, iZzI, InvitationEntity.CREATOR);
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
        return new ZInvitationCluster(iZzg, arrayListZzc);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeQ, reason: merged with bridge method [inline-methods] */
    public ZInvitationCluster[] newArray(int i) {
        return new ZInvitationCluster[i];
    }
}
