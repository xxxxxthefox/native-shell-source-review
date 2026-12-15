package com.mobileapptracker;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Date f832a;
    final /* synthetic */ MobileAppTracker b;

    v(MobileAppTracker mobileAppTracker, Date date) {
        this.b = mobileAppTracker;
        this.f832a = date;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.params.setEventDate1(Long.toString(this.f832a.getTime() / 1000));
    }
}
