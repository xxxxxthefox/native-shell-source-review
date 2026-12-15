package com.google.android.gms.location;

import android.os.SystemClock;
import com.google.android.gms.internal.zzpk;

/* JADX INFO: loaded from: classes.dex */
public interface Geofence {
    public static final int GEOFENCE_TRANSITION_DWELL = 4;
    public static final int GEOFENCE_TRANSITION_ENTER = 1;
    public static final int GEOFENCE_TRANSITION_EXIT = 2;
    public static final long NEVER_EXPIRE = -1;

    public static final class Builder {
        private double zzalQ;
        private double zzalR;
        private float zzalS;
        private String zzxv = null;
        private int zzalN = 0;
        private long zzalO = Long.MIN_VALUE;
        private short zzalP = -1;
        private int zzalT = 0;
        private int zzalU = -1;

        public Geofence build() {
            if (this.zzxv == null) {
                throw new IllegalArgumentException("Request ID not set.");
            }
            if (this.zzalN == 0) {
                throw new IllegalArgumentException("Transitions types not set.");
            }
            if ((this.zzalN & 4) != 0 && this.zzalU < 0) {
                throw new IllegalArgumentException("Non-negative loitering delay needs to be set when transition types include GEOFENCE_TRANSITION_DWELLING.");
            }
            if (this.zzalO == Long.MIN_VALUE) {
                throw new IllegalArgumentException("Expiration not set.");
            }
            if (this.zzalP == -1) {
                throw new IllegalArgumentException("Geofence region not set.");
            }
            if (this.zzalT < 0) {
                throw new IllegalArgumentException("Notification responsiveness should be nonnegative.");
            }
            return new zzpk(this.zzxv, this.zzalN, (short) 1, this.zzalQ, this.zzalR, this.zzalS, this.zzalO, this.zzalT, this.zzalU);
        }

        public Builder setCircularRegion(double latitude, double longitude, float radius) {
            this.zzalP = (short) 1;
            this.zzalQ = latitude;
            this.zzalR = longitude;
            this.zzalS = radius;
            return this;
        }

        public Builder setExpirationDuration(long durationMillis) {
            if (durationMillis < 0) {
                this.zzalO = -1L;
            } else {
                this.zzalO = SystemClock.elapsedRealtime() + durationMillis;
            }
            return this;
        }

        public Builder setLoiteringDelay(int loiteringDelayMs) {
            this.zzalU = loiteringDelayMs;
            return this;
        }

        public Builder setNotificationResponsiveness(int notificationResponsivenessMs) {
            this.zzalT = notificationResponsivenessMs;
            return this;
        }

        public Builder setRequestId(String requestId) {
            this.zzxv = requestId;
            return this;
        }

        public Builder setTransitionTypes(int transitionTypes) {
            this.zzalN = transitionTypes;
            return this;
        }
    }

    String getRequestId();
}
