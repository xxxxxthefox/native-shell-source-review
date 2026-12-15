package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f823a;
    final /* synthetic */ MobileAppTracker b;

    m(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f823a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f823a == null || this.f823a.equals("")) {
            this.b.params.setCurrencyCode("USD");
        } else {
            this.b.params.setCurrencyCode(this.f823a);
        }
    }
}
