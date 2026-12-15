package com.mobileapptracker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
final class bf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f798a;
    final /* synthetic */ MobileAppTracker b;

    bf(MobileAppTracker mobileAppTracker, Activity activity) {
        this.b = mobileAppTracker;
        this.f798a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri data;
        this.b.params.setReferralSource(this.f798a.getCallingPackage());
        Intent intent = this.f798a.getIntent();
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        this.b.params.setReferralUrl(data.toString());
    }
}
