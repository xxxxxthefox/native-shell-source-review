package com.google.ads.interactivemedia.v3.a.b.a;

import com.google.ads.interactivemedia.v3.a.q;
import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class f implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b.c f458a;
    private final boolean b;

    public f(com.google.ads.interactivemedia.v3.a.b.c cVar, boolean z) {
        this.f458a = cVar;
        this.b = z;
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c.a<T> aVar) {
        Type typeB = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] typeArrB = com.google.ads.interactivemedia.v3.a.b.b.b(typeB, com.google.ads.interactivemedia.v3.a.b.b.e(typeB));
        return new a(fVar, typeArrB[0], a(fVar, typeArrB[0]), typeArrB[1], fVar.a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.a(typeArrB[1])), this.f458a.a(aVar));
    }

    private w<?> a(com.google.ads.interactivemedia.v3.a.f fVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? l.f : fVar.a((com.google.ads.interactivemedia.v3.a.c.a) com.google.ads.interactivemedia.v3.a.c.a.a(type));
    }

    /* JADX INFO: compiled from: IMASDK */
    private final class a<K, V> extends w<Map<K, V>> {
        private final w<K> b;
        private final w<V> c;
        private final com.google.ads.interactivemedia.v3.a.b.h<? extends Map<K, V>> d;

        public a(com.google.ads.interactivemedia.v3.a.f fVar, Type type, w<K> wVar, Type type2, w<V> wVar2, com.google.ads.interactivemedia.v3.a.b.h<? extends Map<K, V>> hVar) {
            this.b = new k(fVar, wVar, type);
            this.c = new k(fVar, wVar2, type2);
            this.d = hVar;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(com.google.ads.interactivemedia.v3.a.d.a aVar) throws IOException {
            com.google.ads.interactivemedia.v3.a.d.b bVarF = aVar.f();
            if (bVarF == com.google.ads.interactivemedia.v3.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Map<K, V> mapA = this.d.a();
            if (bVarF == com.google.ads.interactivemedia.v3.a.d.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K kB = this.b.b(aVar);
                    if (mapA.put(kB, this.c.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB);
                    }
                    aVar.b();
                }
                aVar.b();
                return mapA;
            }
            aVar.c();
            while (aVar.e()) {
                com.google.ads.interactivemedia.v3.a.b.e.f496a.a(aVar);
                K kB2 = this.b.b(aVar);
                if (mapA.put(kB2, this.c.b(aVar)) != null) {
                    throw new t("duplicate key: " + kB2);
                }
            }
            aVar.d();
            return mapA;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public void a(com.google.ads.interactivemedia.v3.a.d.c cVar, Map<K, V> map) throws IOException {
            int i = 0;
            if (map != null) {
                if (!f.this.b) {
                    cVar.d();
                    for (Map.Entry<K, V> entry : map.entrySet()) {
                        cVar.a(String.valueOf(entry.getKey()));
                        this.c.a(cVar, entry.getValue());
                    }
                    cVar.e();
                    return;
                }
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    com.google.ads.interactivemedia.v3.a.l lVarA = this.b.a(entry2.getKey());
                    arrayList.add(lVarA);
                    arrayList2.add(entry2.getValue());
                    z = (lVarA.g() || lVarA.h()) | z;
                }
                if (z) {
                    cVar.b();
                    while (i < arrayList.size()) {
                        cVar.b();
                        com.google.ads.interactivemedia.v3.a.b.j.a((com.google.ads.interactivemedia.v3.a.l) arrayList.get(i), cVar);
                        this.c.a(cVar, (V) arrayList2.get(i));
                        cVar.c();
                        i++;
                    }
                    cVar.c();
                    return;
                }
                cVar.d();
                while (i < arrayList.size()) {
                    cVar.a(a((com.google.ads.interactivemedia.v3.a.l) arrayList.get(i)));
                    this.c.a(cVar, (V) arrayList2.get(i));
                    i++;
                }
                cVar.e();
                return;
            }
            cVar.f();
        }

        private String a(com.google.ads.interactivemedia.v3.a.l lVar) {
            if (lVar.i()) {
                q qVarM = lVar.m();
                if (qVarM.p()) {
                    return String.valueOf(qVarM.a());
                }
                if (qVarM.o()) {
                    return Boolean.toString(qVarM.f());
                }
                if (qVarM.q()) {
                    return qVarM.b();
                }
                throw new AssertionError();
            }
            if (lVar.j()) {
                return "null";
            }
            throw new AssertionError();
        }
    }
}
