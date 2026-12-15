package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f818a;
    final /* synthetic */ MobileAppTracker b;

    h(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f818a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubSite(this.f818a);
    }
}
