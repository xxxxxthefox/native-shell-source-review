package com.google.android.gms.common.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.zzx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractPendingResult<R extends Result> implements PendingResult<R> {
    protected final CallbackHandler<R> mHandler;
    private ResultCallback<R> zzLM;
    private volatile R zzLN;
    private volatile boolean zzLO;
    private boolean zzLP;
    private boolean zzLQ;
    private ICancelToken zzLR;
    private final Object zzLK = new Object();
    private final CountDownLatch zzmx = new CountDownLatch(1);
    private final ArrayList<PendingResult.BatchCallback> zzLL = new ArrayList<>();

    public static class CallbackHandler<R extends Result> extends Handler {
        public static final int CALLBACK_ON_COMPLETE = 1;
        public static final int CALLBACK_ON_TIMEOUT = 2;

        public CallbackHandler() {
            this(Looper.getMainLooper());
        }

        public CallbackHandler(Looper looper) {
            super(looper);
        }

        protected void deliverResultCallback(ResultCallback<R> callback, R result) {
            try {
                callback.onResult(result);
            } catch (RuntimeException e) {
                AbstractPendingResult.zzb(result);
                throw e;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    Pair pair = (Pair) msg.obj;
                    deliverResultCallback((ResultCallback) pair.first, (Result) pair.second);
                    break;
                case 2:
                    ((AbstractPendingResult) msg.obj).zzhS();
                    break;
                default:
                    Log.wtf("AbstractPendingResult", "Don't know how to handle this message.");
                    break;
            }
        }

        public void removeTimeoutMessages() {
            removeMessages(2);
        }

        public void sendResultCallback(ResultCallback<R> callback, R result) {
            sendMessage(obtainMessage(1, new Pair(callback, result)));
        }

        public void sendTimeoutResultCallback(AbstractPendingResult<R> pendingResult, long millis) {
            sendMessageDelayed(obtainMessage(2, pendingResult), millis);
        }
    }

    protected AbstractPendingResult(Looper looper) {
        this.mHandler = new CallbackHandler<>(looper);
    }

    protected AbstractPendingResult(CallbackHandler<R> callbackHandler) {
        this.mHandler = callbackHandler;
    }

    private void zza(R r) {
        this.zzLN = r;
        this.zzLR = null;
        this.zzmx.countDown();
        Status status = this.zzLN.getStatus();
        if (this.zzLM != null) {
            this.mHandler.removeTimeoutMessages();
            if (!this.zzLP) {
                this.mHandler.sendResultCallback(this.zzLM, zzhQ());
            }
        }
        Iterator<PendingResult.BatchCallback> it = this.zzLL.iterator();
        while (it.hasNext()) {
            it.next().zzl(status);
        }
        this.zzLL.clear();
    }

    static void zzb(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                Log.w("AbstractPendingResult", "Unable to release " + result, e);
            }
        }
    }

    private R zzhQ() {
        R r;
        synchronized (this.zzLK) {
            zzx.zza(this.zzLO ? false : true, "Result has already been consumed.");
            zzx.zza(isReady(), "Result is not ready.");
            r = this.zzLN;
            this.zzLN = null;
            this.zzLM = null;
            this.zzLO = true;
        }
        onResultConsumed();
        return r;
    }

    private void zzhR() {
        synchronized (this.zzLK) {
            if (!isReady()) {
                setResult(createFailedResult(Status.zzNp));
                this.zzLQ = true;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void addBatchCallback(PendingResult.BatchCallback callback) {
        zzx.zza(!this.zzLO, "Result has already been consumed.");
        synchronized (this.zzLK) {
            if (isReady()) {
                callback.zzl(this.zzLN.getStatus());
            } else {
                this.zzLL.add(callback);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await() {
        zzx.zza(Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread");
        zzx.zza(this.zzLO ? false : true, "Result has already been consumed");
        try {
            this.zzmx.await();
        } catch (InterruptedException e) {
            zzhR();
        }
        zzx.zza(isReady(), "Result is not ready.");
        return (R) zzhQ();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await(long j, TimeUnit timeUnit) {
        zzx.zza(j <= 0 || Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread when time is greater than zero.");
        zzx.zza(this.zzLO ? false : true, "Result has already been consumed.");
        try {
            if (!this.zzmx.await(j, timeUnit)) {
                zzhS();
            }
        } catch (InterruptedException e) {
            zzhR();
        }
        zzx.zza(isReady(), "Result is not ready.");
        return (R) zzhQ();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public void cancel() {
        synchronized (this.zzLK) {
            if (this.zzLP || this.zzLO) {
                return;
            }
            if (this.zzLR != null) {
                try {
                    this.zzLR.cancel();
                } catch (RemoteException e) {
                }
            }
            zzb(this.zzLN);
            this.zzLM = null;
            this.zzLP = true;
            zza(createFailedResult(Status.zzNs));
        }
    }

    protected abstract R createFailedResult(Status status);

    @Override // com.google.android.gms.common.api.PendingResult
    public boolean isCanceled() {
        boolean z;
        synchronized (this.zzLK) {
            z = this.zzLP;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zzmx.getCount() == 0;
    }

    protected void onResultConsumed() {
    }

    protected final void setCancelToken(ICancelToken cancelToken) {
        synchronized (this.zzLK) {
            this.zzLR = cancelToken;
        }
    }

    public final void setResult(R result) {
        synchronized (this.zzLK) {
            if (this.zzLQ || this.zzLP) {
                zzb(result);
                return;
            }
            zzx.zza(!isReady(), "Results have already been set");
            zzx.zza(this.zzLO ? false : true, "Result has already been consumed");
            zza(result);
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<R> callback) {
        zzx.zza(!this.zzLO, "Result has already been consumed.");
        synchronized (this.zzLK) {
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.mHandler.sendResultCallback(callback, zzhQ());
            } else {
                this.zzLM = callback;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<R> callback, long time, TimeUnit units) {
        zzx.zza(!this.zzLO, "Result has already been consumed.");
        zzx.zza(this.mHandler != null, "CallbackHandler has not been set before calling setResultCallback.");
        synchronized (this.zzLK) {
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.mHandler.sendResultCallback(callback, zzhQ());
            } else {
                this.zzLM = callback;
                this.mHandler.sendTimeoutResultCallback(this, units.toMillis(time));
            }
        }
    }

    void zzhS() {
        synchronized (this.zzLK) {
            if (!isReady()) {
                setResult(createFailedResult(Status.zzNr));
                this.zzLQ = true;
            }
        }
    }
}
