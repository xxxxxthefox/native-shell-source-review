package com.amazon.device.iap.internal.b;

/* JADX INFO: compiled from: ReceiptParsingException.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f165a;
    private final String b;

    public a(String str, String str2, Throwable th) {
        super(th);
        this.f165a = str;
        this.b = str2;
    }

    public String a() {
        return this.f165a;
    }
}
