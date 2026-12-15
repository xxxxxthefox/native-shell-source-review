package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f804a;
    final /* synthetic */ MobileAppTracker b;

    bl(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f804a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setUserId(this.f804a);
    }
}
