package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
public class zzem {
    public void zza(Context context, zzeo zzeoVar) {
        zza(context, zzeoVar, true);
    }

    public void zza(Context context, zzeo zzeoVar, boolean z) {
        if (zzeoVar.zzuw == 4 && zzeoVar.zzup == null) {
            if (zzeoVar.zzuo != null) {
                zzeoVar.zzuo.onAdClicked();
            }
            zzab.zzaJ().zza(context, zzeoVar.zzun, zzeoVar.zzuv);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, AdActivity.CLASS_NAME);
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", zzeoVar.zzlP.zzzK);
        intent.putExtra("shouldCallOnOverlayOpened", z);
        zzeo.zza(intent, zzeoVar);
        if (!zzme.zzkk()) {
            intent.addFlags(524288);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
        }
        context.startActivity(intent);
    }
}
