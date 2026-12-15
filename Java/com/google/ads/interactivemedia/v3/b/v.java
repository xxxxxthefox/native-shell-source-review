package com.google.ads.interactivemedia.v3.b;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f581a;
    private final s.a b;

    v(long j, s.a aVar) {
        this.f581a = j;
        this.b = aVar;
    }

    public long a() {
        return this.f581a;
    }

    public s.a b() {
        return this.b;
    }

    public int hashCode() {
        return (((int) this.f581a) * 31) + this.b.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            v vVar = (v) obj;
            return this.f581a == vVar.f581a && this.b == vVar.b;
        }
        return false;
    }

    public String toString() {
        long j = this.f581a;
        String strValueOf = String.valueOf(String.valueOf(this.b));
        return new StringBuilder(strValueOf.length() + 68).append("NativeBridgeConfig [adTimeUpdateMs=").append(j).append(", adUiStyle=").append(strValueOf).append("]").toString();
    }
}
