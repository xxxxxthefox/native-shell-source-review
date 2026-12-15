package com.google.android.gms.games;

import android.database.CharArrayBuffer;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.internal.zzlw;

/* JADX INFO: loaded from: classes.dex */
public final class GameEntity extends GamesDowngradeableSafeParcel implements Game {
    public static final Parcelable.Creator<GameEntity> CREATOR = new GameEntityCreatorCompat();
    private final int zzFG;
    private final String zzIm;
    private final String zzSJ;
    private final String zzZO;
    private final String zzabZ;
    private final String zzaca;
    private final String zzacb;
    private final Uri zzacc;
    private final Uri zzacd;
    private final Uri zzace;
    private final boolean zzacf;
    private final boolean zzacg;
    private final String zzach;
    private final int zzaci;
    private final int zzacj;
    private final int zzack;
    private final boolean zzacl;
    private final boolean zzacm;
    private final String zzacn;
    private final String zzaco;
    private final String zzacp;
    private final boolean zzacq;
    private final boolean zzacr;
    private final boolean zzacs;
    private final String zzact;
    private final boolean zzacu;

    static final class GameEntityCreatorCompat extends GameEntityCreator {
        GameEntityCreatorCompat() {
        }

        @Override // com.google.android.gms.games.GameEntityCreator, android.os.Parcelable.Creator
        /* JADX INFO: renamed from: zzcP */
        public GameEntity createFromParcel(Parcel parcel) {
            if (GameEntity.zzd(GameEntity.zziX()) || GameEntity.zzbf(GameEntity.class.getCanonicalName())) {
                return super.createFromParcel(parcel);
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            Uri uri = string7 == null ? null : Uri.parse(string7);
            String string8 = parcel.readString();
            Uri uri2 = string8 == null ? null : Uri.parse(string8);
            String string9 = parcel.readString();
            return new GameEntity(6, string, string2, string3, string4, string5, string6, uri, uri2, string9 == null ? null : Uri.parse(string9), parcel.readInt() > 0, parcel.readInt() > 0, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), false, false, null, null, null, false, false, false, null, false);
        }
    }

    GameEntity(int versionCode, String applicationId, String displayName, String primaryCategory, String secondaryCategory, String description, String developerName, Uri iconImageUri, Uri hiResImageUri, Uri featuredImageUri, boolean playEnabledGame, boolean instanceInstalled, String instancePackageName, int gameplayAclStatus, int achievementTotalCount, int leaderboardCount, boolean realTimeEnabled, boolean turnBasedEnabled, String iconImageUrl, String hiResImageUrl, String featuredImageUrl, boolean muted, boolean identitySharingConfirmed, boolean snapshotsEnabled, String themeColor, boolean hasGamepadSupport) {
        this.zzFG = versionCode;
        this.zzIm = applicationId;
        this.zzSJ = displayName;
        this.zzabZ = primaryCategory;
        this.zzaca = secondaryCategory;
        this.zzZO = description;
        this.zzacb = developerName;
        this.zzacc = iconImageUri;
        this.zzacn = iconImageUrl;
        this.zzacd = hiResImageUri;
        this.zzaco = hiResImageUrl;
        this.zzace = featuredImageUri;
        this.zzacp = featuredImageUrl;
        this.zzacf = playEnabledGame;
        this.zzacg = instanceInstalled;
        this.zzach = instancePackageName;
        this.zzaci = gameplayAclStatus;
        this.zzacj = achievementTotalCount;
        this.zzack = leaderboardCount;
        this.zzacl = realTimeEnabled;
        this.zzacm = turnBasedEnabled;
        this.zzacq = muted;
        this.zzacr = identitySharingConfirmed;
        this.zzacs = snapshotsEnabled;
        this.zzact = themeColor;
        this.zzacu = hasGamepadSupport;
    }

    public GameEntity(Game game) {
        this.zzFG = 6;
        this.zzIm = game.getApplicationId();
        this.zzabZ = game.getPrimaryCategory();
        this.zzaca = game.getSecondaryCategory();
        this.zzZO = game.getDescription();
        this.zzacb = game.getDeveloperName();
        this.zzSJ = game.getDisplayName();
        this.zzacc = game.getIconImageUri();
        this.zzacn = game.getIconImageUrl();
        this.zzacd = game.getHiResImageUri();
        this.zzaco = game.getHiResImageUrl();
        this.zzace = game.getFeaturedImageUri();
        this.zzacp = game.getFeaturedImageUrl();
        this.zzacf = game.zzmx();
        this.zzacg = game.zzmz();
        this.zzach = game.zzmA();
        this.zzaci = game.zzmB();
        this.zzacj = game.getAchievementTotalCount();
        this.zzack = game.getLeaderboardCount();
        this.zzacl = game.isRealTimeMultiplayerEnabled();
        this.zzacm = game.isTurnBasedMultiplayerEnabled();
        this.zzacq = game.isMuted();
        this.zzacr = game.zzmy();
        this.zzacs = game.areSnapshotsEnabled();
        this.zzact = game.getThemeColor();
        this.zzacu = game.hasGamepadSupport();
    }

    static int zza(Game game) {
        return zzw.hashCode(game.getApplicationId(), game.getDisplayName(), game.getPrimaryCategory(), game.getSecondaryCategory(), game.getDescription(), game.getDeveloperName(), game.getIconImageUri(), game.getHiResImageUri(), game.getFeaturedImageUri(), Boolean.valueOf(game.zzmx()), Boolean.valueOf(game.zzmz()), game.zzmA(), Integer.valueOf(game.zzmB()), Integer.valueOf(game.getAchievementTotalCount()), Integer.valueOf(game.getLeaderboardCount()), Boolean.valueOf(game.isRealTimeMultiplayerEnabled()), Boolean.valueOf(game.isTurnBasedMultiplayerEnabled()), Boolean.valueOf(game.isMuted()), Boolean.valueOf(game.zzmy()), Boolean.valueOf(game.areSnapshotsEnabled()), game.getThemeColor(), Boolean.valueOf(game.hasGamepadSupport()));
    }

    static boolean zza(Game game, Object obj) {
        if (!(obj instanceof Game)) {
            return false;
        }
        if (game == obj) {
            return true;
        }
        Game game2 = (Game) obj;
        if (zzw.equal(game2.getApplicationId(), game.getApplicationId()) && zzw.equal(game2.getDisplayName(), game.getDisplayName()) && zzw.equal(game2.getPrimaryCategory(), game.getPrimaryCategory()) && zzw.equal(game2.getSecondaryCategory(), game.getSecondaryCategory()) && zzw.equal(game2.getDescription(), game.getDescription()) && zzw.equal(game2.getDeveloperName(), game.getDeveloperName()) && zzw.equal(game2.getIconImageUri(), game.getIconImageUri()) && zzw.equal(game2.getHiResImageUri(), game.getHiResImageUri()) && zzw.equal(game2.getFeaturedImageUri(), game.getFeaturedImageUri()) && zzw.equal(Boolean.valueOf(game2.zzmx()), Boolean.valueOf(game.zzmx())) && zzw.equal(Boolean.valueOf(game2.zzmz()), Boolean.valueOf(game.zzmz())) && zzw.equal(game2.zzmA(), game.zzmA()) && zzw.equal(Integer.valueOf(game2.zzmB()), Integer.valueOf(game.zzmB())) && zzw.equal(Integer.valueOf(game2.getAchievementTotalCount()), Integer.valueOf(game.getAchievementTotalCount())) && zzw.equal(Integer.valueOf(game2.getLeaderboardCount()), Integer.valueOf(game.getLeaderboardCount())) && zzw.equal(Boolean.valueOf(game2.isRealTimeMultiplayerEnabled()), Boolean.valueOf(game.isRealTimeMultiplayerEnabled()))) {
            if (zzw.equal(Boolean.valueOf(game2.isTurnBasedMultiplayerEnabled()), Boolean.valueOf(game.isTurnBasedMultiplayerEnabled() && zzw.equal(Boolean.valueOf(game2.isMuted()), Boolean.valueOf(game.isMuted())) && zzw.equal(Boolean.valueOf(game2.zzmy()), Boolean.valueOf(game.zzmy())))) && zzw.equal(Boolean.valueOf(game2.areSnapshotsEnabled()), Boolean.valueOf(game.areSnapshotsEnabled())) && zzw.equal(game2.getThemeColor(), game.getThemeColor()) && zzw.equal(Boolean.valueOf(game2.hasGamepadSupport()), Boolean.valueOf(game.hasGamepadSupport()))) {
                return true;
            }
        }
        return false;
    }

    static String zzb(Game game) {
        return zzw.zzk(game).zza("ApplicationId", game.getApplicationId()).zza("DisplayName", game.getDisplayName()).zza("PrimaryCategory", game.getPrimaryCategory()).zza("SecondaryCategory", game.getSecondaryCategory()).zza("Description", game.getDescription()).zza("DeveloperName", game.getDeveloperName()).zza("IconImageUri", game.getIconImageUri()).zza("IconImageUrl", game.getIconImageUrl()).zza("HiResImageUri", game.getHiResImageUri()).zza("HiResImageUrl", game.getHiResImageUrl()).zza("FeaturedImageUri", game.getFeaturedImageUri()).zza("FeaturedImageUrl", game.getFeaturedImageUrl()).zza("PlayEnabledGame", Boolean.valueOf(game.zzmx())).zza("InstanceInstalled", Boolean.valueOf(game.zzmz())).zza("InstancePackageName", game.zzmA()).zza("AchievementTotalCount", Integer.valueOf(game.getAchievementTotalCount())).zza("LeaderboardCount", Integer.valueOf(game.getLeaderboardCount())).zza("RealTimeMultiplayerEnabled", Boolean.valueOf(game.isRealTimeMultiplayerEnabled())).zza("TurnBasedMultiplayerEnabled", Boolean.valueOf(game.isTurnBasedMultiplayerEnabled())).zza("AreSnapshotsEnabled", Boolean.valueOf(game.areSnapshotsEnabled())).zza("ThemeColor", game.getThemeColor()).zza("HasGamepadSupport", Boolean.valueOf(game.hasGamepadSupport())).toString();
    }

    @Override // com.google.android.gms.games.Game
    public boolean areSnapshotsEnabled() {
        return this.zzacs;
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
    public Game freeze() {
        return this;
    }

    @Override // com.google.android.gms.games.Game
    public int getAchievementTotalCount() {
        return this.zzacj;
    }

    @Override // com.google.android.gms.games.Game
    public String getApplicationId() {
        return this.zzIm;
    }

    @Override // com.google.android.gms.games.Game
    public String getDescription() {
        return this.zzZO;
    }

    @Override // com.google.android.gms.games.Game
    public void getDescription(CharArrayBuffer dataOut) {
        zzlw.zzb(this.zzZO, dataOut);
    }

    @Override // com.google.android.gms.games.Game
    public String getDeveloperName() {
        return this.zzacb;
    }

    @Override // com.google.android.gms.games.Game
    public void getDeveloperName(CharArrayBuffer dataOut) {
        zzlw.zzb(this.zzacb, dataOut);
    }

    @Override // com.google.android.gms.games.Game
    public String getDisplayName() {
        return this.zzSJ;
    }

    @Override // com.google.android.gms.games.Game
    public void getDisplayName(CharArrayBuffer dataOut) {
        zzlw.zzb(this.zzSJ, dataOut);
    }

    @Override // com.google.android.gms.games.Game
    public Uri getFeaturedImageUri() {
        return this.zzace;
    }

    @Override // com.google.android.gms.games.Game
    public String getFeaturedImageUrl() {
        return this.zzacp;
    }

    @Override // com.google.android.gms.games.Game
    public Uri getHiResImageUri() {
        return this.zzacd;
    }

    @Override // com.google.android.gms.games.Game
    public String getHiResImageUrl() {
        return this.zzaco;
    }

    @Override // com.google.android.gms.games.Game
    public Uri getIconImageUri() {
        return this.zzacc;
    }

    @Override // com.google.android.gms.games.Game
    public String getIconImageUrl() {
        return this.zzacn;
    }

    @Override // com.google.android.gms.games.Game
    public int getLeaderboardCount() {
        return this.zzack;
    }

    @Override // com.google.android.gms.games.Game
    public String getPrimaryCategory() {
        return this.zzabZ;
    }

    @Override // com.google.android.gms.games.Game
    public String getSecondaryCategory() {
        return this.zzaca;
    }

    @Override // com.google.android.gms.games.Game
    public String getThemeColor() {
        return this.zzact;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // com.google.android.gms.games.Game
    public boolean hasGamepadSupport() {
        return this.zzacu;
    }

    public int hashCode() {
        return zza(this);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.games.Game
    public boolean isMuted() {
        return this.zzacq;
    }

    @Override // com.google.android.gms.games.Game
    public boolean isRealTimeMultiplayerEnabled() {
        return this.zzacl;
    }

    @Override // com.google.android.gms.games.Game
    public boolean isTurnBasedMultiplayerEnabled() {
        return this.zzacm;
    }

    public String toString() {
        return zzb(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (!zziY()) {
            GameEntityCreator.zza(this, dest, flags);
            return;
        }
        dest.writeString(this.zzIm);
        dest.writeString(this.zzSJ);
        dest.writeString(this.zzabZ);
        dest.writeString(this.zzaca);
        dest.writeString(this.zzZO);
        dest.writeString(this.zzacb);
        dest.writeString(this.zzacc == null ? null : this.zzacc.toString());
        dest.writeString(this.zzacd == null ? null : this.zzacd.toString());
        dest.writeString(this.zzace != null ? this.zzace.toString() : null);
        dest.writeInt(this.zzacf ? 1 : 0);
        dest.writeInt(this.zzacg ? 1 : 0);
        dest.writeString(this.zzach);
        dest.writeInt(this.zzaci);
        dest.writeInt(this.zzacj);
        dest.writeInt(this.zzack);
    }

    @Override // com.google.android.gms.games.Game
    public String zzmA() {
        return this.zzach;
    }

    @Override // com.google.android.gms.games.Game
    public int zzmB() {
        return this.zzaci;
    }

    @Override // com.google.android.gms.games.Game
    public boolean zzmx() {
        return this.zzacf;
    }

    @Override // com.google.android.gms.games.Game
    public boolean zzmy() {
        return this.zzacr;
    }

    @Override // com.google.android.gms.games.Game
    public boolean zzmz() {
        return this.zzacg;
    }
}
