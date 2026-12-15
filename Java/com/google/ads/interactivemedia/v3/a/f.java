package com.google.ads.interactivemedia.v3.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f516a;
    final r b;
    private final ThreadLocal<Map<com.google.ads.interactivemedia.v3.a.c.a<?>, a<?>>> c;
    private final Map<com.google.ads.interactivemedia.v3.a.c.a<?>, w<?>> d;
    private final List<x> e;
    private final com.google.ads.interactivemedia.v3.a.b.c f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;

    public f() {
        this(com.google.ads.interactivemedia.v3.a.b.d.f494a, d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, u.DEFAULT, Collections.emptyList());
    }

    f(com.google.ads.interactivemedia.v3.a.b.d dVar, e eVar, Map<Type, h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, u uVar, List<x> list) {
        this.c = new ThreadLocal<>();
        this.d = Collections.synchronizedMap(new HashMap());
        this.f516a = new j() { // from class: com.google.ads.interactivemedia.v3.a.f.1
        };
        this.b = new r() { // from class: com.google.ads.interactivemedia.v3.a.f.2
        };
        this.f = new com.google.ads.interactivemedia.v3.a.b.c(map);
        this.g = z;
        this.i = z3;
        this.h = z4;
        this.j = z5;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.Q);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.g.f460a);
        arrayList.add(dVar);
        arrayList.addAll(list);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.x);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.m);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.g);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.i);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.k);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.a(Long.TYPE, Long.class, a(uVar)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.a(Double.TYPE, Double.class, a(z6)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.a(Float.TYPE, Float.class, b(z6)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.r);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.t);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.z);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.B);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.a(BigDecimal.class, com.google.ads.interactivemedia.v3.a.b.a.l.v));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.a(BigInteger.class, com.google.ads.interactivemedia.v3.a.b.a.l.w));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.D);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.F);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.J);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.O);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.H);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.d);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.c.f455a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.M);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.j.f466a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.i.f465a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.K);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.a.f452a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.R);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b.a.l.b);
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b.a.b(this.f));
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b.a.f(this.f, z2));
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b.a.h(this.f, eVar, dVar));
        this.e = Collections.unmodifiableList(arrayList);
    }

    private w<Number> a(boolean z) {
        return z ? com.google.ads.interactivemedia.v3.a.b.a.l.p : new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.3
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
                if (aVar.f() != com.google.ads.interactivemedia.v3.a.d.b.NULL) {
                    return Double.valueOf(aVar.k());
                }
                aVar.j();
                return null;
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                    return;
                }
                f.this.a(number.doubleValue());
                cVar.a(number);
            }
        };
    }

    private w<Number> b(boolean z) {
        return z ? com.google.ads.interactivemedia.v3.a.b.a.l.o : new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.4
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
                if (aVar.f() != com.google.ads.interactivemedia.v3.a.d.b.NULL) {
                    return Float.valueOf((float) aVar.k());
                }
                aVar.j();
                return null;
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                    return;
                }
                f.this.a(number.floatValue());
                cVar.a(number);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private w<Number> a(u uVar) {
        return uVar == u.DEFAULT ? com.google.ads.interactivemedia.v3.a.b.a.l.n : new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.5
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Number b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
                if (aVar.f() != com.google.ads.interactivemedia.v3.a.d.b.NULL) {
                    return Long.valueOf(aVar.l());
                }
                aVar.j();
                return null;
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                } else {
                    cVar.b(number.toString());
                }
            }
        };
    }

    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.c.a<T> aVar) {
        Map map;
        w<T> wVarA = (w) this.d.get(aVar);
        if (wVarA == null) {
            Map<com.google.ads.interactivemedia.v3.a.c.a<?>, a<?>> map2 = this.c.get();
            boolean z = false;
            if (map2 == null) {
                HashMap map3 = new HashMap();
                this.c.set(map3);
                map = map3;
                z = true;
            } else {
                map = map2;
            }
            wVarA = (a) map.get(aVar);
            if (wVarA == null) {
                try {
                    a aVar2 = new a();
                    map.put(aVar, aVar2);
                    Iterator<x> it = this.e.iterator();
                    while (it.hasNext()) {
                        wVarA = it.next().a(this, aVar);
                        if (wVarA != null) {
                            aVar2.a((w) wVarA);
                            this.d.put(aVar, wVarA);
                            map.remove(aVar);
                            if (z) {
                                this.c.remove();
                            }
                        }
                    }
                    throw new IllegalArgumentException("GSON cannot handle " + aVar);
                } catch (Throwable th) {
                    map.remove(aVar);
                    if (z) {
                        this.c.remove();
                    }
                    throw th;
                }
            }
        }
        return wVarA;
    }

    public <T> w<T> a(x xVar, com.google.ads.interactivemedia.v3.a.c.a<T> aVar) {
        boolean z = false;
        for (x xVar2 : this.e) {
            if (!z) {
                if (xVar2 == xVar) {
                    z = true;
                }
            } else {
                w<T> wVarA = xVar2.a(this, aVar);
                if (wVarA != null) {
                    return wVarA;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public <T> w<T> a(Class<T> cls) {
        return a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.b(cls));
    }

    public String a(Object obj) {
        return obj == null ? a((l) n.f525a) : a(obj, obj.getClass());
    }

    public String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void a(Object obj, Type type, Appendable appendable) throws m {
        try {
            a(obj, type, a(com.google.ads.interactivemedia.v3.a.b.j.a(appendable)));
        } catch (IOException e) {
            throw new m(e);
        }
    }

    public void a(Object obj, Type type, com.google.ads.interactivemedia.v3.a.d.c cVar) throws m {
        w wVarA = a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.a(type));
        boolean zG = cVar.g();
        cVar.b(true);
        boolean zH = cVar.h();
        cVar.c(this.h);
        boolean zI = cVar.i();
        cVar.d(this.g);
        try {
            try {
                wVarA.a(cVar, obj);
                cVar.b(zG);
                cVar.c(zH);
                cVar.d(zI);
            } catch (IOException e) {
                throw new m(e);
            }
        } catch (Throwable th) {
            cVar.b(zG);
            cVar.c(zH);
            cVar.d(zI);
            throw th;
        }
    }

    public String a(l lVar) {
        StringWriter stringWriter = new StringWriter();
        a(lVar, stringWriter);
        return stringWriter.toString();
    }

    public void a(l lVar, Appendable appendable) throws m {
        try {
            a(lVar, a(com.google.ads.interactivemedia.v3.a.b.j.a(appendable)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private com.google.ads.interactivemedia.v3.a.d.c a(Writer writer) throws IOException {
        if (this.i) {
            writer.write(")]}'\n");
        }
        com.google.ads.interactivemedia.v3.a.d.c cVar = new com.google.ads.interactivemedia.v3.a.d.c(writer);
        if (this.j) {
            cVar.c("  ");
        }
        cVar.d(this.g);
        return cVar;
    }

    public void a(l lVar, com.google.ads.interactivemedia.v3.a.d.c cVar) throws m {
        boolean zG = cVar.g();
        cVar.b(true);
        boolean zH = cVar.h();
        cVar.c(this.h);
        boolean zI = cVar.i();
        cVar.d(this.g);
        try {
            try {
                com.google.ads.interactivemedia.v3.a.b.j.a(lVar, cVar);
                cVar.b(zG);
                cVar.c(zH);
                cVar.d(zI);
            } catch (IOException e) {
                throw new m(e);
            }
        } catch (Throwable th) {
            cVar.b(zG);
            cVar.c(zH);
            cVar.d(zI);
            throw th;
        }
    }

    public <T> T a(String str, Class<T> cls) throws t {
        return (T) com.google.ads.interactivemedia.v3.a.b.i.a((Class) cls).cast(a(str, (Type) cls));
    }

    public <T> T a(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Type type) throws m, t {
        com.google.ads.interactivemedia.v3.a.d.a aVar = new com.google.ads.interactivemedia.v3.a.d.a(reader);
        T t = (T) a(aVar, type);
        a(t, aVar);
        return t;
    }

    private static void a(Object obj, com.google.ads.interactivemedia.v3.a.d.a aVar) {
        if (obj != null) {
            try {
                if (aVar.f() != com.google.ads.interactivemedia.v3.a.d.b.END_DOCUMENT) {
                    throw new m("JSON document was not fully consumed.");
                }
            } catch (com.google.ads.interactivemedia.v3.a.d.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new m(e2);
            }
        }
    }

    public <T> T a(com.google.ads.interactivemedia.v3.a.d.a aVar, Type type) throws m, t {
        boolean z = true;
        boolean zP = aVar.p();
        aVar.a(true);
        try {
            try {
                aVar.f();
                z = false;
                T tB = a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.a(type)).b(aVar);
                aVar.a(zP);
                return tB;
            } catch (EOFException e) {
                if (!z) {
                    throw new t(e);
                }
                aVar.a(zP);
                return null;
            } catch (IOException e2) {
                throw new t(e2);
            } catch (IllegalStateException e3) {
                throw new t(e3);
            }
        } catch (Throwable th) {
            aVar.a(zP);
            throw th;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    static class a<T> extends w<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w<T> f522a;

        a() {
        }

        public void a(w<T> wVar) {
            if (this.f522a != null) {
                throw new AssertionError();
            }
            this.f522a = wVar;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public T b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
            if (this.f522a == null) {
                throw new IllegalStateException();
            }
            return this.f522a.b(aVar);
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, T t) throws IOException {
            if (this.f522a == null) {
                throw new IllegalStateException();
            }
            this.f522a.a(cVar, t);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.g + "factories:" + this.e + ",instanceCreators:" + this.f + "}";
    }
}
