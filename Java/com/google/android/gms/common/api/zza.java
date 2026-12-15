package com.google.android.gms.common.api;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzx;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class zza {

    /* JADX INFO: renamed from: com.google.android.gms.common.api.zza$zza, reason: collision with other inner class name */
    public static abstract class AbstractC0022zza<R extends Result, A extends Api.zza> extends AbstractPendingResult<R> implements zzb<R>, zzd.zzg<A> {
        private final Api.zzc<A> zzLT;
        private AtomicReference<zzd.zze> zzLV;

        protected AbstractC0022zza(Api.zzc<A> zzcVar, GoogleApiClient googleApiClient) {
            super(((GoogleApiClient) zzx.zzb(googleApiClient, "GoogleApiClient must not be null")).getLooper());
            this.zzLV = new AtomicReference<>();
            this.zzLT = (Api.zzc) zzx.zzl(zzcVar);
        }

        private void zza(RemoteException remoteException) {
            zzk(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        protected void onResultConsumed() {
            zzd.zze andSet = this.zzLV.getAndSet(null);
            if (andSet != null) {
                andSet.zzb(this);
            }
        }

        protected abstract void zza(A a2) throws RemoteException;

        @Override // com.google.android.gms.common.api.zzd.zzg
        public void zza(zzd.zze zzeVar) {
            this.zzLV.set(zzeVar);
        }

        @Override // com.google.android.gms.common.api.zzd.zzg
        public final void zzb(A a2) throws DeadObjectException {
            try {
                zza(a2);
            } catch (DeadObjectException e) {
                zza(e);
                throw e;
            } catch (RemoteException e2) {
                zza(e2);
            }
        }

        @Override // com.google.android.gms.common.api.zza.zzb
        public /* synthetic */ void zzd(Object obj) {
            super.setResult((Result) obj);
        }

        @Override // com.google.android.gms.common.api.zzd.zzg
        public final Api.zzc<A> zzhV() {
            return this.zzLT;
        }

        @Override // com.google.android.gms.common.api.zzd.zzg
        public int zzhW() {
            return 0;
        }

        @Override // com.google.android.gms.common.api.zzd.zzg
        public final void zzk(Status status) {
            zzx.zzb(!status.isSuccess(), "Failed result must not be success");
            setResult(createFailedResult(status));
        }
    }

    public interface zzb<R> {
        void zzd(R r);
    }
}
