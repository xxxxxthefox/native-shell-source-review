package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f796a;
    final /* synthetic */ MobileAppTracker b;

    bd(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f796a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSub4(this.f796a);
    }
}
