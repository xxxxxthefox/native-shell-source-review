package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzmh;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzk<T extends IInterface> implements Api.zza, zzl.zza {
    public static final String[] zzPR = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;
    private final Account zzFN;
    private final List<String> zzMM;
    private final Looper zzMc;
    private final zzl zzMu;
    private final com.google.android.gms.common.internal.zzf zzPG;
    private final zzm zzPH;
    private zzs zzPI;
    private boolean zzPJ;
    private GoogleApiClient.zza zzPK;
    private T zzPL;
    private final ArrayList<zzk<T>.zzc<?>> zzPM;
    private zzk<T>.zze zzPN;
    private int zzPO;
    boolean zzPP;
    private final int zzPQ;
    private final Object zznh;

    private abstract class zza extends zzk<T>.zzc<Boolean> {
        public final int statusCode;
        public final Bundle zzPS;

        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.zzPS = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.internal.zzk.zzc
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public void zzi(Boolean bool) {
            if (bool == null) {
                zzk.this.zza(1, (IInterface) null);
                return;
            }
            switch (this.statusCode) {
                case 0:
                    if (zzje()) {
                        return;
                    }
                    if (zzk.this.zzPN != null) {
                        zzk.this.zzPH.zzb(zzk.this.zzcF(), zzk.this.zzPN, zzk.this.zziZ());
                        zzk.this.zzPN = null;
                    }
                    zzk.this.zza(1, (IInterface) null);
                    zzf(new ConnectionResult(8, null));
                    return;
                case 10:
                    zzk.this.zza(1, (IInterface) null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                default:
                    PendingIntent pendingIntent = this.zzPS != null ? (PendingIntent) this.zzPS.getParcelable("pendingIntent") : null;
                    if (zzk.this.zzPN != null) {
                        zzk.this.zzPH.zzb(zzk.this.zzcF(), zzk.this.zzPN, zzk.this.zziZ());
                        zzk.this.zzPN = null;
                    }
                    zzk.this.zza(1, (IInterface) null);
                    zzf(new ConnectionResult(this.statusCode, pendingIntent));
                    return;
            }
        }

        protected void zzf(ConnectionResult connectionResult) {
            zzk.this.zzMu.zzg(connectionResult);
        }

        protected abstract boolean zzje();

        @Override // com.google.android.gms.common.internal.zzk.zzc
        protected void zzjf() {
        }
    }

    final class zzb extends Handler {
        public zzb(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if ((msg.what == 1 || msg.what == 5 || msg.what == 6) && !zzk.this.isConnecting()) {
                zzc zzcVar = (zzc) msg.obj;
                zzcVar.zzjf();
                zzcVar.unregister();
                return;
            }
            if (msg.what == 3) {
                zzk.this.zzMu.zzg(new ConnectionResult(((Integer) msg.obj).intValue(), null));
                return;
            }
            if (msg.what == 4) {
                zzk.this.zza(4, (IInterface) null);
                zzk.this.zzMu.zzaJ(((Integer) msg.obj).intValue());
                zzk.this.zza(4, 1, (IInterface) null);
            } else if (msg.what == 2 && !zzk.this.isConnected()) {
                zzc zzcVar2 = (zzc) msg.obj;
                zzcVar2.zzjf();
                zzcVar2.unregister();
            } else if (msg.what == 2 || msg.what == 1 || msg.what == 5 || msg.what == 6) {
                ((zzc) msg.obj).zzjg();
            } else {
                Log.wtf("GmsClient", "Don't know how to handle this message.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract class zzc<TListener> {
        private TListener mListener;
        private boolean zzPU = false;

        public zzc(TListener tlistener) {
            this.mListener = tlistener;
        }

        public void unregister() {
            zzjh();
            synchronized (zzk.this.zzPM) {
                zzk.this.zzPM.remove(this);
            }
        }

        protected abstract void zzi(TListener tlistener);

        protected abstract void zzjf();

        public void zzjg() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.mListener;
                if (this.zzPU) {
                    Log.w("GmsClient", "Callback proxy " + this + " being reused. This is not safe.");
                }
            }
            if (tlistener != null) {
                try {
                    zzi(tlistener);
                } catch (RuntimeException e) {
                    zzjf();
                    throw e;
                }
            } else {
                zzjf();
            }
            synchronized (this) {
                this.zzPU = true;
            }
            unregister();
        }

        public void zzjh() {
            synchronized (this) {
                this.mListener = null;
            }
        }
    }

    public static final class zzd extends zzr.zza {
        private zzk zzPV;

        public zzd(zzk zzkVar) {
            this.zzPV = zzkVar;
        }

        private void zzji() {
            this.zzPV = null;
        }

        @Override // com.google.android.gms.common.internal.zzr
        public void zzb(int i, IBinder iBinder, Bundle bundle) {
            zzx.zzb(this.zzPV, "onPostInitComplete can be called only once per call to getRemoteService");
            this.zzPV.zza(i, iBinder, bundle);
            zzji();
        }

        @Override // com.google.android.gms.common.internal.zzr
        public void zzc(int i, Bundle bundle) {
            zzx.zzb(this.zzPV, "onAccountValidationComplete can be called only once per call to validateAccount");
            this.zzPV.zzb(i, bundle);
            zzji();
        }
    }

    public final class zze implements ServiceConnection {
        public zze() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName component, IBinder binder) {
            zzx.zzb(binder, "Expecting a valid IBinder");
            zzk.this.zzPI = zzs.zza.zzU(binder);
            zzk.this.mHandler.sendMessage(zzk.this.mHandler.obtainMessage(6, new zzg()));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName component) {
            zzk.this.mHandler.sendMessage(zzk.this.mHandler.obtainMessage(4, 1));
        }
    }

    protected final class zzf extends zzk<T>.zza {
        public final IBinder zzPW;

        public zzf(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.zzPW = iBinder;
        }

        @Override // com.google.android.gms.common.internal.zzk.zza
        protected boolean zzje() {
            IInterface iInterfaceZzp;
            try {
                if (!zzk.this.zzcG().equals(this.zzPW.getInterfaceDescriptor()) || (iInterfaceZzp = zzk.this.zzp(this.zzPW)) == null || !zzk.this.zza(2, 3, iInterfaceZzp)) {
                    return false;
                }
                zzk.this.zzMu.zzfe();
                GooglePlayServicesUtil.zzL(zzk.this.mContext);
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    protected final class zzg extends zzk<T>.zza {
        public zzg() {
            super(0, null);
        }

        @Override // com.google.android.gms.common.internal.zzk.zza
        protected boolean zzje() {
            if (zzk.this.zzPJ) {
                zzx.zza(zzk.this.zzPK != null, "mConnectionProgressReportCallbacks should not be null if mReportProgress");
                zzk.this.zzPK.zzia();
            } else {
                zzk.this.zzb((zzq) null);
            }
            return true;
        }
    }

    protected final class zzh extends zzk<T>.zza {
        public zzh(int i, Bundle bundle) {
            super(i, bundle);
        }

        @Override // com.google.android.gms.common.internal.zzk.zza
        protected boolean zzje() {
            zzx.zza(zzk.this.zzPJ && zzk.this.zzPK != null, "PostValidationCallback should not happen when mReportProgress is false ormConnectionProgressReportCallbacks is null");
            zzk.this.zzPK.zzib();
            return true;
        }
    }

    @Deprecated
    protected zzk(Context context, Looper looper, int i, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zznh = new Object();
        this.zzPJ = false;
        this.zzPM = new ArrayList<>();
        this.zzPO = 1;
        this.zzPP = false;
        this.mContext = (Context) zzx.zzl(context);
        this.zzMc = (Looper) zzx.zzb(looper, "Looper must not be null");
        this.zzPH = zzm.zzP(context);
        this.zzMu = new zzl(looper, this);
        this.mHandler = new zzb(looper);
        this.zzPQ = i;
        this.zzFN = null;
        this.zzMM = null;
        this.zzPG = new GoogleApiClient.Builder(context).zzhY();
        registerConnectionCallbacks((GoogleApiClient.ConnectionCallbacks) zzx.zzl(connectionCallbacks));
        registerConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) zzx.zzl(onConnectionFailedListener));
    }

    protected zzk(Context context, Looper looper, int i, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, com.google.android.gms.common.internal.zzf zzfVar) {
        this(context, looper, zzm.zzP(context), i, zzfVar, connectionCallbacks, onConnectionFailedListener);
    }

    protected zzk(Context context, Looper looper, zzm zzmVar, int i, com.google.android.gms.common.internal.zzf zzfVar) {
        this.zznh = new Object();
        this.zzPJ = false;
        this.zzPM = new ArrayList<>();
        this.zzPO = 1;
        this.zzPP = false;
        this.mContext = (Context) zzx.zzb(context, "Context must not be null");
        this.zzMc = (Looper) zzx.zzb(looper, "Looper must not be null");
        this.zzPH = (zzm) zzx.zzb(zzmVar, "Supervisor must not be null");
        this.zzMu = new zzl(looper, this);
        this.mHandler = new zzb(looper);
        this.zzPQ = i;
        this.zzPG = (com.google.android.gms.common.internal.zzf) zzx.zzl(zzfVar);
        this.zzFN = zzfVar.getAccount();
        this.zzMM = zzh(zzfVar.zziP());
    }

    protected zzk(Context context, Looper looper, zzm zzmVar, int i, com.google.android.gms.common.internal.zzf zzfVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, zzmVar, i, zzfVar);
        registerConnectionCallbacks((GoogleApiClient.ConnectionCallbacks) zzx.zzl(connectionCallbacks));
        registerConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) zzx.zzl(onConnectionFailedListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(int i, T t) {
        zzx.zzO((i == 3) == (t != null));
        synchronized (this.zznh) {
            this.zzPO = i;
            this.zzPL = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(int i, int i2, T t) {
        boolean z;
        synchronized (this.zznh) {
            if (this.zzPO != i) {
                z = false;
            } else {
                zza(i2, t);
                z = true;
            }
        }
        return z;
    }

    private List<String> zzh(List<String> list) {
        List<String> listZzf = zzf(list);
        if (listZzf == null || listZzf == list) {
            return listZzf;
        }
        Iterator<String> it = listZzf.iterator();
        while (it.hasNext()) {
            if (!list.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return listZzf;
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void connect() {
        this.zzPP = true;
        zza(2, (IInterface) null);
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(this.mContext);
        if (iIsGooglePlayServicesAvailable != 0) {
            zza(1, (IInterface) null);
            this.mHandler.sendMessage(this.mHandler.obtainMessage(3, Integer.valueOf(iIsGooglePlayServicesAvailable)));
            return;
        }
        if (this.zzPN != null) {
            Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + zzcF());
            this.zzPH.zzb(zzcF(), this.zzPN, zziZ());
        }
        this.zzPN = new zze();
        if (this.zzPH.zza(zzcF(), this.zzPN, zziZ())) {
            return;
        }
        Log.e("GmsClient", "unable to connect to service: " + zzcF());
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, 9));
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void disconnect() {
        this.zzPP = false;
        synchronized (this.zzPM) {
            int size = this.zzPM.size();
            for (int i = 0; i < size; i++) {
                this.zzPM.get(i).zzjh();
            }
            this.zzPM.clear();
        }
        zza(1, (IInterface) null);
        if (this.zzPN != null) {
            this.zzPH.zzb(zzcF(), this.zzPN, zziZ());
            this.zzPN = null;
        }
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void dump(String prefix, FileDescriptor fd, PrintWriter writer, String[] args) {
        int i;
        T t;
        writer.append((CharSequence) prefix).println("GmsClient:");
        String str = prefix + "  ";
        writer.append((CharSequence) str).append("mStartServiceAction=").println(zzcF());
        synchronized (this.zznh) {
            i = this.zzPO;
            t = this.zzPL;
        }
        writer.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                writer.print("DISCONNECTED");
                break;
            case 2:
                writer.print("CONNECTING");
                break;
            case 3:
                writer.print("CONNECTED");
                break;
            case 4:
                writer.print("DISCONNECTING");
                break;
            default:
                writer.print("UNKNOWN");
                break;
        }
        writer.append(" mService=");
        if (t == null) {
            writer.println("null");
        } else {
            writer.append((CharSequence) zzcG()).append("@").println(Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzMc;
    }

    @Override // com.google.android.gms.common.api.Api.zza, com.google.android.gms.common.internal.zzl.zza
    public boolean isConnected() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzPO == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzPO == 2;
        }
        return z;
    }

    public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks listener) {
        this.zzMu.registerConnectionCallbacks(listener);
    }

    public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener listener) {
        this.zzMu.registerConnectionFailedListener(listener);
    }

    protected void zza(int i, IBinder iBinder, Bundle bundle) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, new zzf(i, iBinder, bundle)));
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void zza(GoogleApiClient.zza zzaVar) {
        this.zzPK = (GoogleApiClient.zza) zzx.zzb(zzaVar, "Must provide a non-null ConnectionStatusReportCallbacks");
        this.zzPJ = true;
    }

    @Deprecated
    public final void zza(zzk<T>.zzc<?> zzcVar) {
        synchronized (this.zzPM) {
            this.zzPM.add(zzcVar);
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, zzcVar));
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void zza(zzq zzqVar) {
        try {
            this.zzPI.zza(new zzd(this), new zzae(zzqVar, this.zzMM == null ? null : zzmh.zzi(this.zzMM), this.mContext.getPackageName(), zzjc()));
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "service died");
            zzaI(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "Remote exception occurred", e2);
        }
    }

    public void zzaI(int i) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, Integer.valueOf(i)));
    }

    protected void zzb(int i, Bundle bundle) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, new zzh(i, bundle)));
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public void zzb(zzq zzqVar) {
        try {
            zzi zziVarZzi = new zzi(this.zzPQ).zzbg(this.mContext.getPackageName()).zzi(zzhq());
            if (this.zzMM != null) {
                zziVarZzi.zza(zzmh.zzi(this.zzMM));
            }
            if (zzhc()) {
                zziVarZzi.zzb(zziN()).zzd(zzqVar);
            } else if (zzjd()) {
                zziVarZzi.zzb(this.zzFN);
            }
            this.zzPI.zza(new zzd(this), zziVarZzi);
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "service died");
            zzaI(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "Remote exception occurred", e2);
        }
    }

    protected abstract String zzcF();

    protected abstract String zzcG();

    protected List<String> zzf(List<String> list) {
        return list;
    }

    protected final void zzfc() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @Override // com.google.android.gms.common.api.Api.zza
    public boolean zzhc() {
        return false;
    }

    @Override // com.google.android.gms.common.internal.zzl.zza
    public Bundle zzhp() {
        return null;
    }

    protected Bundle zzhq() {
        return new Bundle();
    }

    public final Account zziN() {
        return this.zzFN != null ? this.zzFN : new Account("<<default account>>", GoogleAuthUtil.GOOGLE_ACCOUNT_TYPE);
    }

    public final List<String> zziP() {
        return this.zzMM;
    }

    protected String zziZ() {
        return this.zzPG.zziS();
    }

    @Override // com.google.android.gms.common.internal.zzl.zza
    public boolean zzin() {
        return this.zzPP;
    }

    protected final com.google.android.gms.common.internal.zzf zzja() {
        return this.zzPG;
    }

    public final T zzjb() throws DeadObjectException {
        T t;
        synchronized (this.zznh) {
            if (this.zzPO == 4) {
                throw new DeadObjectException();
            }
            zzfc();
            zzx.zza(this.zzPL != null, "Client is connected but service is null");
            t = this.zzPL;
        }
        return t;
    }

    protected Bundle zzjc() {
        return null;
    }

    public boolean zzjd() {
        return false;
    }

    protected abstract T zzp(IBinder iBinder);
}
