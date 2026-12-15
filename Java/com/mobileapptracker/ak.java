package com.mobileapptracker;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
final class ak implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f776a;
    final /* synthetic */ MobileAppTracker b;

    ak(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f776a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(this.f776a, (JSONArray) null, 0.0d, this.b.getCurrencyCode(), (String) null, (String) null, (String) null, false);
    }
}
