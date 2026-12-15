package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzky implements SafeParcelable {
    public static final zzkz CREATOR = new zzkz();
    private final int zzFG;
    private final zzla zzQJ;

    zzky(int i, zzla zzlaVar) {
        this.zzFG = i;
        this.zzQJ = zzlaVar;
    }

    private zzky(zzla zzlaVar) {
        this.zzFG = 1;
        this.zzQJ = zzlaVar;
    }

    public static zzky zza(zzld.zzb<?, ?> zzbVar) {
        if (zzbVar instanceof zzla) {
            return new zzky((zzla) zzbVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzkz zzkzVar = CREATOR;
        return 0;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzkz zzkzVar = CREATOR;
        zzkz.zza(this, out, flags);
    }

    zzla zzju() {
        return this.zzQJ;
    }

    public zzld.zzb<?, ?> zzjv() {
        if (this.zzQJ != null) {
            return this.zzQJ;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }
}
