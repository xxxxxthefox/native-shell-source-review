package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzd;

/* JADX INFO: loaded from: classes.dex */
public final class MostRecentGameInfoRef extends zzd implements MostRecentGameInfo {
    private final PlayerColumnNames zzacW;

    public MostRecentGameInfoRef(DataHolder holder, int dataRow, PlayerColumnNames columnNames) {
        super(holder, dataRow);
        this.zzacW = columnNames;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.data.zzd
    public boolean equals(Object obj) {
        return MostRecentGameInfoEntity.zza(this, obj);
    }

    @Override // com.google.android.gms.common.data.zzd
    public int hashCode() {
        return MostRecentGameInfoEntity.zza(this);
    }

    public String toString() {
        return MostRecentGameInfoEntity.zzb(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ((MostRecentGameInfoEntity) freeze()).writeToParcel(dest, flags);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public String zzoF() {
        return getString(this.zzacW.zzaiH);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public String zzoG() {
        return getString(this.zzacW.zzaiI);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public long zzoH() {
        return getLong(this.zzacW.zzaiJ);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoI() {
        return zzbb(this.zzacW.zzaiK);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoJ() {
        return zzbb(this.zzacW.zzaiL);
    }

    @Override // com.google.android.gms.games.internal.player.MostRecentGameInfo
    public Uri zzoK() {
        return zzbb(this.zzacW.zzaiM);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzoL, reason: merged with bridge method [inline-methods] */
    public MostRecentGameInfo freeze() {
        return new MostRecentGameInfoEntity(this);
    }
}
