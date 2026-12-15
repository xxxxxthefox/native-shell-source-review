package com.native.client;

import android.os.Build;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpPostRequest;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class InfluxBuilderV2 {
    private static final String TAG = "InfluxBuilder";
    private StringBuilder mDataInternal;
    private String mMeasurementName;
    private StringBuilder mTagsInternal;
    private long mTimestamp = 0;
    ArrayList<String> mBatchReports = new ArrayList<>();
    private TIMESTAMP_PRECISION mTimestampPrecision = TIMESTAMP_PRECISION.MILLISECONDS;

    public enum TIMESTAMP_PRECISION {
        NANOSECONDS,
        MICROSECONDS,
        MILLISECONDS,
        SECONDS,
        MINUTES,
        HOURS
    }

    public InfluxBuilderV2(String measurementName) {
        this.mDataInternal = null;
        this.mTagsInternal = null;
        this.mMeasurementName = "";
        this.mMeasurementName = measurementName;
        this.mTagsInternal = new StringBuilder();
        this.mDataInternal = new StringBuilder();
    }

    public InfluxBuilderV2 addTag(String key, Object value) {
        this.mTagsInternal.append(key).append('=').append(value.toString().replace(" ", "\\ ").replace(",", "\\,")).append(",");
        return this;
    }

    public InfluxBuilderV2 addField(String key, Object value) {
        this.mDataInternal.append(key).append("=").append('\"').append(value).append('\"').append(",");
        return this;
    }

    public InfluxBuilderV2 addField(String key, long value) {
        this.mDataInternal.append(key).append("=").append(value).append("i,");
        return this;
    }

    public InfluxBuilderV2 addField(String key, int value) {
        this.mDataInternal.append(key).append("=").append(value).append("i,");
        return this;
    }

    public InfluxBuilderV2 addField(String key, boolean value) {
        this.mDataInternal.append(key).append("=").append(value).append(", ");
        return this;
    }

    public InfluxBuilderV2 setTimestamp(long timestamp) {
        this.mTimestamp = timestamp;
        return this;
    }

    public InfluxBuilderV2 setTimestampPrecision(TIMESTAMP_PRECISION precision) {
        this.mTimestampPrecision = precision;
        return this;
    }

    public InfluxBuilderV2 fireReport() {
        InfluxV2Queue.GetInstance().addToQueue(this);
        return this;
    }

    protected void internalFireReport(final InfluxV2StateListener listener) {
        if (!canSend()) {
            if (listener != null) {
                listener.onReportFinished();
            }
        } else {
            if (this.mTimestamp == 0) {
                this.mTimestamp = System.currentTimeMillis();
                this.mTimestampPrecision = TIMESTAMP_PRECISION.MILLISECONDS;
            }
            StringBuilder url = new StringBuilder().append(AndroidAppSettings.InfluxUrl()).append("/write?db=").append(AndroidAppSettings.InfluxDatabase()).append("&u=").append(AndroidAppSettings.InfluxUser()).append("&p=").append(AndroidAppSettings.InfluxPassword()).append("&precision=").append(getTimestampPrecision());
            RbxHttpPostRequest req = new RbxHttpPostRequest(url.toString(), getDataString(), null, new OnRbxHttpRequestFinished() { // from class: com.native.client.InfluxBuilderV2.1
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (listener != null) {
                        listener.onReportFinished();
                    }
                }
            });
            req.execute();
        }
    }

    public InfluxBuilderV2 addBatchReport(InfluxBuilderV2 ib) {
        this.mBatchReports.add(ib.getDataString());
        return this;
    }

    protected String getDataString() {
        addTag("appVersion", BuildConfig.VERSION_NAME);
        addTag("deviceType", Build.MODEL);
        addTag("deviceOSVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        if (NativeSettings.mBrowserTrackerId != null && !NativeSettings.mBrowserTrackerId.isEmpty()) {
            addTag("browserTrackerId", NativeSettings.mBrowserTrackerId);
        }
        addTag("platform", "Android");
        addTag("reporter", "App");
        if (this.mTimestamp == 0) {
            this.mTimestamp = System.currentTimeMillis();
            this.mTimestampPrecision = TIMESTAMP_PRECISION.MILLISECONDS;
        }
        StringBuilder batchReportsCombined = new StringBuilder();
        for (int i = 0; i < this.mBatchReports.size(); i++) {
            batchReportsCombined.append(this.mBatchReports.get(i)).append("\n");
        }
        return this.mMeasurementName + "," + removeTrailingComma(this.mTagsInternal.toString()) + " " + removeTrailingComma(this.mDataInternal.toString()) + " " + this.mTimestamp + "\n" + ((CharSequence) batchReportsCombined);
    }

    private String getTimestampPrecision() {
        switch (this.mTimestampPrecision) {
            case NANOSECONDS:
                return "n";
            case MICROSECONDS:
                return "u";
            case MILLISECONDS:
                return "ms";
            case SECONDS:
                return "s";
            case MINUTES:
                return "m";
            case HOURS:
                return "h";
            default:
                return "ms";
        }
    }

    private boolean canSend() {
        return new Random().nextInt(99) + 1 < AndroidAppSettings.InfluxThrottleRate();
    }

    private String removeTrailingComma(String input) {
        int pos = input.lastIndexOf(",");
        if (pos != -1) {
            return input.substring(0, pos);
        }
        return input;
    }
}
