package com.google.android.gms.internal;

import com.facebook.internal.NativeProtocol;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzcf {
    private static int zzrd;
    private final Object zznh = new Object();
    final String zzrc;
    private final LinkedList<zzce> zzre;
    private zzce zzrf;

    public zzcf(String str) {
        this.zzrc = str;
        zzrd = zzca.zzqz.get().intValue();
        synchronized (this.zznh) {
            this.zzre = new LinkedList<>();
        }
    }

    private zzce zza(long j) {
        return new zzce(j, null, null);
    }

    private static Map<String, String> zza(String str, StringBuilder sb) {
        LinkedHashMap linkedHashMap = null;
        if (sb.length() > 0) {
            linkedHashMap = new LinkedHashMap();
            if (str != null) {
                linkedHashMap.put(NativeProtocol.WEB_DIALOG_ACTION, str);
            }
            sb.setLength(sb.length() - 1);
            linkedHashMap.put("it", sb.toString());
        }
        return linkedHashMap;
    }

    public static Map<String, String> zza(zzcf... zzcfVarArr) throws IllegalArgumentException {
        String str = null;
        StringBuilder sb = new StringBuilder(zzrd * 10 * 20);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= zzcfVarArr.length) {
                return zza(str, sb);
            }
            Map<String, String> mapZzcs = zzcfVarArr[i2].zzcs();
            if (mapZzcs != null) {
                if (i2 == 0) {
                    str = mapZzcs.get(NativeProtocol.WEB_DIALOG_ACTION);
                    sb.append(mapZzcs.get("it")).append(",");
                } else {
                    if ((!mapZzcs.containsKey(NativeProtocol.WEB_DIALOG_ACTION) && str != null) || (mapZzcs.containsKey(NativeProtocol.WEB_DIALOG_ACTION) && !mapZzcs.get(NativeProtocol.WEB_DIALOG_ACTION).equals(str))) {
                        throw new IllegalArgumentException("Can not merge report items for the tickers with different action names.");
                    }
                    sb.append(mapZzcs.get("it")).append(",");
                }
            }
            i = i2 + 1;
        }
    }

    private boolean zza(zzce zzceVar, long j, String... strArr) {
        synchronized (this.zznh) {
            for (String str : strArr) {
                this.zzre.add(new zzce(j, str, zzceVar));
            }
        }
        return true;
    }

    public boolean zza(zzce zzceVar, String... strArr) {
        if (!zzab.zzaR().zzcd() || zzceVar == null) {
            return false;
        }
        return zza(zzceVar, zzab.zzaQ().elapsedRealtime(), strArr);
    }

    public zzce zzcq() {
        if (zzab.zzaR().zzcd()) {
            return zza(zzab.zzaQ().elapsedRealtime());
        }
        return null;
    }

    public void zzcr() {
        this.zzrf = zzcq();
    }

    Map<String, String> zzcs() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.zznh) {
            for (zzce zzceVar : this.zzre) {
                Long lZzcn = zzceVar.zzcn();
                String strZzco = zzceVar.zzco();
                zzce zzceVarZzcp = zzceVar.zzcp();
                if (zzceVarZzcp != null && lZzcn.longValue() > 0) {
                    sb.append(strZzco).append('.').append(lZzcn.longValue() - zzceVarZzcp.zzcn().longValue()).append(',');
                }
            }
            this.zzre.clear();
        }
        return zza(this.zzrc, sb);
    }

    public String zzct() {
        return this.zzrc;
    }

    public zzce zzcu() {
        return this.zzrf;
    }
}
