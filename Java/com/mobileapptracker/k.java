package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f821a;
    final /* synthetic */ MobileAppTracker b;

    k(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f821a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAndroidId(this.f821a);
    }
}
