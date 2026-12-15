package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ar implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f783a;
    final /* synthetic */ MobileAppTracker b;

    ar(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f783a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherId(this.f783a);
    }
}
