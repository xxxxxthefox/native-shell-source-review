package com.google.android.gms.games.appcontent;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzg;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AppContentSectionBuffer extends zzg<AppContentSection> {
    private final ArrayList<DataHolder> zzadC;

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer, com.google.android.gms.common.api.Releasable
    public void release() {
        super.release();
        int size = this.zzadC.size();
        for (int i = 1; i < size; i++) {
            DataHolder dataHolder = this.zzadC.get(i);
            if (dataHolder != null) {
                dataHolder.close();
            }
        }
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "section_id";
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziD() {
        return "card_id";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public AppContentSection zzj(int i, int i2) {
        return new AppContentSectionRef(this.zzadC, i, i2);
    }
}
