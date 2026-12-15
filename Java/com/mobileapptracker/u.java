package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f831a;
    final /* synthetic */ MobileAppTracker b;

    u(MobileAppTracker mobileAppTracker, float f) {
        this.b = mobileAppTracker;
        this.f831a = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventRating(Float.toString(this.f831a));
    }
}
