package com.google.android.gms.tagmanager;

import android.content.Context;
import android.provider.Settings;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzbj extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.MOBILE_ADWORDS_UNIQUE_ID.toString();
    private final Context mContext;

    public zzbj(Context context) {
        super(ID, new String[0]);
        this.mContext = context;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzal = zzal(this.mContext);
        return strZzal == null ? zzde.zzuf() : zzde.zzx(strZzal);
    }

    protected String zzal(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
