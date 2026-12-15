package com.google.android.gms.fitness.service;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.zzk;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FitnessSensorServiceRequest implements SafeParcelable {
    public static final Parcelable.Creator<FitnessSensorServiceRequest> CREATOR = new zza();
    public static final int UNSPECIFIED = -1;
    private final int zzFG;
    private final DataSource zzYp;
    private final long zzabX;
    private final long zzabY;
    private final zzk zzabp;

    FitnessSensorServiceRequest(int versionCode, DataSource dataSource, IBinder listenerBinder, long samplingRateMicros, long batchIntervalMicros) {
        this.zzFG = versionCode;
        this.zzYp = dataSource;
        this.zzabp = zzk.zza.zzav(listenerBinder);
        this.zzabX = samplingRateMicros;
        this.zzabY = batchIntervalMicros;
    }

    private boolean zza(FitnessSensorServiceRequest fitnessSensorServiceRequest) {
        return zzw.equal(this.zzYp, fitnessSensorServiceRequest.zzYp) && this.zzabX == fitnessSensorServiceRequest.zzabX && this.zzabY == fitnessSensorServiceRequest.zzabY;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof FitnessSensorServiceRequest) && zza((FitnessSensorServiceRequest) that));
    }

    public long getBatchInterval(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzabY, TimeUnit.MICROSECONDS);
    }

    public DataSource getDataSource() {
        return this.zzYp;
    }

    public SensorEventDispatcher getDispatcher() {
        return new zzb(this.zzabp);
    }

    public long getSamplingRate(TimeUnit timeUnit) {
        if (this.zzabX == -1) {
            return -1L;
        }
        return timeUnit.convert(this.zzabX, TimeUnit.MICROSECONDS);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzYp, Long.valueOf(this.zzabX), Long.valueOf(this.zzabY));
    }

    public String toString() {
        return String.format("FitnessSensorServiceRequest{%s}", this.zzYp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zza.zza(this, parcel, flags);
    }

    public long zzlI() {
        return this.zzabX;
    }

    IBinder zzmg() {
        return this.zzabp.asBinder();
    }

    public long zzmw() {
        return this.zzabY;
    }
}
