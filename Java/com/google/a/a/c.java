package com.google.a.a;

import android.support.v7.widget.ActivityChooserView;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.a.a.a f441a;
    private final boolean b;
    private final a c;
    private final int d;

    /* JADX INFO: compiled from: IMASDK */
    private interface a {
    }

    private c(a aVar) {
        this(aVar, false, com.google.a.a.a.m, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
    }

    private c(a aVar, boolean z, com.google.a.a.a aVar2, int i) {
        this.c = aVar;
        this.b = z;
        this.f441a = aVar2;
        this.d = i;
    }

    public static c a(char c) {
        return a(com.google.a.a.a.a(c));
    }

    public static c a(final com.google.a.a.a aVar) {
        b.a(aVar);
        return new c(new a() { // from class: com.google.a.a.c.1
        });
    }

    public c a() {
        return new c(this.c, true, this.f441a, this.d);
    }
}
