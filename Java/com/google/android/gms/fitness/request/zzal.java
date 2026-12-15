package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.Session;

/* JADX INFO: loaded from: classes.dex */
public class zzal implements Parcelable.Creator<zzak> {
    static void zza(zzak zzakVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzakVar.getSession(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzakVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzakVar.zzlQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzakVar.getPackageName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcv, reason: merged with bridge method [inline-methods] */
    public zzak createFromParcel(Parcel parcel) {
        String strZzo;
        IBinder iBinderZzp;
        Session session;
        int iZzg;
        String str = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        IBinder iBinder = null;
        Session session2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = i;
                    IBinder iBinder2 = iBinder;
                    session = (Session) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Session.CREATOR);
                    strZzo = str;
                    iBinderZzp = iBinder2;
                    break;
                case 2:
                    session = session2;
                    iZzg = i;
                    String str2 = str;
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    strZzo = str2;
                    break;
                case 3:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    iBinderZzp = iBinder;
                    session = session2;
                    iZzg = i;
                    break;
                case 1000:
                    String str3 = str;
                    iBinderZzp = iBinder;
                    session = session2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    strZzo = str3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    strZzo = str;
                    iBinderZzp = iBinder;
                    session = session2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            session2 = session;
            iBinder = iBinderZzp;
            str = strZzo;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzak(i, session2, iBinder, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdU, reason: merged with bridge method [inline-methods] */
    public zzak[] newArray(int i) {
        return new zzak[i];
    }
}
