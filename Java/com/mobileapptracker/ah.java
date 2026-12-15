package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ah implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f773a;
    final /* synthetic */ MobileAppTracker b;

    ah(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f773a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setGoogleUserId(this.f773a);
    }
}
