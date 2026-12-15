package com.jirbo.adcolony;

/* JADX INFO: loaded from: classes.dex */
public class AdColonyV4VCReward {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f664a;
    String b;
    int c;

    AdColonyV4VCReward(boolean success, String name, int amount) {
        this.f664a = success;
        this.b = name;
        this.c = amount;
    }

    public boolean success() {
        return this.f664a;
    }

    public String name() {
        return this.b;
    }

    public int amount() {
        return this.c;
    }

    public String toString() {
        return this.f664a ? this.b + ":" + this.c : "no reward";
    }
}
