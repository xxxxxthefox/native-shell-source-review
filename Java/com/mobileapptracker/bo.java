package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bo implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f807a;
    final /* synthetic */ MobileAppTracker b;

    bo(MobileAppTracker mobileAppTracker, boolean z) {
        this.b = mobileAppTracker;
        this.f807a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f807a) {
            this.b.params.setAllowDuplicates(Integer.toString(1));
        } else {
            this.b.params.setAllowDuplicates(Integer.toString(0));
        }
    }
}
