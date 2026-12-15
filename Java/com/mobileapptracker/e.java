package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f815a;
    final /* synthetic */ MobileAppTracker b;

    e(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f815a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubCampaign(this.f815a);
    }
}
