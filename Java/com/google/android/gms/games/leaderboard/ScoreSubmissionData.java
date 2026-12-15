package com.google.android.gms.games.leaderboard;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.games.internal.constants.TimeSpan;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ScoreSubmissionData {
    private static final String[] zzaiP = {"leaderboardId", "playerId", "timeSpan", "hasResult", "rawScore", "formattedScore", "newBest", "scoreTag"};
    private int zzLs;
    private String zzacH;
    private String zzaiR;
    private HashMap<Integer, Result> zzajv = new HashMap<>();

    public static final class Result {
        public final String formattedScore;
        public final boolean newBest;
        public final long rawScore;
        public final String scoreTag;

        public Result(long rawScore, String formattedScore, String scoreTag, boolean newBest) {
            this.rawScore = rawScore;
            this.formattedScore = formattedScore;
            this.scoreTag = scoreTag;
            this.newBest = newBest;
        }

        public String toString() {
            return zzw.zzk(this).zza("RawScore", Long.valueOf(this.rawScore)).zza("FormattedScore", this.formattedScore).zza("ScoreTag", this.scoreTag).zza("NewBest", Boolean.valueOf(this.newBest)).toString();
        }
    }

    public ScoreSubmissionData(DataHolder dataHolder) {
        this.zzLs = dataHolder.getStatusCode();
        int count = dataHolder.getCount();
        zzx.zzO(count == 3);
        for (int i = 0; i < count; i++) {
            int iZzax = dataHolder.zzax(i);
            if (i == 0) {
                this.zzaiR = dataHolder.zzc("leaderboardId", i, iZzax);
                this.zzacH = dataHolder.zzc("playerId", i, iZzax);
            }
            if (dataHolder.zzd("hasResult", i, iZzax)) {
                zza(new Result(dataHolder.zza("rawScore", i, iZzax), dataHolder.zzc("formattedScore", i, iZzax), dataHolder.zzc("scoreTag", i, iZzax), dataHolder.zzd("newBest", i, iZzax)), dataHolder.zzb("timeSpan", i, iZzax));
            }
        }
    }

    private void zza(Result result, int i) {
        this.zzajv.put(Integer.valueOf(i), result);
    }

    public String getLeaderboardId() {
        return this.zzaiR;
    }

    public String getPlayerId() {
        return this.zzacH;
    }

    public Result getScoreResult(int timeSpan) {
        return this.zzajv.get(Integer.valueOf(timeSpan));
    }

    public String toString() {
        zzw.zza zzaVarZza = zzw.zzk(this).zza("PlayerId", this.zzacH).zza("StatusCode", Integer.valueOf(this.zzLs));
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= 3) {
                return zzaVarZza.toString();
            }
            Result result = this.zzajv.get(Integer.valueOf(i2));
            zzaVarZza.zza("TimesSpan", TimeSpan.zzeJ(i2));
            zzaVarZza.zza("Result", result == null ? "null" : result.toString());
            i = i2 + 1;
        }
    }
}
