package com.google.android.gms.games.internal.experience;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzd;
import com.google.android.gms.games.GameRef;

/* JADX INFO: loaded from: classes.dex */
public final class ExperienceEventRef extends zzd implements ExperienceEvent {
    private final GameRef zzahU;

    public ExperienceEventRef(DataHolder holder, int dataRow) {
        super(holder, dataRow);
        if (zzbc("external_game_id")) {
            this.zzahU = null;
        } else {
            this.zzahU = new GameRef(this.zzMd, this.zzNQ);
        }
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public String getIconImageUrl() {
        return getString("icon_url");
    }
}
