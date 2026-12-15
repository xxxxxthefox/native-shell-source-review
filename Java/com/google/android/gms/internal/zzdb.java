package com.google.android.gms.internal;

import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.facebook.internal.NativeProtocol;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdb implements zzcv {
    private static int zza(DisplayMetrics displayMetrics, Map<String, String> map, String str, int i) {
        String str2 = map.get(str);
        if (str2 == null) {
            return i;
        }
        try {
            return zzbe.zzbD().zza(displayMetrics, Integer.parseInt(str2));
        } catch (NumberFormatException e) {
            zzhx.zzac("Could not parse " + str + " in a video GMSG: " + str2);
            return i;
        }
    }

    @Override // com.google.android.gms.internal.zzcv
    public void zza(zzic zzicVar, Map<String, String> map) {
        String str = map.get(NativeProtocol.WEB_DIALOG_ACTION);
        if (str == null) {
            zzhx.zzac("Action missing from video GMSG.");
            return;
        }
        zzel zzelVarZzeF = zzicVar.zzeF();
        if (zzelVarZzeF == null) {
            zzhx.zzac("Could not get ad overlay for a video GMSG.");
            return;
        }
        boolean zEqualsIgnoreCase = "new".equalsIgnoreCase(str);
        boolean zEqualsIgnoreCase2 = "position".equalsIgnoreCase(str);
        if (zEqualsIgnoreCase || zEqualsIgnoreCase2) {
            DisplayMetrics displayMetrics = zzicVar.getContext().getResources().getDisplayMetrics();
            int iZza = zza(displayMetrics, map, "x", 0);
            int iZza2 = zza(displayMetrics, map, "y", 0);
            int iZza3 = zza(displayMetrics, map, "w", -1);
            int iZza4 = zza(displayMetrics, map, "h", -1);
            if (zEqualsIgnoreCase && zzelVarZzeF.zzdb() == null) {
                zzelVarZzeF.zzf(iZza, iZza2, iZza3, iZza4);
                return;
            } else {
                zzelVarZzeF.zze(iZza, iZza2, iZza3, iZza4);
                return;
            }
        }
        zzeq zzeqVarZzdb = zzelVarZzeF.zzdb();
        if (zzeqVarZzdb == null) {
            zzeq.zza(zzicVar, "no_video_view", (String) null);
            return;
        }
        if ("click".equalsIgnoreCase(str)) {
            DisplayMetrics displayMetrics2 = zzicVar.getContext().getResources().getDisplayMetrics();
            int iZza5 = zza(displayMetrics2, map, "x", 0);
            int iZza6 = zza(displayMetrics2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iZza5, iZza6, 0);
            zzeqVarZzdb.zzb(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if ("controls".equalsIgnoreCase(str)) {
            String str2 = map.get("enabled");
            if (str2 == null) {
                zzhx.zzac("Enabled parameter missing from controls video GMSG.");
                return;
            } else {
                zzeqVarZzdb.zzu(Boolean.parseBoolean(str2));
                return;
            }
        }
        if ("currentTime".equalsIgnoreCase(str)) {
            String str3 = map.get("time");
            if (str3 == null) {
                zzhx.zzac("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzeqVarZzdb.seekTo((int) (Float.parseFloat(str3) * 1000.0f));
                return;
            } catch (NumberFormatException e) {
                zzhx.zzac("Could not parse time parameter from currentTime video GMSG: " + str3);
                return;
            }
        }
        if ("hide".equalsIgnoreCase(str)) {
            zzeqVarZzdb.setVisibility(4);
            return;
        }
        if ("load".equalsIgnoreCase(str)) {
            zzeqVarZzdb.zzdo();
            return;
        }
        if ("pause".equalsIgnoreCase(str)) {
            zzeqVarZzdb.pause();
            return;
        }
        if ("play".equalsIgnoreCase(str)) {
            zzeqVarZzdb.play();
            return;
        }
        if ("show".equalsIgnoreCase(str)) {
            zzeqVarZzdb.setVisibility(0);
        } else if ("src".equalsIgnoreCase(str)) {
            zzeqVarZzdb.zzK(map.get("src"));
        } else {
            zzhx.zzac("Unknown video action: " + str);
        }
    }
}
