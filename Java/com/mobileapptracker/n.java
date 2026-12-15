package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f824a;
    final /* synthetic */ MobileAppTracker b;

    n(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f824a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setDeviceId(this.f824a);
    }
}
