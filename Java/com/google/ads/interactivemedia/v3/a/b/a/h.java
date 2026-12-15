package com.google.ads.interactivemedia.v3.a.b.a;

import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class h implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b.c f462a;
    private final com.google.ads.interactivemedia.v3.a.e b;
    private final com.google.ads.interactivemedia.v3.a.b.d c;

    public h(com.google.ads.interactivemedia.v3.a.b.c cVar, com.google.ads.interactivemedia.v3.a.e eVar, com.google.ads.interactivemedia.v3.a.b.d dVar) {
        this.f462a = cVar;
        this.b = eVar;
        this.c = dVar;
    }

    public boolean a(Field field, boolean z) {
        return (this.c.a(field.getType(), z) || this.c.a(field, z)) ? false : true;
    }

    private String a(Field field) {
        com.google.ads.interactivemedia.v3.a.a.b bVar = (com.google.ads.interactivemedia.v3.a.a.b) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a.b.class);
        return bVar == null ? this.b.a(field) : bVar.a();
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c.a<T> aVar) {
        Class<? super T> clsA = aVar.a();
        if (Object.class.isAssignableFrom(clsA)) {
            return new a(this.f462a.a(aVar), a(fVar, aVar, clsA));
        }
        return null;
    }

    private b a(final com.google.ads.interactivemedia.v3.a.f fVar, final Field field, String str, final com.google.ads.interactivemedia.v3.a.c.a<?> aVar, boolean z, boolean z2) {
        final boolean zA = com.google.ads.interactivemedia.v3.a.b.i.a((Type) aVar.a());
        return new b(str, z, z2) { // from class: com.google.ads.interactivemedia.v3.a.b.a.h.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final w<?> f463a;

            {
                this.f463a = fVar.a(aVar);
            }

            @Override // com.google.ads.interactivemedia.v3.a.b.a.h.b
            void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Object obj) throws IllegalAccessException, IOException {
                new k(fVar, this.f463a, aVar.b()).a(cVar, field.get(obj));
            }

            @Override // com.google.ads.interactivemedia.v3.a.b.a.h.b
            void a(com.google.ads.interactivemedia.v3.a.d.a aVar2, Object obj) throws IllegalAccessException, IOException {
                Object objB = this.f463a.b(aVar2);
                if (objB != null || !zA) {
                    field.set(obj, objB);
                }
            }
        };
    }

    private Map<String, b> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeB = aVar.b();
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                boolean zA = a(field, true);
                boolean zA2 = a(field, false);
                if (zA || zA2) {
                    field.setAccessible(true);
                    b bVarA = a(fVar, field, a(field), com.google.ads.interactivemedia.v3.a.c.a.a(com.google.ads.interactivemedia.v3.a.b.b.a(aVar.b(), cls, field.getGenericType())), zA, zA2);
                    b bVar = (b) linkedHashMap.put(bVarA.g, bVarA);
                    if (bVar != null) {
                        throw new IllegalArgumentException(typeB + " declares multiple JSON fields named " + bVar.g);
                    }
                }
            }
            aVar = com.google.ads.interactivemedia.v3.a.c.a.a(com.google.ads.interactivemedia.v3.a.b.b.a(aVar.b(), cls, cls.getGenericSuperclass()));
            cls = aVar.a();
        }
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: IMASDK */
    static abstract class b {
        final String g;
        final boolean h;
        final boolean i;

        abstract void a(com.google.ads.interactivemedia.v3.a.d.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Object obj) throws IllegalAccessException, IOException;

        protected b(String str, boolean z, boolean z2) {
            this.g = str;
            this.h = z;
            this.i = z2;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    public static final class a<T> extends w<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.ads.interactivemedia.v3.a.b.h<T> f464a;
        private final Map<String, b> b;

        private a(com.google.ads.interactivemedia.v3.a.b.h<T> hVar, Map<String, b> map) {
            this.f464a = hVar;
            this.b = map;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public T b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
            if (aVar.f() == com.google.ads.interactivemedia.v3.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T tA = this.f464a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.b.get(aVar.g());
                    if (bVar == null || !bVar.i) {
                        aVar.n();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                aVar.d();
                return tA;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new t(e2);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.f();
                return;
            }
            cVar.d();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.h) {
                        cVar.a(bVar.g);
                        bVar.a(cVar, t);
                    }
                }
                cVar.e();
            } catch (IllegalAccessException e) {
                throw new AssertionError();
            }
        }
    }
}
