package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bn implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f806a;
    final /* synthetic */ MobileAppTracker b;

    bn(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f806a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setPluginName(this.f806a);
    }
}
