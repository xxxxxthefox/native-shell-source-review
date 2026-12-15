package com.google.android.gms.internal;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzht {
    public static final zza<Void> zzzB = new zza() { // from class: com.google.android.gms.internal.zzht.1
        @Override // com.google.android.gms.internal.zzht.zza
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public Void zzb(InputStream inputStream) {
            return null;
        }

        @Override // com.google.android.gms.internal.zzht.zza
        /* JADX INFO: renamed from: zzeA, reason: merged with bridge method [inline-methods] */
        public Void zzdQ() {
            return null;
        }
    };

    public interface zza<T> {
        T zzb(InputStream inputStream);

        T zzdQ();
    }

    protected HttpURLConnection zzW(String str) throws IOException {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    public <T> Future<T> zza(final String str, final zza<T> zzaVar) {
        return zzhn.submit(new Callable<T>() { // from class: com.google.android.gms.internal.zzht.2
            @Override // java.util.concurrent.Callable
            public T call() {
                HttpURLConnection httpURLConnectionZzW = null;
                try {
                    try {
                        httpURLConnectionZzW = zzht.this.zzW(str);
                        httpURLConnectionZzW.connect();
                        int responseCode = httpURLConnectionZzW.getResponseCode();
                        if (responseCode < 200 || responseCode > 299) {
                            if (httpURLConnectionZzW != null) {
                                httpURLConnectionZzW.disconnect();
                            }
                            return (T) zzaVar.zzdQ();
                        }
                        T t = (T) zzaVar.zzb(httpURLConnectionZzW.getInputStream());
                        if (httpURLConnectionZzW == null) {
                            return t;
                        }
                        httpURLConnectionZzW.disconnect();
                        return t;
                    } catch (MalformedURLException e) {
                        zzhx.zzd("Error making HTTP request.", e);
                        if (httpURLConnectionZzW != null) {
                            httpURLConnectionZzW.disconnect();
                        }
                    } catch (IOException e2) {
                        zzhx.zzd("Error making HTTP request.", e2);
                        if (httpURLConnectionZzW != null) {
                            httpURLConnectionZzW.disconnect();
                        }
                    }
                } catch (Throwable th) {
                    if (httpURLConnectionZzW != null) {
                        httpURLConnectionZzW.disconnect();
                    }
                    throw th;
                }
            }
        });
    }
}
