package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.Bucket;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.zzng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DataReadRequest implements SafeParcelable {
    public static final Parcelable.Creator<DataReadRequest> CREATOR = new zzg();
    public static final int NO_LIMIT = 0;
    private final int zzFG;
    private final String zzFO;
    private final long zzON;
    private final List<DataType> zzYA;
    private final int zzYE;
    private final long zzYq;
    private final List<DataSource> zzaaO;
    private final List<DataType> zzaaT;
    private final List<DataSource> zzaaU;
    private final long zzaaV;
    private final DataSource zzaaW;
    private final int zzaaX;
    private final boolean zzaaY;
    private final boolean zzaaZ;
    private final zzng zzaba;

    public static class Builder {
        private long zzON;
        private long zzYq;
        private DataSource zzaaW;
        private List<DataType> zzYA = new ArrayList();
        private List<DataSource> zzaaO = new ArrayList();
        private List<DataType> zzaaT = new ArrayList();
        private List<DataSource> zzaaU = new ArrayList();
        private int zzYE = 0;
        private long zzaaV = 0;
        private int zzaaX = 0;
        private boolean zzaaY = false;
        private boolean zzaaZ = false;

        public Builder aggregate(DataSource dataSource, DataType outputDataType) {
            com.google.android.gms.common.internal.zzx.zzb(dataSource, "Attempting to add a null data source");
            com.google.android.gms.common.internal.zzx.zza(!this.zzaaO.contains(dataSource), "Cannot add the same data source for aggregated and detailed");
            DataType dataType = dataSource.getDataType();
            com.google.android.gms.common.internal.zzx.zzb(DataType.AGGREGATE_INPUT_TYPES.contains(dataType), "Unsupported input data type specified for aggregation: %s", dataType);
            com.google.android.gms.common.internal.zzx.zzb(DataType.getAggregatesForInput(dataType).contains(outputDataType), "Invalid output aggregate data type specified: %s -> %s", dataType, outputDataType);
            if (!this.zzaaU.contains(dataSource)) {
                this.zzaaU.add(dataSource);
            }
            return this;
        }

        public Builder aggregate(DataType inputDataType, DataType outputDataType) {
            com.google.android.gms.common.internal.zzx.zzb(inputDataType, "Attempting to use a null data type");
            com.google.android.gms.common.internal.zzx.zza(!this.zzYA.contains(inputDataType), "Cannot add the same data type as aggregated and detailed");
            com.google.android.gms.common.internal.zzx.zzb(DataType.AGGREGATE_INPUT_TYPES.contains(inputDataType), "Unsupported input data type specified for aggregation: %s", inputDataType);
            com.google.android.gms.common.internal.zzx.zzb(DataType.getAggregatesForInput(inputDataType).contains(outputDataType), "Invalid output aggregate data type specified: %s -> %s", inputDataType, outputDataType);
            if (!this.zzaaT.contains(inputDataType)) {
                this.zzaaT.add(inputDataType);
            }
            return this;
        }

        public Builder bucketByActivitySegment(int minDuration, TimeUnit timeUnit) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(minDuration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(minDuration));
            this.zzYE = 4;
            this.zzaaV = timeUnit.toMillis(minDuration);
            return this;
        }

        public Builder bucketByActivitySegment(int minDuration, TimeUnit timeUnit, DataSource activityDataSource) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(minDuration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(minDuration));
            com.google.android.gms.common.internal.zzx.zzb(activityDataSource != null, "Invalid activity data source specified");
            com.google.android.gms.common.internal.zzx.zzb(activityDataSource.getDataType().equals(DataType.TYPE_ACTIVITY_SEGMENT), "Invalid activity data source specified: %s", activityDataSource);
            this.zzaaW = activityDataSource;
            this.zzYE = 4;
            this.zzaaV = timeUnit.toMillis(minDuration);
            return this;
        }

        public Builder bucketByActivityType(int minDuration, TimeUnit timeUnit) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(minDuration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(minDuration));
            this.zzYE = 3;
            this.zzaaV = timeUnit.toMillis(minDuration);
            return this;
        }

        public Builder bucketByActivityType(int minDuration, TimeUnit timeUnit, DataSource activityDataSource) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(minDuration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(minDuration));
            com.google.android.gms.common.internal.zzx.zzb(activityDataSource != null, "Invalid activity data source specified");
            com.google.android.gms.common.internal.zzx.zzb(activityDataSource.getDataType().equals(DataType.TYPE_ACTIVITY_SEGMENT), "Invalid activity data source specified: %s", activityDataSource);
            this.zzaaW = activityDataSource;
            this.zzYE = 3;
            this.zzaaV = timeUnit.toMillis(minDuration);
            return this;
        }

        public Builder bucketBySession(int minDuration, TimeUnit timeUnit) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(minDuration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(minDuration));
            this.zzYE = 2;
            this.zzaaV = timeUnit.toMillis(minDuration);
            return this;
        }

        public Builder bucketByTime(int duration, TimeUnit timeUnit) {
            com.google.android.gms.common.internal.zzx.zzb(this.zzYE == 0, "Bucketing strategy already set to %s", Integer.valueOf(this.zzYE));
            com.google.android.gms.common.internal.zzx.zzb(duration > 0, "Must specify a valid minimum duration for an activity segment: %d", Integer.valueOf(duration));
            this.zzYE = 1;
            this.zzaaV = timeUnit.toMillis(duration);
            return this;
        }

        public DataReadRequest build() {
            boolean z = true;
            com.google.android.gms.common.internal.zzx.zza((this.zzaaO.isEmpty() && this.zzYA.isEmpty() && this.zzaaU.isEmpty() && this.zzaaT.isEmpty()) ? false : true, "Must add at least one data source (aggregated or detailed)");
            com.google.android.gms.common.internal.zzx.zza(this.zzON > 0, "Invalid start time: %s", Long.valueOf(this.zzON));
            com.google.android.gms.common.internal.zzx.zza(this.zzYq > 0 && this.zzYq > this.zzON, "Invalid end time: %s", Long.valueOf(this.zzYq));
            boolean z2 = this.zzaaU.isEmpty() && this.zzaaT.isEmpty();
            if ((!z2 || this.zzYE != 0) && (z2 || this.zzYE == 0)) {
                z = false;
            }
            com.google.android.gms.common.internal.zzx.zza(z, "Must specify a valid bucketing strategy while requesting aggregation");
            return new DataReadRequest(this);
        }

        public Builder enableServerQueries() {
            this.zzaaZ = true;
            return this;
        }

        public Builder read(DataSource dataSource) {
            com.google.android.gms.common.internal.zzx.zzb(dataSource, "Attempting to add a null data source");
            com.google.android.gms.common.internal.zzx.zzb(!this.zzaaU.contains(dataSource), "Cannot add the same data source as aggregated and detailed");
            if (!this.zzaaO.contains(dataSource)) {
                this.zzaaO.add(dataSource);
            }
            return this;
        }

        public Builder read(DataType dataType) {
            com.google.android.gms.common.internal.zzx.zzb(dataType, "Attempting to use a null data type");
            com.google.android.gms.common.internal.zzx.zza(!this.zzaaT.contains(dataType), "Cannot add the same data type as aggregated and detailed");
            if (!this.zzYA.contains(dataType)) {
                this.zzYA.add(dataType);
            }
            return this;
        }

        public Builder setLimit(int limit) {
            com.google.android.gms.common.internal.zzx.zzb(limit > 0, "Invalid limit %d is specified", Integer.valueOf(limit));
            this.zzaaX = limit;
            return this;
        }

        public Builder setTimeRange(long start, long end, TimeUnit timeUnit) {
            this.zzON = timeUnit.toMillis(start);
            this.zzYq = timeUnit.toMillis(end);
            return this;
        }
    }

    DataReadRequest(int versionCode, List<DataType> dataTypes, List<DataSource> dataSources, long startTimeMillis, long endTimeMillis, List<DataType> aggregatedDataTypes, List<DataSource> aggregatedDataSources, int bucketType, long bucketDurationMillis, DataSource activityDataSource, int limit, boolean flushBeforeRead, boolean serverQueriesEnabled, IBinder callback, String packageName) {
        this.zzFG = versionCode;
        this.zzYA = Collections.unmodifiableList(dataTypes);
        this.zzaaO = Collections.unmodifiableList(dataSources);
        this.zzON = startTimeMillis;
        this.zzYq = endTimeMillis;
        this.zzaaT = Collections.unmodifiableList(aggregatedDataTypes);
        this.zzaaU = Collections.unmodifiableList(aggregatedDataSources);
        this.zzYE = bucketType;
        this.zzaaV = bucketDurationMillis;
        this.zzaaW = activityDataSource;
        this.zzaaX = limit;
        this.zzaaY = flushBeforeRead;
        this.zzaaZ = serverQueriesEnabled;
        this.zzaba = callback == null ? null : zzng.zza.zzaD(callback);
        this.zzFO = packageName;
    }

    private DataReadRequest(Builder builder) {
        this(builder.zzYA, builder.zzaaO, builder.zzON, builder.zzYq, builder.zzaaT, builder.zzaaU, builder.zzYE, builder.zzaaV, builder.zzaaW, builder.zzaaX, builder.zzaaY, builder.zzaaZ, null, null);
    }

    public DataReadRequest(DataReadRequest request, zzng callback, String packageName) {
        this(request.zzYA, request.zzaaO, request.zzON, request.zzYq, request.zzaaT, request.zzaaU, request.zzYE, request.zzaaV, request.zzaaW, request.zzaaX, request.zzaaY, request.zzaaZ, callback, packageName);
    }

    public DataReadRequest(List<DataType> dataTypes, List<DataSource> dataSources, long startTimeMillis, long endTimeMillis, List<DataType> aggregatedDataTypes, List<DataSource> aggregatedDataSources, int bucketType, long bucketDurationMillis, DataSource activityDataSource, int limit, boolean flushBeforeRead, boolean serverQueriesEnabled, zzng callback, String packageName) {
        this.zzFG = 3;
        this.zzYA = Collections.unmodifiableList(dataTypes);
        this.zzaaO = Collections.unmodifiableList(dataSources);
        this.zzON = startTimeMillis;
        this.zzYq = endTimeMillis;
        this.zzaaT = Collections.unmodifiableList(aggregatedDataTypes);
        this.zzaaU = Collections.unmodifiableList(aggregatedDataSources);
        this.zzYE = bucketType;
        this.zzaaV = bucketDurationMillis;
        this.zzaaW = activityDataSource;
        this.zzaaX = limit;
        this.zzaaY = flushBeforeRead;
        this.zzaaZ = serverQueriesEnabled;
        this.zzaba = callback;
        this.zzFO = packageName;
    }

    private boolean zzb(DataReadRequest dataReadRequest) {
        return this.zzYA.equals(dataReadRequest.zzYA) && this.zzaaO.equals(dataReadRequest.zzaaO) && this.zzON == dataReadRequest.zzON && this.zzYq == dataReadRequest.zzYq && this.zzYE == dataReadRequest.zzYE && this.zzaaU.equals(dataReadRequest.zzaaU) && this.zzaaT.equals(dataReadRequest.zzaaT) && com.google.android.gms.common.internal.zzw.equal(this.zzaaW, dataReadRequest.zzaaW) && this.zzaaV == dataReadRequest.zzaaV && this.zzaaZ == dataReadRequest.zzaaZ;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof DataReadRequest) && zzb((DataReadRequest) that));
    }

    public DataSource getActivityDataSource() {
        return this.zzaaW;
    }

    public List<DataSource> getAggregatedDataSources() {
        return this.zzaaU;
    }

    public List<DataType> getAggregatedDataTypes() {
        return this.zzaaT;
    }

    public long getBucketDuration(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzaaV, TimeUnit.MILLISECONDS);
    }

    public int getBucketType() {
        return this.zzYE;
    }

    public List<DataSource> getDataSources() {
        return this.zzaaO;
    }

    public List<DataType> getDataTypes() {
        return this.zzYA;
    }

    public long getEndTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzYq, TimeUnit.MILLISECONDS);
    }

    public int getLimit() {
        return this.zzaaX;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    public long getStartTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzON, TimeUnit.MILLISECONDS);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(Integer.valueOf(this.zzYE), Long.valueOf(this.zzON), Long.valueOf(this.zzYq));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DataReadRequest{");
        if (!this.zzYA.isEmpty()) {
            Iterator<DataType> it = this.zzYA.iterator();
            while (it.hasNext()) {
                sb.append(it.next().zzlB()).append(" ");
            }
        }
        if (!this.zzaaO.isEmpty()) {
            Iterator<DataSource> it2 = this.zzaaO.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next().toDebugString()).append(" ");
            }
        }
        if (this.zzYE != 0) {
            sb.append("bucket by ").append(Bucket.zzdg(this.zzYE));
            if (this.zzaaV > 0) {
                sb.append(" >").append(this.zzaaV).append("ms");
            }
            sb.append(": ");
        }
        if (!this.zzaaT.isEmpty()) {
            Iterator<DataType> it3 = this.zzaaT.iterator();
            while (it3.hasNext()) {
                sb.append(it3.next().zzlB()).append(" ");
            }
        }
        if (!this.zzaaU.isEmpty()) {
            Iterator<DataSource> it4 = this.zzaaU.iterator();
            while (it4.hasNext()) {
                sb.append(it4.next().toDebugString()).append(" ");
            }
        }
        sb.append(String.format("(%tF %tT - %tF %tT)", Long.valueOf(this.zzON), Long.valueOf(this.zzON), Long.valueOf(this.zzYq), Long.valueOf(this.zzYq)));
        if (this.zzaaW != null) {
            sb.append("activities: ").append(this.zzaaW.toDebugString());
        }
        if (this.zzaaZ) {
            sb.append(" +server");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzg.zza(this, dest, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaba == null) {
            return null;
        }
        return this.zzaba.asBinder();
    }

    public boolean zzlV() {
        return this.zzaaZ;
    }

    public boolean zzlW() {
        return this.zzaaY;
    }

    public long zzlX() {
        return this.zzaaV;
    }

    public long zzlp() {
        return this.zzON;
    }

    public long zzlq() {
        return this.zzYq;
    }
}
