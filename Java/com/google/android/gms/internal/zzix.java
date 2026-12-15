package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzix implements Parcelable.Creator<zziv.zzb> {
    static void zza(zziv.zzb zzbVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzbVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzbVar.zzGc, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzbVar.zzGd, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzbVar.zzGe, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzU, reason: merged with bridge method [inline-methods] */
    public zziv.zzb[] newArray(int i) {
        return new zziv.zzb[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public zziv.zzb createFromParcel(Parcel parcel) {
        String[] strArrZzA;
        ArrayList arrayListZzc;
        Status status;
        int iZzg;
        String[] strArr = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        ArrayList arrayList = null;
        Status status2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = i;
                    ArrayList arrayList2 = arrayList;
                    status = (Status) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Status.CREATOR);
                    strArrZzA = strArr;
                    arrayListZzc = arrayList2;
                    break;
                case 2:
                    status = status2;
                    iZzg = i;
                    String[] strArr2 = strArr;
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zzjb.CREATOR);
                    strArrZzA = strArr2;
                    break;
                case 3:
                    strArrZzA = com.google.android.gms.common.internal.safeparcel.zza.zzA(parcel, iZzI);
                    arrayListZzc = arrayList;
                    status = status2;
                    iZzg = i;
                    break;
                case 1000:
                    String[] strArr3 = strArr;
                    arrayListZzc = arrayList;
                    status = status2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    strArrZzA = strArr3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    strArrZzA = strArr;
                    arrayListZzc = arrayList;
                    status = status2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            status2 = status;
            arrayList = arrayListZzc;
            strArr = strArrZzA;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zziv.zzb(i, status2, arrayList, strArr);
    }
}
