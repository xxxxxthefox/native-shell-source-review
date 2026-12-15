package com.google.android.gms.analytics;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class zzp implements Logger {
    private int zzBJ = 2;

    zzp() {
    }

    private String zzal(String str) {
        return Thread.currentThread().toString() + ": " + str;
    }

    @Override // com.google.android.gms.analytics.Logger
    public void error(Exception exception) {
        if (this.zzBJ <= 3) {
            Log.e("GAV4", null, exception);
        }
    }

    @Override // com.google.android.gms.analytics.Logger
    public void error(String msg) {
        if (this.zzBJ <= 3) {
            Log.e("GAV4", zzal(msg));
        }
    }

    @Override // com.google.android.gms.analytics.Logger
    public int getLogLevel() {
        return this.zzBJ;
    }

    @Override // com.google.android.gms.analytics.Logger
    public void info(String msg) {
        if (this.zzBJ <= 1) {
            Log.i("GAV4", zzal(msg));
        }
    }

    @Override // com.google.android.gms.analytics.Logger
    public void setLogLevel(int level) {
        this.zzBJ = level;
    }

    @Override // com.google.android.gms.analytics.Logger
    public void verbose(String msg) {
        if (this.zzBJ <= 0) {
            Log.v("GAV4", zzal(msg));
        }
    }

    @Override // com.google.android.gms.analytics.Logger
    public void warn(String msg) {
        if (this.zzBJ <= 2) {
            Log.w("GAV4", zzal(msg));
        }
    }
}
