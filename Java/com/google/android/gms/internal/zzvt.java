package com.google.android.gms.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzvt {
    private zzvj zzaCG;
    private zzvh zzaCH;
    private zzlv zzmW;

    public enum zza {
        NOT_AVAILABLE,
        IO_ERROR,
        SERVER_ERROR
    }

    public class zzb {
        private final Object zzaCM;
        private final zzvk.zza.EnumC0139zza zzaCa;
        private final long zzaCc;

        public Object zzuP() {
            return this.zzaCM;
        }

        public zzvk.zza.EnumC0139zza zzup() {
            return this.zzaCa;
        }

        public long zzut() {
            return this.zzaCc;
        }
    }

    public zzvt(zzvj zzvjVar, zzvh zzvhVar) {
        this(zzvjVar, zzvhVar, zzlx.zzkc());
    }

    public zzvt(zzvj zzvjVar, zzvh zzvhVar, zzlv zzlvVar) {
        com.google.android.gms.common.internal.zzx.zzO(zzvjVar.zzun().size() == 1);
        this.zzaCG = zzvjVar;
        this.zzaCH = zzvhVar;
        this.zzmW = zzlvVar;
    }

    protected abstract zzb zza(zzve zzveVar);

    protected abstract void zza(zzvk zzvkVar);

    public void zza(zza zzaVar) {
        com.google.android.gms.tagmanager.zzbf.zzZ("ResourceManager: Failed to download a resource: " + zzaVar.name());
        zzve zzveVar = this.zzaCG.zzun().get(0);
        zzb zzbVarZza = zza(zzveVar);
        zza(new zzvk((zzbVarZza == null || !(zzbVarZza.zzuP() instanceof zzvl.zzc)) ? new zzvk.zza(Status.zzNq, zzveVar, zzvk.zza.EnumC0139zza.NETWORK) : new zzvk.zza(Status.zzNo, zzveVar, null, (zzvl.zzc) zzbVarZza.zzuP(), zzbVarZza.zzup(), zzbVarZza.zzut())));
    }

    public void zzo(byte[] bArr) {
        long j;
        zzvk.zza.EnumC0139zza enumC0139zzaZzup;
        Object obj;
        com.google.android.gms.tagmanager.zzbf.zzab("ResourceManager: Resource downloaded from Network: " + this.zzaCG.getId());
        zzve zzveVar = this.zzaCG.zzun().get(0);
        zzvk.zza.EnumC0139zza enumC0139zzaZzup2 = zzvk.zza.EnumC0139zza.NETWORK;
        Object objZzn = null;
        try {
            objZzn = this.zzaCH.zzn(bArr);
            long jCurrentTimeMillis = this.zzmW.currentTimeMillis();
            if (objZzn == null) {
                com.google.android.gms.tagmanager.zzbf.zzaa("Parsed resource from network is null");
                zzb zzbVarZza = zza(zzveVar);
                if (zzbVarZza != null) {
                    objZzn = zzbVarZza.zzuP();
                    enumC0139zzaZzup2 = zzbVarZza.zzup();
                    jCurrentTimeMillis = zzbVarZza.zzut();
                }
            }
            j = jCurrentTimeMillis;
            enumC0139zzaZzup = enumC0139zzaZzup2;
            obj = objZzn;
        } catch (zzvl.zzg e) {
            com.google.android.gms.tagmanager.zzbf.zzaa("Resource from network is corrupted");
            zzb zzbVarZza2 = zza(zzveVar);
            if (zzbVarZza2 != null) {
                Object objZzuP = zzbVarZza2.zzuP();
                j = 0;
                enumC0139zzaZzup = zzbVarZza2.zzup();
                obj = objZzuP;
            } else {
                j = 0;
                enumC0139zzaZzup = enumC0139zzaZzup2;
                obj = objZzn;
            }
        }
        zza(new zzvk(obj != null ? new zzvk.zza(Status.zzNo, zzveVar, bArr, (zzvl.zzc) obj, enumC0139zzaZzup, j) : new zzvk.zza(Status.zzNq, zzveVar, zzvk.zza.EnumC0139zza.NETWORK)));
    }
}
