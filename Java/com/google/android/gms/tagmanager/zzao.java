package com.google.android.gms.tagmanager;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzao extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.HASH.toString();
    private static final String zzayC = com.google.android.gms.internal.zzb.ARG0.toString();
    private static final String zzayI = com.google.android.gms.internal.zzb.ALGORITHM.toString();
    private static final String zzayE = com.google.android.gms.internal.zzb.INPUT_FORMAT.toString();

    public zzao() {
        super(ID, zzayC);
    }

    private byte[] zze(String str, byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        byte[] bArrZzcL;
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzayC);
        if (zzaVar == null || zzaVar == zzde.zzuf()) {
            return zzde.zzuf();
        }
        String strZzg = zzde.zzg(zzaVar);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzayI);
        String strZzg2 = zzaVar2 == null ? "MD5" : zzde.zzg(zzaVar2);
        com.google.android.gms.internal.zzd.zza zzaVar3 = map.get(zzayE);
        String strZzg3 = zzaVar3 == null ? "text" : zzde.zzg(zzaVar3);
        if ("text".equals(strZzg3)) {
            bArrZzcL = strZzg.getBytes();
        } else {
            if (!"base16".equals(strZzg3)) {
                zzbf.zzZ("Hash: unknown input format: " + strZzg3);
                return zzde.zzuf();
            }
            bArrZzcL = zzj.zzcL(strZzg);
        }
        try {
            return zzde.zzx(zzj.zze(zze(strZzg2, bArrZzcL)));
        } catch (NoSuchAlgorithmException e) {
            zzbf.zzZ("Hash: unknown algorithm: " + strZzg2);
            return zzde.zzuf();
        }
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
