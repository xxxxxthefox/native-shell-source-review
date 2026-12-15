package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.DataType;

/* JADX INFO: loaded from: classes.dex */
public class zzx implements Parcelable.Creator<zzw> {
    static void zza(zzw zzwVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzwVar.getDataType(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzwVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzwVar.zzlQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzwVar.getPackageName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcn, reason: merged with bridge method [inline-methods] */
    public zzw createFromParcel(Parcel parcel) {
        String strZzo;
        IBinder iBinderZzp;
        DataType dataType;
        int iZzg;
        String str = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        IBinder iBinder = null;
        DataType dataType2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = i;
                    IBinder iBinder2 = iBinder;
                    dataType = (DataType) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataType.CREATOR);
                    strZzo = str;
                    iBinderZzp = iBinder2;
                    break;
                case 2:
                    dataType = dataType2;
                    iZzg = i;
                    String str2 = str;
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    strZzo = str2;
                    break;
                case 3:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    iBinderZzp = iBinder;
                    dataType = dataType2;
                    iZzg = i;
                    break;
                case 1000:
                    String str3 = str;
                    iBinderZzp = iBinder;
                    dataType = dataType2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    strZzo = str3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    strZzo = str;
                    iBinderZzp = iBinder;
                    dataType = dataType2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            dataType2 = dataType;
            iBinder = iBinderZzp;
            str = strZzo;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzw(i, dataType2, iBinder, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdL, reason: merged with bridge method [inline-methods] */
    public zzw[] newArray(int i) {
        return new zzw[i];
    }
}
