package com.jirbo.adcolony;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f667a = new String("mutex");
    static ArrayList<a> b = new ArrayList<>();
    static ArrayList<a> c = new ArrayList<>();
    static ArrayList<Runnable> d = new ArrayList<>();
    static ArrayList<Runnable> e = new ArrayList<>();
    static volatile boolean f;

    aa() {
    }

    static void a() {
        c();
        synchronized (f667a) {
            d.clear();
        }
        b();
    }

    static void a(Runnable runnable) {
        synchronized (f667a) {
            if (f) {
                d.add(runnable);
                return;
            }
            int size = b.size();
            a aVarRemove = size > 0 ? b.remove(size - 1) : null;
            if (aVarRemove == null) {
                a aVar = new a();
                synchronized (f667a) {
                    c.add(aVar);
                }
                aVar.f668a = runnable;
                aVar.start();
                return;
            }
            synchronized (aVarRemove) {
                aVarRemove.f668a = runnable;
                aVarRemove.notify();
            }
        }
    }

    static void b() {
        synchronized (f667a) {
            f = false;
            e.clear();
            e.addAll(d);
            d.clear();
            c.clear();
        }
        Iterator<Runnable> it = e.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    static void c() {
        synchronized (f667a) {
            f = true;
            for (a aVar : b) {
                synchronized (aVar) {
                    aVar.notify();
                }
            }
            synchronized (f667a) {
                b.clear();
            }
        }
    }

    static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f668a;

        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                if (this.f668a != null) {
                    try {
                        this.f668a.run();
                    } catch (RuntimeException e) {
                        com.jirbo.adcolony.a.e("Exception caught in reusable thread.");
                        com.jirbo.adcolony.a.e(e + "");
                        e.printStackTrace();
                    }
                    this.f668a = null;
                }
                if (aa.f) {
                    return;
                }
                synchronized (this) {
                    synchronized (aa.f667a) {
                        aa.b.add(this);
                    }
                    try {
                        wait();
                    } catch (InterruptedException e2) {
                    }
                }
            }
        }
    }
}
