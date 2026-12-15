package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bm implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f805a;
    final /* synthetic */ MobileAppTracker b;

    bm(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f805a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setUserName(this.f805a);
    }
}
