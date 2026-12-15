package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.PlaceFilter;
import com.google.android.gms.location.places.PlaceReport;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface zzpu extends IInterface {

    public static abstract class zza extends Binder implements zzpu {

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzpu$zza$zza, reason: collision with other inner class name */
        private static class C0119zza implements zzpu {
            private IBinder zzle;

            C0119zza(IBinder iBinder) {
                this.zzle = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzle;
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        parcelObtain.writeInt(1);
                        pendingIntent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzle.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(zzqo zzqoVar, String str, String str2, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzqoVar != null) {
                        parcelObtain.writeInt(1);
                        zzqoVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(AddPlaceRequest addPlaceRequest, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (addPlaceRequest != null) {
                        parcelObtain.writeInt(1);
                        addPlaceRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(PlaceReport placeReport, zzqh zzqhVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (placeReport != null) {
                        parcelObtain.writeInt(1);
                        placeReport.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzle.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(com.google.android.gms.location.places.zzc zzcVar, zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzcVar != null) {
                        parcelObtain.writeInt(1);
                        zzcVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        parcelObtain.writeInt(1);
                        pendingIntent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzle.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(com.google.android.gms.location.places.zzf zzfVar, zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzfVar != null) {
                        parcelObtain.writeInt(1);
                        zzfVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        parcelObtain.writeInt(1);
                        pendingIntent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzle.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(com.google.android.gms.location.places.zzj zzjVar, LatLngBounds latLngBounds, List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzjVar != null) {
                        parcelObtain.writeInt(1);
                        zzjVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (latLngBounds != null) {
                        parcelObtain.writeInt(1);
                        latLngBounds.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStringList(list);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(LatLng latLng, PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (latLng != null) {
                        parcelObtain.writeInt(1);
                        latLng.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (placeFilter != null) {
                        parcelObtain.writeInt(1);
                        placeFilter.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(LatLngBounds latLngBounds, int i, String str, PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (latLngBounds != null) {
                        parcelObtain.writeInt(1);
                        latLngBounds.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (placeFilter != null) {
                        parcelObtain.writeInt(1);
                        placeFilter.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(String str, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    parcelObtain.writeString(str);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(String str, LatLngBounds latLngBounds, AutocompleteFilter autocompleteFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    parcelObtain.writeString(str);
                    if (latLngBounds != null) {
                        parcelObtain.writeInt(1);
                        latLngBounds.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (autocompleteFilter != null) {
                        parcelObtain.writeInt(1);
                        autocompleteFilter.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zza(List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    parcelObtain.writeStringList(list);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zzb(zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        parcelObtain.writeInt(1);
                        pendingIntent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzle.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zzb(PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    if (placeFilter != null) {
                        parcelObtain.writeInt(1);
                        placeFilter.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zzb(String str, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    parcelObtain.writeString(str);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzpu
            public void zzb(List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    parcelObtain.writeStringList(list);
                    if (zzqhVar != null) {
                        parcelObtain.writeInt(1);
                        zzqhVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(zzpvVar != null ? zzpvVar.asBinder() : null);
                    this.zzle.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static zzpu zzbo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zzpu)) ? new C0119zza(iBinder) : (zzpu) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 2:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? LatLngBounds.CREATOR.createFromParcel(data) : null, data.readInt(), data.readString(), data.readInt() != 0 ? PlaceFilter.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 3:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readString(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 4:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? LatLng.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? PlaceFilter.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 5:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zzb(data.readInt() != 0 ? PlaceFilter.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 6:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zzb(data.readString(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 7:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.createStringArrayList(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 8:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? com.google.android.gms.location.places.zzj.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? LatLngBounds.CREATOR.createFromParcel(data) : null, data.createStringArrayList(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 9:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? com.google.android.gms.location.places.zzf.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(data) : null);
                    return true;
                case 10:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(data) : null);
                    return true;
                case 11:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? com.google.android.gms.location.places.zzc.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(data) : null);
                    return true;
                case 12:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zzb(data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(data) : null);
                    return true;
                case 13:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readString(), data.readInt() != 0 ? LatLngBounds.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? AutocompleteFilter.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 14:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? AddPlaceRequest.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 15:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? PlaceReport.CREATOR.createFromParcel(data) : null, data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null);
                    return true;
                case 16:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zza(data.readInt() != 0 ? zzqo.CREATOR.createFromParcel(data) : null, data.readString(), data.readString(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 17:
                    data.enforceInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    zzb(data.createStringArrayList(), data.readInt() != 0 ? zzqh.CREATOR.createFromParcel(data) : null, zzpv.zza.zzbp(data.readStrongBinder()));
                    return true;
                case 1598968902:
                    reply.writeString("com.google.android.gms.location.places.internal.IGooglePlacesService");
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void zza(zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException;

    void zza(zzqo zzqoVar, String str, String str2, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(AddPlaceRequest addPlaceRequest, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(PlaceReport placeReport, zzqh zzqhVar) throws RemoteException;

    void zza(com.google.android.gms.location.places.zzc zzcVar, zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException;

    void zza(com.google.android.gms.location.places.zzf zzfVar, zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException;

    void zza(com.google.android.gms.location.places.zzj zzjVar, LatLngBounds latLngBounds, List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(LatLng latLng, PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(LatLngBounds latLngBounds, int i, String str, PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(String str, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(String str, LatLngBounds latLngBounds, AutocompleteFilter autocompleteFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zza(List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zzb(zzqh zzqhVar, PendingIntent pendingIntent) throws RemoteException;

    void zzb(PlaceFilter placeFilter, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zzb(String str, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;

    void zzb(List<String> list, zzqh zzqhVar, zzpv zzpvVar) throws RemoteException;
}
