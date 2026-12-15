package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ap implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f781a;
    final /* synthetic */ MobileAppTracker b;

    ap(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f781a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setOfferId(this.f781a);
    }
}
