package com.google.ads.interactivemedia.v3.a;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class w<T> {
    public abstract void a(com.google.ads.interactivemedia.v3.a.d.c cVar, T t) throws IOException;

    public abstract T b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException;

    public final l a(T t) {
        try {
            com.google.ads.interactivemedia.v3.a.b.a.e eVar = new com.google.ads.interactivemedia.v3.a.b.a.e();
            a(eVar, t);
            return eVar.a();
        } catch (IOException e) {
            throw new m(e);
        }
    }
}
