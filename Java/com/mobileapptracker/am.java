package com.mobileapptracker;

import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
final class am implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Location f778a;
    final /* synthetic */ MobileAppTracker b;

    am(MobileAppTracker mobileAppTracker, Location location) {
        this.b = mobileAppTracker;
        this.f778a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setLocation(this.f778a);
    }
}
