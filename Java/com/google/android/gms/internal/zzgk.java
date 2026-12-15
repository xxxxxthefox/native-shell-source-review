package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgk extends zzhl implements zzgl.zza {
    private final Context mContext;
    zzdk zzsf;
    zzgq zzvO;
    private final zzgj.zza zzwe;
    private final zzgo.zza zzwf;
    private final zzk zzwg;
    zzhl zzwh;
    private final Object zzvM = new Object();
    Object zznh = new Object();

    @zzgi
    static final class zza extends Exception {
        private final int zzvR;

        public zza(String str, int i) {
            super(str);
            this.zzvR = i;
        }

        public int getErrorCode() {
            return this.zzvR;
        }
    }

    public zzgk(Context context, zzgo.zza zzaVar, zzk zzkVar, zzgj.zza zzaVar2) {
        this.zzwe = zzaVar2;
        this.mContext = context;
        this.zzwf = zzaVar;
        this.zzwg = zzkVar;
    }

    @Override // com.google.android.gms.internal.zzhl
    public void onStop() {
        synchronized (this.zzvM) {
            if (this.zzwh != null) {
                this.zzwh.cancel();
            }
        }
    }

    zzhl zza(zzgo zzgoVar) {
        return zzgl.zza(this.mContext, zzgoVar, this);
    }

    protected zzba zzb(zzgo zzgoVar) throws zza {
        if (this.zzvO.zzwL == null) {
            throw new zza("The ad response must specify one of the supported ad sizes.", 0);
        }
        String[] strArrSplit = this.zzvO.zzwL.split("x");
        if (strArrSplit.length != 2) {
            throw new zza("Invalid ad size format from the ad response: " + this.zzvO.zzwL, 0);
        }
        try {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            for (zzba zzbaVar : zzgoVar.zzlV.zzpc) {
                float f = this.mContext.getResources().getDisplayMetrics().density;
                int i3 = zzbaVar.width == -1 ? (int) (zzbaVar.widthPixels / f) : zzbaVar.width;
                int i4 = zzbaVar.height == -2 ? (int) (zzbaVar.heightPixels / f) : zzbaVar.height;
                if (i == i3 && i2 == i4) {
                    return new zzba(zzbaVar, zzgoVar.zzlV.zzpc);
                }
            }
            throw new zza("The ad size from the ad response was not one of the requested sizes: " + this.zzvO.zzwL, 0);
        } catch (NumberFormatException e) {
            throw new zza("Invalid ad size number from the ad response: " + this.zzvO.zzwL, 0);
        }
    }

    @Override // com.google.android.gms.internal.zzgl.zza
    public void zzb(zzgq zzgqVar) {
        synchronized (this.zznh) {
            zzhx.zzY("Received ad response.");
            this.zzvO = zzgqVar;
            this.zznh.notify();
        }
    }

    protected boolean zzd(long j) throws zza {
        long jElapsedRealtime = 60000 - (zzab.zzaQ().elapsedRealtime() - j);
        if (jElapsedRealtime <= 0) {
            return false;
        }
        try {
            this.zznh.wait(jElapsedRealtime);
            return true;
        } catch (InterruptedException e) {
            throw new zza("Ad request cancelled.", -1);
        }
    }

    protected void zzdI() throws zza {
        if (this.zzvO.errorCode == -3) {
            return;
        }
        if (TextUtils.isEmpty(this.zzvO.zzwG)) {
            throw new zza("No fill from ad server.", 3);
        }
        zzab.zzaP().zza(this.mContext, this.zzvO.zzwv);
        if (this.zzvO.zzwI) {
            try {
                this.zzsf = new zzdk(this.zzvO.zzwG);
            } catch (JSONException e) {
                throw new zza("Could not parse mediation config: " + this.zzvO.zzwG, 0);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzhl
    public void zzdw() {
        zzba zzbaVarZzb;
        long j;
        JSONObject jSONObject;
        synchronized (this.zznh) {
            zzhx.zzY("AdLoaderBackgroundTask started.");
            zzgo zzgoVar = new zzgo(this.zzwf, this.zzwg.zzC().zza(this.mContext), zzz.zzj(this.mContext).getClientId());
            int errorCode = -2;
            long jElapsedRealtime = -1;
            try {
                long jElapsedRealtime2 = zzab.zzaQ().elapsedRealtime();
                zzhl zzhlVarZza = zza(zzgoVar);
                synchronized (this.zzvM) {
                    this.zzwh = zzhlVarZza;
                    if (this.zzwh == null) {
                        throw new zza("Could not start the ad request service.", 0);
                    }
                }
                zzh(jElapsedRealtime2);
                jElapsedRealtime = zzab.zzaQ().elapsedRealtime();
                zzdI();
                zzbaVarZzb = zzgoVar.zzlV.zzpc != null ? zzb(zzgoVar) : null;
                try {
                    zzv(this.zzvO.zzwT);
                    j = jElapsedRealtime;
                } catch (zza e) {
                    e = e;
                    errorCode = e.getErrorCode();
                    if (errorCode == 3 || errorCode == -1) {
                        zzhx.zzaa(e.getMessage());
                    } else {
                        zzhx.zzac(e.getMessage());
                    }
                    if (this.zzvO == null) {
                        this.zzvO = new zzgq(errorCode);
                    } else {
                        this.zzvO = new zzgq(errorCode, this.zzvO.zzsx);
                    }
                    zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgk.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zzgk.this.onStop();
                        }
                    });
                    j = jElapsedRealtime;
                }
            } catch (zza e2) {
                e = e2;
                zzbaVarZzb = null;
            }
            if (TextUtils.isEmpty(this.zzvO.zzwQ)) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(this.zzvO.zzwQ);
                } catch (Exception e3) {
                    zzhx.zzb("Error parsing the JSON for Active View.", e3);
                    jSONObject = null;
                }
            }
            final zzhe.zza zzaVar = new zzhe.zza(zzgoVar, this.zzvO, this.zzsf, zzbaVarZzb, errorCode, j, this.zzvO.zzwM, jSONObject);
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgk.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (zzgk.this.zznh) {
                        zzgk.this.zzwe.zza(zzaVar);
                    }
                }
            });
        }
    }

    protected void zzh(long j) throws zza {
        while (zzd(j)) {
            if (this.zzvO != null) {
                synchronized (this.zzvM) {
                    this.zzwh = null;
                }
                if (this.zzvO.errorCode != -2 && this.zzvO.errorCode != -3) {
                    throw new zza("There was a problem getting an ad response. ErrorCode: " + this.zzvO.errorCode, this.zzvO.errorCode);
                }
                return;
            }
        }
        throw new zza("Timed out waiting for ad response.", 2);
    }

    protected void zzv(boolean z) {
        zzab.zzaP().zzz(z);
        zzan zzanVarZzo = zzab.zzaP().zzo(this.mContext);
        if (zzanVarZzo == null || zzanVarZzo.isAlive()) {
            return;
        }
        zzhx.zzY("start fetching content...");
        zzanVarZzo.zzbt();
    }
}
