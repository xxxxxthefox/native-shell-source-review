package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f819a;
    final /* synthetic */ MobileAppTracker b;

    i(MobileAppTracker mobileAppTracker, int i) {
        this.b = mobileAppTracker;
        this.f819a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setAge(Integer.toString(this.f819a));
    }
}
