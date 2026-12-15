package com.google.android.gms.fitness.data;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.fitness.FitnessActivities;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class Session implements SafeParcelable {
    public static final Parcelable.Creator<Session> CREATOR = new zzp();
    public static final String EXTRA_SESSION = "vnd.google.fitness.session";
    public static final String MIME_TYPE_PREFIX = "vnd.google.fitness.session/";
    private final String mName;
    private final int zzFG;
    private final long zzON;
    private final int zzYC;
    private final zza zzYP;
    private final long zzYq;
    private final String zzZN;
    private final String zzZO;

    public static class Builder {
        private zza zzYP;
        private String zzZN;
        private String zzZO;
        private long zzON = 0;
        private long zzYq = 0;
        private String mName = null;
        private int zzYC = 4;

        public Session build() {
            zzx.zza(this.zzON > 0, "Start time should be specified.");
            zzx.zza(this.zzYq == 0 || this.zzYq > this.zzON, "End time should be later than start time.");
            if (this.zzZN == null) {
                this.zzZN = (this.mName == null ? "" : this.mName) + this.zzON;
            }
            return new Session(this);
        }

        public Builder setActivity(String activity) {
            return zzds(FitnessActivities.zzbG(activity));
        }

        public Builder setDescription(String description) {
            zzx.zzb(description.length() <= 1000, "Session description cannot exceed %d characters", 1000);
            this.zzZO = description;
            return this;
        }

        public Builder setEndTime(long time, TimeUnit timeUnit) {
            zzx.zza(time >= 0, "End time should be positive.");
            this.zzYq = timeUnit.toMillis(time);
            return this;
        }

        public Builder setIdentifier(String identifier) {
            zzx.zzO(identifier != null && TextUtils.getTrimmedLength(identifier) > 0);
            this.zzZN = identifier;
            return this;
        }

        public Builder setName(String name) {
            zzx.zzb(name.length() <= 100, "Session name cannot exceed %d characters", 100);
            this.mName = name;
            return this;
        }

        public Builder setStartTime(long time, TimeUnit timeUnit) {
            zzx.zza(time > 0, "Start time should be positive.");
            this.zzON = timeUnit.toMillis(time);
            return this;
        }

        public Builder zzbL(String str) {
            this.zzYP = zza.zzbI(str);
            return this;
        }

        public Builder zzds(int i) {
            this.zzYC = i;
            return this;
        }
    }

    Session(int versionCode, long startTimeMillis, long endTimeMillis, String name, String identifier, String description, int activityType, zza application) {
        this.zzFG = versionCode;
        this.zzON = startTimeMillis;
        this.zzYq = endTimeMillis;
        this.mName = name;
        this.zzZN = identifier;
        this.zzZO = description;
        this.zzYC = activityType;
        this.zzYP = application;
    }

    private Session(Builder builder) {
        this.zzFG = 2;
        this.zzON = builder.zzON;
        this.zzYq = builder.zzYq;
        this.mName = builder.mName;
        this.zzZN = builder.zzZN;
        this.zzZO = builder.zzZO;
        this.zzYC = builder.zzYC;
        this.zzYP = builder.zzYP;
    }

    public static Session extract(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Session) com.google.android.gms.common.internal.safeparcel.zzc.zza(intent, EXTRA_SESSION, CREATOR);
    }

    public static String getMimeType(String activity) {
        return MIME_TYPE_PREFIX + activity;
    }

    private boolean zza(Session session) {
        return this.zzON == session.zzON && this.zzYq == session.zzYq && zzw.equal(this.mName, session.mName) && zzw.equal(this.zzZN, session.zzZN) && zzw.equal(this.zzZO, session.zzZO) && zzw.equal(this.zzYP, session.zzYP) && this.zzYC == session.zzYC;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof Session) && zza((Session) o));
    }

    public String getActivity() {
        return FitnessActivities.getName(this.zzYC);
    }

    public String getAppPackageName() {
        if (this.zzYP == null) {
            return null;
        }
        return this.zzYP.getPackageName();
    }

    public String getDescription() {
        return this.zzZO;
    }

    public long getEndTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzYq, TimeUnit.MILLISECONDS);
    }

    public String getIdentifier() {
        return this.zzZN;
    }

    public String getName() {
        return this.mName;
    }

    public long getStartTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.zzON, TimeUnit.MILLISECONDS);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(Long.valueOf(this.zzON), Long.valueOf(this.zzYq), this.zzZN);
    }

    public boolean isOngoing() {
        return this.zzYq == 0;
    }

    public String toString() {
        return zzw.zzk(this).zza("startTime", Long.valueOf(this.zzON)).zza("endTime", Long.valueOf(this.zzYq)).zza("name", this.mName).zza("identifier", this.zzZN).zza("description", this.zzZO).zza("activity", Integer.valueOf(this.zzYC)).zza("application", this.zzYP).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzp.zza(this, dest, flags);
    }

    public int zzln() {
        return this.zzYC;
    }

    public long zzlp() {
        return this.zzON;
    }

    public long zzlq() {
        return this.zzYq;
    }

    public zza zzlz() {
        return this.zzYP;
    }
}
