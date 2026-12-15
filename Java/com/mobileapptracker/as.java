package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class as implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f784a;
    final /* synthetic */ MobileAppTracker b;

    as(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f784a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherReferenceId(this.f784a);
    }
}
