package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f828a;
    final /* synthetic */ MobileAppTracker b;

    r(MobileAppTracker mobileAppTracker, int i) {
        this.b = mobileAppTracker;
        this.f828a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventLevel(Integer.toString(this.f828a));
    }
}
