package com.google.android.gms.games;

import android.database.CharArrayBuffer;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzb;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.internal.player.MostRecentGameInfo;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import com.google.android.gms.internal.zzlw;

/* JADX INFO: loaded from: classes.dex */
public final class PlayerEntity extends GamesDowngradeableSafeParcel implements Player {
    public static final Parcelable.Creator<PlayerEntity> CREATOR = new PlayerEntityCreatorCompat();
    private final int zzFG;
    private final String zzSJ;
    private final String zzSy;
    private final String zzacH;
    private final long zzacI;
    private final int zzacJ;
    private final long zzacK;
    private final MostRecentGameInfoEntity zzacL;
    private final PlayerLevelInfo zzacM;
    private final boolean zzacN;
    private final boolean zzacO;
    private final Uri zzacc;
    private final Uri zzacd;
    private final String zzacn;
    private final String zzaco;

    static final class PlayerEntityCreatorCompat extends PlayerEntityCreator {
        PlayerEntityCreatorCompat() {
        }

        @Override // com.google.android.gms.games.PlayerEntityCreator, android.os.Parcelable.Creator
        /* JADX INFO: renamed from: zzcQ, reason: merged with bridge method [inline-methods] */
        public PlayerEntity createFromParcel(Parcel parcel) {
            if (PlayerEntity.zzd(PlayerEntity.zziX()) || PlayerEntity.zzbf(PlayerEntity.class.getCanonicalName())) {
                return super.createFromParcel(parcel);
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            return new PlayerEntity(12, string, string2, string3 == null ? null : Uri.parse(string3), string4 == null ? null : Uri.parse(string4), parcel.readLong(), -1, -1L, null, null, null, null, null, true, false);
        }
    }

    PlayerEntity(int versionCode, String playerId, String displayName, Uri iconImageUri, Uri hiResImageUri, long retrievedTimestamp, int isInCircles, long lastPlayedWithTimestamp, String iconImageUrl, String hiResImageUrl, String title, MostRecentGameInfoEntity mostRecentGameInfo, PlayerLevelInfo playerLevelInfo, boolean isProfileVisible, boolean hasDebugAccess) {
        this.zzFG = versionCode;
        this.zzacH = playerId;
        this.zzSJ = displayName;
        this.zzacc = iconImageUri;
        this.zzacn = iconImageUrl;
        this.zzacd = hiResImageUri;
        this.zzaco = hiResImageUrl;
        this.zzacI = retrievedTimestamp;
        this.zzacJ = isInCircles;
        this.zzacK = lastPlayedWithTimestamp;
        this.zzSy = title;
        this.zzacN = isProfileVisible;
        this.zzacL = mostRecentGameInfo;
        this.zzacM = playerLevelInfo;
        this.zzacO = hasDebugAccess;
    }

    public PlayerEntity(Player player) {
        this.zzFG = 12;
        this.zzacH = player.getPlayerId();
        this.zzSJ = player.getDisplayName();
        this.zzacc = player.getIconImageUri();
        this.zzacn = player.getIconImageUrl();
        this.zzacd = player.getHiResImageUri();
        this.zzaco = player.getHiResImageUrl();
        this.zzacI = player.getRetrievedTimestamp();
        this.zzacJ = player.zzmE();
        this.zzacK = player.getLastPlayedWithTimestamp();
        this.zzSy = player.getTitle();
        this.zzacN = player.isProfileVisible();
        MostRecentGameInfo mostRecentGameInfoZzmF = player.zzmF();
        this.zzacL = mostRecentGameInfoZzmF == null ? null : new MostRecentGameInfoEntity(mostRecentGameInfoZzmF);
        this.zzacM = player.getLevelInfo();
        this.zzacO = player.zzmD();
        zzb.zzh(this.zzacH);
        zzb.zzh(this.zzSJ);
        zzb.zzN(this.zzacI > 0);
    }

    static boolean zza(Player player, Object obj) {
        if (!(obj instanceof Player)) {
            return false;
        }
        if (player == obj) {
            return true;
        }
        Player player2 = (Player) obj;
        return zzw.equal(player2.getPlayerId(), player.getPlayerId()) && zzw.equal(player2.getDisplayName(), player.getDisplayName()) && zzw.equal(Boolean.valueOf(player2.zzmD()), Boolean.valueOf(player.zzmD())) && zzw.equal(player2.getIconImageUri(), player.getIconImageUri()) && zzw.equal(player2.getHiResImageUri(), player.getHiResImageUri()) && zzw.equal(Long.valueOf(player2.getRetrievedTimestamp()), Long.valueOf(player.getRetrievedTimestamp())) && zzw.equal(player2.getTitle(), player.getTitle()) && zzw.equal(player2.getLevelInfo(), player.getLevelInfo());
    }

    static int zzb(Player player) {
        return zzw.hashCode(player.getPlayerId(), player.getDisplayName(), Boolean.valueOf(player.zzmD()), player.getIconImageUri(), player.getHiResImageUri(), Long.valueOf(player.getRetrievedTimestamp()), player.getTitle(), player.getLevelInfo());
    }

    static String zzc(Player player) {
        return zzw.zzk(player).zza("PlayerId", player.getPlayerId()).zza("DisplayName", player.getDisplayName()).zza("HasDebugAccess", Boolean.valueOf(player.zzmD())).zza("IconImageUri", player.getIconImageUri()).zza("IconImageUrl", player.getIconImageUrl()).zza("HiResImageUri", player.getHiResImageUri()).zza("HiResImageUrl", player.getHiResImageUrl()).zza("RetrievedTimestamp", Long.valueOf(player.getRetrievedTimestamp())).zza("Title", player.getTitle()).zza("LevelInfo", player.getLevelInfo()).toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return zza(this, obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.common.data.Freezable
    public Player freeze() {
        return this;
    }

    @Override // com.google.android.gms.games.Player
    public String getDisplayName() {
        return this.zzSJ;
    }

    @Override // com.google.android.gms.games.Player
    public void getDisplayName(CharArrayBuffer dataOut) {
        zzlw.zzb(this.zzSJ, dataOut);
    }

    @Override // com.google.android.gms.games.Player
    public Uri getHiResImageUri() {
        return this.zzacd;
    }

    @Override // com.google.android.gms.games.Player
    public String getHiResImageUrl() {
        return this.zzaco;
    }

    @Override // com.google.android.gms.games.Player
    public Uri getIconImageUri() {
        return this.zzacc;
    }

    @Override // com.google.android.gms.games.Player
    public String getIconImageUrl() {
        return this.zzacn;
    }

    @Override // com.google.android.gms.games.Player
    public long getLastPlayedWithTimestamp() {
        return this.zzacK;
    }

    @Override // com.google.android.gms.games.Player
    public PlayerLevelInfo getLevelInfo() {
        return this.zzacM;
    }

    @Override // com.google.android.gms.games.Player
    public String getPlayerId() {
        return this.zzacH;
    }

    @Override // com.google.android.gms.games.Player
    public long getRetrievedTimestamp() {
        return this.zzacI;
    }

    @Override // com.google.android.gms.games.Player
    public String getTitle() {
        return this.zzSy;
    }

    @Override // com.google.android.gms.games.Player
    public void getTitle(CharArrayBuffer dataOut) {
        zzlw.zzb(this.zzSy, dataOut);
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // com.google.android.gms.games.Player
    public boolean hasHiResImage() {
        return getHiResImageUri() != null;
    }

    @Override // com.google.android.gms.games.Player
    public boolean hasIconImage() {
        return getIconImageUri() != null;
    }

    public int hashCode() {
        return zzb(this);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.games.Player
    public boolean isProfileVisible() {
        return this.zzacN;
    }

    public String toString() {
        return zzc(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (!zziY()) {
            PlayerEntityCreator.zza(this, dest, flags);
            return;
        }
        dest.writeString(this.zzacH);
        dest.writeString(this.zzSJ);
        dest.writeString(this.zzacc == null ? null : this.zzacc.toString());
        dest.writeString(this.zzacd != null ? this.zzacd.toString() : null);
        dest.writeLong(this.zzacI);
    }

    @Override // com.google.android.gms.games.Player
    public boolean zzmD() {
        return this.zzacO;
    }

    @Override // com.google.android.gms.games.Player
    public int zzmE() {
        return this.zzacJ;
    }

    @Override // com.google.android.gms.games.Player
    public MostRecentGameInfo zzmF() {
        return this.zzacL;
    }
}
