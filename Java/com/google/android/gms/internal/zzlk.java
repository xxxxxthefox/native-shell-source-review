package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzlk extends zzld implements SafeParcelable {
    public static final zzll CREATOR = new zzll();
    private final String mClassName;
    private final int zzFG;
    private final zzlh zzQX;
    private final Parcel zzRe;
    private final int zzRf;
    private int zzRg;
    private int zzRh;

    zzlk(int i, Parcel parcel, zzlh zzlhVar) {
        this.zzFG = i;
        this.zzRe = (Parcel) com.google.android.gms.common.internal.zzx.zzl(parcel);
        this.zzRf = 2;
        this.zzQX = zzlhVar;
        if (this.zzQX == null) {
            this.mClassName = null;
        } else {
            this.mClassName = this.zzQX.zzjP();
        }
        this.zzRg = 2;
    }

    private zzlk(SafeParcelable safeParcelable, zzlh zzlhVar, String str) {
        this.zzFG = 1;
        this.zzRe = Parcel.obtain();
        safeParcelable.writeToParcel(this.zzRe, 0);
        this.zzRf = 1;
        this.zzQX = (zzlh) com.google.android.gms.common.internal.zzx.zzl(zzlhVar);
        this.mClassName = (String) com.google.android.gms.common.internal.zzx.zzl(str);
        this.zzRg = 2;
    }

    private static HashMap<Integer, Map.Entry<String, zzld.zza<?, ?>>> zzF(Map<String, zzld.zza<?, ?>> map) {
        HashMap<Integer, Map.Entry<String, zzld.zza<?, ?>>> map2 = new HashMap<>();
        for (Map.Entry<String, zzld.zza<?, ?>> entry : map.entrySet()) {
            map2.put(Integer.valueOf(entry.getValue().zzjG()), entry);
        }
        return map2;
    }

    public static <T extends zzld & SafeParcelable> zzlk zza(T t) {
        String canonicalName = t.getClass().getCanonicalName();
        return new zzlk(t, zzb(t), canonicalName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void zza(zzlh zzlhVar, zzld zzldVar) {
        Class<?> cls = zzldVar.getClass();
        if (zzlhVar.zzb(cls)) {
            return;
        }
        Map<String, zzld.zza<?, ?>> mapZzjz = zzldVar.zzjz();
        zzlhVar.zza(cls, mapZzjz);
        Iterator<String> it = mapZzjz.keySet().iterator();
        while (it.hasNext()) {
            zzld.zza<?, ?> zzaVar = mapZzjz.get(it.next());
            Class<? extends zzld> clsZzjH = zzaVar.zzjH();
            if (clsZzjH != null) {
                try {
                    zza(zzlhVar, clsZzjH.newInstance());
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not access object of type " + zzaVar.zzjH().getCanonicalName(), e);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException("Could not instantiate an object of type " + zzaVar.zzjH().getCanonicalName(), e2);
                }
            }
        }
    }

    private void zza(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"").append(zzma.zzbt(obj.toString())).append("\"");
                return;
            case 8:
                sb.append("\"").append(zzlt.zze((byte[]) obj)).append("\"");
                return;
            case 9:
                sb.append("\"").append(zzlt.zzf((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                zzmb.zza(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i);
        }
    }

    private void zza(StringBuilder sb, zzld.zza<?, ?> zzaVar, Parcel parcel, int i) {
        switch (zzaVar.zzjy()) {
            case 0:
                zzb(sb, zzaVar, zza(zzaVar, Integer.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, i))));
                return;
            case 1:
                zzb(sb, zzaVar, zza(zzaVar, com.google.android.gms.common.internal.safeparcel.zza.zzk(parcel, i)));
                return;
            case 2:
                zzb(sb, zzaVar, zza(zzaVar, Long.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, i))));
                return;
            case 3:
                zzb(sb, zzaVar, zza(zzaVar, Float.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, i))));
                return;
            case 4:
                zzb(sb, zzaVar, zza(zzaVar, Double.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, i))));
                return;
            case 5:
                zzb(sb, zzaVar, zza(zzaVar, com.google.android.gms.common.internal.safeparcel.zza.zzn(parcel, i)));
                return;
            case 6:
                zzb(sb, zzaVar, zza(zzaVar, Boolean.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, i))));
                return;
            case 7:
                zzb(sb, zzaVar, zza(zzaVar, com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, i)));
                return;
            case 8:
            case 9:
                zzb(sb, zzaVar, zza(zzaVar, com.google.android.gms.common.internal.safeparcel.zza.zzr(parcel, i)));
                return;
            case 10:
                zzb(sb, zzaVar, zza(zzaVar, zzk(com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, i))));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown field out type = " + zzaVar.zzjy());
        }
    }

    private void zza(StringBuilder sb, String str, zzld.zza<?, ?> zzaVar, Parcel parcel, int i) {
        sb.append("\"").append(str).append("\":");
        if (zzaVar.zzjJ()) {
            zza(sb, zzaVar, parcel, i);
        } else {
            zzb(sb, zzaVar, parcel, i);
        }
    }

    private void zza(StringBuilder sb, Map<String, zzld.zza<?, ?>> map, Parcel parcel) {
        HashMap<Integer, Map.Entry<String, zzld.zza<?, ?>>> mapZzF = zzF(map);
        sb.append('{');
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            Map.Entry<String, zzld.zza<?, ?>> entry = mapZzF.get(Integer.valueOf(com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)));
            if (entry != null) {
                if (z) {
                    sb.append(",");
                }
                zza(sb, entry.getKey(), entry.getValue(), parcel, iZzI);
                z = true;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        sb.append('}');
    }

    private static zzlh zzb(zzld zzldVar) {
        zzlh zzlhVar = new zzlh(zzldVar.getClass());
        zza(zzlhVar, zzldVar);
        zzlhVar.zzjN();
        zzlhVar.zzjM();
        return zzlhVar;
    }

    private void zzb(StringBuilder sb, zzld.zza<?, ?> zzaVar, Parcel parcel, int i) {
        if (zzaVar.zzjE()) {
            sb.append("[");
            switch (zzaVar.zzjy()) {
                case 0:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzu(parcel, i));
                    break;
                case 1:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzw(parcel, i));
                    break;
                case 2:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzv(parcel, i));
                    break;
                case 3:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzx(parcel, i));
                    break;
                case 4:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzy(parcel, i));
                    break;
                case 5:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzz(parcel, i));
                    break;
                case 6:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzt(parcel, i));
                    break;
                case 7:
                    zzls.zza(sb, com.google.android.gms.common.internal.safeparcel.zza.zzA(parcel, i));
                    break;
                case 8:
                case 9:
                case 10:
                    throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                case 11:
                    Parcel[] parcelArrZzE = com.google.android.gms.common.internal.safeparcel.zza.zzE(parcel, i);
                    int length = parcelArrZzE.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 > 0) {
                            sb.append(",");
                        }
                        parcelArrZzE[i2].setDataPosition(0);
                        zza(sb, zzaVar.zzjL(), parcelArrZzE[i2]);
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown field type out.");
            }
            sb.append("]");
            return;
        }
        switch (zzaVar.zzjy()) {
            case 0:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, i));
                return;
            case 1:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzk(parcel, i));
                return;
            case 2:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, i));
                return;
            case 3:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, i));
                return;
            case 4:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, i));
                return;
            case 5:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzn(parcel, i));
                return;
            case 6:
                sb.append(com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, i));
                return;
            case 7:
                sb.append("\"").append(zzma.zzbt(com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, i))).append("\"");
                return;
            case 8:
                sb.append("\"").append(zzlt.zze(com.google.android.gms.common.internal.safeparcel.zza.zzr(parcel, i))).append("\"");
                return;
            case 9:
                sb.append("\"").append(zzlt.zzf(com.google.android.gms.common.internal.safeparcel.zza.zzr(parcel, i)));
                sb.append("\"");
                return;
            case 10:
                Bundle bundleZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, i);
                Set<String> setKeySet = bundleZzq.keySet();
                setKeySet.size();
                sb.append("{");
                boolean z = true;
                for (String str : setKeySet) {
                    if (!z) {
                        sb.append(",");
                    }
                    sb.append("\"").append(str).append("\"");
                    sb.append(":");
                    sb.append("\"").append(zzma.zzbt(bundleZzq.getString(str))).append("\"");
                    z = false;
                }
                sb.append("}");
                return;
            case 11:
                Parcel parcelZzD = com.google.android.gms.common.internal.safeparcel.zza.zzD(parcel, i);
                parcelZzD.setDataPosition(0);
                zza(sb, zzaVar.zzjL(), parcelZzD);
                return;
            default:
                throw new IllegalStateException("Unknown field type out");
        }
    }

    private void zzb(StringBuilder sb, zzld.zza<?, ?> zzaVar, Object obj) {
        if (zzaVar.zzjD()) {
            zzb(sb, zzaVar, (ArrayList<?>) obj);
        } else {
            zza(sb, zzaVar.zzjx(), obj);
        }
    }

    private void zzb(StringBuilder sb, zzld.zza<?, ?> zzaVar, ArrayList<?> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            zza(sb, zzaVar.zzjx(), arrayList.get(i));
        }
        sb.append("]");
    }

    public static HashMap<String, String> zzk(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        for (String str : bundle.keySet()) {
            map.put(str, bundle.getString(str));
        }
        return map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzll zzllVar = CREATOR;
        return 0;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // com.google.android.gms.internal.zzld
    public String toString() {
        com.google.android.gms.common.internal.zzx.zzb(this.zzQX, "Cannot convert to JSON on client side.");
        Parcel parcelZzjR = zzjR();
        parcelZzjR.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        zza(sb, this.zzQX.zzbs(this.mClassName), parcelZzjR);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzll zzllVar = CREATOR;
        zzll.zza(this, out, flags);
    }

    @Override // com.google.android.gms.internal.zzld
    protected Object zzbo(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.internal.zzld
    protected boolean zzbp(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public Parcel zzjR() {
        switch (this.zzRg) {
            case 0:
                this.zzRh = com.google.android.gms.common.internal.safeparcel.zzb.zzK(this.zzRe);
                com.google.android.gms.common.internal.safeparcel.zzb.zzH(this.zzRe, this.zzRh);
                this.zzRg = 2;
                break;
            case 1:
                com.google.android.gms.common.internal.safeparcel.zzb.zzH(this.zzRe, this.zzRh);
                this.zzRg = 2;
                break;
        }
        return this.zzRe;
    }

    zzlh zzjS() {
        switch (this.zzRf) {
            case 0:
                return null;
            case 1:
                return this.zzQX;
            case 2:
                return this.zzQX;
            default:
                throw new IllegalStateException("Invalid creation type: " + this.zzRf);
        }
    }

    @Override // com.google.android.gms.internal.zzld
    public Map<String, zzld.zza<?, ?>> zzjz() {
        if (this.zzQX == null) {
            return null;
        }
        return this.zzQX.zzbs(this.mClassName);
    }
}
