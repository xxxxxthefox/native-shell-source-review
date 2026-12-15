package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f834a;
    final /* synthetic */ MobileAppTracker b;

    x(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f834a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventAttribute1(this.f834a);
    }
}
