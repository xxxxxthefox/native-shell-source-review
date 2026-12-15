package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f802a;
    final /* synthetic */ MobileAppTracker b;

    bj(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f802a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setTwitterUserId(this.f802a);
    }
}
