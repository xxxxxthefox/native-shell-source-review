package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class al implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ double f777a;
    final /* synthetic */ MobileAppTracker b;

    al(MobileAppTracker mobileAppTracker, double d) {
        this.b = mobileAppTracker;
        this.f777a = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setLatitude(Double.toString(this.f777a));
    }
}
