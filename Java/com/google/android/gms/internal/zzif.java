package com.google.android.gms.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.support.v7.widget.ActivityChooserView;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.drive.DriveFile;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzif extends WebView implements ViewTreeObserver.OnGlobalLayoutListener, DownloadListener, zzic {
    private final zza zzAa;
    private zzel zzAb;
    private boolean zzAc;
    private boolean zzAd;
    private boolean zzAe;
    private boolean zzAf;
    private boolean zzAg;
    private int zzAh;
    boolean zzAi;
    private final Object zznh;
    private final zzhy zznl;
    private final WindowManager zznu;
    private zzba zzsF;
    private int zztI;
    private int zztJ;
    private int zztL;
    private int zztM;
    private final zzid zzvy;
    private final zzk zzwg;
    private Boolean zzyV;

    @zzgi
    public static class zza extends MutableContextWrapper {
        private Activity zzAj;
        private Context zzAk;
        private Context zznk;

        public zza(Context context) {
            super(context);
            setBaseContext(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String service) {
            return this.zzAk.getSystemService(service);
        }

        @Override // android.content.MutableContextWrapper
        public void setBaseContext(Context base) {
            this.zznk = base.getApplicationContext();
            this.zzAj = base instanceof Activity ? (Activity) base : null;
            this.zzAk = base;
            super.setBaseContext(this.zznk);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public void startActivity(Intent intent) {
            if (this.zzAj != null && !zzme.zzkk()) {
                this.zzAj.startActivity(intent);
            } else {
                intent.setFlags(DriveFile.MODE_READ_ONLY);
                this.zznk.startActivity(intent);
            }
        }

        public Activity zzeD() {
            return this.zzAj;
        }

        public Context zzeE() {
            return this.zzAk;
        }
    }

    protected zzif(zza zzaVar, zzba zzbaVar, boolean z, boolean z2, zzk zzkVar, zzhy zzhyVar) {
        super(zzaVar);
        this.zznh = new Object();
        this.zztJ = -1;
        this.zztI = -1;
        this.zztL = -1;
        this.zztM = -1;
        this.zzAa = zzaVar;
        this.zzsF = zzbaVar;
        this.zzAe = z;
        this.zzAg = false;
        this.zzAh = -1;
        this.zzwg = zzkVar;
        this.zznl = zzhyVar;
        this.zznu = (WindowManager) getContext().getSystemService("window");
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        zzab.zzaM().zza(zzaVar, zzhyVar.zzzH, settings);
        zzab.zzaO().zza(getContext(), settings);
        setDownloadListener(this);
        this.zzvy = zzab.zzaO().zzb(this, z2);
        setWebViewClient(this.zzvy);
        setWebChromeClient(zzab.zzaO().zzb((zzic) this));
        zzeW();
    }

    static zzif zzb(Context context, zzba zzbaVar, boolean z, boolean z2, zzk zzkVar, zzhy zzhyVar) {
        return new zzif(new zza(context), zzbaVar, z, z2, zzkVar, zzhyVar);
    }

    private void zzeT() {
        synchronized (this.zznh) {
            this.zzyV = zzab.zzaP().zzek();
            if (this.zzyV == null) {
                try {
                    evaluateJavascript("(function(){})()", null);
                    zzb(true);
                } catch (IllegalStateException e) {
                    zzb(false);
                }
            }
        }
    }

    private void zzeU() {
        Activity activityZzeD = zzeD();
        if (!this.zzAg || activityZzeD == null) {
            return;
        }
        zzab.zzaO().zzb(activityZzeD, this);
        this.zzAg = false;
    }

    private void zzeW() {
        synchronized (this.zznh) {
            if (this.zzAe || this.zzsF.zzpb) {
                if (Build.VERSION.SDK_INT < 14) {
                    zzhx.zzY("Disabling hardware acceleration on an overlay.");
                    zzeX();
                } else {
                    zzhx.zzY("Enabling hardware acceleration on an overlay.");
                    zzeY();
                }
            } else if (Build.VERSION.SDK_INT < 18) {
                zzhx.zzY("Disabling hardware acceleration on an AdView.");
                zzeX();
            } else {
                zzhx.zzY("Enabling hardware acceleration on an AdView.");
                zzeY();
            }
        }
    }

    private void zzeX() {
        synchronized (this.zznh) {
            if (!this.zzAf) {
                zzab.zzaO().zzk(this);
            }
            this.zzAf = true;
        }
    }

    private void zzeY() {
        synchronized (this.zznh) {
            if (this.zzAf) {
                zzab.zzaO().zzj(this);
            }
            this.zzAf = false;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.zzic
    public void destroy() {
        synchronized (this.zznh) {
            zzeU();
            if (this.zzAb != null) {
                this.zzAb.close();
                this.zzAb.onDestroy();
                this.zzAb = null;
            }
            this.zzvy.reset();
            if (this.zzAd) {
                return;
            }
            this.zzAd = true;
            super.destroy();
        }
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String script, ValueCallback<String> resultCallback) {
        synchronized (this.zznh) {
            if (!isDestroyed()) {
                super.evaluateJavascript(script, resultCallback);
                return;
            }
            zzhx.zzac("The webview is destroyed. Ignoring action.");
            if (resultCallback != null) {
                resultCallback.onReceiveValue(null);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public int getRequestedOrientation() {
        int i;
        synchronized (this.zznh) {
            i = this.zzAh;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.zzic
    public WebView getWebView() {
        return this;
    }

    @Override // com.google.android.gms.internal.zzic
    public boolean isDestroyed() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzAd;
        }
        return z;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.zzic
    public void loadData(String data, String mimeType, String encoding) {
        synchronized (this.zznh) {
            if (isDestroyed()) {
                zzhx.zzac("The webview is destroyed. Ignoring action.");
            } else {
                super.loadData(data, mimeType, encoding);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.zzic
    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        synchronized (this.zznh) {
            if (isDestroyed()) {
                zzhx.zzac("The webview is destroyed. Ignoring action.");
            } else {
                super.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        synchronized (this.zznh) {
            super.onAttachedToWindow();
            this.zzAi = true;
            if (this.zzvy.zzba()) {
                zzeV();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        synchronized (this.zznh) {
            zzeU();
            this.zzAi = false;
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long size) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(url), mimeType);
            getContext().startActivity(intent);
        } catch (ActivityNotFoundException e) {
            zzhx.zzY("Couldn't find an Activity to view url/mimetype: " + url + " / " + mimeType);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT == 21 && canvas.isHardwareAccelerated() && !isAttachedToWindow()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        boolean zZzeS = zzeS();
        zzel zzelVarZzeF = zzeF();
        if (zzelVarZzeF == null || !zZzeS) {
            return;
        }
        zzelVarZzeF.zzdg();
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        synchronized (this.zznh) {
            if (isInEditMode() || this.zzAe) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                return;
            }
            if (this.zzsF.zzpb) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                this.zznu.getDefaultDisplay().getMetrics(displayMetrics);
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            int i2 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i = size2;
            }
            if (this.zzsF.widthPixels > i2 || this.zzsF.heightPixels > i) {
                float f = this.zzAa.getResources().getDisplayMetrics().density;
                zzhx.zzac("Not enough space to show ad. Needs " + ((int) (this.zzsF.widthPixels / f)) + "x" + ((int) (this.zzsF.heightPixels / f)) + " dp, but only has " + ((int) (size / f)) + "x" + ((int) (size2 / f)) + " dp.");
                if (getVisibility() != 8) {
                    setVisibility(4);
                }
                setMeasuredDimension(0, 0);
            } else {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                setMeasuredDimension(this.zzsF.widthPixels, this.zzsF.heightPixels);
            }
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (isDestroyed()) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception e) {
            zzhx.zzb("Could not pause webview.", e);
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (isDestroyed()) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception e) {
            zzhx.zzb("Could not resume webview.", e);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.zzwg != null) {
            this.zzwg.zza(event);
        }
        return super.onTouchEvent(event);
    }

    @Override // com.google.android.gms.internal.zzic
    public void setContext(Context context) {
        this.zzAa.setBaseContext(context);
    }

    @Override // com.google.android.gms.internal.zzic
    public void setRequestedOrientation(int requestedOrientation) {
        synchronized (this.zznh) {
            this.zzAh = requestedOrientation;
            if (this.zzAb != null) {
                this.zzAb.setRequestedOrientation(this.zzAh);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.zzic
    public void stopLoading() {
        if (isDestroyed()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            zzhx.zzb("Could not stop loading webview.", e);
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzA(boolean z) {
        synchronized (this.zznh) {
            this.zzAe = z;
            zzeW();
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzB(boolean z) {
        synchronized (this.zznh) {
            if (this.zzAb != null) {
                this.zzAb.zza(this.zzvy.zzba(), z);
            } else {
                this.zzAc = z;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zza(Context context, zzba zzbaVar) {
        synchronized (this.zznh) {
            zzeU();
            setContext(context);
            this.zzAb = null;
            this.zzsF = zzbaVar;
            this.zzAe = false;
            this.zzAc = false;
            this.zzAh = -1;
            zzab.zzaO().zzb((WebView) this);
            loadUrl("about:blank");
            this.zzvy.reset();
            setOnTouchListener(null);
            setOnClickListener(null);
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zza(zzba zzbaVar) {
        synchronized (this.zznh) {
            this.zzsF = zzbaVar;
            requestLayout();
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zza(zzel zzelVar) {
        synchronized (this.zznh) {
            this.zzAb = zzelVar;
        }
    }

    protected void zza(String str, ValueCallback<String> valueCallback) {
        synchronized (this.zznh) {
            if (isDestroyed()) {
                zzhx.zzac("The webview is destroyed. Ignoring action.");
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                }
            } else {
                evaluateJavascript(str, valueCallback);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zza(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        zzb(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.zzic
    public zzba zzad() {
        zzba zzbaVar;
        synchronized (this.zznh) {
            zzbaVar = this.zzsF;
        }
        return zzbaVar;
    }

    protected void zzad(String str) {
        synchronized (this.zznh) {
            if (isDestroyed()) {
                zzhx.zzac("The webview is destroyed. Ignoring action.");
            } else {
                loadUrl(str);
            }
        }
    }

    protected void zzae(String str) {
        if (!zzme.zzkj()) {
            zzad("javascript:" + str);
            return;
        }
        if (zzek() == null) {
            zzeT();
        }
        if (zzek().booleanValue()) {
            zza(str, (ValueCallback<String>) null);
        } else {
            zzad("javascript:" + str);
        }
    }

    void zzb(Boolean bool) {
        this.zzyV = bool;
        zzab.zzaP().zzb(bool);
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzb(String str, String str2) {
        zzae(str + "(" + str2 + ");");
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzb(String str, Map<String, ?> map) {
        try {
            zzb(str, zzab.zzaM().zzw(map));
        } catch (JSONException e) {
            zzhx.zzac("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzb(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("AFMA_ReceiveMessage('");
        sb.append(str);
        sb.append("'");
        sb.append(",");
        sb.append(string);
        sb.append(");");
        zzhx.zzab("Dispatching AFMA event: " + sb.toString());
        zzae(sb.toString());
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzdh() {
        HashMap map = new HashMap(1);
        map.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, this.zznl.zzzH);
        zzb("onshow", map);
    }

    @Override // com.google.android.gms.internal.zzic
    public Activity zzeD() {
        return this.zzAa.zzeD();
    }

    @Override // com.google.android.gms.internal.zzic
    public Context zzeE() {
        return this.zzAa.zzeE();
    }

    @Override // com.google.android.gms.internal.zzic
    public zzel zzeF() {
        zzel zzelVar;
        synchronized (this.zznh) {
            zzelVar = this.zzAb;
        }
        return zzelVar;
    }

    @Override // com.google.android.gms.internal.zzic
    public zzid zzeG() {
        return this.zzvy;
    }

    @Override // com.google.android.gms.internal.zzic
    public boolean zzeH() {
        return this.zzAc;
    }

    @Override // com.google.android.gms.internal.zzic
    public zzk zzeI() {
        return this.zzwg;
    }

    @Override // com.google.android.gms.internal.zzic
    public zzhy zzeJ() {
        return this.zznl;
    }

    @Override // com.google.android.gms.internal.zzic
    public boolean zzeK() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzAe;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzeL() {
        synchronized (this.zznh) {
            zzeV();
        }
    }

    public boolean zzeS() {
        int iZzb;
        int iZzb2;
        if (!zzeG().zzba()) {
            return false;
        }
        DisplayMetrics displayMetricsZza = zzab.zzaM().zza(this.zznu);
        int iZzb3 = zzbe.zzbD().zzb(displayMetricsZza, displayMetricsZza.widthPixels);
        int iZzb4 = zzbe.zzbD().zzb(displayMetricsZza, displayMetricsZza.heightPixels);
        Activity activityZzeD = zzeD();
        if (activityZzeD == null || activityZzeD.getWindow() == null) {
            iZzb = iZzb4;
            iZzb2 = iZzb3;
        } else {
            int[] iArrZzg = zzab.zzaM().zzg(activityZzeD);
            iZzb2 = zzbe.zzbD().zzb(displayMetricsZza, iArrZzg[0]);
            iZzb = zzbe.zzbD().zzb(displayMetricsZza, iArrZzg[1]);
        }
        if (this.zztI == iZzb3 && this.zztJ == iZzb4 && this.zztL == iZzb2 && this.zztM == iZzb) {
            return false;
        }
        boolean z = (this.zztI == iZzb3 && this.zztJ == iZzb4) ? false : true;
        this.zztI = iZzb3;
        this.zztJ = iZzb4;
        this.zztL = iZzb2;
        this.zztM = iZzb;
        new zzeg(this).zza(iZzb3, iZzb4, iZzb2, iZzb, displayMetricsZza.density, this.zznu.getDefaultDisplay().getRotation());
        return z;
    }

    void zzeV() {
        Activity activityZzeD = zzeD();
        if (this.zzAg || activityZzeD == null || !this.zzAi) {
            return;
        }
        zzab.zzaM().zza(activityZzeD, this);
        this.zzAg = true;
    }

    Boolean zzek() {
        Boolean bool;
        synchronized (this.zznh) {
            bool = this.zzyV;
        }
        return bool;
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzp(int i) {
        HashMap map = new HashMap(1);
        map.put("closetype", String.valueOf(i));
        map.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, this.zznl.zzzH);
        zzb("onhide", map);
    }
}
