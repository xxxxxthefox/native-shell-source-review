package com.mobileapptracker;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Date f833a;
    final /* synthetic */ MobileAppTracker b;

    w(MobileAppTracker mobileAppTracker, Date date) {
        this.b = mobileAppTracker;
        this.f833a = date;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventDate2(Long.toString(this.f833a.getTime() / 1000));
    }
}
