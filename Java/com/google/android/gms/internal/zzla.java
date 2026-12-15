package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zzla implements SafeParcelable, zzld.zzb<String, Integer> {
    public static final zzlb CREATOR = new zzlb();
    private final int zzFG;
    private final HashMap<String, Integer> zzQK;
    private final HashMap<Integer, String> zzQL;
    private final ArrayList<zza> zzQM;

    public static final class zza implements SafeParcelable {
        public static final zzlc CREATOR = new zzlc();
        final int versionCode;
        final String zzQN;
        final int zzQO;

        zza(int i, String str, int i2) {
            this.versionCode = i;
            this.zzQN = str;
            this.zzQO = i2;
        }

        zza(String str, int i) {
            this.versionCode = 1;
            this.zzQN = str;
            this.zzQO = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzlc zzlcVar = CREATOR;
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzlc zzlcVar = CREATOR;
            zzlc.zza(this, out, flags);
        }
    }

    public zzla() {
        this.zzFG = 1;
        this.zzQK = new HashMap<>();
        this.zzQL = new HashMap<>();
        this.zzQM = null;
    }

    zzla(int i, ArrayList<zza> arrayList) {
        this.zzFG = i;
        this.zzQK = new HashMap<>();
        this.zzQL = new HashMap<>();
        this.zzQM = null;
        zzb(arrayList);
    }

    private void zzb(ArrayList<zza> arrayList) {
        for (zza zzaVar : arrayList) {
            zzh(zzaVar.zzQN, zzaVar.zzQO);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzlb zzlbVar = CREATOR;
        return 0;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzlb zzlbVar = CREATOR;
        zzlb.zza(this, out, flags);
    }

    @Override // com.google.android.gms.internal.zzld.zzb
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public String convertBack(Integer num) {
        String str = this.zzQL.get(num);
        return (str == null && this.zzQK.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public zzla zzh(String str, int i) {
        this.zzQK.put(str, Integer.valueOf(i));
        this.zzQL.put(Integer.valueOf(i), str);
        return this;
    }

    ArrayList<zza> zzjw() {
        ArrayList<zza> arrayList = new ArrayList<>();
        for (String str : this.zzQK.keySet()) {
            arrayList.add(new zza(str, this.zzQK.get(str).intValue()));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.zzld.zzb
    public int zzjx() {
        return 7;
    }

    @Override // com.google.android.gms.internal.zzld.zzb
    public int zzjy() {
        return 0;
    }
}
