package com.amazon.device.iap.internal.b;

/* JADX INFO: compiled from: ReceiptVerificationException.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f173a;
    private final String b;
    private final String c;

    public d(String str, String str2, String str3) {
        this.f173a = str;
        this.b = str2;
        this.c = str3;
    }

    public String a() {
        return this.f173a;
    }
}
