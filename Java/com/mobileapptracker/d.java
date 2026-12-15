package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f814a;
    final /* synthetic */ String b;

    d(String str, String str2) {
        this.f814a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MobileAppTracker.g.initAll(this.f814a, this.b);
    }
}
