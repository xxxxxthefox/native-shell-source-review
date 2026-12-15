package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class AccountChangeEventCreator implements Parcelable.Creator<AccountChangeEvent> {
    public static final int CONTENT_DESCRIPTION = 0;

    static void zza(AccountChangeEvent accountChangeEvent, Parcel parcel, int i) {
        int iZzK = zzb.zzK(parcel);
        zzb.zzc(parcel, 1, accountChangeEvent.zzHe);
        zzb.zza(parcel, 2, accountChangeEvent.zzHf);
        zzb.zza(parcel, 3, accountChangeEvent.zzHg, false);
        zzb.zzc(parcel, 4, accountChangeEvent.zzHh);
        zzb.zzc(parcel, 5, accountChangeEvent.zzHi);
        zzb.zza(parcel, 6, accountChangeEvent.zzHj, false);
        zzb.zzH(parcel, iZzK);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AccountChangeEvent createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzg = 0;
        int iZzJ = zza.zzJ(parcel);
        long jZzi = 0;
        int iZzg2 = 0;
        String strZzo2 = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = zza.zzI(parcel);
            switch (zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    jZzi = zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    iZzg = zza.zzg(parcel, iZzI);
                    break;
                case 6:
                    strZzo = zza.zzo(parcel, iZzI);
                    break;
                default:
                    zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new AccountChangeEvent(iZzg3, jZzi, strZzo2, iZzg2, iZzg, strZzo);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public AccountChangeEvent[] newArray(int size) {
        return new AccountChangeEvent[size];
    }
}
