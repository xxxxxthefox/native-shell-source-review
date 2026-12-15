package com.google.android.gms.tagmanager;

import android.util.Base64;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzac extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.ENCODE.toString();
    private static final String zzayC = com.google.android.gms.internal.zzb.ARG0.toString();
    private static final String zzayD = com.google.android.gms.internal.zzb.NO_PADDING.toString();
    private static final String zzayE = com.google.android.gms.internal.zzb.INPUT_FORMAT.toString();
    private static final String zzayF = com.google.android.gms.internal.zzb.OUTPUT_FORMAT.toString();

    public zzac() {
        super(ID, zzayC);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        byte[] bArrDecode;
        String strEncodeToString;
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzayC);
        if (zzaVar == null || zzaVar == zzde.zzuf()) {
            return zzde.zzuf();
        }
        String strZzg = zzde.zzg(zzaVar);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzayE);
        String strZzg2 = zzaVar2 == null ? "text" : zzde.zzg(zzaVar2);
        com.google.android.gms.internal.zzd.zza zzaVar3 = map.get(zzayF);
        String strZzg3 = zzaVar3 == null ? "base16" : zzde.zzg(zzaVar3);
        com.google.android.gms.internal.zzd.zza zzaVar4 = map.get(zzayD);
        int i = (zzaVar4 == null || !zzde.zzk(zzaVar4).booleanValue()) ? 2 : 3;
        try {
            if ("text".equals(strZzg2)) {
                bArrDecode = strZzg.getBytes();
            } else if ("base16".equals(strZzg2)) {
                bArrDecode = zzj.zzcL(strZzg);
            } else if ("base64".equals(strZzg2)) {
                bArrDecode = Base64.decode(strZzg, i);
            } else {
                if (!"base64url".equals(strZzg2)) {
                    zzbf.zzZ("Encode: unknown input format: " + strZzg2);
                    return zzde.zzuf();
                }
                bArrDecode = Base64.decode(strZzg, i | 8);
            }
            if ("base16".equals(strZzg3)) {
                strEncodeToString = zzj.zze(bArrDecode);
            } else if ("base64".equals(strZzg3)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i);
            } else {
                if (!"base64url".equals(strZzg3)) {
                    zzbf.zzZ("Encode: unknown output format: " + strZzg3);
                    return zzde.zzuf();
                }
                strEncodeToString = Base64.encodeToString(bArrDecode, i | 8);
            }
            return zzde.zzx(strEncodeToString);
        } catch (IllegalArgumentException e) {
            zzbf.zzZ("Encode: invalid input:");
            return zzde.zzuf();
        }
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
