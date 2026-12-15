package com.google.android.gms.games.multiplayer.realtime;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzg;

/* JADX INFO: loaded from: classes.dex */
public final class RoomBuffer extends zzg<Room> {
    public RoomBuffer(DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "external_match_id";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public Room zzj(int i, int i2) {
        return new RoomRef(this.zzMd, i, i2);
    }
}
