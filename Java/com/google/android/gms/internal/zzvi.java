package com.google.android.gms.internal;

import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class zzvi {
    public static zzvh zzaBX = new zzvh() { // from class: com.google.android.gms.internal.zzvi.1
        @Override // com.google.android.gms.internal.zzvh
        public Object zzn(byte[] bArr) throws zzvl.zzg {
            if (bArr == null) {
                throw new zzvl.zzg("Cannot parse a null byte[]");
            }
            if (bArr.length == 0) {
                throw new zzvl.zzg("Cannot parse a 0 length byte[]");
            }
            try {
                zzvl.zzc zzcVarZzdd = zzvf.zzdd(new String(bArr));
                if (zzcVarZzdd != null) {
                    com.google.android.gms.tagmanager.zzbf.zzab("The container was successfully parsed from the resource");
                }
                return zzcVarZzdd;
            } catch (zzvl.zzg e) {
                throw new zzvl.zzg("The resource data is invalid. The container cannot be extracted from the binary data");
            } catch (JSONException e2) {
                throw new zzvl.zzg("The resource data is corrupted. The container cannot be extracted from the binary data");
            }
        }
    };
}
