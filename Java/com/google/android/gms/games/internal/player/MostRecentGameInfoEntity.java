package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;

/* JADX INFO: loaded from: classes.dex */
public final class MostRecentGameInfoEntity implements SafeParcelable, MostRecentGameInfo {
    public static final MostRecentGameInfoEntityCreator CREATOR = new MostRecentGameInfoEntityCreator();
    private final int zzFG;
    private final String zzaii;
    private final String zzaij;
    private final long zzaik;
    private final Uri zzail;
    private final Uri zzaim;
    private final Uri zzain;

    MostRecentGameInfoEntity(int versionCode, String gameId, String gameName, long activityTimestampMillis, Uri gameIconImageUri, Uri gameHiResIconImageUri, Uri gameFeaturedImageUri) {
        this.zzFG = versionCode;
        this.zzaii = gameId;
        this.zzaij = gameName;
        this.zzaik = activityTimestampMillis;
        this.zzail = gameIconImageUri;
        this.zzaim = gameHiResIconImageUri;
        this.zzain = gameFeaturedImageUri;
    }

    public MostRecentGameInfoEntity(MostRecentGameInfo info) {
        this.zzFG = 2;
        this.zzaii = info.zzoF();
        this.zzaij = info.zzoG();
        this.zzaik = info.zzoH();
        this.zzail = info.zzoI();
        this.zzaim = info.zzoJ();
        this.zzain = info.zzoK();
    }

    static int zza(MostRecentGameInfo mostRecentGameInfo) {
        return zzw.hashCode(mostRecentGameInfo.zzoF(), mostRecentGameInfo.zzoG(), Long.valueOf(mostRecentGameInfo.zzoH()), mostRecentGameInfo.zzoI(), mostRecentGameInfo.zzoJ(), mostRecentGameInfo.zzoK());
    }

    static boolean zza(MostRecentGameInfo mostRecentGameInfo, Object obj) {
        if (!(obj instanceof MostRecentGameInfo)) {
            return false;
        }
        if (mostRecentGameInfo == obj) {
            return true;
        }
        MostRecentGameInfo mostRecentGameInfo2 = (MostRecentGameInfo) obj;
        return zzw.equal(mostRecentGameInfo2.zzoF(), mostRecentGameInfo.zzoF()) && zzw.equal(mostRecentGameInfo2.zzoG(), mostRecentGameInfo.zzoG()) && zzw.equal(Long.valueOf(mostRecentGameInfo2.zzoH()), Long.valueOf(mostRecentGameInfo.zzoH())) && zzw.equal(mostRecentGameInfo2.zzoI(), mostRecentGameInfo.zzoI()) && zzw.equal(mostRecentGameInfo2.zzoJ(), mostRecentGameInfo.zzoJ()) && zzw.equal(mostRecentGameInfo2.zzoK(), mostRecentGameInfo.zzoK());
    }

    static String zzb(MostRecentGameInfo mostRecentGameInfo) {
        return zzw.zzk(mostRecentGameInfo).zza("GameId", mostRecentGameInfo.zzoF()).zza("GameName", mostRecentGameInfo.zzoG()).zza("ActivityTimestampMillis", Long.valueOf(mostRecentGameInfo.zzoH())).zza("GameIconUri", mostRecentGameInfo.zzoI()).zza("GameHiResUri", mostRecentGameInfo.zzoJ()).zza("GameFeaturedUri", mostRecentGameInfo.zzoK()).toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return zza(this, obj);
    }

    public int getVersionCode() {
        return this.zzFG;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        MostRecentGameInfoEntityCreator.zza(this, out, flags);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public String zzoF() {
        return this.zzaii;
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public String zzoG() {
        return this.zzaij;
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public long zzoH() {
        return this.zzaik;
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoI() {
        return this.zzail;
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoJ() {
        return this.zzaim;
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoK() {
        return this.zzain;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzoL, reason: merged with bridge method [inline-methods] */
    public MostRecentGameInfo freeze() {
        return this;
    }
}
