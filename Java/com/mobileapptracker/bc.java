package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f795a;
    final /* synthetic */ MobileAppTracker b;

    bc(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f795a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSub3(this.f795a);
    }
}
