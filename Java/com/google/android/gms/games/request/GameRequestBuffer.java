package com.google.android.gms.games.request;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzg;

/* JADX INFO: loaded from: classes.dex */
public final class GameRequestBuffer extends zzg<GameRequest> {
    public GameRequestBuffer(DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "external_request_id";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public GameRequest zzj(int i, int i2) {
        return new GameRequestRef(this.zzMd, i, i2);
    }
}
