package com.google.android.gms.internal;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.support.v4.view.ViewCompat;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzhp {

    static class zza extends zzhp {
        zza() {
            super();
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zza(DownloadManager.Request request) {
            request.setShowRunningNotification(true);
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public int zzex() {
            return 6;
        }

        @Override // com.google.android.gms.internal.zzhp
        public int zzey() {
            return 7;
        }
    }

    static class zzb extends zza {
        zzb() {
        }

        @Override // com.google.android.gms.internal.zzhp.zza, com.google.android.gms.internal.zzhp
        public boolean zza(DownloadManager.Request request) {
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zza(Context context, WebSettings webSettings) {
            if (context.getCacheDir() != null) {
                webSettings.setAppCachePath(context.getCacheDir().getAbsolutePath());
                webSettings.setAppCacheMaxSize(0L);
                webSettings.setAppCacheEnabled(true);
            }
            webSettings.setDatabasePath(context.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
            webSettings.setDatabaseEnabled(true);
            webSettings.setDomStorageEnabled(true);
            webSettings.setDisplayZoomControls(false);
            webSettings.setBuiltInZoomControls(true);
            webSettings.setSupportZoom(true);
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zza(Window window) {
            window.setFlags(ViewCompat.MEASURED_STATE_TOO_SMALL, ViewCompat.MEASURED_STATE_TOO_SMALL);
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zza(WebView webView) {
            webView.onPause();
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public WebChromeClient zzb(zzic zzicVar) {
            return new zzig(zzicVar);
        }

        @Override // com.google.android.gms.internal.zzhp
        public zzid zzb(zzic zzicVar, boolean z) {
            return new zzih(zzicVar, z);
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zzb(WebView webView) {
            webView.onResume();
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public Set<String> zze(Uri uri) {
            return uri.getQueryParameterNames();
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zzj(View view) {
            view.setLayerType(0, null);
            return true;
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zzk(View view) {
            view.setLayerType(1, null);
            return true;
        }
    }

    static class zzc extends zzb {
        zzc() {
        }

        @Override // com.google.android.gms.internal.zzhp.zzb, com.google.android.gms.internal.zzhp
        public WebChromeClient zzb(zzic zzicVar) {
            return new zzii(zzicVar);
        }
    }

    static class zzd extends zzf {
        zzd() {
        }

        @Override // com.google.android.gms.internal.zzhp
        public String getDefaultUserAgent(Context context) {
            return WebSettings.getDefaultUserAgent(context);
        }

        @Override // com.google.android.gms.internal.zzhp.zzb, com.google.android.gms.internal.zzhp
        public boolean zza(Context context, WebSettings webSettings) {
            super.zza(context, webSettings);
            webSettings.setMediaPlaybackRequiresUserGesture(false);
            return true;
        }
    }

    static class zze extends zzd {
        zze() {
        }

        @Override // com.google.android.gms.internal.zzhp
        public int zzez() {
            return 14;
        }

        @Override // com.google.android.gms.internal.zzhp
        public boolean zzi(View view) {
            return super.zzi(view) || view.getWindowId() != null;
        }
    }

    static class zzf extends zzc {
        zzf() {
        }

        @Override // com.google.android.gms.internal.zzhp
        public void zzb(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            Window window = activity.getWindow();
            if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
                return;
            }
            window.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    static class zzg extends zze {
        zzg() {
        }

        @Override // com.google.android.gms.internal.zzhp.zze, com.google.android.gms.internal.zzhp
        public boolean zzi(View view) {
            return view.isAttachedToWindow();
        }
    }

    private zzhp() {
    }

    public static zzhp zzz(int i) {
        if (i >= 19) {
            return new zzg();
        }
        if (i >= 18) {
            return new zze();
        }
        if (i >= 17) {
            return new zzd();
        }
        if (i >= 16) {
            return new zzf();
        }
        if (i >= 14) {
            return new zzc();
        }
        if (i >= 11) {
            return new zzb();
        }
        return i >= 9 ? new zza() : new zzhp();
    }

    public String getDefaultUserAgent(Context context) {
        return "";
    }

    public boolean zza(DownloadManager.Request request) {
        return false;
    }

    public boolean zza(Context context, WebSettings webSettings) {
        return false;
    }

    public boolean zza(Window window) {
        return false;
    }

    public boolean zza(WebView webView) {
        return false;
    }

    public WebChromeClient zzb(zzic zzicVar) {
        return null;
    }

    public zzid zzb(zzic zzicVar, boolean z) {
        return new zzid(zzicVar, z);
    }

    public void zzb(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
    }

    public boolean zzb(WebView webView) {
        return false;
    }

    public Set<String> zze(Uri uri) {
        String encodedQuery;
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            do {
                int iIndexOf = encodedQuery.indexOf(38, i);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
                i = iIndexOf + 1;
            } while (i < encodedQuery.length());
            return Collections.unmodifiableSet(linkedHashSet);
        }
        return Collections.emptySet();
    }

    public int zzex() {
        return 0;
    }

    public int zzey() {
        return 1;
    }

    public int zzez() {
        return 5;
    }

    public boolean zzi(View view) {
        return (view.getWindowToken() == null && view.getWindowVisibility() == 8) ? false : true;
    }

    public boolean zzj(View view) {
        return false;
    }

    public boolean zzk(View view) {
        return false;
    }
}
