package com.mobileapptracker;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
final class av implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f787a;
    final /* synthetic */ JSONArray b;
    final /* synthetic */ double c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ MobileAppTracker h;

    av(MobileAppTracker mobileAppTracker, String str, JSONArray jSONArray, double d, String str2, String str3, String str4, String str5) {
        this.h = mobileAppTracker;
        this.f787a = str;
        this.b = jSONArray;
        this.c = d;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.a(this.f787a, this.b, this.c, this.d, this.e, this.f, this.g, false);
    }
}
