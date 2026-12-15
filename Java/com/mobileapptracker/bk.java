package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f803a;
    final /* synthetic */ MobileAppTracker b;

    bk(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f803a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setUserEmail(this.f803a);
    }
}
