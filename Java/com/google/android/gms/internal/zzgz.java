package com.google.android.gms.internal;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzgz {
    private String zzrm;
    private List<String> zzwY;
    private String zzxC;
    private String zzxD;
    private List<String> zzxE;
    private String zzxF;
    private String zzxG;
    private List<String> zzxH;
    private long zzxI = -1;
    private boolean zzxJ = false;
    private final long zzxK = -1;
    private long zzxL = -1;
    private int mOrientation = -1;
    private boolean zzxM = false;
    private boolean zzxN = false;
    private boolean zzxO = false;
    private boolean zzxP = true;

    static String zza(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    static long zzb(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list != null && !list.isEmpty()) {
            String str2 = list.get(0);
            try {
                return (long) (Float.parseFloat(str2) * 1000.0f);
            } catch (NumberFormatException e) {
                zzhx.zzac("Could not parse float from " + str + " header: " + str2);
            }
        }
        return -1L;
    }

    static List<String> zzc(Map<String, List<String>> map, String str) {
        String str2;
        List<String> list = map.get(str);
        if (list == null || list.isEmpty() || (str2 = list.get(0)) == null) {
            return null;
        }
        return Arrays.asList(str2.trim().split("\\s+"));
    }

    private boolean zzd(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        return (list == null || list.isEmpty() || !Boolean.valueOf(list.get(0)).booleanValue()) ? false : true;
    }

    private void zzi(Map<String, List<String>> map) {
        this.zzxC = zza(map, "X-Afma-Ad-Size");
    }

    private void zzj(Map<String, List<String>> map) {
        List<String> listZzc = zzc(map, "X-Afma-Click-Tracking-Urls");
        if (listZzc != null) {
            this.zzxE = listZzc;
        }
    }

    private void zzk(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Debug-Dialog");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzxF = list.get(0);
    }

    private void zzl(Map<String, List<String>> map) {
        List<String> listZzc = zzc(map, "X-Afma-Tracking-Urls");
        if (listZzc != null) {
            this.zzxH = listZzc;
        }
    }

    private void zzm(Map<String, List<String>> map) {
        long jZzb = zzb(map, "X-Afma-Interstitial-Timeout");
        if (jZzb != -1) {
            this.zzxI = jZzb;
        }
    }

    private void zzn(Map<String, List<String>> map) {
        this.zzxG = zza(map, "X-Afma-ActiveView");
    }

    private void zzo(Map<String, List<String>> map) {
        this.zzxN |= zzd(map, "X-Afma-Native");
    }

    private void zzp(Map<String, List<String>> map) {
        this.zzxM |= zzd(map, "X-Afma-Custom-Rendering-Allowed");
    }

    private void zzq(Map<String, List<String>> map) {
        this.zzxJ |= zzd(map, "X-Afma-Mediation");
    }

    private void zzr(Map<String, List<String>> map) {
        List<String> listZzc = zzc(map, "X-Afma-Manual-Tracking-Urls");
        if (listZzc != null) {
            this.zzwY = listZzc;
        }
    }

    private void zzs(Map<String, List<String>> map) {
        long jZzb = zzb(map, "X-Afma-Refresh-Rate");
        if (jZzb != -1) {
            this.zzxL = jZzb;
        }
    }

    private void zzt(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Orientation");
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = list.get(0);
        if ("portrait".equalsIgnoreCase(str)) {
            this.mOrientation = zzab.zzaO().zzey();
        } else if ("landscape".equalsIgnoreCase(str)) {
            this.mOrientation = zzab.zzaO().zzex();
        }
    }

    private void zzu(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Use-HTTPS");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzxO = Boolean.valueOf(list.get(0)).booleanValue();
    }

    private void zzv(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Content-Url-Opted-Out");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzxP = Boolean.valueOf(list.get(0)).booleanValue();
    }

    public void zza(String str, Map<String, List<String>> map, String str2) {
        this.zzxD = str;
        this.zzrm = str2;
        zzh(map);
    }

    public void zzh(Map<String, List<String>> map) {
        zzi(map);
        zzj(map);
        zzk(map);
        zzl(map);
        zzm(map);
        zzq(map);
        zzr(map);
        zzs(map);
        zzt(map);
        zzn(map);
        zzu(map);
        zzp(map);
        zzo(map);
        zzv(map);
    }

    public zzgq zzi(long j) {
        return new zzgq(this.zzxD, this.zzrm, this.zzxE, this.zzxH, this.zzxI, this.zzxJ, -1L, this.zzwY, this.zzxL, this.mOrientation, this.zzxC, j, this.zzxF, this.zzxG, this.zzxM, this.zzxN, this.zzxO, this.zzxP, false);
    }
}
