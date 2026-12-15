package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ba implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f793a;
    final /* synthetic */ MobileAppTracker b;

    ba(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f793a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSub1(this.f793a);
    }
}
