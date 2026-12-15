package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzfh extends zzfr.zza implements ServiceConnection {
    private Context mContext;
    zzfc zzuY;
    private String zzvf;
    private zzfg zzvj;
    private boolean zzvp;
    private int zzvq;
    private Intent zzvr;

    public zzfh(Context context, String str, boolean z, int i, Intent intent, zzfg zzfgVar) {
        this.zzvp = false;
        this.zzvf = str;
        this.zzvq = i;
        this.zzvr = intent;
        this.zzvp = z;
        this.mContext = context;
        this.zzvj = zzfgVar;
    }

    @Override // com.google.android.gms.internal.zzfr
    public void finishPurchase() {
        int iZzd = zzab.zzaU().zzd(this.zzvr);
        if (this.zzvq == -1 && iZzd == 0) {
            this.zzuY = new zzfc(this.mContext);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage(GooglePlayServicesUtil.GOOGLE_PLAY_STORE_PACKAGE);
            zzlo.zzka().zza(this.mContext, intent, this, 1);
        }
    }

    @Override // com.google.android.gms.internal.zzfr
    public String getProductId() {
        return this.zzvf;
    }

    @Override // com.google.android.gms.internal.zzfr
    public Intent getPurchaseData() {
        return this.zzvr;
    }

    @Override // com.google.android.gms.internal.zzfr
    public int getResultCode() {
        return this.zzvq;
    }

    @Override // com.google.android.gms.internal.zzfr
    public boolean isVerified() {
        return this.zzvp;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        zzhx.zzaa("In-app billing service connected.");
        this.zzuY.zzx(service);
        String strZzM = zzab.zzaU().zzM(zzab.zzaU().zze(this.zzvr));
        if (strZzM == null) {
            return;
        }
        if (this.zzuY.zzg(this.mContext.getPackageName(), strZzM) == 0) {
            zzfi.zzm(this.mContext).zza(this.zzvj);
        }
        zzlo.zzka().zza(this.mContext, this);
        this.zzuY.destroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        zzhx.zzaa("In-app billing service disconnected.");
        this.zzuY.destroy();
    }
}
