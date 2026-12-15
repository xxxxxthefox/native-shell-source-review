package com.google.ads.interactivemedia.v3.a;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class o extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b.g<String, l> f526a = new com.google.ads.interactivemedia.v3.a.b.g<>();

    public void a(String str, l lVar) {
        if (lVar == null) {
            lVar = n.f525a;
        }
        this.f526a.put(str, lVar);
    }

    public Set<Map.Entry<String, l>> o() {
        return this.f526a.entrySet();
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof o) && ((o) o).f526a.equals(this.f526a));
    }

    public int hashCode() {
        return this.f526a.hashCode();
    }
}
