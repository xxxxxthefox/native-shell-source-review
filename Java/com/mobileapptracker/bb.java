package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f794a;
    final /* synthetic */ MobileAppTracker b;

    bb(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f794a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSub2(this.f794a);
    }
}
