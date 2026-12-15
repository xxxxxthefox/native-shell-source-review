package com.google.android.gms.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzvl {

    public static class zza {
        private final com.google.android.gms.internal.zzd.zza zzaAo;
        private final Map<String, com.google.android.gms.internal.zzd.zza> zzaCj;

        private zza(Map<String, com.google.android.gms.internal.zzd.zza> map, com.google.android.gms.internal.zzd.zza zzaVar) {
            this.zzaCj = map;
            this.zzaAo = zzaVar;
        }

        public static zzb zzuu() {
            return new zzb();
        }

        public String toString() {
            return "Properties: " + zzuv() + " pushAfterEvaluate: " + this.zzaAo;
        }

        public void zza(String str, com.google.android.gms.internal.zzd.zza zzaVar) {
            this.zzaCj.put(str, zzaVar);
        }

        public com.google.android.gms.internal.zzd.zza zztK() {
            return this.zzaAo;
        }

        public Map<String, com.google.android.gms.internal.zzd.zza> zzuv() {
            return Collections.unmodifiableMap(this.zzaCj);
        }
    }

    public static class zzb {
        private com.google.android.gms.internal.zzd.zza zzaAo;
        private final Map<String, com.google.android.gms.internal.zzd.zza> zzaCj;

        private zzb() {
            this.zzaCj = new HashMap();
        }

        public zzb zzb(String str, com.google.android.gms.internal.zzd.zza zzaVar) {
            this.zzaCj.put(str, zzaVar);
            return this;
        }

        public zzb zzq(com.google.android.gms.internal.zzd.zza zzaVar) {
            this.zzaAo = zzaVar;
            return this;
        }

        public zza zzuw() {
            return new zza(this.zzaCj, this.zzaAo);
        }
    }

    public static class zzc {
        private final String zzYw;
        private final List<zze> zzaCk;
        private final Map<String, List<zza>> zzaCl;
        private final int zzaCm;

        private zzc(List<zze> list, Map<String, List<zza>> map, String str, int i) {
            this.zzaCk = Collections.unmodifiableList(list);
            this.zzaCl = Collections.unmodifiableMap(map);
            this.zzYw = str;
            this.zzaCm = i;
        }

        public static zzd zzux() {
            return new zzd();
        }

        public String getVersion() {
            return this.zzYw;
        }

        public String toString() {
            return "Rules: " + zzuy() + "  Macros: " + this.zzaCl;
        }

        public List<zze> zzuy() {
            return this.zzaCk;
        }

        public Map<String, List<zza>> zzuz() {
            return this.zzaCl;
        }
    }

    public static class zzd {
        private String zzYw;
        private final List<zze> zzaCk;
        private final Map<String, List<zza>> zzaCl;
        private int zzaCm;

        private zzd() {
            this.zzaCk = new ArrayList();
            this.zzaCl = new HashMap();
            this.zzYw = "";
            this.zzaCm = 0;
        }

        public zzd zzb(zze zzeVar) {
            this.zzaCk.add(zzeVar);
            return this;
        }

        public zzd zzc(zza zzaVar) {
            String strZzg = com.google.android.gms.tagmanager.zzde.zzg(zzaVar.zzuv().get(com.google.android.gms.internal.zzb.INSTANCE_NAME.toString()));
            List<zza> arrayList = this.zzaCl.get(strZzg);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzaCl.put(strZzg, arrayList);
            }
            arrayList.add(zzaVar);
            return this;
        }

        public zzd zzdy(String str) {
            this.zzYw = str;
            return this;
        }

        public zzd zzhk(int i) {
            this.zzaCm = i;
            return this;
        }

        public zzc zzuA() {
            return new zzc(this.zzaCk, this.zzaCl, this.zzYw, this.zzaCm);
        }
    }

    public static class zze {
        private final List<zza> zzaCn;
        private final List<zza> zzaCo;
        private final List<zza> zzaCp;
        private final List<zza> zzaCq;
        private final List<zza> zzaCr;
        private final List<zza> zzaCs;
        private final List<String> zzaCt;
        private final List<String> zzaCu;
        private final List<String> zzaCv;
        private final List<String> zzaCw;

        private zze(List<zza> list, List<zza> list2, List<zza> list3, List<zza> list4, List<zza> list5, List<zza> list6, List<String> list7, List<String> list8, List<String> list9, List<String> list10) {
            this.zzaCn = Collections.unmodifiableList(list);
            this.zzaCo = Collections.unmodifiableList(list2);
            this.zzaCp = Collections.unmodifiableList(list3);
            this.zzaCq = Collections.unmodifiableList(list4);
            this.zzaCr = Collections.unmodifiableList(list5);
            this.zzaCs = Collections.unmodifiableList(list6);
            this.zzaCt = Collections.unmodifiableList(list7);
            this.zzaCu = Collections.unmodifiableList(list8);
            this.zzaCv = Collections.unmodifiableList(list9);
            this.zzaCw = Collections.unmodifiableList(list10);
        }

        public static zzf zzuB() {
            return new zzf();
        }

        public String toString() {
            return "Positive predicates: " + zzuC() + "  Negative predicates: " + zzuD() + "  Add tags: " + zzuE() + "  Remove tags: " + zzuF() + "  Add macros: " + zzuG() + "  Remove macros: " + zzuL();
        }

        public List<zza> zzuC() {
            return this.zzaCn;
        }

        public List<zza> zzuD() {
            return this.zzaCo;
        }

        public List<zza> zzuE() {
            return this.zzaCp;
        }

        public List<zza> zzuF() {
            return this.zzaCq;
        }

        public List<zza> zzuG() {
            return this.zzaCr;
        }

        public List<String> zzuH() {
            return this.zzaCt;
        }

        public List<String> zzuI() {
            return this.zzaCu;
        }

        public List<String> zzuJ() {
            return this.zzaCv;
        }

        public List<String> zzuK() {
            return this.zzaCw;
        }

        public List<zza> zzuL() {
            return this.zzaCs;
        }
    }

    public static class zzf {
        private final List<zza> zzaCn;
        private final List<zza> zzaCo;
        private final List<zza> zzaCp;
        private final List<zza> zzaCq;
        private final List<zza> zzaCr;
        private final List<zza> zzaCs;
        private final List<String> zzaCt;
        private final List<String> zzaCu;
        private final List<String> zzaCv;
        private final List<String> zzaCw;

        private zzf() {
            this.zzaCn = new ArrayList();
            this.zzaCo = new ArrayList();
            this.zzaCp = new ArrayList();
            this.zzaCq = new ArrayList();
            this.zzaCr = new ArrayList();
            this.zzaCs = new ArrayList();
            this.zzaCt = new ArrayList();
            this.zzaCu = new ArrayList();
            this.zzaCv = new ArrayList();
            this.zzaCw = new ArrayList();
        }

        public zzf zzd(zza zzaVar) {
            this.zzaCn.add(zzaVar);
            return this;
        }

        public zzf zzdA(String str) {
            this.zzaCw.add(str);
            return this;
        }

        public zzf zzdB(String str) {
            this.zzaCt.add(str);
            return this;
        }

        public zzf zzdC(String str) {
            this.zzaCu.add(str);
            return this;
        }

        public zzf zzdz(String str) {
            this.zzaCv.add(str);
            return this;
        }

        public zzf zze(zza zzaVar) {
            this.zzaCo.add(zzaVar);
            return this;
        }

        public zzf zzf(zza zzaVar) {
            this.zzaCp.add(zzaVar);
            return this;
        }

        public zzf zzg(zza zzaVar) {
            this.zzaCq.add(zzaVar);
            return this;
        }

        public zzf zzh(zza zzaVar) {
            this.zzaCr.add(zzaVar);
            return this;
        }

        public zzf zzi(zza zzaVar) {
            this.zzaCs.add(zzaVar);
            return this;
        }

        public zze zzuM() {
            return new zze(this.zzaCn, this.zzaCo, this.zzaCp, this.zzaCq, this.zzaCr, this.zzaCs, this.zzaCt, this.zzaCu, this.zzaCv, this.zzaCw);
        }
    }

    public static class zzg extends Exception {
        public zzg(String str) {
            super(str);
        }
    }

    private static com.google.android.gms.internal.zzd.zza zza(int i, com.google.android.gms.internal.zzc.zzf zzfVar, com.google.android.gms.internal.zzd.zza[] zzaVarArr, Set<Integer> set) throws zzg {
        int i2 = 0;
        if (set.contains(Integer.valueOf(i))) {
            zzdw("Value cycle detected.  Current value reference: " + i + ".  Previous value references: " + set + ".");
        }
        com.google.android.gms.internal.zzd.zza zzaVar = (com.google.android.gms.internal.zzd.zza) zza(zzfVar.zzfG, i, "values");
        if (zzaVarArr[i] != null) {
            return zzaVarArr[i];
        }
        com.google.android.gms.internal.zzd.zza zzaVarZzo = null;
        set.add(Integer.valueOf(i));
        switch (zzaVar.type) {
            case 1:
            case 5:
            case 6:
            case 8:
                zzaVarZzo = zzaVar;
                break;
            case 2:
                com.google.android.gms.internal.zzc.zzh zzhVarZzp = zzp(zzaVar);
                zzaVarZzo = zzo(zzaVar);
                zzaVarZzo.zzgw = new com.google.android.gms.internal.zzd.zza[zzhVarZzp.zzgh.length];
                int[] iArr = zzhVarZzp.zzgh;
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    zzaVarZzo.zzgw[i3] = zza(iArr[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i3++;
                }
                break;
            case 3:
                zzaVarZzo = zzo(zzaVar);
                com.google.android.gms.internal.zzc.zzh zzhVarZzp2 = zzp(zzaVar);
                if (zzhVarZzp2.zzgi.length != zzhVarZzp2.zzgj.length) {
                    zzdw("Uneven map keys (" + zzhVarZzp2.zzgi.length + ") and map values (" + zzhVarZzp2.zzgj.length + ")");
                }
                zzaVarZzo.zzgx = new com.google.android.gms.internal.zzd.zza[zzhVarZzp2.zzgi.length];
                zzaVarZzo.zzgy = new com.google.android.gms.internal.zzd.zza[zzhVarZzp2.zzgi.length];
                int[] iArr2 = zzhVarZzp2.zzgi;
                int length2 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2) {
                    zzaVarZzo.zzgx[i5] = zza(iArr2[i4], zzfVar, zzaVarArr, set);
                    i4++;
                    i5++;
                }
                int[] iArr3 = zzhVarZzp2.zzgj;
                int length3 = iArr3.length;
                int i6 = 0;
                while (i2 < length3) {
                    zzaVarZzo.zzgy[i6] = zza(iArr3[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i6++;
                }
                break;
            case 4:
                zzaVarZzo = zzo(zzaVar);
                zzaVarZzo.zzgz = com.google.android.gms.tagmanager.zzde.zzg(zza(zzp(zzaVar).zzgm, zzfVar, zzaVarArr, set));
                break;
            case 7:
                zzaVarZzo = zzo(zzaVar);
                com.google.android.gms.internal.zzc.zzh zzhVarZzp3 = zzp(zzaVar);
                zzaVarZzo.zzgD = new com.google.android.gms.internal.zzd.zza[zzhVarZzp3.zzgl.length];
                int[] iArr4 = zzhVarZzp3.zzgl;
                int length4 = iArr4.length;
                int i7 = 0;
                while (i2 < length4) {
                    zzaVarZzo.zzgD[i7] = zza(iArr4[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i7++;
                }
                break;
        }
        if (zzaVarZzo == null) {
            zzdw("Invalid value: " + zzaVar);
        }
        zzaVarArr[i] = zzaVarZzo;
        set.remove(Integer.valueOf(i));
        return zzaVarZzo;
    }

    private static zza zza(com.google.android.gms.internal.zzc.zzb zzbVar, com.google.android.gms.internal.zzc.zzf zzfVar, com.google.android.gms.internal.zzd.zza[] zzaVarArr, int i) throws zzg {
        zzb zzbVarZzuu = zza.zzuu();
        for (int i2 : zzbVar.zzfq) {
            com.google.android.gms.internal.zzc.zze zzeVar = (com.google.android.gms.internal.zzc.zze) zza(zzfVar.zzfH, Integer.valueOf(i2).intValue(), "properties");
            String str = (String) zza(zzfVar.zzfF, zzeVar.key, "keys");
            com.google.android.gms.internal.zzd.zza zzaVar = (com.google.android.gms.internal.zzd.zza) zza(zzaVarArr, zzeVar.value, "values");
            if (com.google.android.gms.internal.zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzbVarZzuu.zzq(zzaVar);
            } else {
                zzbVarZzuu.zzb(str, zzaVar);
            }
        }
        return zzbVarZzuu.zzuw();
    }

    private static zze zza(com.google.android.gms.internal.zzc.zzg zzgVar, List<zza> list, List<zza> list2, List<zza> list3, com.google.android.gms.internal.zzc.zzf zzfVar) {
        zzf zzfVarZzuB = zze.zzuB();
        for (int i : zzgVar.zzfV) {
            zzfVarZzuB.zzd(list3.get(Integer.valueOf(i).intValue()));
        }
        for (int i2 : zzgVar.zzfW) {
            zzfVarZzuB.zze(list3.get(Integer.valueOf(i2).intValue()));
        }
        for (int i3 : zzgVar.zzfX) {
            zzfVarZzuB.zzf(list.get(Integer.valueOf(i3).intValue()));
        }
        for (int i4 : zzgVar.zzfZ) {
            zzfVarZzuB.zzdz(zzfVar.zzfG[Integer.valueOf(i4).intValue()].zzgv);
        }
        for (int i5 : zzgVar.zzfY) {
            zzfVarZzuB.zzg(list.get(Integer.valueOf(i5).intValue()));
        }
        for (int i6 : zzgVar.zzga) {
            zzfVarZzuB.zzdA(zzfVar.zzfG[Integer.valueOf(i6).intValue()].zzgv);
        }
        for (int i7 : zzgVar.zzgb) {
            zzfVarZzuB.zzh(list2.get(Integer.valueOf(i7).intValue()));
        }
        for (int i8 : zzgVar.zzgd) {
            zzfVarZzuB.zzdB(zzfVar.zzfG[Integer.valueOf(i8).intValue()].zzgv);
        }
        for (int i9 : zzgVar.zzgc) {
            zzfVarZzuB.zzi(list2.get(Integer.valueOf(i9).intValue()));
        }
        for (int i10 : zzgVar.zzge) {
            zzfVarZzuB.zzdC(zzfVar.zzfG[Integer.valueOf(i10).intValue()].zzgv);
        }
        return zzfVarZzuB.zzuM();
    }

    private static <T> T zza(T[] tArr, int i, String str) throws zzg {
        if (i < 0 || i >= tArr.length) {
            zzdw("Index out of bounds detected: " + i + " in " + str);
        }
        return tArr[i];
    }

    public static zzc zzb(com.google.android.gms.internal.zzc.zzf zzfVar) throws zzg {
        com.google.android.gms.internal.zzd.zza[] zzaVarArr = new com.google.android.gms.internal.zzd.zza[zzfVar.zzfG.length];
        for (int i = 0; i < zzfVar.zzfG.length; i++) {
            zza(i, zzfVar, zzaVarArr, new HashSet(0));
        }
        zzd zzdVarZzux = zzc.zzux();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzfVar.zzfJ.length; i2++) {
            arrayList.add(zza(zzfVar.zzfJ[i2], zzfVar, zzaVarArr, i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzfVar.zzfK.length; i3++) {
            arrayList2.add(zza(zzfVar.zzfK[i3], zzfVar, zzaVarArr, i3));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzfVar.zzfI.length; i4++) {
            zza zzaVarZza = zza(zzfVar.zzfI[i4], zzfVar, zzaVarArr, i4);
            zzdVarZzux.zzc(zzaVarZza);
            arrayList3.add(zzaVarZza);
        }
        for (com.google.android.gms.internal.zzc.zzg zzgVar : zzfVar.zzfL) {
            zzdVarZzux.zzb(zza(zzgVar, arrayList, arrayList3, arrayList2, zzfVar));
        }
        zzdVarZzux.zzdy(zzfVar.version);
        zzdVarZzux.zzhk(zzfVar.zzfT);
        return zzdVarZzux.zzuA();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static void zzdw(String str) throws zzg {
        com.google.android.gms.tagmanager.zzbf.zzZ(str);
        throw new zzg(str);
    }

    public static com.google.android.gms.internal.zzd.zza zzo(com.google.android.gms.internal.zzd.zza zzaVar) {
        com.google.android.gms.internal.zzd.zza zzaVar2 = new com.google.android.gms.internal.zzd.zza();
        zzaVar2.type = zzaVar.type;
        zzaVar2.zzgE = (int[]) zzaVar.zzgE.clone();
        if (zzaVar.zzgF) {
            zzaVar2.zzgF = zzaVar.zzgF;
        }
        return zzaVar2;
    }

    private static com.google.android.gms.internal.zzc.zzh zzp(com.google.android.gms.internal.zzd.zza zzaVar) throws zzg {
        if (((com.google.android.gms.internal.zzc.zzh) zzaVar.zza(com.google.android.gms.internal.zzc.zzh.zzgf)) == null) {
            zzdw("Expected a ServingValue and didn't get one. Value is: " + zzaVar);
        }
        return (com.google.android.gms.internal.zzc.zzh) zzaVar.zza(com.google.android.gms.internal.zzc.zzh.zzgf);
    }
}
