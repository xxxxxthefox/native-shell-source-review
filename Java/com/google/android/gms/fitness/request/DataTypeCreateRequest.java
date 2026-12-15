package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.internal.zzni;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataTypeCreateRequest implements SafeParcelable {
    public static final Parcelable.Creator<DataTypeCreateRequest> CREATOR = new zzk();
    private final String mName;
    private final int zzFG;
    private final String zzFO;
    private final List<Field> zzZd;
    private final zzni zzabi;

    public static class Builder {
        private String mName;
        private List<Field> zzZd = new ArrayList();

        public Builder addField(Field field) {
            if (!this.zzZd.contains(field)) {
                this.zzZd.add(field);
            }
            return this;
        }

        public Builder addField(String name, int format) {
            com.google.android.gms.common.internal.zzx.zzb((name == null || name.isEmpty()) ? false : true, "Invalid name specified");
            return addField(Field.zzn(name, format));
        }

        public DataTypeCreateRequest build() {
            com.google.android.gms.common.internal.zzx.zza(this.mName != null, "Must set the name");
            com.google.android.gms.common.internal.zzx.zza(this.zzZd.isEmpty() ? false : true, "Must specify the data fields");
            return new DataTypeCreateRequest(this);
        }

        public Builder setName(String name) {
            this.mName = name;
            return this;
        }
    }

    DataTypeCreateRequest(int versionCode, String name, List<Field> fields, IBinder callback, String packageName) {
        this.zzFG = versionCode;
        this.mName = name;
        this.zzZd = Collections.unmodifiableList(fields);
        this.zzabi = callback == null ? null : zzni.zza.zzaF(callback);
        this.zzFO = packageName;
    }

    private DataTypeCreateRequest(Builder builder) {
        this(builder.mName, builder.zzZd, null, null);
    }

    public DataTypeCreateRequest(DataTypeCreateRequest request, zzni callback, String packageName) {
        this(request.mName, request.zzZd, callback, packageName);
    }

    public DataTypeCreateRequest(String name, List<Field> fields, zzni callback, String packageName) {
        this.zzFG = 2;
        this.mName = name;
        this.zzZd = Collections.unmodifiableList(fields);
        this.zzabi = callback;
        this.zzFO = packageName;
    }

    private boolean zzb(DataTypeCreateRequest dataTypeCreateRequest) {
        return com.google.android.gms.common.internal.zzw.equal(this.mName, dataTypeCreateRequest.mName) && com.google.android.gms.common.internal.zzw.equal(this.zzZd, dataTypeCreateRequest.zzZd);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof DataTypeCreateRequest) && zzb((DataTypeCreateRequest) o));
    }

    public List<Field> getFields() {
        return this.zzZd;
    }

    public String getName() {
        return this.mName;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.mName, this.zzZd);
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("name", this.mName).zza("fields", this.zzZd).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzk.zza(this, dest, flags);
    }

    public IBinder zzlQ() {
        if (this.zzabi == null) {
            return null;
        }
        return this.zzabi.asBinder();
    }
}
