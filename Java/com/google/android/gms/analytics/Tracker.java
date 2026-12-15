package com.google.android.gms.analytics;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.support.v7.widget.ActivityChooserView;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.zzlv;
import com.google.android.gms.internal.zzlx;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class Tracker {
    private final GoogleAnalytics zzBN;
    private final TrackerHandler zzFe;
    private final zzah zzFg;
    private final zza zzFh;
    private ExceptionReporter zzFi;
    private zzam zzFj;
    private final Map<String, String> zzsZ = new HashMap();
    private final Map<String, String> zzFf = new HashMap();

    private class zza implements GoogleAnalytics.zza {
        private boolean zzFk;
        private int zzFl;
        private boolean zzFn;
        private long zzFo;
        private long zzFm = -1;
        private zzlv zzmW = zzlx.zzkc();

        public zza() {
        }

        private void zzgH() {
            if (this.zzFm >= 0 || this.zzFk) {
                Tracker.this.zzBN.zza(Tracker.this.zzFh);
            } else {
                Tracker.this.zzBN.zzb(Tracker.this.zzFh);
            }
        }

        public void enableAutoActivityTracking(boolean enabled) {
            this.zzFk = enabled;
            zzgH();
        }

        public void setSessionTimeout(long sessionTimeout) {
            this.zzFm = sessionTimeout;
            zzgH();
        }

        public long zzgE() {
            return this.zzFm;
        }

        public boolean zzgF() {
            return this.zzFk;
        }

        public boolean zzgG() {
            boolean z = this.zzFn;
            this.zzFn = false;
            return z;
        }

        boolean zzgI() {
            return this.zzmW.elapsedRealtime() >= this.zzFo + Math.max(1000L, this.zzFm);
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public void zzn(Activity activity) {
            zzy.zzfV().zza(zzy.zza.EASY_TRACKER_ACTIVITY_START);
            if (this.zzFl == 0 && zzgI()) {
                this.zzFn = true;
            }
            this.zzFl++;
            if (this.zzFk) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Tracker.this.setCampaignParamsOnNextHit(intent.getData());
                }
                HashMap map = new HashMap();
                map.put("&t", "screenview");
                zzy.zzfV().zzF(true);
                Tracker.this.set("&cd", Tracker.this.zzFj != null ? Tracker.this.zzFj.zzq(activity) : activity.getClass().getCanonicalName());
                if (TextUtils.isEmpty((CharSequence) map.get("&dr"))) {
                    String strZzp = Tracker.zzp(activity);
                    if (!TextUtils.isEmpty(strZzp)) {
                        map.put("&dr", strZzp);
                    }
                }
                Tracker.this.send(map);
                zzy.zzfV().zzF(false);
            }
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public void zzo(Activity activity) {
            zzy.zzfV().zza(zzy.zza.EASY_TRACKER_ACTIVITY_STOP);
            this.zzFl--;
            this.zzFl = Math.max(0, this.zzFl);
            if (this.zzFl == 0) {
                this.zzFo = this.zzmW.elapsedRealtime();
            }
        }
    }

    Tracker(GoogleAnalytics googleAnalytics, String trackingId, TrackerHandler handler, zzah rateLimiter) {
        com.google.android.gms.common.internal.zzx.zzl(googleAnalytics);
        this.zzBN = googleAnalytics;
        if (handler == null) {
            this.zzFe = googleAnalytics;
        } else {
            this.zzFe = handler;
        }
        if (trackingId != null) {
            this.zzsZ.put("&tid", trackingId);
        }
        this.zzsZ.put("useSecure", AppEventsConstants.EVENT_PARAM_VALUE_YES);
        this.zzsZ.put("&a", Integer.toString(new Random().nextInt(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED) + 1));
        if (rateLimiter == null) {
            this.zzFg = new zzad("tracking");
        } else {
            this.zzFg = rateLimiter;
        }
        this.zzFh = new zza();
        enableAdvertisingIdCollection(false);
    }

    private boolean zzgD() {
        return this.zzFi != null;
    }

    static String zzp(Activity activity) {
        com.google.android.gms.common.internal.zzx.zzl(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return stringExtra;
    }

    public void enableAdvertisingIdCollection(boolean enabled) {
        if (!enabled) {
            this.zzsZ.put("&ate", null);
            this.zzsZ.put("&adid", null);
            return;
        }
        if (this.zzsZ.containsKey("&ate")) {
            this.zzsZ.remove("&ate");
        }
        if (this.zzsZ.containsKey("&adid")) {
            this.zzsZ.remove("&adid");
        }
    }

    public void enableAutoActivityTracking(boolean enabled) {
        this.zzFh.enableAutoActivityTracking(enabled);
    }

    public void enableExceptionReporting(boolean enable) {
        synchronized (this) {
            if (zzgD() == enable) {
                return;
            }
            if (enable) {
                this.zzFi = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), this.zzBN.getContext());
                Thread.setDefaultUncaughtExceptionHandler(this.zzFi);
                zzae.zzab("Uncaught exceptions will be reported to Google Analytics.");
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this.zzFi.zzfD());
                zzae.zzab("Uncaught exceptions will not be reported to Google Analytics.");
            }
        }
    }

    public String get(String key) {
        zzy.zzfV().zza(zzy.zza.GET);
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        if (this.zzsZ.containsKey(key)) {
            return this.zzsZ.get(key);
        }
        if (key.equals("&ul")) {
            return zzan.zza(Locale.getDefault());
        }
        zzk zzkVarZzgp = this.zzBN.zzgp();
        if (zzkVarZzgp.zzaj(key)) {
            return zzkVarZzgp.getValue(key);
        }
        zzai zzaiVarZzgn = this.zzBN.zzgn();
        if (zzaiVarZzgn.zzaj(key)) {
            return zzaiVarZzgn.getValue(key);
        }
        zzg zzgVarZzgo = this.zzBN.zzgo();
        if (zzgVarZzgo.zzaj(key)) {
            return zzgVarZzgo.getValue(key);
        }
        return null;
    }

    public void send(Map<String, String> params) {
        zzy.zzfV().zza(zzy.zza.SEND);
        HashMap map = new HashMap();
        map.putAll(this.zzsZ);
        if (params != null) {
            map.putAll(params);
        }
        for (String str : this.zzFf.keySet()) {
            if (!map.containsKey(str)) {
                map.put(str, this.zzFf.get(str));
            }
        }
        this.zzFf.clear();
        if (TextUtils.isEmpty((CharSequence) map.get("&tid"))) {
            zzae.zzac(String.format("Missing tracking id (%s) parameter.", "&tid"));
        }
        String str2 = (String) map.get("&t");
        if (TextUtils.isEmpty(str2)) {
            zzae.zzac(String.format("Missing hit type (%s) parameter.", "&t"));
            str2 = "";
        }
        if (this.zzFh.zzgG()) {
            map.put("&sc", "start");
        }
        String lowerCase = str2.toLowerCase();
        if ("screenview".equals(lowerCase) || "pageview".equals(lowerCase) || "appview".equals(lowerCase) || TextUtils.isEmpty(lowerCase)) {
            int i = Integer.parseInt(this.zzsZ.get("&a")) + 1;
            if (i >= Integer.MAX_VALUE) {
                i = 1;
            }
            this.zzsZ.put("&a", Integer.toString(i));
        }
        if (lowerCase.equals("transaction") || lowerCase.equals("item") || this.zzFg.zzgv()) {
            this.zzFe.zzx(map);
        } else {
            zzae.zzac("Too many hits sent too quickly, rate limiting invoked.");
        }
    }

    public void set(String key, String value) {
        com.google.android.gms.common.internal.zzx.zzb(key, (Object) "Key should be non-null");
        zzy.zzfV().zza(zzy.zza.SET);
        this.zzsZ.put(key, value);
    }

    public void setAnonymizeIp(boolean anonymize) {
        set("&aip", zzan.zzG(anonymize));
    }

    public void setAppId(String appId) {
        set("&aid", appId);
    }

    public void setAppInstallerId(String appInstallerId) {
        set("&aiid", appInstallerId);
    }

    public void setAppName(String appName) {
        set("&an", appName);
    }

    public void setAppVersion(String appVersion) {
        set("&av", appVersion);
    }

    public void setCampaignParamsOnNextHit(Uri uri) {
        if (uri == null || uri.isOpaque()) {
            return;
        }
        String queryParameter = uri.getQueryParameter("referrer");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        Uri uri2 = Uri.parse("http://hostname/?" + queryParameter);
        String queryParameter2 = uri2.getQueryParameter("utm_id");
        if (queryParameter2 != null) {
            this.zzFf.put("&ci", queryParameter2);
        }
        String queryParameter3 = uri2.getQueryParameter("utm_campaign");
        if (queryParameter3 != null) {
            this.zzFf.put("&cn", queryParameter3);
        }
        String queryParameter4 = uri2.getQueryParameter("utm_content");
        if (queryParameter4 != null) {
            this.zzFf.put("&cc", queryParameter4);
        }
        String queryParameter5 = uri2.getQueryParameter("utm_medium");
        if (queryParameter5 != null) {
            this.zzFf.put("&cm", queryParameter5);
        }
        String queryParameter6 = uri2.getQueryParameter("utm_source");
        if (queryParameter6 != null) {
            this.zzFf.put("&cs", queryParameter6);
        }
        String queryParameter7 = uri2.getQueryParameter("utm_term");
        if (queryParameter7 != null) {
            this.zzFf.put("&ck", queryParameter7);
        }
        String queryParameter8 = uri2.getQueryParameter("dclid");
        if (queryParameter8 != null) {
            this.zzFf.put("&dclid", queryParameter8);
        }
        String queryParameter9 = uri2.getQueryParameter("gclid");
        if (queryParameter9 != null) {
            this.zzFf.put("&gclid", queryParameter9);
        }
    }

    public void setClientId(String clientId) {
        set("&cid", clientId);
    }

    public void setEncoding(String encoding) {
        set("&de", encoding);
    }

    public void setHostname(String hostname) {
        set("&dh", hostname);
    }

    public void setLanguage(String language) {
        set("&ul", language);
    }

    public void setLocation(String location) {
        set("&dl", location);
    }

    public void setPage(String page) {
        set("&dp", page);
    }

    public void setReferrer(String referrer) {
        set("&dr", referrer);
    }

    public void setSampleRate(double sampleRate) {
        set("&sf", Double.toString(sampleRate));
    }

    public void setScreenColors(String screenColors) {
        set("&sd", screenColors);
    }

    public void setScreenName(String screenName) {
        set("&cd", screenName);
    }

    public void setScreenResolution(int width, int height) {
        if (width >= 0 || height >= 0) {
            set("&sr", width + "x" + height);
        } else {
            zzae.zzac("Invalid width or height. The values should be non-negative.");
        }
    }

    public void setSessionTimeout(long sessionTimeout) {
        this.zzFh.setSessionTimeout(1000 * sessionTimeout);
    }

    public void setTitle(String title) {
        set("&dt", title);
    }

    public void setUseSecure(boolean useSecure) {
        set("useSecure", zzan.zzG(useSecure));
    }

    public void setViewportSize(String viewportSize) {
        set("&vp", viewportSize);
    }

    void zza(zzam zzamVar) {
        zzae.zzab("Loading Tracker config values.");
        this.zzFj = zzamVar;
        if (this.zzFj.zzgK()) {
            String strZzgL = this.zzFj.zzgL();
            set("&tid", strZzgL);
            zzae.zzab("[Tracker] trackingId loaded: " + strZzgL);
        }
        if (this.zzFj.zzgM()) {
            String string = Double.toString(this.zzFj.zzgN());
            set("&sf", string);
            zzae.zzab("[Tracker] sample frequency loaded: " + string);
        }
        if (this.zzFj.zzgO()) {
            setSessionTimeout(this.zzFj.getSessionTimeout());
            zzae.zzab("[Tracker] session timeout loaded: " + zzgE());
        }
        if (this.zzFj.zzgP()) {
            enableAutoActivityTracking(this.zzFj.zzgQ());
            zzae.zzab("[Tracker] auto activity tracking loaded: " + zzgF());
        }
        if (this.zzFj.zzgR()) {
            if (this.zzFj.zzgS()) {
                set("&aip", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                zzae.zzab("[Tracker] anonymize ip loaded: true");
            }
            zzae.zzab("[Tracker] anonymize ip loaded: false");
        }
        enableExceptionReporting(this.zzFj.zzgT());
    }

    long zzgE() {
        return this.zzFh.zzgE();
    }

    boolean zzgF() {
        return this.zzFh.zzgF();
    }
}
