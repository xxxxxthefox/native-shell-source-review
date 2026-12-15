package com.google.android.gms.games.internal.game;

import android.os.Parcel;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.snapshot.SnapshotMetadata;
import com.google.android.gms.games.snapshot.SnapshotMetadataEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ExtendedGameEntity extends GamesDowngradeableSafeParcel implements ExtendedGame {
    public static final ExtendedGameEntityCreator CREATOR = new ExtendedGameEntityCreatorCompat();
    private final int zzFG;
    private final GameEntity zzahV;
    private final int zzahW;
    private final boolean zzahX;
    private final int zzahY;
    private final long zzahZ;
    private final long zzaia;
    private final String zzaib;
    private final long zzaic;
    private final String zzaid;
    private final ArrayList<GameBadgeEntity> zzaie;
    private final SnapshotMetadataEntity zzaif;

    static final class ExtendedGameEntityCreatorCompat extends ExtendedGameEntityCreator {
        ExtendedGameEntityCreatorCompat() {
        }

        @Override // com.google.android.gms.games.internal.game.ExtendedGameEntityCreator, android.os.Parcelable.Creator
        /* JADX INFO: renamed from: zzcZ, reason: merged with bridge method [inline-methods] */
        public ExtendedGameEntity createFromParcel(Parcel parcel) {
            if (ExtendedGameEntity.zzd(ExtendedGameEntity.zziX()) || ExtendedGameEntity.zzbf(ExtendedGameEntity.class.getCanonicalName())) {
                return super.createFromParcel(parcel);
            }
            GameEntity gameEntityCreateFromParcel = GameEntity.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            boolean z = parcel.readInt() == 1;
            int i2 = parcel.readInt();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            String string = parcel.readString();
            long j3 = parcel.readLong();
            String string2 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(GameBadgeEntity.CREATOR.createFromParcel(parcel));
            }
            return new ExtendedGameEntity(2, gameEntityCreateFromParcel, i, z, i2, j, j2, string, j3, string2, arrayList, null);
        }
    }

    ExtendedGameEntity(int versionCode, GameEntity game, int availability, boolean owned, int achievementUnlockedCount, long lastPlayedServerTimestamp, long priceMicros, String formattedPrice, long fullPriceMicros, String formattedFullPrice, ArrayList<GameBadgeEntity> badges, SnapshotMetadataEntity snapshot) {
        this.zzFG = versionCode;
        this.zzahV = game;
        this.zzahW = availability;
        this.zzahX = owned;
        this.zzahY = achievementUnlockedCount;
        this.zzahZ = lastPlayedServerTimestamp;
        this.zzaia = priceMicros;
        this.zzaib = formattedPrice;
        this.zzaic = fullPriceMicros;
        this.zzaid = formattedFullPrice;
        this.zzaie = badges;
        this.zzaif = snapshot;
    }

    public ExtendedGameEntity(ExtendedGame extendedGame) {
        this.zzFG = 2;
        Game game = extendedGame.getGame();
        this.zzahV = game == null ? null : new GameEntity(game);
        this.zzahW = extendedGame.zzoi();
        this.zzahX = extendedGame.zzoj();
        this.zzahY = extendedGame.zzok();
        this.zzahZ = extendedGame.zzol();
        this.zzaia = extendedGame.zzom();
        this.zzaib = extendedGame.zzon();
        this.zzaic = extendedGame.zzoo();
        this.zzaid = extendedGame.zzop();
        SnapshotMetadata snapshotMetadataZzoq = extendedGame.zzoq();
        this.zzaif = snapshotMetadataZzoq != null ? new SnapshotMetadataEntity(snapshotMetadataZzoq) : null;
        ArrayList<GameBadge> arrayListZzoh = extendedGame.zzoh();
        int size = arrayListZzoh.size();
        this.zzaie = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            this.zzaie.add((GameBadgeEntity) arrayListZzoh.get(i).freeze());
        }
    }

    static int zza(ExtendedGame extendedGame) {
        return zzw.hashCode(extendedGame.getGame(), Integer.valueOf(extendedGame.zzoi()), Boolean.valueOf(extendedGame.zzoj()), Integer.valueOf(extendedGame.zzok()), Long.valueOf(extendedGame.zzol()), Long.valueOf(extendedGame.zzom()), extendedGame.zzon(), Long.valueOf(extendedGame.zzoo()), extendedGame.zzop());
    }

    static boolean zza(ExtendedGame extendedGame, Object obj) {
        if (!(obj instanceof ExtendedGame)) {
            return false;
        }
        if (extendedGame == obj) {
            return true;
        }
        ExtendedGame extendedGame2 = (ExtendedGame) obj;
        return zzw.equal(extendedGame2.getGame(), extendedGame.getGame()) && zzw.equal(Integer.valueOf(extendedGame2.zzoi()), Integer.valueOf(extendedGame.zzoi())) && zzw.equal(Boolean.valueOf(extendedGame2.zzoj()), Boolean.valueOf(extendedGame.zzoj())) && zzw.equal(Integer.valueOf(extendedGame2.zzok()), Integer.valueOf(extendedGame.zzok())) && zzw.equal(Long.valueOf(extendedGame2.zzol()), Long.valueOf(extendedGame.zzol())) && zzw.equal(Long.valueOf(extendedGame2.zzom()), Long.valueOf(extendedGame.zzom())) && zzw.equal(extendedGame2.zzon(), extendedGame.zzon()) && zzw.equal(Long.valueOf(extendedGame2.zzoo()), Long.valueOf(extendedGame.zzoo())) && zzw.equal(extendedGame2.zzop(), extendedGame.zzop());
    }

    static String zzb(ExtendedGame extendedGame) {
        return zzw.zzk(extendedGame).zza("Game", extendedGame.getGame()).zza("Availability", Integer.valueOf(extendedGame.zzoi())).zza("Owned", Boolean.valueOf(extendedGame.zzoj())).zza("AchievementUnlockedCount", Integer.valueOf(extendedGame.zzok())).zza("LastPlayedServerTimestamp", Long.valueOf(extendedGame.zzol())).zza("PriceMicros", Long.valueOf(extendedGame.zzom())).zza("FormattedPrice", extendedGame.zzon()).zza("FullPriceMicros", Long.valueOf(extendedGame.zzoo())).zza("FormattedFullPrice", extendedGame.zzop()).zza("Snapshot", extendedGame.zzoq()).toString();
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
    public void writeToParcel(Parcel dest, int flags) {
        if (!zziY()) {
            ExtendedGameEntityCreator.zza(this, dest, flags);
            return;
        }
        this.zzahV.writeToParcel(dest, flags);
        dest.writeInt(this.zzahW);
        dest.writeInt(this.zzahX ? 1 : 0);
        dest.writeInt(this.zzahY);
        dest.writeLong(this.zzahZ);
        dest.writeLong(this.zzaia);
        dest.writeString(this.zzaib);
        dest.writeLong(this.zzaic);
        dest.writeString(this.zzaid);
        int size = this.zzaie.size();
        dest.writeInt(size);
        for (int i = 0; i < size; i++) {
            this.zzaie.get(i).writeToParcel(dest, flags);
        }
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public ArrayList<GameBadge> zzoh() {
        return new ArrayList<>(this.zzaie);
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public int zzoi() {
        return this.zzahW;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public boolean zzoj() {
        return this.zzahX;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public int zzok() {
        return this.zzahY;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public long zzol() {
        return this.zzahZ;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public long zzom() {
        return this.zzaia;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public String zzon() {
        return this.zzaib;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public long zzoo() {
        return this.zzaic;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public String zzop() {
        return this.zzaid;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    public SnapshotMetadata zzoq() {
        return this.zzaif;
    }

    @Override // com.google.android.gms.games.internal.game.ExtendedGame
    /* JADX INFO: renamed from: zzor, reason: merged with bridge method [inline-methods] */
    public GameEntity getGame() {
        return this.zzahV;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzos, reason: merged with bridge method [inline-methods] */
    public ExtendedGame freeze() {
        return this;
    }
}
