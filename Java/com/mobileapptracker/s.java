package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f829a;
    final /* synthetic */ MobileAppTracker b;

    s(MobileAppTracker mobileAppTracker, int i) {
        this.b = mobileAppTracker;
        this.f829a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventQuantity(Integer.toString(this.f829a));
    }
}
