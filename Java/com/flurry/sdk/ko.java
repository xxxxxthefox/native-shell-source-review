package com.flurry.sdk;

import android.support.v7.widget.ActivityChooserView;
import com.flurry.sdk.kn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ko<ReportInfo extends kn> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f373a = ko.class.getSimpleName();
    private static long b = 10000;
    private final jv<List<ReportInfo>> d;
    private boolean f;
    private int g;
    private long h;
    private final int c = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private final List<ReportInfo> e = new ArrayList();
    private final Runnable i = new lr() { // from class: com.flurry.sdk.ko.1
        @Override // com.flurry.sdk.lr
        public void a() {
            ko.this.b();
        }
    };
    private final jx<jh> j = new jx<jh>() { // from class: com.flurry.sdk.ko.2
        @Override // com.flurry.sdk.jx
        public void a(jh jhVar) {
            if (jhVar.f325a) {
                ko.this.b();
            }
        }
    };

    protected abstract jv<List<ReportInfo>> a();

    protected abstract void a(ReportInfo reportinfo);

    public ko() {
        jy.a().a("com.flurry.android.sdk.NetworkStateEvent", this.j);
        this.d = a();
        this.h = b;
        this.g = -1;
        jo.a().b(new lr() { // from class: com.flurry.sdk.ko.3
            @Override // com.flurry.sdk.lr
            public void a() {
                ko.this.b(ko.this.e);
                ko.this.b();
            }
        });
    }

    public void a(long j) {
        b = j;
        this.h = b;
    }

    public void c() {
        jo.a().c(this.i);
        i();
    }

    public void d() {
        this.f = true;
    }

    public void e() {
        this.f = false;
        jo.a().b(new lr() { // from class: com.flurry.sdk.ko.4
            @Override // com.flurry.sdk.lr
            public void a() {
                ko.this.b();
            }
        });
    }

    public synchronized void b(ReportInfo reportinfo) {
        if (reportinfo != null) {
            this.e.add(reportinfo);
            jo.a().b(new lr() { // from class: com.flurry.sdk.ko.5
                @Override // com.flurry.sdk.lr
                public void a() {
                    ko.this.b();
                }
            });
        }
    }

    protected synchronized void c(ReportInfo reportinfo) {
        reportinfo.b(true);
        jo.a().b(new lr() { // from class: com.flurry.sdk.ko.6
            @Override // com.flurry.sdk.lr
            public void a() {
                ko.this.f();
            }
        });
    }

    protected synchronized void d(ReportInfo reportinfo) {
        reportinfo.a_();
        jo.a().b(new lr() { // from class: com.flurry.sdk.ko.7
            @Override // com.flurry.sdk.lr
            public void a() {
                ko.this.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (!this.f) {
            if (this.g >= 0) {
                kc.a(3, f373a, "Transmit is in progress");
            } else {
                h();
                if (this.e.isEmpty()) {
                    this.h = b;
                    this.g = -1;
                } else {
                    this.g = 0;
                    jo.a().b(new lr() { // from class: com.flurry.sdk.ko.8
                        @Override // com.flurry.sdk.lr
                        public void a() {
                            ko.this.f();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002f A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0019, B:10:0x002f, B:16:0x003e, B:14:0x0035), top: B:21:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0019, B:10:0x002f, B:16:0x003e, B:14:0x0035), top: B:21:0x0001 }] */
    public synchronized void f() {
        ReportInfo reportinfo;
        lp.b();
        if (ji.a().c()) {
            do {
                if (this.g < this.e.size()) {
                    List<ReportInfo> list = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    reportinfo = list.get(i);
                }
            } while (reportinfo.q());
            if (reportinfo == null) {
                g();
            } else {
                a(reportinfo);
            }
        } else {
            kc.a(3, f373a, "Network is not available, aborting transmission");
        }
        reportinfo = null;
        if (reportinfo == null) {
            g();
        } else {
            a(reportinfo);
        }
    }

    private synchronized void g() {
        h();
        a(this.e);
        if (this.f) {
            kc.a(3, f373a, "Reporter paused");
            this.h = b;
        } else if (this.e.isEmpty()) {
            kc.a(3, f373a, "All reports sent successfully");
            this.h = b;
        } else {
            this.h <<= 1;
            kc.a(3, f373a, "One or more reports failed to send, backing off: " + this.h + "ms");
            jo.a().b(this.i, this.h);
        }
        this.g = -1;
    }

    protected synchronized void b(List<ReportInfo> list) {
        lp.b();
        List<ReportInfo> listA = this.d.a();
        if (listA != null) {
            list.addAll(listA);
        }
    }

    protected synchronized void a(List<ReportInfo> list) {
        lp.b();
        this.d.a(new ArrayList(list));
    }

    private synchronized void h() {
        Iterator<ReportInfo> it = this.e.iterator();
        while (it.hasNext()) {
            ReportInfo next = it.next();
            if (next.q()) {
                kc.a(3, f373a, "Url transmitted - " + next.s() + " Attempts: " + next.r());
                it.remove();
            } else if (next.r() > next.d()) {
                kc.a(3, f373a, "Exceeded max no of attempts - " + next.s() + " Attempts: " + next.r());
                it.remove();
            } else if (System.currentTimeMillis() > next.p() && next.r() > 0) {
                kc.a(3, f373a, "Expired: Time expired - " + next.s() + " Attempts: " + next.r());
                it.remove();
            }
        }
    }

    private void i() {
        jy.a().b("com.flurry.android.sdk.NetworkStateEvent", this.j);
    }
}
