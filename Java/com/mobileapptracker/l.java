package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f822a;
    final /* synthetic */ MobileAppTracker b;

    l(MobileAppTracker mobileAppTracker, boolean z) {
        this.b = mobileAppTracker;
        this.f822a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f822a) {
            this.b.params.setAppAdTrackingEnabled(Integer.toString(1));
        } else {
            this.b.params.setAppAdTrackingEnabled(Integer.toString(0));
        }
    }
}
