package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class br implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f810a;
    final /* synthetic */ MobileAppTracker b;

    br(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f810a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubAd(this.f810a);
    }
}
