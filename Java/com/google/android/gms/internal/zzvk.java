package com.google.android.gms.internal;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class zzvk implements Result {
    private final zza zzaBZ;

    public static class zza {
        private final Status zzHb;
        private final EnumC0139zza zzaCa;
        private final byte[] zzaCb;
        private final long zzaCc;
        private final zzve zzaCd;
        private final zzvl.zzc zzaCe;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzvk$zza$zza, reason: collision with other inner class name */
        public enum EnumC0139zza {
            NETWORK,
            DISK,
            DEFAULT
        }

        public zza(Status status, zzve zzveVar, EnumC0139zza enumC0139zza) {
            this(status, zzveVar, null, null, enumC0139zza, 0L);
        }

        public zza(Status status, zzve zzveVar, byte[] bArr, zzvl.zzc zzcVar, EnumC0139zza enumC0139zza, long j) {
            this.zzHb = status;
            this.zzaCd = zzveVar;
            this.zzaCb = bArr;
            this.zzaCe = zzcVar;
            this.zzaCa = enumC0139zza;
            this.zzaCc = j;
        }

        public Status getStatus() {
            return this.zzHb;
        }

        public EnumC0139zza zzup() {
            return this.zzaCa;
        }

        public byte[] zzuq() {
            return this.zzaCb;
        }

        public zzve zzur() {
            return this.zzaCd;
        }

        public zzvl.zzc zzus() {
            return this.zzaCe;
        }

        public long zzut() {
            return this.zzaCc;
        }
    }

    public zzvk(zza zzaVar) {
        this.zzaBZ = zzaVar;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzaBZ.getStatus();
    }

    public zza zzuo() {
        return this.zzaBZ;
    }
}
