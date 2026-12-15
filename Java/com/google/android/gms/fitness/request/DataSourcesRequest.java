package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.zzls;
import com.google.android.gms.internal.zznh;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataSourcesRequest implements SafeParcelable {
    public static final Parcelable.Creator<DataSourcesRequest> CREATOR = new zzj();
    private final int zzFG;
    private final String zzFO;
    private final List<DataType> zzYA;
    private final List<Integer> zzabd;
    private final boolean zzabe;
    private final zznh zzabf;

    public static class Builder {
        private DataType[] zzabg = new DataType[0];
        private int[] zzabh = {0, 1};
        private boolean zzabe = false;

        public DataSourcesRequest build() {
            com.google.android.gms.common.internal.zzx.zza(this.zzabg.length > 0, "Must add at least one data type");
            com.google.android.gms.common.internal.zzx.zza(this.zzabh.length > 0, "Must add at least one data source type");
            return new DataSourcesRequest(this);
        }

        public Builder setDataSourceTypes(int... dataSourceTypes) {
            this.zzabh = dataSourceTypes;
            return this;
        }

        public Builder setDataTypes(DataType... dataTypes) {
            this.zzabg = dataTypes;
            return this;
        }
    }

    DataSourcesRequest(int versionCode, List<DataType> dataTypes, List<Integer> dataSourceTypes, boolean includeDbOnlySources, IBinder callback, String packageName) {
        this.zzFG = versionCode;
        this.zzYA = dataTypes;
        this.zzabd = dataSourceTypes;
        this.zzabe = includeDbOnlySources;
        this.zzabf = callback == null ? null : zznh.zza.zzaE(callback);
        this.zzFO = packageName;
    }

    private DataSourcesRequest(Builder builder) {
        this(zzls.zzb(builder.zzabg), Arrays.asList(zzls.zza(builder.zzabh)), builder.zzabe, null, null);
    }

    public DataSourcesRequest(DataSourcesRequest request, zznh callback, String packageName) {
        this(request.zzYA, request.zzabd, request.zzabe, callback, packageName);
    }

    public DataSourcesRequest(List<DataType> dataTypes, List<Integer> dataSourceTypes, boolean includeDbOnlySources, zznh callback, String packageName) {
        this.zzFG = 3;
        this.zzYA = dataTypes;
        this.zzabd = dataSourceTypes;
        this.zzabe = includeDbOnlySources;
        this.zzabf = callback;
        this.zzFO = packageName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DataType> getDataTypes() {
        return Collections.unmodifiableList(this.zzYA);
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        com.google.android.gms.common.internal.zzw.zza zzaVarZza = com.google.android.gms.common.internal.zzw.zzk(this).zza("dataTypes", this.zzYA).zza("sourceTypes", this.zzabd);
        if (this.zzabe) {
            zzaVarZza.zza("includeDbOnlySources", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        }
        return zzaVarZza.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzj.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzabf == null) {
            return null;
        }
        return this.zzabf.asBinder();
    }

    public List<Integer> zzlY() {
        return this.zzabd;
    }

    public boolean zzlZ() {
        return this.zzabe;
    }
}
