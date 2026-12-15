package com.flurry.sdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f258a;
    public static int b;
    public static AtomicInteger c;
    static jv<List<ik>> d;
    private static ij f;
    private static Map<Integer, ik> g;
    private final AtomicInteger h;
    private long i;
    private String e = ij.class.getSimpleName();
    private jx<jh> j = new jx<jh>() { // from class: com.flurry.sdk.ij.1
        @Override // com.flurry.sdk.jx
        public void a(jh jhVar) {
            kc.a(4, ij.this.e, "onNetworkStateChanged : isNetworkEnable = " + jhVar.f325a);
            if (jhVar.f325a) {
                jo.a().b(new Runnable() { // from class: com.flurry.sdk.ij.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        il.a().c();
                    }
                });
            }
        }
    };

    private ij() {
        g = new HashMap();
        this.h = new AtomicInteger(0);
        c = new AtomicInteger(0);
        if (b == 0) {
            b = 600000;
        }
        if (f258a == 0) {
            f258a = 15;
        }
        n();
        if (d == null) {
            q();
        }
        jy.a().a("com.flurry.android.sdk.NetworkStateEvent", this.j);
    }

    public static synchronized ij a() {
        if (f == null) {
            f = new ij();
        }
        return f;
    }

    public static void b() {
        if (f != null) {
            jy.a().b("com.flurry.android.sdk.NetworkStateEvent", f.j);
            g.clear();
            g = null;
            f = null;
        }
    }

    public static void a(int i) {
        f258a = i;
    }

    public static void b(int i) {
        b = i;
    }

    public synchronized void a(ik ikVar) {
        try {
            if (ikVar == null) {
                kc.a(3, this.e, "Must add valid PulseCallbackAsyncReportInfo");
            } else {
                kc.a(3, this.e, "Adding and sending " + ikVar.c() + " report to PulseCallbackManager.");
                if (ikVar.d().size() != 0) {
                    if (this.i == 0) {
                        this.i = System.currentTimeMillis() + ((long) b);
                        jo.a().b(new Runnable() { // from class: com.flurry.sdk.ij.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ij.this.o();
                            }
                        });
                    }
                    int iP = p();
                    ikVar.a(iP);
                    g.put(Integer.valueOf(iP), ikVar);
                    Iterator<ig> it = ikVar.d().iterator();
                    while (it.hasNext()) {
                        hi.a().e().b(it.next());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(ik ikVar) {
        try {
            if (ikVar == null) {
                kc.a(3, this.e, "Must add valid PulseCallbackAsyncReportInfo");
            } else {
                if (this.i == 0) {
                    this.i = System.currentTimeMillis() + ((long) b);
                    jo.a().b(new Runnable() { // from class: com.flurry.sdk.ij.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ij.this.o();
                        }
                    });
                }
                int iP = p();
                ikVar.a(iP);
                g.put(Integer.valueOf(iP), ikVar);
                Iterator<ig> it = ikVar.d().iterator();
                while (it.hasNext()) {
                    for (ih ihVar : it.next().f250a) {
                        c.incrementAndGet();
                        h();
                    }
                }
                i();
                kc.a(3, this.e, "Restoring " + ikVar.c() + " report to PulseCallbackManager. Number of stored completed callbacks: " + c.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c(int i) {
        kc.a(3, this.e, "Removing report " + i + " from PulseCallbackManager");
        g.remove(Integer.valueOf(i));
    }

    public List<ik> c() {
        return new ArrayList(g.values());
    }

    public synchronized void a(final ih ihVar) {
        kc.a(3, this.e, ihVar.d() + " report sent successfully to " + ihVar.e());
        ihVar.f = ii.COMPLETE;
        ihVar.g = "";
        c(ihVar);
        if (kc.c() <= 3 && kc.d()) {
            jo.a().a(new Runnable() { // from class: com.flurry.sdk.ij.4
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(jo.a().c(), "PulseCallbackReportInfo HTTP Response Code: " + ihVar.e + " for url: " + ihVar.f(), 1).show();
                }
            });
        }
    }

    public synchronized boolean a(ih ihVar, String str) {
        boolean z;
        ihVar.h++;
        ihVar.i = System.currentTimeMillis();
        if (ihVar.c() || TextUtils.isEmpty(str)) {
            kc.a(3, this.e, "Maximum number of redirects attempted. Aborting: " + ihVar.d() + " report to " + ihVar.e());
            z = false;
            ihVar.f = ii.INVALID_RESPONSE;
            ihVar.g = "";
            c(ihVar);
        } else {
            kc.a(3, this.e, "Report to " + ihVar.e() + " redirecting to url: " + str);
            z = true;
            ihVar.a(str);
            d();
        }
        return z;
    }

    public synchronized void b(ih ihVar) {
        kc.a(3, this.e, "Maximum number of attempts reached. Aborting: " + ihVar.d());
        ihVar.f = ii.TIMEOUT;
        ihVar.i = System.currentTimeMillis();
        ihVar.g = "";
        c(ihVar);
    }

    public synchronized boolean b(ih ihVar, String str) {
        boolean z = false;
        synchronized (this) {
            ihVar.f = ii.INVALID_RESPONSE;
            ihVar.i = System.currentTimeMillis();
            if (str == null) {
                str = "";
            }
            ihVar.g = str;
            if (ihVar.b()) {
                kc.a(3, this.e, "Maximum number of attempts reached. Aborting: " + ihVar.d() + " report to " + ihVar.e());
                c(ihVar);
            } else if (!lt.h(ihVar.f())) {
                kc.a(3, this.e, "Url: " + ihVar.f() + " is invalid.");
                c(ihVar);
            } else {
                kc.a(3, this.e, "Retrying callback to " + ihVar.d() + " in: " + (ihVar.l.g() / 1000) + " seconds.");
                z = true;
                ihVar.a();
                c.incrementAndGet();
                d();
                g();
            }
        }
        return z;
    }

    public void d() {
        jo.a().b(new Runnable() { // from class: com.flurry.sdk.ij.5
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                List<ik> listC = ij.a().c();
                if (ij.d == null) {
                    ij.q();
                }
                ij.d.a(listC);
            }
        });
    }

    public List<ik> e() {
        if (d == null) {
            q();
        }
        return d.a();
    }

    private void c(ih ihVar) {
        ihVar.d = true;
        ihVar.a();
        c.incrementAndGet();
        ihVar.g();
        kc.a(3, this.e, ihVar.d() + " report to " + ihVar.e() + " finalized.");
        d();
        g();
    }

    private void g() {
        if (j() || k()) {
            kc.a(3, this.e, "Threshold reached. Sending callback logging reports");
            l();
        }
    }

    private void h() {
        if (j()) {
            kc.a(3, this.e, "Max Callback Attempts threshold reached. Sending callback logging reports");
            l();
        }
    }

    private void i() {
        if (k()) {
            kc.a(3, this.e, "Time threshold reached. Sending callback logging reports");
            l();
        }
    }

    private boolean j() {
        return c.intValue() >= f258a;
    }

    private boolean k() {
        return System.currentTimeMillis() > this.i;
    }

    private void l() {
        for (ik ikVar : c()) {
            Iterator<ig> it = ikVar.d().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Iterator<ih> it2 = it.next().f250a.iterator();
                while (it2.hasNext()) {
                    ih next = it2.next();
                    if (next.j) {
                        it2.remove();
                    } else if (!next.f.equals(ii.PENDING_COMPLETION)) {
                        next.j = true;
                        z = true;
                    }
                }
            }
            if (z) {
                il.a().a(ikVar);
            }
        }
        il.a().c();
        this.i = System.currentTimeMillis() + ((long) b);
        o();
        m();
        c = new AtomicInteger(0);
        d();
    }

    private void m() {
        List<ik> listC = c();
        for (int i = 0; i < listC.size(); i++) {
            ik ikVar = listC.get(i);
            if (ikVar.f()) {
                c(ikVar.a());
            } else {
                List<ig> listD = ikVar.d();
                for (int i2 = 0; i2 < listD.size(); i2++) {
                    ig igVar = listD.get(i2);
                    if (igVar.n()) {
                        ikVar.e().remove(Long.valueOf(igVar.e()));
                    } else {
                        Iterator<ih> it = igVar.f250a.iterator();
                        while (it.hasNext()) {
                            if (it.next().j) {
                                it.remove();
                            }
                        }
                    }
                }
            }
        }
    }

    private void n() {
        this.i = jo.a().c().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getLong("timeToSendNextPulseReport", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        SharedPreferences.Editor editorEdit = jo.a().c().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        editorEdit.putLong("timeToSendNextPulseReport", this.i);
        editorEdit.commit();
    }

    private synchronized int p() {
        return this.h.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q() {
        d = new jv<>(jo.a().c().getFileStreamPath(".yflurryanongoingpulsecallbackreporter"), ".yflurryanongoingpulsecallbackreporter", 2, new la<List<ik>>() { // from class: com.flurry.sdk.ij.6
            @Override // com.flurry.sdk.la
            public kx<List<ik>> a(int i) {
                return new kw(new ik.a());
            }
        });
    }
}
