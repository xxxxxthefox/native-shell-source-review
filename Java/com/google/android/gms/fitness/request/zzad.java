package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzad implements Parcelable.Creator<zzac> {
    static void zza(zzac zzacVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzacVar.getDataSource(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzacVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzacVar.getDataType(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzacVar.zzmg(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzacVar.zzabq);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, zzacVar.zzabr);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzacVar.zzlI());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzacVar.zzmd());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, (Parcelable) zzacVar.zzmb(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzacVar.zzmc());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 10, zzacVar.getAccuracyMode());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 11, zzacVar.zzme(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzacVar.zzmf());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zzacVar.zzlQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zzacVar.getPackageName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcq, reason: merged with bridge method [inline-methods] */
    public zzac createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        DataSource dataSource = null;
        DataType dataType = null;
        IBinder iBinderZzp = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        long jZzi = 0;
        long jZzi2 = 0;
        PendingIntent pendingIntent = null;
        long jZzi3 = 0;
        int iZzg4 = 0;
        ArrayList arrayListZzc = null;
        long jZzi4 = 0;
        IBinder iBinderZzp2 = null;
        String strZzo = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    dataSource = (DataSource) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataSource.CREATOR);
                    break;
                case 2:
                    dataType = (DataType) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataType.CREATOR);
                    break;
                case 3:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 6:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 7:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 8:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, PendingIntent.CREATOR);
                    break;
                case 9:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 10:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 11:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, LocationRequest.CREATOR);
                    break;
                case 12:
                    jZzi4 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 13:
                    iBinderZzp2 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 14:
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
        return new zzac(iZzg, dataSource, dataType, iBinderZzp, iZzg2, iZzg3, jZzi, jZzi2, pendingIntent, jZzi3, iZzg4, arrayListZzc, jZzi4, iBinderZzp2, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdO, reason: merged with bridge method [inline-methods] */
    public zzac[] newArray(int i) {
        return new zzac[i];
    }
}
