package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ double f820a;
    final /* synthetic */ MobileAppTracker b;

    j(MobileAppTracker mobileAppTracker, double d) {
        this.b = mobileAppTracker;
        this.f820a = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAltitude(Double.toString(this.f820a));
    }
}
