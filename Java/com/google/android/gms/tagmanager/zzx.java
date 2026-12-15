package com.google.android.gms.tagmanager;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class zzx implements zzbg {
    private int zzBJ = 5;

    @Override // com.google.android.gms.tagmanager.zzbg
    public void setLogLevel(int logLevel) {
        this.zzBJ = logLevel;
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzY(String str) {
        if (this.zzBJ <= 3) {
            Log.d("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzZ(String str) {
        if (this.zzBJ <= 6) {
            Log.e("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzaa(String str) {
        if (this.zzBJ <= 4) {
            Log.i("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzab(String str) {
        if (this.zzBJ <= 2) {
            Log.v("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzac(String str) {
        if (this.zzBJ <= 5) {
            Log.w("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzb(String str, Throwable th) {
        if (this.zzBJ <= 6) {
            Log.e("GoogleTagManager", str, th);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbg
    public void zzd(String str, Throwable th) {
        if (this.zzBJ <= 5) {
            Log.w("GoogleTagManager", str, th);
        }
    }
}
