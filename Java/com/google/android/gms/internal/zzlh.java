package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzlh implements SafeParcelable {
    public static final zzli CREATOR = new zzli();
    private final int zzFG;
    private final HashMap<String, Map<String, zzld.zza<?, ?>>> zzQZ;
    private final ArrayList<zza> zzRa;
    private final String zzRb;

    public static class zza implements SafeParcelable {
        public static final zzlj CREATOR = new zzlj();
        final String className;
        final int versionCode;
        final ArrayList<zzb> zzRc;

        zza(int i, String str, ArrayList<zzb> arrayList) {
            this.versionCode = i;
            this.className = str;
            this.zzRc = arrayList;
        }

        zza(String str, Map<String, zzld.zza<?, ?>> map) {
            this.versionCode = 1;
            this.className = str;
            this.zzRc = zzE(map);
        }

        private static ArrayList<zzb> zzE(Map<String, zzld.zza<?, ?>> map) {
            if (map == null) {
                return null;
            }
            ArrayList<zzb> arrayList = new ArrayList<>();
            for (String str : map.keySet()) {
                arrayList.add(new zzb(str, map.get(str)));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzlj zzljVar = CREATOR;
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzlj zzljVar = CREATOR;
            zzlj.zza(this, out, flags);
        }

        HashMap<String, zzld.zza<?, ?>> zzjQ() {
            HashMap<String, zzld.zza<?, ?>> map = new HashMap<>();
            int size = this.zzRc.size();
            for (int i = 0; i < size; i++) {
                zzb zzbVar = this.zzRc.get(i);
                map.put(zzbVar.zzfv, zzbVar.zzRd);
            }
            return map;
        }
    }

    public static class zzb implements SafeParcelable {
        public static final zzlg CREATOR = new zzlg();
        final int versionCode;
        final zzld.zza<?, ?> zzRd;
        final String zzfv;

        zzb(int i, String str, zzld.zza<?, ?> zzaVar) {
            this.versionCode = i;
            this.zzfv = str;
            this.zzRd = zzaVar;
        }

        zzb(String str, zzld.zza<?, ?> zzaVar) {
            this.versionCode = 1;
            this.zzfv = str;
            this.zzRd = zzaVar;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzlg zzlgVar = CREATOR;
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzlg zzlgVar = CREATOR;
            zzlg.zza(this, out, flags);
        }
    }

    zzlh(int i, ArrayList<zza> arrayList, String str) {
        this.zzFG = i;
        this.zzRa = null;
        this.zzQZ = zzc(arrayList);
        this.zzRb = (String) com.google.android.gms.common.internal.zzx.zzl(str);
        zzjM();
    }

    public zzlh(Class<? extends zzld> cls) {
        this.zzFG = 1;
        this.zzRa = null;
        this.zzQZ = new HashMap<>();
        this.zzRb = cls.getCanonicalName();
    }

    private static HashMap<String, Map<String, zzld.zza<?, ?>>> zzc(ArrayList<zza> arrayList) {
        HashMap<String, Map<String, zzld.zza<?, ?>>> map = new HashMap<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zza zzaVar = arrayList.get(i);
            map.put(zzaVar.className, zzaVar.zzjQ());
        }
        return map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzli zzliVar = CREATOR;
        return 0;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.zzQZ.keySet()) {
            sb.append(str).append(":\n");
            Map<String, zzld.zza<?, ?>> map = this.zzQZ.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ").append(str2).append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzli zzliVar = CREATOR;
        zzli.zza(this, out, flags);
    }

    public void zza(Class<? extends zzld> cls, Map<String, zzld.zza<?, ?>> map) {
        this.zzQZ.put(cls.getCanonicalName(), map);
    }

    public boolean zzb(Class<? extends zzld> cls) {
        return this.zzQZ.containsKey(cls.getCanonicalName());
    }

    public Map<String, zzld.zza<?, ?>> zzbs(String str) {
        return this.zzQZ.get(str);
    }

    public void zzjM() {
        Iterator<String> it = this.zzQZ.keySet().iterator();
        while (it.hasNext()) {
            Map<String, zzld.zza<?, ?>> map = this.zzQZ.get(it.next());
            Iterator<String> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                map.get(it2.next()).zza(this);
            }
        }
    }

    public void zzjN() {
        for (String str : this.zzQZ.keySet()) {
            Map<String, zzld.zza<?, ?>> map = this.zzQZ.get(str);
            HashMap map2 = new HashMap();
            for (String str2 : map.keySet()) {
                map2.put(str2, map.get(str2).zzjC());
            }
            this.zzQZ.put(str, map2);
        }
    }

    ArrayList<zza> zzjO() {
        ArrayList<zza> arrayList = new ArrayList<>();
        for (String str : this.zzQZ.keySet()) {
            arrayList.add(new zza(str, this.zzQZ.get(str)));
        }
        return arrayList;
    }

    public String zzjP() {
        return this.zzRb;
    }
}
