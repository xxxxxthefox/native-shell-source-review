package com.mobileapptracker;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
final class bg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f799a;
    final /* synthetic */ MobileAppTracker b;

    bg(MobileAppTracker mobileAppTracker, int i) {
        this.b = mobileAppTracker;
        this.f799a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(Integer.valueOf(this.f799a), (JSONArray) null, 0.0d, this.b.getCurrencyCode(), (String) null, (String) null, (String) null, false);
    }
}
