package com.google.android.gms.games.quest;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzg;

/* JADX INFO: loaded from: classes.dex */
public final class QuestBuffer extends zzg<Quest> {
    public QuestBuffer(DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "external_quest_id";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public Quest zzj(int i, int i2) {
        return new QuestRef(this.zzMd, i, i2);
    }
}
