package com.google.android.gms.internal;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzhm {
    public static void zza(Context context, int i) {
        SharedPreferences.Editor editorEdit = zzq(context).edit();
        editorEdit.putInt("webview_cache_version", i);
        editorEdit.commit();
    }

    public static void zza(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = zzq(context).edit();
        editorEdit.putBoolean("use_https", z);
        editorEdit.commit();
    }

    private static SharedPreferences zzq(Context context) {
        return context.getSharedPreferences("admob", 0);
    }

    public static boolean zzr(Context context) {
        return zzq(context).getBoolean("use_https", true);
    }

    public static int zzs(Context context) {
        return zzq(context).getInt("webview_cache_version", 0);
    }
}
