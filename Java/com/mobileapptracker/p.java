package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f826a;
    final /* synthetic */ MobileAppTracker b;

    p(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f826a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventContentType(this.f826a);
    }
}
