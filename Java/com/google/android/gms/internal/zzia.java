package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
public interface zzia<T> {

    public interface zza {
        void run();
    }

    public static class zzb implements zza {
        @Override // com.google.android.gms.internal.zzia.zza
        public void run() {
        }
    }

    public static class zzc<T> implements zzd<T> {
        @Override // com.google.android.gms.internal.zzia.zzd
        public void zza(T t) {
        }
    }

    public interface zzd<T> {
        void zza(T t);
    }

    int getStatus();

    void reject();

    void zza(zzd<T> zzdVar, zza zzaVar);

    void zzc(T t);
}
