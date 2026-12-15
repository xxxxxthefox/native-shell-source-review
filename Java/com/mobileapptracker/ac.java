package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f768a;
    final /* synthetic */ MobileAppTracker b;

    ac(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f768a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventAttribute5(this.f768a);
    }
}
