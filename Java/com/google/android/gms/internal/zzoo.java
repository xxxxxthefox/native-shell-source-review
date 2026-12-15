package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fitness.service.FitnessSensorServiceRequest;

/* JADX INFO: loaded from: classes.dex */
public interface zzoo extends IInterface {

    public static abstract class zza extends Binder implements zzoo {
        public zza() {
            attachInterface(this, "com.google.android.gms.fitness.internal.service.IFitnessSensorService");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.google.android.gms.fitness.internal.service.IFitnessSensorService");
                    zza(parcel.readInt() != 0 ? zzok.CREATOR.createFromParcel(parcel) : null, zznh.zza.zzaE(parcel.readStrongBinder()));
                    return true;
                case 2:
                    parcel.enforceInterface("com.google.android.gms.fitness.internal.service.IFitnessSensorService");
                    zza(parcel.readInt() != 0 ? FitnessSensorServiceRequest.CREATOR.createFromParcel(parcel) : null, zznv.zza.zzaS(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.fitness.internal.service.IFitnessSensorService");
                    zza(parcel.readInt() != 0 ? zzom.CREATOR.createFromParcel(parcel) : null, zznv.zza.zzaS(parcel.readStrongBinder()));
                    return true;
                case 1598968902:
                    parcel2.writeString("com.google.android.gms.fitness.internal.service.IFitnessSensorService");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void zza(FitnessSensorServiceRequest fitnessSensorServiceRequest, zznv zznvVar) throws RemoteException;

    void zza(zzok zzokVar, zznh zznhVar) throws RemoteException;

    void zza(zzom zzomVar, zznv zznvVar) throws RemoteException;
}
