package com.google.android.gms.tagmanager;

import android.content.Context;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.internal.zzvl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class zzco {
    private static final zzbv<com.google.android.gms.internal.zzd.zza> zzazW = new zzbv<>(zzde.zzuf(), true);
    private final Map<String, zzaj> zzaAa;
    private final Map<String, zzaj> zzaAb;
    private final zzk<zzvl.zza, zzbv<com.google.android.gms.internal.zzd.zza>> zzaAc;
    private final zzk<String, zzb> zzaAd;
    private final Set<zzvl.zze> zzaAe;
    private final Map<String, zzc> zzaAf;
    private volatile String zzaAg;
    private int zzaAh;
    private final DataLayer zzaxx;
    private final zzvl.zzc zzazX;
    private final zzag zzazY;
    private final Map<String, zzaj> zzazZ;

    interface zza {
        void zza(zzvl.zze zzeVar, Set<zzvl.zza> set, Set<zzvl.zza> set2, zzcj zzcjVar);
    }

    private static class zzb {
        private zzbv<com.google.android.gms.internal.zzd.zza> zzaAn;
        private com.google.android.gms.internal.zzd.zza zzaAo;

        public zzb(zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar, com.google.android.gms.internal.zzd.zza zzaVar) {
            this.zzaAn = zzbvVar;
            this.zzaAo = zzaVar;
        }

        public int getSize() {
            return (this.zzaAo == null ? 0 : this.zzaAo.zzvX()) + this.zzaAn.getObject().zzvX();
        }

        public zzbv<com.google.android.gms.internal.zzd.zza> zztJ() {
            return this.zzaAn;
        }

        public com.google.android.gms.internal.zzd.zza zztK() {
            return this.zzaAo;
        }
    }

    private static class zzc {
        private zzvl.zza zzaAt;
        private final Set<zzvl.zze> zzaAe = new HashSet();
        private final Map<zzvl.zze, List<zzvl.zza>> zzaAp = new HashMap();
        private final Map<zzvl.zze, List<String>> zzaAr = new HashMap();
        private final Map<zzvl.zze, List<zzvl.zza>> zzaAq = new HashMap();
        private final Map<zzvl.zze, List<String>> zzaAs = new HashMap();

        public void zza(zzvl.zze zzeVar) {
            this.zzaAe.add(zzeVar);
        }

        public void zza(zzvl.zze zzeVar, zzvl.zza zzaVar) {
            List<zzvl.zza> arrayList = this.zzaAp.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzaAp.put(zzeVar, arrayList);
            }
            arrayList.add(zzaVar);
        }

        public void zza(zzvl.zze zzeVar, String str) {
            List<String> arrayList = this.zzaAr.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzaAr.put(zzeVar, arrayList);
            }
            arrayList.add(str);
        }

        public void zzb(zzvl.zza zzaVar) {
            this.zzaAt = zzaVar;
        }

        public void zzb(zzvl.zze zzeVar, zzvl.zza zzaVar) {
            List<zzvl.zza> arrayList = this.zzaAq.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzaAq.put(zzeVar, arrayList);
            }
            arrayList.add(zzaVar);
        }

        public void zzb(zzvl.zze zzeVar, String str) {
            List<String> arrayList = this.zzaAs.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzaAs.put(zzeVar, arrayList);
            }
            arrayList.add(str);
        }

        public Set<zzvl.zze> zztL() {
            return this.zzaAe;
        }

        public Map<zzvl.zze, List<zzvl.zza>> zztM() {
            return this.zzaAp;
        }

        public Map<zzvl.zze, List<String>> zztN() {
            return this.zzaAr;
        }

        public Map<zzvl.zze, List<String>> zztO() {
            return this.zzaAs;
        }

        public Map<zzvl.zze, List<zzvl.zza>> zztP() {
            return this.zzaAq;
        }

        public zzvl.zza zztQ() {
            return this.zzaAt;
        }
    }

    public zzco(Context context, zzvl.zzc zzcVar, DataLayer dataLayer, zzs.zza zzaVar, zzs.zza zzaVar2, zzag zzagVar) {
        if (zzcVar == null) {
            throw new NullPointerException("resource cannot be null");
        }
        this.zzazX = zzcVar;
        this.zzaAe = new HashSet(zzcVar.zzuy());
        this.zzaxx = dataLayer;
        this.zzazY = zzagVar;
        this.zzaAc = new zzl().zza(1048576, new zzl.zza<zzvl.zza, zzbv<com.google.android.gms.internal.zzd.zza>>() { // from class: com.google.android.gms.tagmanager.zzco.1
            @Override // com.google.android.gms.tagmanager.zzl.zza
            /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
            public int sizeOf(zzvl.zza zzaVar3, zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar) {
                return zzbvVar.getObject().zzvX();
            }
        });
        this.zzaAd = new zzl().zza(1048576, new zzl.zza<String, zzb>() { // from class: com.google.android.gms.tagmanager.zzco.2
            @Override // com.google.android.gms.tagmanager.zzl.zza
            /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, zzb zzbVar) {
                return str.length() + zzbVar.getSize();
            }
        });
        this.zzazZ = new HashMap();
        zzb(new zzi(context));
        zzb(new zzs(zzaVar2));
        zzb(new zzw(dataLayer));
        zzb(new zzdf(context, dataLayer));
        zzb(new zzda(context, dataLayer));
        this.zzaAa = new HashMap();
        zzc(new zzq());
        zzc(new zzad());
        zzc(new zzae());
        zzc(new zzal());
        zzc(new zzam());
        zzc(new zzbb());
        zzc(new zzbc());
        zzc(new zzce());
        zzc(new zzcx());
        this.zzaAb = new HashMap();
        zza(new com.google.android.gms.tagmanager.zzb(context));
        zza(new com.google.android.gms.tagmanager.zzc(context));
        zza(new zze(context));
        zza(new zzf(context));
        zza(new zzg(context));
        zza(new zzh(context));
        zza(new zzm());
        zza(new zzp(this.zzazX.getVersion()));
        zza(new zzs(zzaVar));
        zza(new zzu(dataLayer));
        zza(new zzz(context));
        zza(new zzaa());
        zza(new zzac());
        zza(new zzah(this));
        zza(new zzan());
        zza(new zzao());
        zza(new zzav(context));
        zza(new zzax());
        zza(new zzba());
        zza(new zzbh());
        zza(new zzbj(context));
        zza(new zzbw());
        zza(new zzby());
        zza(new zzcb());
        zza(new zzcd());
        zza(new zzcf(context));
        zza(new zzcp());
        zza(new zzcq());
        zza(new zzcz());
        zza(new zzdg());
        this.zzaAf = new HashMap();
        for (zzvl.zze zzeVar : this.zzaAe) {
            if (zzagVar.zztg()) {
                zza(zzeVar.zzuG(), zzeVar.zzuH(), "add macro");
                zza(zzeVar.zzuL(), zzeVar.zzuI(), "remove macro");
                zza(zzeVar.zzuE(), zzeVar.zzuJ(), "add tag");
                zza(zzeVar.zzuF(), zzeVar.zzuK(), "remove tag");
            }
            for (int i = 0; i < zzeVar.zzuG().size(); i++) {
                zzvl.zza zzaVar3 = zzeVar.zzuG().get(i);
                String str = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                if (zzagVar.zztg() && i < zzeVar.zzuH().size()) {
                    str = zzeVar.zzuH().get(i);
                }
                zzc zzcVarZze = zze(this.zzaAf, zza(zzaVar3));
                zzcVarZze.zza(zzeVar);
                zzcVarZze.zza(zzeVar, zzaVar3);
                zzcVarZze.zza(zzeVar, str);
            }
            for (int i2 = 0; i2 < zzeVar.zzuL().size(); i2++) {
                zzvl.zza zzaVar4 = zzeVar.zzuL().get(i2);
                String str2 = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                if (zzagVar.zztg() && i2 < zzeVar.zzuI().size()) {
                    str2 = zzeVar.zzuI().get(i2);
                }
                zzc zzcVarZze2 = zze(this.zzaAf, zza(zzaVar4));
                zzcVarZze2.zza(zzeVar);
                zzcVarZze2.zzb(zzeVar, zzaVar4);
                zzcVarZze2.zzb(zzeVar, str2);
            }
        }
        for (Map.Entry<String, List<zzvl.zza>> entry : this.zzazX.zzuz().entrySet()) {
            for (zzvl.zza zzaVar5 : entry.getValue()) {
                if (!zzde.zzk(zzaVar5.zzuv().get(com.google.android.gms.internal.zzb.NOT_DEFAULT_MACRO.toString())).booleanValue()) {
                    zze(this.zzaAf, entry.getKey()).zzb(zzaVar5);
                }
            }
        }
    }

    private zzbv<com.google.android.gms.internal.zzd.zza> zza(com.google.android.gms.internal.zzd.zza zzaVar, Set<String> set, zzdh zzdhVar) {
        if (!zzaVar.zzgF) {
            return new zzbv<>(zzaVar, true);
        }
        switch (zzaVar.type) {
            case 2:
                com.google.android.gms.internal.zzd.zza zzaVarZzo = zzvl.zzo(zzaVar);
                zzaVarZzo.zzgw = new com.google.android.gms.internal.zzd.zza[zzaVar.zzgw.length];
                for (int i = 0; i < zzaVar.zzgw.length; i++) {
                    zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza = zza(zzaVar.zzgw[i], set, zzdhVar.zzhf(i));
                    if (zzbvVarZza == zzazW) {
                        return zzazW;
                    }
                    zzaVarZzo.zzgw[i] = zzbvVarZza.getObject();
                }
                return new zzbv<>(zzaVarZzo, false);
            case 3:
                com.google.android.gms.internal.zzd.zza zzaVarZzo2 = zzvl.zzo(zzaVar);
                if (zzaVar.zzgx.length != zzaVar.zzgy.length) {
                    zzbf.zzZ("Invalid serving value: " + zzaVar.toString());
                    return zzazW;
                }
                zzaVarZzo2.zzgx = new com.google.android.gms.internal.zzd.zza[zzaVar.zzgx.length];
                zzaVarZzo2.zzgy = new com.google.android.gms.internal.zzd.zza[zzaVar.zzgx.length];
                for (int i2 = 0; i2 < zzaVar.zzgx.length; i2++) {
                    zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza2 = zza(zzaVar.zzgx[i2], set, zzdhVar.zzhg(i2));
                    zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza3 = zza(zzaVar.zzgy[i2], set, zzdhVar.zzhh(i2));
                    if (zzbvVarZza2 == zzazW || zzbvVarZza3 == zzazW) {
                        return zzazW;
                    }
                    zzaVarZzo2.zzgx[i2] = zzbvVarZza2.getObject();
                    zzaVarZzo2.zzgy[i2] = zzbvVarZza3.getObject();
                }
                return new zzbv<>(zzaVarZzo2, false);
            case 4:
                if (set.contains(zzaVar.zzgz)) {
                    zzbf.zzZ("Macro cycle detected.  Current macro reference: " + zzaVar.zzgz + ".  Previous macro references: " + set.toString() + ".");
                    return zzazW;
                }
                set.add(zzaVar.zzgz);
                zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza4 = zzdi.zza(zza(zzaVar.zzgz, set, zzdhVar.zztt()), zzaVar.zzgE);
                set.remove(zzaVar.zzgz);
                return zzbvVarZza4;
            case 5:
            case 6:
            default:
                zzbf.zzZ("Unknown type: " + zzaVar.type);
                return zzazW;
            case 7:
                com.google.android.gms.internal.zzd.zza zzaVarZzo3 = zzvl.zzo(zzaVar);
                zzaVarZzo3.zzgD = new com.google.android.gms.internal.zzd.zza[zzaVar.zzgD.length];
                for (int i3 = 0; i3 < zzaVar.zzgD.length; i3++) {
                    zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza5 = zza(zzaVar.zzgD[i3], set, zzdhVar.zzhi(i3));
                    if (zzbvVarZza5 == zzazW) {
                        return zzazW;
                    }
                    zzaVarZzo3.zzgD[i3] = zzbvVarZza5.getObject();
                }
                return new zzbv<>(zzaVarZzo3, false);
        }
    }

    private zzbv<com.google.android.gms.internal.zzd.zza> zza(String str, Set<String> set, zzbi zzbiVar) {
        zzvl.zza next;
        this.zzaAh++;
        zzb zzbVar = this.zzaAd.get(str);
        if (zzbVar != null && !this.zzazY.zztg()) {
            zza(zzbVar.zztK(), set);
            this.zzaAh--;
            return zzbVar.zztJ();
        }
        zzc zzcVar = this.zzaAf.get(str);
        if (zzcVar == null) {
            zzbf.zzZ(zztI() + "Invalid macro: " + str);
            this.zzaAh--;
            return zzazW;
        }
        zzbv<Set<zzvl.zza>> zzbvVarZza = zza(str, zzcVar.zztL(), zzcVar.zztM(), zzcVar.zztN(), zzcVar.zztP(), zzcVar.zztO(), set, zzbiVar.zzsX());
        if (zzbvVarZza.getObject().isEmpty()) {
            next = zzcVar.zztQ();
        } else {
            if (zzbvVarZza.getObject().size() > 1) {
                zzbf.zzac(zztI() + "Multiple macros active for macroName " + str);
            }
            next = zzbvVarZza.getObject().iterator().next();
        }
        if (next == null) {
            this.zzaAh--;
            return zzazW;
        }
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza2 = zza(this.zzaAb, next, set, zzbiVar.zztl());
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar = zzbvVarZza2 == zzazW ? zzazW : new zzbv<>(zzbvVarZza2.getObject(), zzbvVarZza.zztu() && zzbvVarZza2.zztu());
        com.google.android.gms.internal.zzd.zza zzaVarZztK = next.zztK();
        if (zzbvVar.zztu()) {
            this.zzaAd.zze(str, new zzb(zzbvVar, zzaVarZztK));
        }
        zza(zzaVarZztK, set);
        this.zzaAh--;
        return zzbvVar;
    }

    private zzbv<com.google.android.gms.internal.zzd.zza> zza(Map<String, zzaj> map, zzvl.zza zzaVar, Set<String> set, zzcg zzcgVar) {
        boolean z;
        com.google.android.gms.internal.zzd.zza zzaVar2 = zzaVar.zzuv().get(com.google.android.gms.internal.zzb.FUNCTION.toString());
        if (zzaVar2 == null) {
            zzbf.zzZ("No function id in properties");
            return zzazW;
        }
        String str = zzaVar2.zzgA;
        zzaj zzajVar = map.get(str);
        if (zzajVar == null) {
            zzbf.zzZ(str + " has no backing implementation.");
            return zzazW;
        }
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar = this.zzaAc.get(zzaVar);
        if (zzbvVar != null && !this.zzazY.zztg()) {
            return zzbvVar;
        }
        HashMap map2 = new HashMap();
        boolean z2 = true;
        for (Map.Entry<String, com.google.android.gms.internal.zzd.zza> entry : zzaVar.zzuv().entrySet()) {
            zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza = zza(entry.getValue(), set, zzcgVar.zzde(entry.getKey()).zze(entry.getValue()));
            if (zzbvVarZza == zzazW) {
                return zzazW;
            }
            if (zzbvVarZza.zztu()) {
                zzaVar.zza(entry.getKey(), zzbvVarZza.getObject());
                z = z2;
            } else {
                z = false;
            }
            map2.put(entry.getKey(), zzbvVarZza.getObject());
            z2 = z;
        }
        if (!zzajVar.zzb(map2.keySet())) {
            zzbf.zzZ("Incorrect keys for function " + str + " required " + zzajVar.zzti() + " had " + map2.keySet());
            return zzazW;
        }
        boolean z3 = z2 && zzajVar.zzsD();
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar2 = new zzbv<>(zzajVar.zzH(map2), z3);
        if (z3) {
            this.zzaAc.zze(zzaVar, zzbvVar2);
        }
        zzcgVar.zzd(zzbvVar2.getObject());
        return zzbvVar2;
    }

    private zzbv<Set<zzvl.zza>> zza(Set<zzvl.zze> set, Set<String> set2, zza zzaVar, zzcn zzcnVar) {
        Set<zzvl.zza> hashSet = new HashSet<>();
        Set<zzvl.zza> hashSet2 = new HashSet<>();
        boolean z = true;
        for (zzvl.zze zzeVar : set) {
            zzcj zzcjVarZzts = zzcnVar.zzts();
            zzbv<Boolean> zzbvVarZza = zza(zzeVar, set2, zzcjVarZzts);
            if (zzbvVarZza.getObject().booleanValue()) {
                zzaVar.zza(zzeVar, hashSet, hashSet2, zzcjVarZzts);
            }
            z = z && zzbvVarZza.zztu();
        }
        hashSet.removeAll(hashSet2);
        zzcnVar.zzc(hashSet);
        return new zzbv<>(hashSet, z);
    }

    private static String zza(zzvl.zza zzaVar) {
        return zzde.zzg(zzaVar.zzuv().get(com.google.android.gms.internal.zzb.INSTANCE_NAME.toString()));
    }

    private void zza(com.google.android.gms.internal.zzd.zza zzaVar, Set<String> set) {
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza;
        if (zzaVar == null || (zzbvVarZza = zza(zzaVar, set, new zzbt())) == zzazW) {
            return;
        }
        Object objZzl = zzde.zzl(zzbvVarZza.getObject());
        if (objZzl instanceof Map) {
            this.zzaxx.push((Map) objZzl);
            return;
        }
        if (!(objZzl instanceof List)) {
            zzbf.zzac("pushAfterEvaluate: value not a Map or List");
            return;
        }
        for (Object obj : (List) objZzl) {
            if (obj instanceof Map) {
                this.zzaxx.push((Map) obj);
            } else {
                zzbf.zzac("pushAfterEvaluate: value not a Map");
            }
        }
    }

    private static void zza(List<zzvl.zza> list, List<String> list2, String str) {
        if (list.size() != list2.size()) {
            zzbf.zzaa("Invalid resource: imbalance of rule names of functions for " + str + " operation. Using default rule name instead");
        }
    }

    private static void zza(Map<String, zzaj> map, zzaj zzajVar) {
        if (map.containsKey(zzajVar.zzth())) {
            throw new IllegalArgumentException("Duplicate function type name: " + zzajVar.zzth());
        }
        map.put(zzajVar.zzth(), zzajVar);
    }

    private static zzc zze(Map<String, zzc> map, String str) {
        zzc zzcVar = map.get(str);
        if (zzcVar != null) {
            return zzcVar;
        }
        zzc zzcVar2 = new zzc();
        map.put(str, zzcVar2);
        return zzcVar2;
    }

    private String zztI() {
        if (this.zzaAh <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(this.zzaAh));
        for (int i = 2; i < this.zzaAh; i++) {
            sb.append(' ');
        }
        sb.append(": ");
        return sb.toString();
    }

    zzbv<Boolean> zza(zzvl.zza zzaVar, Set<String> set, zzcg zzcgVar) {
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza = zza(this.zzaAa, zzaVar, set, zzcgVar);
        Boolean boolZzk = zzde.zzk(zzbvVarZza.getObject());
        zzcgVar.zzd(zzde.zzx(boolZzk));
        return new zzbv<>(boolZzk, zzbvVarZza.zztu());
    }

    zzbv<Boolean> zza(zzvl.zze zzeVar, Set<String> set, zzcj zzcjVar) {
        Iterator<zzvl.zza> it = zzeVar.zzuD().iterator();
        boolean z = true;
        while (it.hasNext()) {
            zzbv<Boolean> zzbvVarZza = zza(it.next(), set, zzcjVar.zztm());
            if (zzbvVarZza.getObject().booleanValue()) {
                zzcjVar.zzf(zzde.zzx(false));
                return new zzbv<>(false, zzbvVarZza.zztu());
            }
            z = z && zzbvVarZza.zztu();
        }
        Iterator<zzvl.zza> it2 = zzeVar.zzuC().iterator();
        while (it2.hasNext()) {
            zzbv<Boolean> zzbvVarZza2 = zza(it2.next(), set, zzcjVar.zztn());
            if (!zzbvVarZza2.getObject().booleanValue()) {
                zzcjVar.zzf(zzde.zzx(false));
                return new zzbv<>(false, zzbvVarZza2.zztu());
            }
            z = z && zzbvVarZza2.zztu();
        }
        zzcjVar.zzf(zzde.zzx(true));
        return new zzbv<>(true, z);
    }

    zzbv<Set<zzvl.zza>> zza(String str, Set<zzvl.zze> set, final Map<zzvl.zze, List<zzvl.zza>> map, final Map<zzvl.zze, List<String>> map2, final Map<zzvl.zze, List<zzvl.zza>> map3, final Map<zzvl.zze, List<String>> map4, Set<String> set2, zzcn zzcnVar) {
        return zza(set, set2, new zza() { // from class: com.google.android.gms.tagmanager.zzco.3
            @Override // com.google.android.gms.tagmanager.zzco.zza
            public void zza(zzvl.zze zzeVar, Set<zzvl.zza> set3, Set<zzvl.zza> set4, zzcj zzcjVar) {
                List<zzvl.zza> list = (List) map.get(zzeVar);
                List<String> list2 = (List) map2.get(zzeVar);
                if (list != null) {
                    set3.addAll(list);
                    zzcjVar.zzto().zzc(list, list2);
                }
                List<zzvl.zza> list3 = (List) map3.get(zzeVar);
                List<String> list4 = (List) map4.get(zzeVar);
                if (list3 != null) {
                    set4.addAll(list3);
                    zzcjVar.zztp().zzc(list3, list4);
                }
            }
        }, zzcnVar);
    }

    zzbv<Set<zzvl.zza>> zza(Set<zzvl.zze> set, zzcn zzcnVar) {
        return zza(set, new HashSet(), new zza() { // from class: com.google.android.gms.tagmanager.zzco.4
            @Override // com.google.android.gms.tagmanager.zzco.zza
            public void zza(zzvl.zze zzeVar, Set<zzvl.zza> set2, Set<zzvl.zza> set3, zzcj zzcjVar) {
                set2.addAll(zzeVar.zzuE());
                set3.addAll(zzeVar.zzuF());
                zzcjVar.zztq().zzc(zzeVar.zzuE(), zzeVar.zzuJ());
                zzcjVar.zztr().zzc(zzeVar.zzuF(), zzeVar.zzuK());
            }
        }, zzcnVar);
    }

    void zza(zzaj zzajVar) {
        zza(this.zzaAb, zzajVar);
    }

    void zzb(zzaj zzajVar) {
        zza(this.zzazZ, zzajVar);
    }

    void zzc(zzaj zzajVar) {
        zza(this.zzaAa, zzajVar);
    }

    public synchronized void zzcO(String str) {
        zzdj(str);
        zzaf zzafVarZzda = this.zzazY.zzda(str);
        zzt zztVarZzte = zzafVarZzda.zzte();
        Iterator<zzvl.zza> it = zza(this.zzaAe, zztVarZzte.zzsX()).getObject().iterator();
        while (it.hasNext()) {
            zza(this.zzazZ, it.next(), new HashSet(), zztVarZzte.zzsW());
        }
        zzafVarZzda.zztf();
        zzdj(null);
    }

    public zzbv<com.google.android.gms.internal.zzd.zza> zzdi(String str) {
        this.zzaAh = 0;
        zzaf zzafVarZzcZ = this.zzazY.zzcZ(str);
        zzbv<com.google.android.gms.internal.zzd.zza> zzbvVarZza = zza(str, new HashSet(), zzafVarZzcZ.zztd());
        zzafVarZzcZ.zztf();
        return zzbvVarZza;
    }

    synchronized void zzdj(String str) {
        this.zzaAg = str;
    }

    synchronized String zztH() {
        return this.zzaAg;
    }

    public synchronized void zzu(List<com.google.android.gms.internal.zzc.zzi> list) {
        for (com.google.android.gms.internal.zzc.zzi zziVar : list) {
            if (zziVar.name == null || !zziVar.name.startsWith("gaExperiment:")) {
                zzbf.zzab("Ignored supplemental: " + zziVar);
            } else {
                zzai.zza(this.zzaxx, zziVar);
            }
        }
    }
}
