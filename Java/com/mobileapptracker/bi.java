package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class bi implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f801a;
    final /* synthetic */ MobileAppTracker b;

    bi(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f801a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setTRUSTeId(this.f801a);
    }
}
