package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface zzco extends IInterface {

    public static abstract class zza extends Binder implements zzco {
        public zza() {
            attachInterface(this, "com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    zzl(data.readInt());
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    recordImpression();
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    String strZzcw = zzcw();
                    reply.writeNoException();
                    reply.writeString(strZzcw);
                    return true;
                case 4:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    com.google.android.gms.dynamic.zzd zzdVarZzcx = zzcx();
                    reply.writeNoException();
                    reply.writeStrongBinder(zzdVarZzcx != null ? zzdVarZzcx.asBinder() : null);
                    return true;
                case 5:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    String body = getBody();
                    reply.writeNoException();
                    reply.writeString(body);
                    return true;
                case 6:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    com.google.android.gms.dynamic.zzd zzdVarZzcy = zzcy();
                    reply.writeNoException();
                    reply.writeStrongBinder(zzdVarZzcy != null ? zzdVarZzcy.asBinder() : null);
                    return true;
                case 7:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    String strZzcz = zzcz();
                    reply.writeNoException();
                    reply.writeString(strZzcz);
                    return true;
                case 8:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    double dZzcA = zzcA();
                    reply.writeNoException();
                    reply.writeDouble(dZzcA);
                    return true;
                case 9:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    String strZzcB = zzcB();
                    reply.writeNoException();
                    reply.writeString(strZzcB);
                    return true;
                case 10:
                    data.enforceInterface("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    String strZzcC = zzcC();
                    reply.writeNoException();
                    reply.writeString(strZzcC);
                    return true;
                case 1598968902:
                    reply.writeString("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    String getBody() throws RemoteException;

    void recordImpression() throws RemoteException;

    double zzcA() throws RemoteException;

    String zzcB() throws RemoteException;

    String zzcC() throws RemoteException;

    String zzcw() throws RemoteException;

    com.google.android.gms.dynamic.zzd zzcx() throws RemoteException;

    com.google.android.gms.dynamic.zzd zzcy() throws RemoteException;

    String zzcz() throws RemoteException;

    void zzl(int i) throws RemoteException;
}
