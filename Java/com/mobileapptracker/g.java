package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f817a;
    final /* synthetic */ MobileAppTracker b;

    g(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f817a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubPublisher(this.f817a);
    }
}
