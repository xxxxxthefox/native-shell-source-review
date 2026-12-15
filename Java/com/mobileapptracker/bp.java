package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f808a;
    final /* synthetic */ MobileAppTracker b;

    bp(MobileAppTracker mobileAppTracker, boolean z) {
        this.b = mobileAppTracker;
        this.f808a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.d = this.f808a;
    }
}
