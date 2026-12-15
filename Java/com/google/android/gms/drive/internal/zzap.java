package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes.dex */
public class zzap implements Parcelable.Creator<OnContentsResponse> {
    static void zza(OnContentsResponse onContentsResponse, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, onContentsResponse.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) onContentsResponse.zzTO, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, onContentsResponse.zzUP);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaC, reason: merged with bridge method [inline-methods] */
    public OnContentsResponse createFromParcel(Parcel parcel) {
        boolean zZzc;
        Contents contents;
        int iZzg;
        boolean z = false;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        Contents contents2 = null;
        int i = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    boolean z2 = z;
                    contents = contents2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    zZzc = z2;
                    break;
                case 2:
                    Contents contents3 = (Contents) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Contents.CREATOR);
                    iZzg = i;
                    zZzc = z;
                    contents = contents3;
                    break;
                case 3:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    contents = contents2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    zZzc = z;
                    contents = contents2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            contents2 = contents;
            z = zZzc;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new OnContentsResponse(i, contents2, z);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbV, reason: merged with bridge method [inline-methods] */
    public OnContentsResponse[] newArray(int i) {
        return new OnContentsResponse[i];
    }
}
