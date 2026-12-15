package com.flurry.sdk;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class jt<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, List<V>> f344a;
    private int b;

    public jt() {
        this.f344a = new HashMap();
    }

    public jt(Map<K, List<V>> map) {
        this.f344a = map;
    }

    public void a() {
        this.f344a.clear();
    }

    public List<V> a(K k) {
        if (k == null) {
            return Collections.emptyList();
        }
        List<V> listA = a((Object) k, false);
        if (listA == null) {
            return Collections.emptyList();
        }
        return listA;
    }

    public void a(K k, V v) {
        if (k != null) {
            a((Object) k, true).add(v);
        }
    }

    public void a(jt<K, V> jtVar) {
        if (jtVar != null) {
            for (Map.Entry<K, List<V>> entry : jtVar.f344a.entrySet()) {
                a((Object) entry.getKey(), true).addAll(entry.getValue());
            }
        }
    }

    public boolean b(K k, V v) {
        List<V> listA;
        boolean zRemove = false;
        if (k != null && (listA = a((Object) k, false)) != null) {
            zRemove = listA.remove(v);
            if (listA.size() == 0) {
                this.f344a.remove(k);
            }
        }
        return zRemove;
    }

    public boolean b(K k) {
        if (k == null) {
            return false;
        }
        return this.f344a.remove(k) != null;
    }

    public boolean c(K k) {
        if (k == null) {
            return false;
        }
        return this.f344a.containsKey(k);
    }

    public boolean c(K k, V v) {
        List<V> listA;
        if (k == null || (listA = a((Object) k, false)) == null) {
            return false;
        }
        return listA.contains(v);
    }

    public Collection<Map.Entry<K, V>> b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.f344a.entrySet()) {
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), it.next()));
            }
        }
        return arrayList;
    }

    public Set<K> c() {
        return this.f344a.keySet();
    }

    public Collection<V> d() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<K, List<V>>> it = this.f344a.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getValue());
        }
        return arrayList;
    }

    private List<V> a(K k, boolean z) {
        List<V> arrayList = this.f344a.get(k);
        if (z && arrayList == null) {
            if (this.b > 0) {
                arrayList = new ArrayList<>(this.b);
            } else {
                arrayList = new ArrayList<>();
            }
            this.f344a.put(k, arrayList);
        }
        return arrayList;
    }
}
