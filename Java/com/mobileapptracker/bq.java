package com.mobileapptracker;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
final class bq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f809a;
    final /* synthetic */ JSONArray b;
    final /* synthetic */ double c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ MobileAppTracker h;

    bq(MobileAppTracker mobileAppTracker, int i, JSONArray jSONArray, double d, String str, String str2, String str3, String str4) {
        this.h = mobileAppTracker;
        this.f809a = i;
        this.b = jSONArray;
        this.c = d;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.a(Integer.valueOf(this.f809a), this.b, this.c, this.d, this.e, this.f, this.g, false);
    }
}
