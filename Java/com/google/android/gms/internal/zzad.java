package com.google.android.gms.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzad {
    private final String zznc;
    private final JSONObject zznd;
    private final String zzne;
    private final String zznf;
    private final boolean zzng;

    public zzad(String str, zzhy zzhyVar, String str2, JSONObject jSONObject, boolean z) {
        this.zznf = zzhyVar.zzzH;
        this.zznd = jSONObject;
        this.zzne = str;
        this.zznc = str2;
        this.zzng = z;
    }

    public String zzaW() {
        return this.zznc;
    }

    public String zzaX() {
        return this.zznf;
    }

    public JSONObject zzaY() {
        return this.zznd;
    }

    public String zzaZ() {
        return this.zzne;
    }

    public boolean zzba() {
        return this.zzng;
    }
}
