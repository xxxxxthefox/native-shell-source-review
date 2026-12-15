package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.zzls;
import com.google.android.gms.internal.zznv;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StartBleScanRequest implements SafeParcelable {
    public static final Parcelable.Creator<StartBleScanRequest> CREATOR = new zzaq();
    private final int zzFG;
    private final String zzFO;
    private final List<DataType> zzYA;
    private final zznv zzaaN;
    private final zzt zzabH;
    private final int zzabI;

    public static class Builder {
        private zzt zzabH;
        private DataType[] zzabg = new DataType[0];
        private int zzabI = 10;

        public StartBleScanRequest build() {
            com.google.android.gms.common.internal.zzx.zza(this.zzabH != null, "Must set BleScanCallback");
            return new StartBleScanRequest(this);
        }

        public Builder setBleScanCallback(BleScanCallback bleScanCallback) {
            zza(zza.C0054zza.zzlO().zza(bleScanCallback));
            return this;
        }

        public Builder setDataTypes(DataType... dataTypes) {
            this.zzabg = dataTypes;
            return this;
        }

        public Builder setTimeoutSecs(int stopTimeSecs) {
            com.google.android.gms.common.internal.zzx.zzb(stopTimeSecs > 0, "Stop time must be greater than zero");
            com.google.android.gms.common.internal.zzx.zzb(stopTimeSecs <= 60, "Stop time must be less than 1 minute");
            this.zzabI = stopTimeSecs;
            return this;
        }

        public Builder zza(zzt zztVar) {
            this.zzabH = zztVar;
            return this;
        }
    }

    StartBleScanRequest(int versionCode, List<DataType> dataTypes, IBinder bleScanCallback, int timeoutSecs, IBinder callback, String packageName) {
        this.zzFG = versionCode;
        this.zzYA = dataTypes;
        this.zzabH = zzt.zza.zzaV(bleScanCallback);
        this.zzabI = timeoutSecs;
        this.zzaaN = callback == null ? null : zznv.zza.zzaS(callback);
        this.zzFO = packageName;
    }

    private StartBleScanRequest(Builder builder) {
        this(zzls.zzb(builder.zzabg), builder.zzabH, builder.zzabI, null, null);
    }

    public StartBleScanRequest(StartBleScanRequest request, zznv callback, String packageName) {
        this(request.zzYA, request.zzabH, request.zzabI, callback, packageName);
    }

    public StartBleScanRequest(List<DataType> dataTypes, zzt bleScanCallback, int timeoutSecs, zznv callback, String packageName) {
        this.zzFG = 3;
        this.zzYA = dataTypes;
        this.zzabH = bleScanCallback;
        this.zzabI = timeoutSecs;
        this.zzaaN = callback;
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

    public int getTimeoutSecs() {
        return this.zzabI;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("dataTypes", this.zzYA).zza("timeoutSecs", Integer.valueOf(this.zzabI)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzaq.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }

    public IBinder zzmk() {
        return this.zzabH.asBinder();
    }
}
