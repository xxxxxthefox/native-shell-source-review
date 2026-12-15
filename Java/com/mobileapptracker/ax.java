package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ax implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f789a;
    final /* synthetic */ MobileAppTracker b;

    ax(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f789a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubKeyword(this.f789a);
    }
}
