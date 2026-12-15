package com.google.android.gms.drive.metadata.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.drive.internal.zzw;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.internal.zzmi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataBundle implements SafeParcelable {
    public static final Parcelable.Creator<MetadataBundle> CREATOR = new zzh();
    final int zzFG;
    final Bundle zzVq;

    MetadataBundle(int versionCode, Bundle valueBundle) {
        this.zzFG = versionCode;
        this.zzVq = (Bundle) zzx.zzl(valueBundle);
        this.zzVq.setClassLoader(getClass().getClassLoader());
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzVq.keySet()) {
            if (zze.zzby(str) == null) {
                arrayList.add(str);
                zzw.zzr("MetadataBundle", "Ignored unknown metadata field in bundle: " + str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.zzVq.remove((String) it.next());
        }
    }

    private MetadataBundle(Bundle valueBundle) {
        this(1, valueBundle);
    }

    public static <T> MetadataBundle zza(MetadataField<T> metadataField, T t) {
        MetadataBundle metadataBundleZzkZ = zzkZ();
        metadataBundleZzkZ.zzb(metadataField, t);
        return metadataBundleZzkZ;
    }

    public static MetadataBundle zza(MetadataBundle metadataBundle) {
        return new MetadataBundle(new Bundle(metadataBundle.zzVq));
    }

    public static MetadataBundle zzkZ() {
        return new MetadataBundle(new Bundle());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetadataBundle)) {
            return false;
        }
        MetadataBundle metadataBundle = (MetadataBundle) obj;
        Set<String> setKeySet = this.zzVq.keySet();
        if (!setKeySet.equals(metadataBundle.zzVq.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!com.google.android.gms.common.internal.zzw.equal(this.zzVq.get(str), metadataBundle.zzVq.get(str))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        Iterator<String> it = this.zzVq.keySet().iterator();
        while (true) {
            int i = iHashCode;
            if (!it.hasNext()) {
                return i;
            }
            iHashCode = this.zzVq.get(it.next()).hashCode() + (i * 31);
        }
    }

    public void setContext(Context context) {
        com.google.android.gms.common.data.zza zzaVar = (com.google.android.gms.common.data.zza) zza(zzmi.zzVU);
        if (zzaVar != null) {
            zzaVar.zza(context.getCacheDir());
        }
    }

    public String toString() {
        return "MetadataBundle [values=" + this.zzVq + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzh.zza(this, dest, flags);
    }

    public <T> T zza(MetadataField<T> metadataField) {
        return metadataField.zza(this.zzVq);
    }

    public <T> void zzb(MetadataField<T> metadataField, T t) {
        if (zze.zzby(metadataField.getName()) == null) {
            throw new IllegalArgumentException("Unregistered field: " + metadataField.getName());
        }
        metadataField.zza(t, this.zzVq);
    }

    public boolean zzc(MetadataField<?> metadataField) {
        return this.zzVq.containsKey(metadataField.getName());
    }

    public Set<MetadataField<?>> zzla() {
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.zzVq.keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(zze.zzby(it.next()));
        }
        return hashSet;
    }
}
