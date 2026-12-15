package com.google.android.gms.fitness.request;

import android.os.SystemClock;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class SensorRequest {
    public static final int ACCURACY_MODE_DEFAULT = 2;
    public static final int ACCURACY_MODE_HIGH = 3;
    public static final int ACCURACY_MODE_LOW = 1;
    private final DataType zzYo;
    private final DataSource zzYp;
    private final long zzZQ;
    private final int zzZR;
    private final long zzabs;
    private final long zzabt;
    private final LocationRequest zzabx;
    private final long zzaby;

    public static class Builder {
        private DataType zzYo;
        private DataSource zzYp;
        private long zzZQ = -1;
        private long zzabt = 0;
        private long zzabs = 0;
        private boolean zzabz = false;
        private int zzZR = 2;
        private long zzaby = Long.MAX_VALUE;

        public SensorRequest build() {
            com.google.android.gms.common.internal.zzx.zza((this.zzYp == null && this.zzYo == null) ? false : true, "Must call setDataSource() or setDataType()");
            com.google.android.gms.common.internal.zzx.zza(this.zzYo == null || this.zzYp == null || this.zzYo.equals(this.zzYp.getDataType()), "Specified data type is incompatible with specified data source");
            return new SensorRequest(this);
        }

        public Builder setAccuracyMode(int accuracyMode) {
            this.zzZR = SensorRequest.zzdP(accuracyMode);
            return this;
        }

        public Builder setDataSource(DataSource dataSource) {
            this.zzYp = dataSource;
            return this;
        }

        public Builder setDataType(DataType dataType) {
            this.zzYo = dataType;
            return this;
        }

        public Builder setFastestRate(int fastestInterval, TimeUnit unit) {
            com.google.android.gms.common.internal.zzx.zzb(fastestInterval >= 0, "Cannot use a negative interval");
            this.zzabz = true;
            this.zzabt = unit.toMicros(fastestInterval);
            return this;
        }

        public Builder setMaxDeliveryLatency(int interval, TimeUnit unit) {
            com.google.android.gms.common.internal.zzx.zzb(interval >= 0, "Cannot use a negative delivery interval");
            this.zzabs = unit.toMicros(interval);
            return this;
        }

        public Builder setSamplingRate(long interval, TimeUnit unit) {
            com.google.android.gms.common.internal.zzx.zzb(interval >= 0, "Cannot use a negative sampling interval");
            this.zzZQ = unit.toMicros(interval);
            if (!this.zzabz) {
                this.zzabt = this.zzZQ / 2;
            }
            return this;
        }

        public Builder setTimeout(long timeout, TimeUnit timeUnit) {
            com.google.android.gms.common.internal.zzx.zzb(timeout > 0, "Invalid time out value specified: %d", Long.valueOf(timeout));
            com.google.android.gms.common.internal.zzx.zzb(timeUnit != null, "Invalid time unit specified");
            this.zzaby = timeUnit.toMicros(timeout);
            return this;
        }
    }

    private SensorRequest(DataSource dataSource, LocationRequest locationRequest) {
        this.zzabx = locationRequest;
        this.zzZQ = TimeUnit.MILLISECONDS.toMicros(locationRequest.getInterval());
        this.zzabt = TimeUnit.MILLISECONDS.toMicros(locationRequest.getFastestInterval());
        this.zzabs = this.zzZQ;
        this.zzYo = dataSource.getDataType();
        this.zzZR = zza(locationRequest);
        this.zzYp = dataSource;
        long expirationTime = locationRequest.getExpirationTime();
        if (expirationTime == Long.MAX_VALUE) {
            this.zzaby = Long.MAX_VALUE;
        } else {
            this.zzaby = TimeUnit.MILLISECONDS.toMicros(expirationTime - SystemClock.elapsedRealtime());
        }
    }

    private SensorRequest(Builder builder) {
        this.zzYp = builder.zzYp;
        this.zzYo = builder.zzYo;
        this.zzZQ = builder.zzZQ;
        this.zzabt = builder.zzabt;
        this.zzabs = builder.zzabs;
        this.zzZR = builder.zzZR;
        this.zzabx = null;
        this.zzaby = builder.zzaby;
    }

    public static SensorRequest fromLocationRequest(DataSource dataSource, LocationRequest locationRequest) {
        return new SensorRequest(dataSource, locationRequest);
    }

    private static int zza(LocationRequest locationRequest) {
        switch (locationRequest.getPriority()) {
            case 100:
                return 3;
            case 104:
                return 1;
            default:
                return 2;
        }
    }

    private boolean zza(SensorRequest sensorRequest) {
        return com.google.android.gms.common.internal.zzw.equal(this.zzYp, sensorRequest.zzYp) && com.google.android.gms.common.internal.zzw.equal(this.zzYo, sensorRequest.zzYo) && this.zzZQ == sensorRequest.zzZQ && this.zzabt == sensorRequest.zzabt && this.zzabs == sensorRequest.zzabs && this.zzZR == sensorRequest.zzZR && com.google.android.gms.common.internal.zzw.equal(this.zzabx, sensorRequest.zzabx) && this.zzaby == sensorRequest.zzaby;
    }

    public static int zzdP(int i) {
        switch (i) {
            case 1:
            case 3:
                return i;
            case 2:
            default:
                return 2;
        }
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof SensorRequest) && zza((SensorRequest) that));
    }

    public int getAccuracyMode() {
        return this.zzZR;
    }

    public DataSource getDataSource() {
        return this.zzYp;
    }

    public DataType getDataType() {
        return this.zzYo;
    }

    public long getFastestRate(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzabt, TimeUnit.MICROSECONDS);
    }

    public long getMaxDeliveryLatency(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzabs, TimeUnit.MICROSECONDS);
    }

    public long getSamplingRate(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzZQ, TimeUnit.MICROSECONDS);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzYp, this.zzYo, Long.valueOf(this.zzZQ), Long.valueOf(this.zzabt), Long.valueOf(this.zzabs), Integer.valueOf(this.zzZR), this.zzabx, Long.valueOf(this.zzaby));
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("dataSource", this.zzYp).zza("dataType", this.zzYo).zza("samplingRateMicros", Long.valueOf(this.zzZQ)).zza("deliveryLatencyMicros", Long.valueOf(this.zzabs)).zza("timeOutMicros", Long.valueOf(this.zzaby)).toString();
    }

    public long zzmh() {
        return this.zzaby;
    }
}
