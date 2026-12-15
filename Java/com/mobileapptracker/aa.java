package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f766a;
    final /* synthetic */ MobileAppTracker b;

    aa(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f766a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventAttribute3(this.f766a);
    }
}
