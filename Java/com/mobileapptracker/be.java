package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class be implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f797a;
    final /* synthetic */ MobileAppTracker b;

    be(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f797a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSub5(this.f797a);
    }
}
