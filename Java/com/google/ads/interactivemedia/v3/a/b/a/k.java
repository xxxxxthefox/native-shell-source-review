package com.google.ads.interactivemedia.v3.a.b.a;

import com.google.ads.interactivemedia.v3.a.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class k<T> extends w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.f f467a;
    private final w<T> b;
    private final Type c;

    k(com.google.ads.interactivemedia.v3.a.f fVar, w<T> wVar, Type type) {
        this.f467a = fVar;
        this.b = wVar;
        this.c = type;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public T b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
        return this.b.b(aVar);
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, T t) throws IOException {
        w<T> wVarA = this.b;
        Type typeA = a(this.c, t);
        if (typeA != this.c) {
            wVarA = this.f467a.a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.a(typeA));
            if ((wVarA instanceof h.a) && !(this.b instanceof h.a)) {
                wVarA = this.b;
            }
        }
        wVarA.a(cVar, t);
    }

    private Type a(Type type, Object obj) {
        if (obj == null) {
            return type;
        }
        if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
            return obj.getClass();
        }
        return type;
    }
}
