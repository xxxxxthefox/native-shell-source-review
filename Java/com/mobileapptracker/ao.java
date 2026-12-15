package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ao implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f780a;
    final /* synthetic */ MobileAppTracker b;

    ao(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f780a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setMacAddress(this.f780a);
    }
}
