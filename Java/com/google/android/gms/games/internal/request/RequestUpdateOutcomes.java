package com.google.android.gms.games.internal.request;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.games.internal.constants.RequestUpdateResultOutcome;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RequestUpdateOutcomes {
    private static final String[] zzaiP = {"requestId", "outcome"};
    private final int zzLs;
    private final HashMap<String, Integer> zzaiQ;

    public static final class Builder {
        private HashMap<String, Integer> zzaiQ = new HashMap<>();
        private int zzLs = 0;

        public Builder zzA(String str, int i) {
            if (RequestUpdateResultOutcome.isValid(i)) {
                this.zzaiQ.put(str, Integer.valueOf(i));
            }
            return this;
        }

        public Builder zzeU(int i) {
            this.zzLs = i;
            return this;
        }

        public RequestUpdateOutcomes zzoO() {
            return new RequestUpdateOutcomes(this.zzLs, this.zzaiQ);
        }
    }

    private RequestUpdateOutcomes(int statusCode, HashMap<String, Integer> outcomeMap) {
        this.zzLs = statusCode;
        this.zzaiQ = outcomeMap;
    }

    public static RequestUpdateOutcomes zzW(DataHolder dataHolder) {
        Builder builder = new Builder();
        builder.zzeU(dataHolder.getStatusCode());
        int count = dataHolder.getCount();
        for (int i = 0; i < count; i++) {
            int iZzax = dataHolder.zzax(i);
            builder.zzA(dataHolder.zzc("requestId", i, iZzax), dataHolder.zzb("outcome", i, iZzax));
        }
        return builder.zzoO();
    }

    public Set<String> getRequestIds() {
        return this.zzaiQ.keySet();
    }

    public int getRequestOutcome(String requestId) {
        zzx.zzb(this.zzaiQ.containsKey(requestId), "Request " + requestId + " was not part of the update operation!");
        return this.zzaiQ.get(requestId).intValue();
    }
}
