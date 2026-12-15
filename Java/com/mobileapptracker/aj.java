package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class aj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f775a;
    final /* synthetic */ MobileAppTracker b;

    aj(MobileAppTracker mobileAppTracker, boolean z) {
        this.b = mobileAppTracker;
        this.f775a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f775a) {
            this.b.params.setIsPayingUser(Integer.toString(1));
        } else {
            this.b.params.setIsPayingUser(Integer.toString(0));
        }
    }
}
