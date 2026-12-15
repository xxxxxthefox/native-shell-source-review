package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class au implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f786a;
    final /* synthetic */ MobileAppTracker b;

    au(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f786a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubAdgroup(this.f786a);
    }
}
