package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f816a;
    final /* synthetic */ MobileAppTracker b;

    f(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f816a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAdvertiserSubKeyword(this.f816a);
    }
}
