package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f772a;
    final /* synthetic */ int b;
    final /* synthetic */ MobileAppTracker c;

    ag(MobileAppTracker mobileAppTracker, String str, int i) {
        this.c = mobileAppTracker;
        this.f772a = str;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.params.setGoogleAdvertisingId(this.f772a);
        this.c.params.setGoogleAdTrackingLimited(Integer.toString(this.b));
    }
}
