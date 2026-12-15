package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractPendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzlv;
import com.google.android.gms.internal.zzlx;
import com.google.android.gms.internal.zzvd;
import com.google.android.gms.internal.zzvg;
import com.google.android.gms.internal.zzvk;
import com.google.android.gms.internal.zzvl;

/* JADX INFO: loaded from: classes.dex */
public class zzo extends AbstractPendingResult<ContainerHolder> {
    private final Context mContext;
    private final Looper zzMc;
    private long zzaxB;
    private final TagManager zzaxI;
    private final zzd zzaxL;
    private final zzcc zzaxM;
    private final int zzaxN;
    private zzf zzaxO;
    private zzvg zzaxP;
    private volatile zzn zzaxQ;
    private volatile boolean zzaxR;
    private com.google.android.gms.internal.zzc.zzj zzaxS;
    private String zzaxT;
    private zze zzaxU;
    private zza zzaxV;
    private final String zzaxw;
    private final zzlv zzmW;

    interface zza {
        boolean zzb(Container container);
    }

    private class zzb implements zzbe<zzvd.zza> {
        private zzb() {
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zzo(zzvd.zza zzaVar) {
            com.google.android.gms.internal.zzc.zzj zzjVar;
            if (zzaVar.zzaBL != null) {
                zzjVar = zzaVar.zzaBL;
            } else {
                com.google.android.gms.internal.zzc.zzf zzfVar = zzaVar.zzgs;
                zzjVar = new com.google.android.gms.internal.zzc.zzj();
                zzjVar.zzgs = zzfVar;
                zzjVar.zzgr = null;
                zzjVar.zzgt = zzfVar.version;
            }
            zzo.this.zza(zzjVar, zzaVar.zzaBK, true);
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        public void zza(zzbe.zza zzaVar) {
            if (zzo.this.zzaxR) {
                return;
            }
            zzo.this.zzF(0L);
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        public void zzsR() {
        }
    }

    private class zzc implements zzbe<com.google.android.gms.internal.zzc.zzj> {
        private zzc() {
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        public void zza(zzbe.zza zzaVar) {
            synchronized (zzo.this) {
                if (!zzo.this.isReady()) {
                    if (zzo.this.zzaxQ != null) {
                        zzo.this.setResult(zzo.this.zzaxQ);
                    } else {
                        zzo.this.setResult(zzo.this.createFailedResult(Status.zzNr));
                    }
                }
            }
            zzo.this.zzF(3600000L);
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public void zzo(com.google.android.gms.internal.zzc.zzj zzjVar) {
            synchronized (zzo.this) {
                if (zzjVar.zzgs == null) {
                    if (zzo.this.zzaxS.zzgs == null) {
                        zzbf.zzZ("Current resource is null; network resource is also null");
                        zzo.this.zzF(3600000L);
                        return;
                    }
                    zzjVar.zzgs = zzo.this.zzaxS.zzgs;
                }
                zzo.this.zza(zzjVar, zzo.this.zzmW.currentTimeMillis(), false);
                zzbf.zzab("setting refresh time to current time: " + zzo.this.zzaxB);
                if (!zzo.this.zzsQ()) {
                    zzo.this.zza(zzjVar);
                }
            }
        }

        @Override // com.google.android.gms.tagmanager.zzbe
        public void zzsR() {
        }
    }

    private class zzd implements zzn.zza {
        private zzd() {
        }

        @Override // com.google.android.gms.tagmanager.zzn.zza
        public void zzcQ(String str) {
            zzo.this.zzcQ(str);
        }

        @Override // com.google.android.gms.tagmanager.zzn.zza
        public String zzsK() {
            return zzo.this.zzsK();
        }

        @Override // com.google.android.gms.tagmanager.zzn.zza
        public void zzsM() {
            if (zzo.this.zzaxM.zzgv()) {
                zzo.this.zzF(0L);
            }
        }
    }

    interface zze extends Releasable {
        void zza(zzbe<com.google.android.gms.internal.zzc.zzj> zzbeVar);

        void zzcT(String str);

        void zze(long j, String str);
    }

    interface zzf extends Releasable {
        void zza(zzbe<zzvd.zza> zzbeVar);

        void zzb(zzvd.zza zzaVar);

        zzvl.zzc zzhc(int i);

        void zzsS();
    }

    zzo(Context context, TagManager tagManager, Looper looper, String str, int i, zzf zzfVar, zze zzeVar, zzvg zzvgVar, zzlv zzlvVar, zzcc zzccVar) {
        super(looper == null ? Looper.getMainLooper() : looper);
        this.mContext = context;
        this.zzaxI = tagManager;
        this.zzMc = looper == null ? Looper.getMainLooper() : looper;
        this.zzaxw = str;
        this.zzaxN = i;
        this.zzaxO = zzfVar;
        this.zzaxU = zzeVar;
        this.zzaxP = zzvgVar;
        this.zzaxL = new zzd();
        this.zzaxS = new com.google.android.gms.internal.zzc.zzj();
        this.zzmW = zzlvVar;
        this.zzaxM = zzccVar;
        if (zzsQ()) {
            zzcQ(zzca.zztx().zztz());
        }
    }

    public zzo(Context context, TagManager tagManager, Looper looper, String str, int i, zzr zzrVar) {
        this(context, tagManager, looper, str, i, new zzcm(context, str), new zzcl(context, str, zzrVar), new zzvg(context), zzlx.zzkc(), new zzbd(30, 900000L, 5000L, "refreshing", zzlx.zzkc()));
        this.zzaxP.zzdx(zzrVar.zzsT());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void zzF(long j) {
        if (this.zzaxU == null) {
            zzbf.zzac("Refresh requested, but no network load scheduler.");
        } else {
            this.zzaxU.zze(j, this.zzaxS.zzgt);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void zza(com.google.android.gms.internal.zzc.zzj zzjVar) {
        if (this.zzaxO != null) {
            zzvd.zza zzaVar = new zzvd.zza();
            zzaVar.zzaBK = this.zzaxB;
            zzaVar.zzgs = new com.google.android.gms.internal.zzc.zzf();
            zzaVar.zzaBL = zzjVar;
            this.zzaxO.zzb(zzaVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void zza(com.google.android.gms.internal.zzc.zzj zzjVar, long j, boolean z) {
        if (z) {
            if (!this.zzaxR) {
            }
        }
        if (!isReady() || this.zzaxQ == null) {
        }
        this.zzaxS = zzjVar;
        this.zzaxB = j;
        zzF(Math.max(0L, Math.min(43200000L, (this.zzaxB + 43200000) - this.zzmW.currentTimeMillis())));
        Container container = new Container(this.mContext, this.zzaxI.getDataLayer(), this.zzaxw, j, zzjVar);
        if (this.zzaxQ == null) {
            this.zzaxQ = new zzn(this.zzaxI, this.zzMc, container, this.zzaxL);
        } else {
            this.zzaxQ.zza(container);
        }
        if (!isReady() && this.zzaxV.zzb(container)) {
            setResult(this.zzaxQ);
        }
    }

    private void zzag(final boolean z) {
        this.zzaxO.zza(new zzb());
        this.zzaxU.zza(new zzc());
        zzvl.zzc zzcVarZzhc = this.zzaxO.zzhc(this.zzaxN);
        if (zzcVarZzhc != null) {
            this.zzaxQ = new zzn(this.zzaxI, this.zzMc, new Container(this.mContext, this.zzaxI.getDataLayer(), this.zzaxw, 0L, zzcVarZzhc), this.zzaxL);
        }
        this.zzaxV = new zza() { // from class: com.google.android.gms.tagmanager.zzo.3
            @Override // com.google.android.gms.tagmanager.zzo.zza
            public boolean zzb(Container container) {
                if (z) {
                    return container.getLastRefreshTime() + 43200000 >= zzo.this.zzmW.currentTimeMillis();
                }
                return !container.isDefault();
            }
        };
        if (zzsQ()) {
            this.zzaxU.zze(0L, "");
        } else {
            this.zzaxO.zzsS();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzsQ() {
        zzca zzcaVarZztx = zzca.zztx();
        return (zzcaVarZztx.zzty() == zzca.zza.CONTAINER || zzcaVarZztx.zzty() == zzca.zza.CONTAINER_DEBUG) && this.zzaxw.equals(zzcaVarZztx.getContainerId());
    }

    public void load(final String resourceIdParameterName) {
        this.zzaxP.zza(this.zzaxw, this.zzaxN != -1 ? Integer.valueOf(this.zzaxN) : null, resourceIdParameterName, new zzvg.zza() { // from class: com.google.android.gms.tagmanager.zzo.1
            @Override // com.google.android.gms.internal.zzvg.zza
            public void zza(zzvk zzvkVar) {
                if (zzvkVar.getStatus() != Status.zzNo) {
                    zzbf.zzZ("Load request failed for the container " + zzo.this.zzaxw);
                    zzo.this.setResult(zzo.this.createFailedResult(Status.zzNq));
                    return;
                }
                zzvl.zzc zzcVarZzus = zzvkVar.zzuo().zzus();
                if (zzcVarZzus == null) {
                    zzbf.zzZ("Response doesn't have the requested container");
                    zzo.this.setResult(zzo.this.createFailedResult(new Status(8, "Response doesn't have the requested container", null)));
                } else {
                    zzo.this.zzaxQ = new zzn(zzo.this.zzaxI, zzo.this.zzMc, new Container(zzo.this.mContext, zzo.this.zzaxI.getDataLayer(), zzo.this.zzaxw, zzvkVar.zzuo().zzut(), zzcVarZzus), new zzn.zza() { // from class: com.google.android.gms.tagmanager.zzo.1.1
                        @Override // com.google.android.gms.tagmanager.zzn.zza
                        public void zzcQ(String str) {
                            zzo.this.zzcQ(str);
                        }

                        @Override // com.google.android.gms.tagmanager.zzn.zza
                        public String zzsK() {
                            return zzo.this.zzsK();
                        }

                        @Override // com.google.android.gms.tagmanager.zzn.zza
                        public void zzsM() {
                            if (zzo.this.zzaxM.zzgv()) {
                                zzo.this.load(resourceIdParameterName);
                            }
                        }
                    });
                    zzo.this.setResult(zzo.this.zzaxQ);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.AbstractPendingResult
    /* JADX INFO: renamed from: zzaN, reason: merged with bridge method [inline-methods] */
    public ContainerHolder createFailedResult(Status status) {
        if (this.zzaxQ != null) {
            return this.zzaxQ;
        }
        if (status == Status.zzNr) {
            zzbf.zzZ("timer expired: setting result to failure");
        }
        return new zzn(status);
    }

    synchronized void zzcQ(String str) {
        this.zzaxT = str;
        if (this.zzaxU != null) {
            this.zzaxU.zzcT(str);
        }
    }

    synchronized String zzsK() {
        return this.zzaxT;
    }

    public void zzsN() {
        zzvl.zzc zzcVarZzhc = this.zzaxO.zzhc(this.zzaxN);
        if (zzcVarZzhc != null) {
            setResult(new zzn(this.zzaxI, this.zzMc, new Container(this.mContext, this.zzaxI.getDataLayer(), this.zzaxw, 0L, zzcVarZzhc), new zzn.zza() { // from class: com.google.android.gms.tagmanager.zzo.2
                @Override // com.google.android.gms.tagmanager.zzn.zza
                public void zzcQ(String str) {
                    zzo.this.zzcQ(str);
                }

                @Override // com.google.android.gms.tagmanager.zzn.zza
                public String zzsK() {
                    return zzo.this.zzsK();
                }

                @Override // com.google.android.gms.tagmanager.zzn.zza
                public void zzsM() {
                    zzbf.zzac("Refresh ignored: container loaded as default only.");
                }
            }));
        } else {
            zzbf.zzZ("Default was requested, but no default container was found");
            setResult(createFailedResult(new Status(10, "Default was requested, but no default container was found", null)));
        }
        this.zzaxU = null;
        this.zzaxO = null;
    }

    public void zzsO() {
        zzag(false);
    }

    public void zzsP() {
        zzag(true);
    }
}
