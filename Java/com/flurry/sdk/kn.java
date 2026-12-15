package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class kn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f372a;
    private boolean b;
    private int c;
    private String d;
    private String e;
    private int f;

    protected kn() {
    }

    public long p() {
        return this.f372a;
    }

    public boolean q() {
        return this.b;
    }

    public int r() {
        return this.c;
    }

    public String s() {
        return this.d;
    }

    public int d() {
        return this.f;
    }

    public String t() {
        return this.e;
    }

    public void a(long j) {
        this.f372a = j;
    }

    public void b(boolean z) {
        this.b = z;
    }

    public void b(int i) {
        this.c = i;
    }

    public void a_() {
        this.c++;
    }

    public void a(String str) {
        this.d = str;
        this.e = str;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public void c(int i) {
        this.f = i;
    }
}
