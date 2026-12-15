package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f769a;
    final /* synthetic */ MobileAppTracker b;

    ad(MobileAppTracker mobileAppTracker, boolean z) {
        this.b = mobileAppTracker;
        this.f769a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f769a) {
            this.b.params.setExistingUser(Integer.toString(1));
        } else {
            this.b.params.setExistingUser(Integer.toString(0));
        }
    }
}
