package com.google.android.gms.internal;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class zzar extends zzao {
    private MessageDigest zzoH;

    byte[] zza(String[] strArr) {
        byte[] bArr = new byte[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            bArr[i] = zze(zzaq.zzo(strArr[i]));
        }
        return bArr;
    }

    byte zze(int i) {
        return (byte) ((((i & 255) ^ ((65280 & i) >> 8)) ^ ((16711680 & i) >> 16)) ^ (((-16777216) & i) >> 24));
    }

    @Override // com.google.android.gms.internal.zzao
    public byte[] zzl(String str) {
        byte[] bArr;
        byte[] bArrZza = zza(str.split(" "));
        this.zzoH = zzby();
        synchronized (this.zznh) {
            if (this.zzoH == null) {
                bArr = new byte[0];
            } else {
                this.zzoH.reset();
                this.zzoH.update(bArrZza);
                byte[] bArrDigest = this.zzoH.digest();
                bArr = new byte[bArrDigest.length <= 4 ? bArrDigest.length : 4];
                System.arraycopy(bArrDigest, 0, bArr, 0, bArr.length);
            }
        }
        return bArr;
    }
}
