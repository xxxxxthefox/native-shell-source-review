package com.google.ads.interactivemedia.v3.b;

import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class a implements AdDisplayContainer {
    private static int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VideoAdPlayer f535a;
    private ViewGroup b;
    private Collection<CompanionAdSlot> c = Collections.emptyList();
    private Map<String, CompanionAdSlot> d = null;

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public VideoAdPlayer getPlayer() {
        return this.f535a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public void setPlayer(VideoAdPlayer player) {
        this.f535a = player;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public ViewGroup getAdContainer() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public void setAdContainer(ViewGroup container) {
        this.b = container;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public Collection<CompanionAdSlot> getCompanionSlots() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdDisplayContainer
    public void setCompanionSlots(Collection<CompanionAdSlot> companionSlots) {
        this.c = companionSlots;
    }

    public Map<String, CompanionAdSlot> a() {
        if (this.d == null) {
            this.d = new HashMap();
            for (CompanionAdSlot companionAdSlot : this.c) {
                Map<String, CompanionAdSlot> map = this.d;
                int i = e;
                e = i + 1;
                map.put(new StringBuilder(20).append("compSlot_").append(i).toString(), companionAdSlot);
            }
        }
        return this.d;
    }
}
