package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f835a;
    final /* synthetic */ MobileAppTracker b;

    y(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f835a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventAttribute2(this.f835a);
    }
}
