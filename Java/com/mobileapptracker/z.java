package com.mobileapptracker;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MobileAppTracker f836a;

    z(MobileAppTracker mobileAppTracker) {
        this.f836a = mobileAppTracker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f836a.a("session", (JSONArray) null, 0.0d, this.f836a.getCurrencyCode(), this.f836a.getRefId(), (String) null, (String) null, false);
    }
}
