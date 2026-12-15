package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public class HasFilter<T> extends AbstractFilter {
    public static final zzh CREATOR = new zzh();
    final int zzFG;
    final MetadataBundle zzWx;
    final MetadataField<T> zzWy;

    HasFilter(int i, MetadataBundle metadataBundle) {
        this.zzFG = i;
        this.zzWx = metadataBundle;
        this.zzWy = (MetadataField<T>) zze.zzb(metadataBundle);
    }

    public HasFilter(SearchableMetadataField<T> field, T value) {
        this(1, MetadataBundle.zza(field, value));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public T getValue() {
        return (T) this.zzWx.zza(this.zzWy);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzh.zza(this, out, flags);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public <F> F zza(zzf<F> zzfVar) {
        return zzfVar.zzd(this.zzWy, getValue());
    }
}
