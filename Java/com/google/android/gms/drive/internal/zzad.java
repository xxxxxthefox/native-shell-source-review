package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.ChangeSequenceNumber;
import com.google.android.gms.drive.DriveSpace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzad implements Parcelable.Creator<GetChangesRequest> {
    static void zza(GetChangesRequest getChangesRequest, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, getChangesRequest.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) getChangesRequest.zzUv, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, getChangesRequest.zzUw);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, getChangesRequest.zzUx, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaw, reason: merged with bridge method [inline-methods] */
    public GetChangesRequest createFromParcel(Parcel parcel) {
        ArrayList arrayListZzc;
        int iZzg;
        ChangeSequenceNumber changeSequenceNumber;
        int iZzg2;
        ArrayList arrayList = null;
        int i = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        ChangeSequenceNumber changeSequenceNumber2 = null;
        int i2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    ArrayList arrayList2 = arrayList;
                    iZzg = i;
                    changeSequenceNumber = changeSequenceNumber2;
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    arrayListZzc = arrayList2;
                    break;
                case 2:
                    iZzg2 = i2;
                    int i3 = i;
                    changeSequenceNumber = (ChangeSequenceNumber) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, ChangeSequenceNumber.CREATOR);
                    arrayListZzc = arrayList;
                    iZzg = i3;
                    break;
                case 3:
                    changeSequenceNumber = changeSequenceNumber2;
                    iZzg2 = i2;
                    ArrayList arrayList3 = arrayList;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    arrayListZzc = arrayList3;
                    break;
                case 4:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, DriveSpace.CREATOR);
                    iZzg = i;
                    changeSequenceNumber = changeSequenceNumber2;
                    iZzg2 = i2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    arrayListZzc = arrayList;
                    iZzg = i;
                    changeSequenceNumber = changeSequenceNumber2;
                    iZzg2 = i2;
                    break;
            }
            i2 = iZzg2;
            changeSequenceNumber2 = changeSequenceNumber;
            i = iZzg;
            arrayList = arrayListZzc;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new GetChangesRequest(i2, changeSequenceNumber2, i, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbP, reason: merged with bridge method [inline-methods] */
    public GetChangesRequest[] newArray(int i) {
        return new GetChangesRequest[i];
    }
}
