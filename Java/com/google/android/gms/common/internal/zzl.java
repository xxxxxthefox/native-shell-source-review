package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zzl implements Handler.Callback {
    private final Handler mHandler;
    private final zza zzPX;
    private final ArrayList<GoogleApiClient.ConnectionCallbacks> zzPY = new ArrayList<>();
    final ArrayList<GoogleApiClient.ConnectionCallbacks> zzPZ = new ArrayList<>();
    private boolean zzQa = false;
    private final ArrayList<GoogleApiClient.OnConnectionFailedListener> zzQb = new ArrayList<>();

    public interface zza {
        boolean isConnected();

        Bundle zzhp();

        boolean zzin();
    }

    public zzl(Looper looper, zza zzaVar) {
        this.zzPX = zzaVar;
        this.mHandler = new Handler(looper, this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 1) {
            Log.wtf("GmsClientEvents", "Don't know how to handle this message.");
            return false;
        }
        GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) msg.obj;
        synchronized (this.zzPY) {
            if (this.zzPX.zzin() && this.zzPX.isConnected() && this.zzPY.contains(connectionCallbacks)) {
                connectionCallbacks.onConnected(this.zzPX.zzhp());
            }
        }
        return true;
    }

    public boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks listener) {
        boolean zContains;
        zzx.zzl(listener);
        synchronized (this.zzPY) {
            zContains = this.zzPY.contains(listener);
        }
        return zContains;
    }

    public boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener listener) {
        boolean zContains;
        zzx.zzl(listener);
        synchronized (this.zzQb) {
            zContains = this.zzQb.contains(listener);
        }
        return zContains;
    }

    public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks listener) {
        zzx.zzl(listener);
        synchronized (this.zzPY) {
            if (this.zzPY.contains(listener)) {
                Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + listener + " is already registered");
            } else {
                this.zzPY.add(listener);
            }
        }
        if (this.zzPX.isConnected()) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(1, listener));
        }
    }

    public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener listener) {
        zzx.zzl(listener);
        synchronized (this.zzQb) {
            if (this.zzQb.contains(listener)) {
                Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + listener + " is already registered");
            } else {
                this.zzQb.add(listener);
            }
        }
    }

    public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks listener) {
        zzx.zzl(listener);
        synchronized (this.zzPY) {
            if (!this.zzPY.remove(listener)) {
                Log.w("GmsClientEvents", "unregisterConnectionCallbacks(): listener " + listener + " not found");
            } else if (this.zzQa) {
                this.zzPZ.add(listener);
            }
        }
    }

    public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener listener) {
        zzx.zzl(listener);
        synchronized (this.zzQb) {
            if (!this.zzQb.remove(listener)) {
                Log.w("GmsClientEvents", "unregisterConnectionFailedListener(): listener " + listener + " not found");
            }
        }
    }

    public void zzaJ(int i) {
        this.mHandler.removeMessages(1);
        synchronized (this.zzPY) {
            this.zzQa = true;
            for (GoogleApiClient.ConnectionCallbacks connectionCallbacks : new ArrayList(this.zzPY)) {
                if (!this.zzPX.zzin()) {
                    break;
                } else if (this.zzPY.contains(connectionCallbacks)) {
                    connectionCallbacks.onConnectionSuspended(i);
                }
            }
            this.zzPZ.clear();
            this.zzQa = false;
        }
    }

    protected void zzfe() {
        synchronized (this.zzPY) {
            zzj(this.zzPX.zzhp());
        }
    }

    public void zzg(ConnectionResult connectionResult) {
        this.mHandler.removeMessages(1);
        synchronized (this.zzQb) {
            for (GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener : new ArrayList(this.zzQb)) {
                if (!this.zzPX.zzin()) {
                    return;
                }
                if (this.zzQb.contains(onConnectionFailedListener)) {
                    onConnectionFailedListener.onConnectionFailed(connectionResult);
                }
            }
        }
    }

    public void zzj(Bundle bundle) {
        synchronized (this.zzPY) {
            zzx.zzN(!this.zzQa);
            this.mHandler.removeMessages(1);
            this.zzQa = true;
            zzx.zzN(this.zzPZ.size() == 0);
            for (GoogleApiClient.ConnectionCallbacks connectionCallbacks : new ArrayList(this.zzPY)) {
                if (!this.zzPX.zzin() || !this.zzPX.isConnected()) {
                    break;
                } else if (!this.zzPZ.contains(connectionCallbacks)) {
                    connectionCallbacks.onConnected(bundle);
                }
            }
            this.zzPZ.clear();
            this.zzQa = false;
        }
    }
}
