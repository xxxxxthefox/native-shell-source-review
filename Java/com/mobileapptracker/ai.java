package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ai implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f774a;
    final /* synthetic */ MobileAppTracker b;

    ai(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f774a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setInstallReferrer(this.f774a);
    }
}
