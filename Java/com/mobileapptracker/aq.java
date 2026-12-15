package com.mobileapptracker;

/* JADX INFO: loaded from: classes.dex */
final class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f782a;
    final /* synthetic */ MobileAppTracker b;

    aq(MobileAppTracker mobileAppTracker, String str) {
        this.b = mobileAppTracker;
        this.f782a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f782a == null || this.f782a.equals("")) {
            this.b.params.setPackageName(this.b.mContext.getPackageName());
        } else {
            this.b.params.setPackageName(this.f782a);
        }
    }
}
