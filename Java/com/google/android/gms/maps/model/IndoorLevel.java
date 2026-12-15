package com.google.android.gms.maps.model;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class IndoorLevel {
    private final com.google.android.gms.maps.model.internal.zzk zzarn;

    public IndoorLevel(com.google.android.gms.maps.model.internal.zzk delegate) {
        this.zzarn = (com.google.android.gms.maps.model.internal.zzk) com.google.android.gms.common.internal.zzx.zzl(delegate);
    }

    public void activate() {
        try {
            this.zzarn.activate();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof IndoorLevel)) {
            return false;
        }
        try {
            return this.zzarn.zza(((IndoorLevel) other).zzarn);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public String getName() {
        try {
            return this.zzarn.getName();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public String getShortName() {
        try {
            return this.zzarn.getShortName();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int hashCode() {
        try {
            return this.zzarn.hashCodeRemote();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
