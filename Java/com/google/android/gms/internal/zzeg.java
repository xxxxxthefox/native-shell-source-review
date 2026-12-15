package com.google.android.gms.internal;

import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzeg {
    private final zzic zzmu;
    private final String zztP;

    public zzeg(zzic zzicVar) {
        this(zzicVar, "");
    }

    public zzeg(zzic zzicVar, String str) {
        this.zzmu = zzicVar;
        this.zztP = str;
    }

    public void zzH(String str) {
        try {
            this.zzmu.zzb("onError", new JSONObject().put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, str).put(NativeProtocol.WEB_DIALOG_ACTION, this.zztP));
        } catch (JSONException e) {
            zzhx.zzb("Error occurred while dispatching error event.", e);
        }
    }

    public void zzI(String str) {
        try {
            this.zzmu.zzb("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e) {
            zzhx.zzb("Error occured while dispatching ready Event.", e);
        }
    }

    public void zzJ(String str) {
        try {
            this.zzmu.zzb("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e) {
            zzhx.zzb("Error occured while dispatching state change.", e);
        }
    }

    public void zza(int i, int i2, int i3, int i4, float f, int i5) {
        try {
            this.zzmu.zzb("onScreenInfoChanged", new JSONObject().put("width", i).put("height", i2).put("maxSizeWidth", i3).put("maxSizeHeight", i4).put("density", f).put("rotation", i5));
        } catch (JSONException e) {
            zzhx.zzb("Error occured while obtaining screen information.", e);
        }
    }

    public void zzb(int i, int i2, int i3, int i4) {
        try {
            this.zzmu.zzb("onSizeChanged", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e) {
            zzhx.zzb("Error occured while dispatching size change.", e);
        }
    }

    public void zzc(int i, int i2, int i3, int i4) {
        try {
            this.zzmu.zzb("onDefaultPositionReceived", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e) {
            zzhx.zzb("Error occured while dispatching default position.", e);
        }
    }
}
