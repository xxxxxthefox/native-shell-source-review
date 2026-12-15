package com.google.android.gms.games.internal.game;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzg;

/* JADX INFO: loaded from: classes.dex */
public final class ExtendedGameBuffer extends zzg<ExtendedGame> {
    public ExtendedGameBuffer(DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "external_game_id";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public ExtendedGame zzj(int i, int i2) {
        return new ExtendedGameRef(this.zzMd, i, i2);
    }
}
