package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f830a;
    final /* synthetic */ MobileAppTracker b;

    t(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f830a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventSearchString(this.f830a);
    }
}
