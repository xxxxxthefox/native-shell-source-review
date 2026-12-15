package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.fitness.data.Bucket;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.RawBucket;
import com.google.android.gms.fitness.data.RawDataSet;
import com.google.android.gms.fitness.request.DataReadRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataReadResult implements Result, SafeParcelable {
    public static final Parcelable.Creator<DataReadResult> CREATOR = new zzb();
    private final int zzFG;
    private final Status zzHb;
    private final List<DataSet> zzYD;
    private final List<DataSource> zzYN;
    private final List<Bucket> zzabM;
    private int zzabN;
    private final List<DataType> zzabO;

    DataReadResult(int versionCode, List<RawDataSet> dataSets, Status status, List<RawBucket> buckets, int batchCount, List<DataSource> uniqueDataSources, List<DataType> uniqueDataTypes) {
        this.zzFG = versionCode;
        this.zzHb = status;
        this.zzabN = batchCount;
        this.zzYN = uniqueDataSources;
        this.zzabO = uniqueDataTypes;
        this.zzYD = new ArrayList(dataSets.size());
        Iterator<RawDataSet> it = dataSets.iterator();
        while (it.hasNext()) {
            this.zzYD.add(new DataSet(it.next(), uniqueDataSources));
        }
        this.zzabM = new ArrayList(buckets.size());
        Iterator<RawBucket> it2 = buckets.iterator();
        while (it2.hasNext()) {
            this.zzabM.add(new Bucket(it2.next(), uniqueDataSources));
        }
    }

    public DataReadResult(List<DataSet> dataSets, List<Bucket> buckets, Status status) {
        this.zzFG = 5;
        this.zzYD = dataSets;
        this.zzHb = status;
        this.zzabM = buckets;
        this.zzabN = 1;
        this.zzYN = new ArrayList();
        this.zzabO = new ArrayList();
    }

    public static DataReadResult zza(Status status, DataReadRequest dataReadRequest) {
        ArrayList arrayList = new ArrayList();
        Iterator<DataSource> it = dataReadRequest.getDataSources().iterator();
        while (it.hasNext()) {
            arrayList.add(DataSet.create(it.next()));
        }
        Iterator<DataType> it2 = dataReadRequest.getDataTypes().iterator();
        while (it2.hasNext()) {
            arrayList.add(DataSet.create(new DataSource.Builder().setDataType(it2.next()).setType(1).setName("Default").build()));
        }
        return new DataReadResult(arrayList, Collections.emptyList(), status);
    }

    private void zza(Bucket bucket, List<Bucket> list) {
        for (Bucket bucket2 : list) {
            if (bucket2.zzb(bucket)) {
                Iterator<DataSet> it = bucket.getDataSets().iterator();
                while (it.hasNext()) {
                    zza(it.next(), bucket2.getDataSets());
                }
                return;
            }
        }
        this.zzabM.add(bucket);
    }

    private void zza(DataSet dataSet, List<DataSet> list) {
        for (DataSet dataSet2 : list) {
            if (dataSet2.getDataSource().equals(dataSet.getDataSource())) {
                dataSet2.zzb(dataSet.getDataPoints());
                return;
            }
        }
        list.add(dataSet);
    }

    private boolean zzc(DataReadResult dataReadResult) {
        return this.zzHb.equals(dataReadResult.zzHb) && zzw.equal(this.zzYD, dataReadResult.zzYD) && zzw.equal(this.zzabM, dataReadResult.zzabM);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof DataReadResult) && zzc((DataReadResult) that));
    }

    public List<Bucket> getBuckets() {
        return this.zzabM;
    }

    public DataSet getDataSet(DataSource dataSource) {
        for (DataSet dataSet : this.zzYD) {
            if (dataSource.equals(dataSet.getDataSource())) {
                return dataSet;
            }
        }
        throw new IllegalArgumentException(String.format("Attempting to read data for %s, which was not requested", dataSource.getStreamIdentifier()));
    }

    public DataSet getDataSet(DataType dataType) {
        for (DataSet dataSet : this.zzYD) {
            if (dataType.equals(dataSet.getDataType())) {
                return dataSet;
            }
        }
        throw new IllegalArgumentException(String.format("Attempting to read data for %s, which was not requested", dataType.getName()));
    }

    public List<DataSet> getDataSets() {
        return this.zzYD;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzHb, this.zzYD, this.zzabM);
    }

    public String toString() {
        return zzw.zzk(this).zza("status", this.zzHb).zza("dataSets", this.zzYD.size() > 5 ? this.zzYD.size() + " data sets" : this.zzYD).zza("buckets", this.zzabM.size() > 5 ? this.zzabM.size() + " buckets" : this.zzabM).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzb.zza(this, dest, flags);
    }

    public void zzb(DataReadResult dataReadResult) {
        Iterator<DataSet> it = dataReadResult.getDataSets().iterator();
        while (it.hasNext()) {
            zza(it.next(), this.zzYD);
        }
        Iterator<Bucket> it2 = dataReadResult.getBuckets().iterator();
        while (it2.hasNext()) {
            zza(it2.next(), this.zzabM);
        }
    }

    List<DataSource> zzlx() {
        return this.zzYN;
    }

    public int zzmn() {
        return this.zzabN;
    }

    List<RawBucket> zzmo() {
        ArrayList arrayList = new ArrayList(this.zzabM.size());
        Iterator<Bucket> it = this.zzabM.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawBucket(it.next(), this.zzYN, this.zzabO));
        }
        return arrayList;
    }

    List<RawDataSet> zzmp() {
        ArrayList arrayList = new ArrayList(this.zzYD.size());
        Iterator<DataSet> it = this.zzYD.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawDataSet(it.next(), this.zzYN, this.zzabO));
        }
        return arrayList;
    }

    List<DataType> zzmq() {
        return this.zzabO;
    }
}
