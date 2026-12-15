package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.zzx;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class zzh extends Fragment implements DialogInterface.OnCancelListener, LoaderManager.LoaderCallbacks<ConnectionResult> {
    private boolean zzNu;
    private ConnectionResult zzNw;
    private int zzNv = -1;
    private final Handler zzNx = new Handler(Looper.getMainLooper());
    private final SparseArray<zzb> zzNy = new SparseArray<>();

    static class zza extends Loader<ConnectionResult> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private boolean zzNA;
        private ConnectionResult zzNB;
        public final GoogleApiClient zzNz;

        public zza(Context context, GoogleApiClient googleApiClient) {
            super(context);
            this.zzNz = googleApiClient;
        }

        private void zze(ConnectionResult connectionResult) {
            this.zzNB = connectionResult;
            if (!isStarted() || isAbandoned()) {
                return;
            }
            deliverResult(connectionResult);
        }

        @Override // android.support.v4.content.Loader
        public void dump(String prefix, FileDescriptor fd, PrintWriter writer, String[] args) {
            super.dump(prefix, fd, writer, args);
            this.zzNz.dump(prefix, fd, writer, args);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle connectionHint) {
            this.zzNA = false;
            zze(ConnectionResult.zzLr);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult result) {
            this.zzNA = true;
            zze(result);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
        }

        @Override // android.support.v4.content.Loader
        protected void onReset() {
            this.zzNB = null;
            this.zzNA = false;
            this.zzNz.unregisterConnectionCallbacks(this);
            this.zzNz.unregisterConnectionFailedListener(this);
            this.zzNz.disconnect();
        }

        @Override // android.support.v4.content.Loader
        protected void onStartLoading() {
            super.onStartLoading();
            this.zzNz.registerConnectionCallbacks(this);
            this.zzNz.registerConnectionFailedListener(this);
            if (this.zzNB != null) {
                deliverResult(this.zzNB);
            }
            if (this.zzNz.isConnected() || this.zzNz.isConnecting() || this.zzNA) {
                return;
            }
            this.zzNz.connect();
        }

        @Override // android.support.v4.content.Loader
        protected void onStopLoading() {
            this.zzNz.disconnect();
        }

        public boolean zzir() {
            return this.zzNA;
        }
    }

    private static class zzb {
        public final GoogleApiClient.OnConnectionFailedListener zzNC;
        public final GoogleApiClient zzNz;

        private zzb(GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.zzNz = googleApiClient;
            this.zzNC = onConnectionFailedListener;
        }
    }

    private class zzc implements Runnable {
        private final int zzND;
        private final ConnectionResult zzNE;

        public zzc(int i, ConnectionResult connectionResult) {
            this.zzND = i;
            this.zzNE = connectionResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.zzNE.hasResolution()) {
                try {
                    this.zzNE.startResolutionForResult(zzh.this.getActivity(), ((zzh.this.getActivity().getSupportFragmentManager().getFragments().indexOf(zzh.this) + 1) << 16) + 1);
                    return;
                } catch (IntentSender.SendIntentException e) {
                    zzh.this.zziq();
                    return;
                }
            }
            if (GooglePlayServicesUtil.isUserRecoverableError(this.zzNE.getErrorCode())) {
                GooglePlayServicesUtil.showErrorDialogFragment(this.zzNE.getErrorCode(), zzh.this.getActivity(), zzh.this, 2, zzh.this);
            } else {
                zzh.this.zzb(this.zzND, this.zzNE);
            }
        }
    }

    public static zzh zza(FragmentActivity fragmentActivity) {
        zzx.zzbd("Must be called from main thread of process");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        try {
            zzh zzhVar = (zzh) supportFragmentManager.findFragmentByTag("GmsSupportLifecycleFragment");
            if (zzhVar != null && !zzhVar.isRemoving()) {
                return zzhVar;
            }
            zzh zzhVar2 = new zzh();
            supportFragmentManager.beginTransaction().add(zzhVar2, "GmsSupportLifecycleFragment").commit();
            supportFragmentManager.executePendingTransactions();
            return zzhVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag GmsSupportLifecycleFragment is not a SupportLifecycleFragment", e);
        }
    }

    private void zza(int i, ConnectionResult connectionResult) {
        if (this.zzNu) {
            return;
        }
        this.zzNu = true;
        this.zzNv = i;
        this.zzNw = connectionResult;
        this.zzNx.post(new zzc(i, connectionResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(int i, ConnectionResult connectionResult) {
        Log.w("GmsSupportLifecycleFragment", "Unresolved error while connecting client. Stopping auto-manage.");
        zzb zzbVar = this.zzNy.get(i);
        if (zzbVar != null) {
            zzas(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzbVar.zzNC;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
        zziq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zziq() {
        this.zzNu = false;
        this.zzNv = -1;
        this.zzNw = null;
        LoaderManager loaderManager = getLoaderManager();
        for (int i = 0; i < this.zzNy.size(); i++) {
            int iKeyAt = this.zzNy.keyAt(i);
            zza zzaVarZzat = zzat(iKeyAt);
            if (zzaVarZzat != null && zzaVarZzat.zzir()) {
                loaderManager.destroyLoader(iKeyAt);
                loaderManager.initLoader(iKeyAt, null, this);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean z = true;
        switch (requestCode) {
            case 1:
                if (resultCode != -1) {
                    z = false;
                }
                break;
            case 2:
                if (GooglePlayServicesUtil.isGooglePlayServicesAvailable(getActivity()) != 0) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (z) {
            zziq();
        } else {
            zzb(this.zzNv, this.zzNw);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzNy.size()) {
                return;
            }
            int iKeyAt = this.zzNy.keyAt(i2);
            zza zzaVarZzat = zzat(iKeyAt);
            if (zzaVarZzat == null || this.zzNy.valueAt(i2).zzNz == zzaVarZzat.zzNz) {
                getLoaderManager().initLoader(iKeyAt, null, this);
            } else {
                getLoaderManager().restartLoader(iKeyAt, null, this);
            }
            i = i2 + 1;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        zzb(this.zzNv, this.zzNw);
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.zzNu = savedInstanceState.getBoolean("resolving_error", false);
            this.zzNv = savedInstanceState.getInt("failed_client_id", -1);
            if (this.zzNv >= 0) {
                this.zzNw = new ConnectionResult(savedInstanceState.getInt("failed_status"), (PendingIntent) savedInstanceState.getParcelable("failed_resolution"));
            }
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<ConnectionResult> onCreateLoader(int id, Bundle args) {
        return new zza(getActivity(), this.zzNy.get(id).zzNz);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<ConnectionResult> loader) {
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("resolving_error", this.zzNu);
        if (this.zzNv >= 0) {
            outState.putInt("failed_client_id", this.zzNv);
            outState.putInt("failed_status", this.zzNw.getErrorCode());
            outState.putParcelable("failed_resolution", this.zzNw.getResolution());
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.zzNu) {
            return;
        }
        for (int i = 0; i < this.zzNy.size(); i++) {
            getLoaderManager().initLoader(this.zzNy.keyAt(i), null, this);
        }
    }

    public void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzx.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        zzx.zza(this.zzNy.indexOfKey(i) < 0, "Already managing a GoogleApiClient with id " + i);
        this.zzNy.put(i, new zzb(googleApiClient, onConnectionFailedListener));
        if (getActivity() != null) {
            LoaderManager.enableDebugLogging(false);
            getLoaderManager().initLoader(i, null, this);
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onLoadFinished(Loader<ConnectionResult> loader, ConnectionResult connectionResult) {
        if (connectionResult.isSuccess()) {
            return;
        }
        zza(loader.getId(), connectionResult);
    }

    public GoogleApiClient zzar(int i) {
        zza zzaVarZzat;
        if (getActivity() == null || (zzaVarZzat = zzat(i)) == null) {
            return null;
        }
        return zzaVarZzat.zzNz;
    }

    public void zzas(int i) {
        this.zzNy.remove(i);
        getLoaderManager().destroyLoader(i);
    }

    zza zzat(int i) {
        try {
            return (zza) getLoaderManager().getLoader(i);
        } catch (ClassCastException e) {
            throw new IllegalStateException("Unknown loader in SupportLifecycleFragment", e);
        }
    }
}
