package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f770a;
    final /* synthetic */ MobileAppTracker b;

    ae(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f770a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setFacebookUserId(this.f770a);
    }
}
