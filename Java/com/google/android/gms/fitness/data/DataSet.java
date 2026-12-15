package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzmu;
import com.google.android.gms.internal.zzmv;
import com.google.android.gms.internal.zzxd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSet implements SafeParcelable {
    public static final Parcelable.Creator<DataSet> CREATOR = new zzf();
    private final int zzFG;
    private boolean zzYF;
    private final List<DataPoint> zzYM;
    private final List<DataSource> zzYN;
    private final DataType zzYo;
    private final DataSource zzYp;

    DataSet(int versionCode, DataSource dataSource, DataType dataType, List<RawDataPoint> dataPoints, List<DataSource> uniqueDataSources, boolean serverHasMoreData) {
        this.zzYF = false;
        this.zzFG = versionCode;
        this.zzYp = dataSource;
        this.zzYo = dataSource.getDataType();
        this.zzYF = serverHasMoreData;
        this.zzYM = new ArrayList(dataPoints.size());
        this.zzYN = versionCode < 2 ? Collections.singletonList(dataSource) : uniqueDataSources;
        Iterator<RawDataPoint> it = dataPoints.iterator();
        while (it.hasNext()) {
            this.zzYM.add(new DataPoint(this.zzYN, it.next()));
        }
    }

    public DataSet(DataSource dataSource) {
        this.zzYF = false;
        this.zzFG = 3;
        this.zzYp = (DataSource) zzx.zzl(dataSource);
        this.zzYo = dataSource.getDataType();
        this.zzYM = new ArrayList();
        this.zzYN = new ArrayList();
        this.zzYN.add(this.zzYp);
    }

    public DataSet(RawDataSet dataSet, List<DataSource> uniqueDataSources) {
        this(zzmv.zzb(dataSet), uniqueDataSources);
    }

    public DataSet(zzxd.zzc dataSet, List<DataSource> uniqueDataSources) {
        this.zzYF = false;
        this.zzFG = 3;
        this.zzYp = (DataSource) zzd(uniqueDataSources, dataSet.zzaID);
        this.zzYo = this.zzYp.getDataType();
        this.zzYN = uniqueDataSources;
        this.zzYF = dataSet.zzaIx;
        List<RawDataPoint> listZza = zzmu.zza(((DataSource) zzd(uniqueDataSources, dataSet.zzaID)).zzly().zzaIf, dataSet.zzaIK);
        this.zzYM = new ArrayList(listZza.size());
        Iterator<RawDataPoint> it = listZza.iterator();
        while (it.hasNext()) {
            this.zzYM.add(new DataPoint(this.zzYN, it.next()));
        }
    }

    public static DataSet create(DataSource dataSource) {
        zzx.zzb(dataSource, "DataSource should be specified");
        return new DataSet(dataSource);
    }

    private boolean zza(DataSet dataSet) {
        return zzw.equal(getDataType(), dataSet.getDataType()) && zzw.equal(this.zzYp, dataSet.zzYp) && zzw.equal(this.zzYM, dataSet.zzYM) && this.zzYF == dataSet.zzYF;
    }

    private static <T> T zzd(List<T> list, int i) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public void add(DataPoint dataPoint) {
        DataSource dataSource = dataPoint.getDataSource();
        zzx.zzb(dataSource.getStreamIdentifier().equals(this.zzYp.getStreamIdentifier()), "Conflicting data sources found %s vs %s", dataSource, this.zzYp);
        zzx.zzb(dataPoint.getDataType().getName().equals(getDataType().getName()), "Conflicting data types found %s vs %s", dataPoint.getDataType(), getDataType());
        zzx.zzb(dataPoint.getTimestamp(TimeUnit.NANOSECONDS) > 0, "Data point does not have the timestamp set: %s", dataPoint);
        zzx.zzb(dataPoint.getStartTime(TimeUnit.NANOSECONDS) <= dataPoint.getEndTime(TimeUnit.NANOSECONDS), "Data point with start time greater than end time found: %s", dataPoint);
        zzb(dataPoint);
    }

    public void addAll(Iterable<DataPoint> dataPoints) {
        Iterator<DataPoint> it = dataPoints.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public DataPoint createDataPoint() {
        return DataPoint.create(this.zzYp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof DataSet) && zza((DataSet) o));
    }

    public List<DataPoint> getDataPoints() {
        return Collections.unmodifiableList(this.zzYM);
    }

    public DataSource getDataSource() {
        return this.zzYp;
    }

    public DataType getDataType() {
        return this.zzYp.getDataType();
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzYp);
    }

    public String toString() {
        List<RawDataPoint> listZzlw = zzlw();
        Object[] objArr = new Object[2];
        objArr[0] = this.zzYp.toDebugString();
        Object obj = listZzlw;
        if (this.zzYM.size() >= 10) {
            obj = String.format("%d data points, first 5: %s", Integer.valueOf(this.zzYM.size()), listZzlw.subList(0, 5));
        }
        objArr[1] = obj;
        return String.format("DataSet{%s %s}", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzf.zza(this, parcel, flags);
    }

    public void zzb(DataPoint dataPoint) {
        this.zzYM.add(dataPoint);
        DataSource originalDataSource = dataPoint.getOriginalDataSource();
        if (originalDataSource == null || this.zzYN.contains(originalDataSource)) {
            return;
        }
        this.zzYN.add(originalDataSource);
    }

    public void zzb(Iterable<DataPoint> iterable) {
        Iterator<DataPoint> it = iterable.iterator();
        while (it.hasNext()) {
            zzb(it.next());
        }
    }

    List<RawDataPoint> zzk(List<DataSource> list) {
        ArrayList arrayList = new ArrayList(this.zzYM.size());
        Iterator<DataPoint> it = this.zzYM.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawDataPoint(it.next(), list));
        }
        return arrayList;
    }

    public boolean zzlo() {
        return this.zzYF;
    }

    List<RawDataPoint> zzlw() {
        return zzk(this.zzYN);
    }

    List<DataSource> zzlx() {
        return this.zzYN;
    }
}
