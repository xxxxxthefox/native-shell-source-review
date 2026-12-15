package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f800a;
    final /* synthetic */ MobileAppTracker b;

    bh(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f800a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setSiteId(this.f800a);
    }
}
