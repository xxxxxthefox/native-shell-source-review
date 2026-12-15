package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class az implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f791a;
    final /* synthetic */ MobileAppTracker b;

    az(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f791a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubSite(this.f791a);
    }
}
