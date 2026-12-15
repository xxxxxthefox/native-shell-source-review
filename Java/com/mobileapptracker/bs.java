package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bs implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f811a;
    final /* synthetic */ MobileAppTracker b;

    bs(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f811a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubAdgroup(this.f811a);
    }
}
