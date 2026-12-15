package com.google.android.gms.games.leaderboard;

import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.games.internal.constants.LeaderboardCollection;
import com.google.android.gms.games.internal.constants.TimeSpan;

/* JADX INFO: loaded from: classes.dex */
public final class LeaderboardVariantEntity implements LeaderboardVariant {
    private final int zzajj;
    private final int zzajk;
    private final boolean zzajl;
    private final long zzajm;
    private final String zzajn;
    private final long zzajo;
    private final String zzajp;
    private final String zzajq;
    private final long zzajr;
    private final String zzajs;
    private final String zzajt;
    private final String zzaju;

    public LeaderboardVariantEntity(LeaderboardVariant variant) {
        this.zzajj = variant.getTimeSpan();
        this.zzajk = variant.getCollection();
        this.zzajl = variant.hasPlayerInfo();
        this.zzajm = variant.getRawPlayerScore();
        this.zzajn = variant.getDisplayPlayerScore();
        this.zzajo = variant.getPlayerRank();
        this.zzajp = variant.getDisplayPlayerRank();
        this.zzajq = variant.getPlayerScoreTag();
        this.zzajr = variant.getNumScores();
        this.zzajs = variant.zzoT();
        this.zzajt = variant.zzoU();
        this.zzaju = variant.zzoV();
    }

    static int zza(LeaderboardVariant leaderboardVariant) {
        return zzw.hashCode(Integer.valueOf(leaderboardVariant.getTimeSpan()), Integer.valueOf(leaderboardVariant.getCollection()), Boolean.valueOf(leaderboardVariant.hasPlayerInfo()), Long.valueOf(leaderboardVariant.getRawPlayerScore()), leaderboardVariant.getDisplayPlayerScore(), Long.valueOf(leaderboardVariant.getPlayerRank()), leaderboardVariant.getDisplayPlayerRank(), Long.valueOf(leaderboardVariant.getNumScores()), leaderboardVariant.zzoT(), leaderboardVariant.zzoV(), leaderboardVariant.zzoU());
    }

    static boolean zza(LeaderboardVariant leaderboardVariant, Object obj) {
        if (!(obj instanceof LeaderboardVariant)) {
            return false;
        }
        if (leaderboardVariant == obj) {
            return true;
        }
        LeaderboardVariant leaderboardVariant2 = (LeaderboardVariant) obj;
        return zzw.equal(Integer.valueOf(leaderboardVariant2.getTimeSpan()), Integer.valueOf(leaderboardVariant.getTimeSpan())) && zzw.equal(Integer.valueOf(leaderboardVariant2.getCollection()), Integer.valueOf(leaderboardVariant.getCollection())) && zzw.equal(Boolean.valueOf(leaderboardVariant2.hasPlayerInfo()), Boolean.valueOf(leaderboardVariant.hasPlayerInfo())) && zzw.equal(Long.valueOf(leaderboardVariant2.getRawPlayerScore()), Long.valueOf(leaderboardVariant.getRawPlayerScore())) && zzw.equal(leaderboardVariant2.getDisplayPlayerScore(), leaderboardVariant.getDisplayPlayerScore()) && zzw.equal(Long.valueOf(leaderboardVariant2.getPlayerRank()), Long.valueOf(leaderboardVariant.getPlayerRank())) && zzw.equal(leaderboardVariant2.getDisplayPlayerRank(), leaderboardVariant.getDisplayPlayerRank()) && zzw.equal(Long.valueOf(leaderboardVariant2.getNumScores()), Long.valueOf(leaderboardVariant.getNumScores())) && zzw.equal(leaderboardVariant2.zzoT(), leaderboardVariant.zzoT()) && zzw.equal(leaderboardVariant2.zzoV(), leaderboardVariant.zzoV()) && zzw.equal(leaderboardVariant2.zzoU(), leaderboardVariant.zzoU());
    }

    static String zzb(LeaderboardVariant leaderboardVariant) {
        return zzw.zzk(leaderboardVariant).zza("TimeSpan", TimeSpan.zzeJ(leaderboardVariant.getTimeSpan())).zza("Collection", LeaderboardCollection.zzeJ(leaderboardVariant.getCollection())).zza("RawPlayerScore", leaderboardVariant.hasPlayerInfo() ? Long.valueOf(leaderboardVariant.getRawPlayerScore()) : "none").zza("DisplayPlayerScore", leaderboardVariant.hasPlayerInfo() ? leaderboardVariant.getDisplayPlayerScore() : "none").zza("PlayerRank", leaderboardVariant.hasPlayerInfo() ? Long.valueOf(leaderboardVariant.getPlayerRank()) : "none").zza("DisplayPlayerRank", leaderboardVariant.hasPlayerInfo() ? leaderboardVariant.getDisplayPlayerRank() : "none").zza("NumScores", Long.valueOf(leaderboardVariant.getNumScores())).zza("TopPageNextToken", leaderboardVariant.zzoT()).zza("WindowPageNextToken", leaderboardVariant.zzoV()).zza("WindowPagePrevToken", leaderboardVariant.zzoU()).toString();
    }

    public boolean equals(Object obj) {
        return zza(this, obj);
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public int getCollection() {
        return this.zzajk;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String getDisplayPlayerRank() {
        return this.zzajp;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String getDisplayPlayerScore() {
        return this.zzajn;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public long getNumScores() {
        return this.zzajr;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public long getPlayerRank() {
        return this.zzajo;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String getPlayerScoreTag() {
        return this.zzajq;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public long getRawPlayerScore() {
        return this.zzajm;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public int getTimeSpan() {
        return this.zzajj;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public boolean hasPlayerInfo() {
        return this.zzajl;
    }

    public int hashCode() {
        return zza(this);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    public String toString() {
        return zzb(this);
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String zzoT() {
        return this.zzajs;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String zzoU() {
        return this.zzajt;
    }

    @Override // com.google.android.gms.games.leaderboard.LeaderboardVariant
    public String zzoV() {
        return this.zzaju;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzoW, reason: merged with bridge method [inline-methods] */
    public LeaderboardVariant freeze() {
        return this;
    }
}
