package com.google.android.gms.tagmanager;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class zzaj {
    private final Set<String> zzayG;
    private final String zzayH;

    public zzaj(String str, String... strArr) {
        this.zzayH = str;
        this.zzayG = new HashSet(strArr.length);
        for (String str2 : strArr) {
            this.zzayG.add(str2);
        }
    }

    public abstract com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map);

    boolean zzb(Set<String> set) {
        return set.containsAll(this.zzayG);
    }

    public abstract boolean zzsD();

    public String zzth() {
        return this.zzayH;
    }

    public Set<String> zzti() {
        return this.zzayG;
    }
}
