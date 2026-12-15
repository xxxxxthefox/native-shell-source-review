package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f771a;
    final /* synthetic */ MobileAppTracker b;

    af(MobileAppTracker mobileAppTracker, int i) {
        this.b = mobileAppTracker;
        this.f771a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setGender(Integer.toString(this.f771a));
    }
}
