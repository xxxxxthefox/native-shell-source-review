package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzax implements SafeParcelable {
    public static final Parcelable.Creator<zzax> CREATOR = new zzay();
    private final int zzFG;
    private final String zzFO;
    private final DataType zzYo;
    private final DataSource zzYp;
    private final zznv zzaaN;

    zzax(int i, DataType dataType, DataSource dataSource, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzYo = dataType;
        this.zzYp = dataSource;
        this.zzaaN = iBinder == null ? null : zznv.zza.zzaS(iBinder);
        this.zzFO = str;
    }

    public zzax(DataType dataType, DataSource dataSource, zznv zznvVar, String str) {
        this.zzFG = 2;
        this.zzYo = dataType;
        this.zzYp = dataSource;
        this.zzaaN = zznvVar;
        this.zzFO = str;
    }

    private boolean zzb(zzax zzaxVar) {
        return com.google.android.gms.common.internal.zzw.equal(this.zzYp, zzaxVar.zzYp) && com.google.android.gms.common.internal.zzw.equal(this.zzYo, zzaxVar.zzYo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return this == o || ((o instanceof zzax) && zzb((zzax) o));
    }

    public DataSource getDataSource() {
        return this.zzYp;
    }

    public DataType getDataType() {
        return this.zzYo;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzYp, this.zzYo);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzay.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }
}
