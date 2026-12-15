package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class zzqh implements SafeParcelable {
    public final int versionCode;
    public final String zzaob;
    public final String zzapb;
    public final String zzapc;
    public final String zzapd;
    public final String zzape;
    public static final zzqh zzapa = new zzqh(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE, Locale.getDefault(), null);
    public static final zzqi CREATOR = new zzqi();

    public zzqh(int i, String str, String str2, String str3, String str4, String str5) {
        this.versionCode = i;
        this.zzapb = str;
        this.zzapc = str2;
        this.zzapd = str3;
        this.zzaob = str4;
        this.zzape = str5;
    }

    public zzqh(String str, Locale locale, String str2) {
        this(1, str, locale.toString(), str2, null, null);
    }

    public zzqh(String str, Locale locale, String str2, String str3, String str4) {
        this(1, str, locale.toString(), str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzqi zzqiVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || !(object instanceof zzqh)) {
            return false;
        }
        zzqh zzqhVar = (zzqh) object;
        return this.zzapc.equals(zzqhVar.zzapc) && this.zzapb.equals(zzqhVar.zzapb) && com.google.android.gms.common.internal.zzw.equal(this.zzapd, zzqhVar.zzapd) && com.google.android.gms.common.internal.zzw.equal(this.zzaob, zzqhVar.zzaob) && com.google.android.gms.common.internal.zzw.equal(this.zzape, zzqhVar.zzape);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzapb, this.zzapc, this.zzapd, this.zzaob, this.zzape);
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("clientPackageName", this.zzapb).zza("locale", this.zzapc).zza("accountName", this.zzapd).zza("gCoreClientName", this.zzaob).zza("chargedPackageName", this.zzape).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzqi zzqiVar = CREATOR;
        zzqi.zza(this, out, flags);
    }
}
