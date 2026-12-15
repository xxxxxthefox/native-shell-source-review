package com.google.android.gms.internal;

import android.accounts.Account;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.appindexing.Action;
import com.google.android.gms.auth.GoogleAuthUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzji {
    private static zzir zza(String str, zzop.zzc zzcVar) {
        return new zzir(zzwy.zzf(zzcVar), new zziz.zza(str).zzI(true).zzaA(str).zzaz("blob").zzgX());
    }

    public static zzjb zza(Action action, long j, String str, int i) {
        boolean z = false;
        Bundle bundle = new Bundle();
        bundle.putAll(action.zzgZ());
        Bundle bundle2 = bundle.getBundle("object");
        Uri uri = bundle2.containsKey(ShareConstants.WEB_DIALOG_PARAM_ID) ? Uri.parse(bundle2.getString(ShareConstants.WEB_DIALOG_PARAM_ID)) : null;
        String string = bundle2.getString("name");
        String string2 = bundle2.getString("type");
        Intent intentZza = zzjj.zza(str, Uri.parse(bundle2.getString("url")));
        zzin.zza zzaVarZza = zzjb.zza(intentZza, string, uri, string2, null);
        if (bundle.containsKey(".private:ssbContext")) {
            zzaVarZza.zza(zzir.zzd(bundle.getByteArray(".private:ssbContext")));
            action.zzgZ().remove(".private:ssbContext");
        }
        if (bundle.containsKey(".private:accountName")) {
            zzaVarZza.zza(new Account(bundle.getString(".private:accountName"), GoogleAuthUtil.GOOGLE_ACCOUNT_TYPE));
            action.zzgZ().remove(".private:accountName");
        }
        if (bundle.containsKey(".private:isContextOnly") && bundle.getBoolean(".private:isContextOnly")) {
            i = 4;
            action.zzgZ().remove(".private:isContextOnly");
        }
        int i2 = i;
        if (bundle.containsKey(".private:isDeviceOnly")) {
            z = bundle.getBoolean(".private:isDeviceOnly", false);
            action.zzgZ().remove(".private:isDeviceOnly");
        }
        zzaVarZza.zza(zza(".private:action", zzh(action.zzgZ())));
        return new zzjb(zzjb.zza(str, intentZza), j, i2, null, zzaVarZza.zzgU(), z, -1);
    }

    static zzop.zzc zzh(Bundle bundle) {
        zzop.zzc zzcVar = new zzop.zzc();
        ArrayList arrayList = new ArrayList();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            zzop.zzb zzbVar = new zzop.zzb();
            zzbVar.name = str;
            zzbVar.zzalj = new zzop.zzd();
            if (obj instanceof String) {
                zzbVar.zzalj.zzQN = (String) obj;
            } else if (obj instanceof Bundle) {
                zzbVar.zzalj.zzalo = zzh((Bundle) obj);
            } else {
                Log.e("AppDataSearchClient", "Unsupported value: " + obj);
            }
            arrayList.add(zzbVar);
        }
        if (bundle.containsKey("type")) {
            zzcVar.type = bundle.getString("type");
        }
        zzcVar.zzalk = (zzop.zzb[]) arrayList.toArray(new zzop.zzb[arrayList.size()]);
        return zzcVar;
    }
}
