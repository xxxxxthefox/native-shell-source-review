package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public enum in {
    GET("GET", 0),
    PUT("PUT", 1),
    POST("POST", 2);

    String d;
    int e;

    in(String str, int i) {
        this.d = str;
        this.e = i;
    }

    public static in a(int i) {
        switch (i) {
            case 0:
                return GET;
            case 1:
                return PUT;
            case 2:
                return POST;
            default:
                return null;
        }
    }

    public int a() {
        return this.e;
    }
}
