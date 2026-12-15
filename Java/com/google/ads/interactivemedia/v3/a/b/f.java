package com.google.ads.interactivemedia.v3.a.b;

import java.math.BigDecimal;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f497a;

    public f(String str) {
        this.f497a = str;
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            return Integer.parseInt(this.f497a);
        } catch (NumberFormatException e) {
            try {
                return (int) Long.parseLong(this.f497a);
            } catch (NumberFormatException e2) {
                return new BigDecimal(this.f497a).intValue();
            }
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f497a);
        } catch (NumberFormatException e) {
            return new BigDecimal(this.f497a).longValue();
        }
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f497a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f497a);
    }

    public String toString() {
        return this.f497a;
    }
}
