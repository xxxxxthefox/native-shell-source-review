package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ay implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f790a;
    final /* synthetic */ MobileAppTracker b;

    ay(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f790a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubPublisher(this.f790a);
    }
}
