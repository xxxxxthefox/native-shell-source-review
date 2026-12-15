package com.google.android.gms.nearby.connection;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppMetadataCreator implements Parcelable.Creator<AppMetadata> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(AppMetadata appMetadata, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, appMetadata.getAppIdentifiers(), false);
        zzb.zzc(parcel, 1000, appMetadata.getVersionCode());
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AppMetadata createFromParcel(Parcel parcel) {
        int iZzJ = zza.zzJ(parcel);
        int iZzg = 0;
        ArrayList arrayListZzc = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    arrayListZzc = zza.zzc(parcel, iZzI, AppIdentifier.CREATOR);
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
        return new AppMetadata(iZzg, arrayListZzc);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AppMetadata[] newArray(int size) {
        return new AppMetadata[size];
    }
}
