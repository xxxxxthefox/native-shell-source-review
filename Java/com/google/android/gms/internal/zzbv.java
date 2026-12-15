package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzbv {
    private String zzqa;
    private List<String> zzqb;
    private int zzqc;

    public zzbv() {
        this(zzca.zzql.zzbY(), new ArrayList(), -1);
    }

    public zzbv(String str, List<String> list) {
        this(str, list, -1);
    }

    public zzbv(String str, List<String> list, int i) {
        this.zzqc = -1;
        this.zzqb = list == null ? new ArrayList<>() : list;
        this.zzqa = TextUtils.isEmpty(str) ? zzca.zzql.zzbY() : str;
        this.zzqc = i;
    }

    public String zzbV() {
        return this.zzqa;
    }

    public List<String> zzbW() {
        return this.zzqb;
    }

    public int zzbX() {
        return this.zzqc;
    }
}
