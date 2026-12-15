package com.google.android.gms.tagmanager;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzba extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.LANGUAGE.toString();

    public zzba() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String language;
        Locale locale = Locale.getDefault();
        if (locale != null && (language = locale.getLanguage()) != null) {
            return zzde.zzx(language.toLowerCase());
        }
        return zzde.zzuf();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ String zzth() {
        return super.zzth();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ Set zzti() {
        return super.zzti();
    }
}
