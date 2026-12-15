package com.google.ads.interactivemedia.v3.a;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class v<T> extends w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s<T> f529a;
    private final k<T> b;
    private final f c;
    private final com.google.ads.interactivemedia.v3.a.c.a<T> d;
    private final x e;
    private w<T> f;

    private v(s<T> sVar, k<T> kVar, f fVar, com.google.ads.interactivemedia.v3.a.c.a<T> aVar, x xVar) {
        this.f529a = sVar;
        this.b = kVar;
        this.c = fVar;
        this.d = aVar;
        this.e = xVar;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public T b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
        if (this.b == null) {
            return a().b(aVar);
        }
        l lVarA = com.google.ads.interactivemedia.v3.a.b.j.a(aVar);
        if (lVarA.j()) {
            return null;
        }
        try {
            return this.b.b(lVarA, this.d.b(), this.c.f516a);
        } catch (p e) {
            throw e;
        } catch (Exception e2) {
            throw new p(e2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, T t) throws IOException {
        if (this.f529a == null) {
            a().a(cVar, t);
        } else if (t == null) {
            cVar.f();
        } else {
            com.google.ads.interactivemedia.v3.a.b.j.a(this.f529a.a(t, this.d.b(), this.c.b), cVar);
        }
    }

    private w<T> a() {
        w<T> wVar = this.f;
        if (wVar != null) {
            return wVar;
        }
        w<T> wVarA = this.c.a(this.e, this.d);
        this.f = wVarA;
        return wVarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x a(com.google.ads.interactivemedia.v3.a.c.a<?> aVar, Object obj) {
        return new a(obj, aVar, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x b(com.google.ads.interactivemedia.v3.a.c.a<?> aVar, Object obj) {
        return new a(obj, aVar, aVar.b() == aVar.a(), null);
    }

    /* JADX INFO: compiled from: IMASDK */
    private static class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.ads.interactivemedia.v3.a.c.a<?> f530a;
        private final boolean b;
        private final Class<?> c;
        private final s<?> d;
        private final k<?> e;

        private a(Object obj, com.google.ads.interactivemedia.v3.a.c.a<?> aVar, boolean z, Class<?> cls) {
            this.d = obj instanceof s ? (s) obj : null;
            this.e = obj instanceof k ? (k) obj : null;
            com.google.ads.interactivemedia.v3.a.b.a.a((this.d == null && this.e == null) ? false : true);
            this.f530a = aVar;
            this.b = z;
            this.c = cls;
        }

        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(f fVar, com.google.ads.interactivemedia.v3.a.c.a<T> aVar) {
            boolean zIsAssignableFrom;
            if (this.f530a != null) {
                zIsAssignableFrom = this.f530a.equals(aVar) || (this.b && this.f530a.b() == aVar.a());
            } else {
                zIsAssignableFrom = this.c.isAssignableFrom(aVar.a());
            }
            if (zIsAssignableFrom) {
                return new v(this.d, this.e, fVar, aVar, this);
            }
            return null;
        }
    }
}
