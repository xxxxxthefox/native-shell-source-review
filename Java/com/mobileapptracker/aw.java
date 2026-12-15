package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class aw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f788a;
    final /* synthetic */ MobileAppTracker b;

    aw(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f788a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPublisherSubCampaign(this.f788a);
    }
}
