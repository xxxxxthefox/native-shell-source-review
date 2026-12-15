package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;

/* JADX INFO: loaded from: classes.dex */
public class zzay implements Parcelable.Creator<zzax> {
    static void zza(zzax zzaxVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzaxVar.getDataType(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzaxVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzaxVar.getDataSource(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzaxVar.zzlQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzaxVar.getPackageName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcC, reason: merged with bridge method [inline-methods] */
    public zzax createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        IBinder iBinderZzp = null;
        DataSource dataSource = null;
        DataType dataType = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    dataType = (DataType) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataType.CREATOR);
                    break;
                case 2:
                    dataSource = (DataSource) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataSource.CREATOR);
                    break;
                case 3:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 4:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 1000:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzax(iZzg, dataType, dataSource, iBinderZzp, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeb, reason: merged with bridge method [inline-methods] */
    public zzax[] newArray(int i) {
        return new zzax[i];
    }
}
