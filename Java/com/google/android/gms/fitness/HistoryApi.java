package com.google.android.gms.fitness;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.DataDeleteRequest;
import com.google.android.gms.fitness.request.DataReadRequest;
import com.google.android.gms.fitness.result.DataReadResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public interface HistoryApi {

    public static class ViewIntentBuilder {
        private final Context mContext;
        private long zzON;
        private final DataType zzYo;
        private DataSource zzYp;
        private long zzYq;
        private String zzYr;

        public ViewIntentBuilder(Context context, DataType dataType) {
            this.mContext = context;
            this.zzYo = dataType;
        }

        private Intent zzi(Intent intent) {
            Intent intent2;
            ResolveInfo resolveInfoResolveActivity;
            if (this.zzYr == null || (resolveInfoResolveActivity = this.mContext.getPackageManager().resolveActivity((intent2 = new Intent(intent).setPackage(this.zzYr)), 0)) == null) {
                return intent;
            }
            intent2.setComponent(new ComponentName(this.zzYr, resolveInfoResolveActivity.activityInfo.name));
            return intent2;
        }

        public Intent build() {
            zzx.zza(this.zzON > 0, "Start time must be set");
            zzx.zza(this.zzYq > this.zzON, "End time must be set and after start time");
            Intent intent = new Intent(Fitness.ACTION_VIEW);
            intent.setType(DataType.getMimeType(this.zzYp.getDataType()));
            intent.putExtra(Fitness.EXTRA_START_TIME, this.zzON);
            intent.putExtra(Fitness.EXTRA_END_TIME, this.zzYq);
            zzc.zza(this.zzYp, intent, DataSource.EXTRA_DATA_SOURCE);
            return zzi(intent);
        }

        public ViewIntentBuilder setDataSource(DataSource dataSource) {
            zzx.zzb(dataSource.getDataType().equals(this.zzYo), "Data source %s is not for the data type %s", dataSource, this.zzYo);
            this.zzYp = dataSource;
            return this;
        }

        public ViewIntentBuilder setPreferredApplication(String packageName) {
            this.zzYr = packageName;
            return this;
        }

        public ViewIntentBuilder setTimeInterval(long start, long end, TimeUnit timeUnit) {
            this.zzON = timeUnit.toMillis(start);
            this.zzYq = timeUnit.toMillis(end);
            return this;
        }
    }

    PendingResult<Status> deleteData(GoogleApiClient googleApiClient, DataDeleteRequest dataDeleteRequest);

    PendingResult<Status> insertData(GoogleApiClient googleApiClient, DataSet dataSet);

    PendingResult<DataReadResult> readData(GoogleApiClient googleApiClient, DataReadRequest dataReadRequest);
}
