package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f767a;
    final /* synthetic */ MobileAppTracker b;

    ab(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f767a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventAttribute4(this.f767a);
    }
}
