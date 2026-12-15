package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class an implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ double f779a;
    final /* synthetic */ MobileAppTracker b;

    an(MobileAppTracker mobileAppTracker, double d) {
        this.b = mobileAppTracker;
        this.f779a = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setLongitude(Double.toString(this.f779a));
    }
}
