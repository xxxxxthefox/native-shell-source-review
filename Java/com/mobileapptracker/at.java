package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class at implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f785a;
    final /* synthetic */ MobileAppTracker b;

    at(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f785a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubAd(this.f785a);
    }
}
