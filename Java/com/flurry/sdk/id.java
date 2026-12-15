package com.flurry.sdk;

import android.content.SharedPreferences;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import bolts.MeasurementEvent;
import com.google.android.gms.fitness.FitnessStatusCodes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class id implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f233a = id.class.getSimpleName();
    private static String b = "https://proton.flurry.com/sdk/v1/config";
    private jv<ib> i;
    private jv<List<ik>> j;
    private boolean n;
    private String o;
    private boolean p;
    private boolean q;
    private long s;
    private boolean t;
    private hq u;
    private boolean v;
    private final Runnable c = new lr() { // from class: com.flurry.sdk.id.1
        @Override // com.flurry.sdk.lr
        public void a() {
            id.this.g();
        }
    };
    private final jx<jd> d = new jx<jd>() { // from class: com.flurry.sdk.id.4
        @Override // com.flurry.sdk.jx
        public void a(jd jdVar) {
            id.this.g();
        }
    };
    private final jx<je> e = new jx<je>() { // from class: com.flurry.sdk.id.5
        @Override // com.flurry.sdk.jx
        public void a(je jeVar) {
            id.this.g();
        }
    };
    private final jx<jh> f = new jx<jh>() { // from class: com.flurry.sdk.id.6
        @Override // com.flurry.sdk.jx
        public void a(jh jhVar) {
            if (jhVar.f325a) {
                id.this.g();
            }
        }
    };
    private final kg<hp> g = new kg<>("proton config request", new ip());
    private final kg<hq> h = new kg<>("proton config response", new iq());
    private final ic k = new ic();
    private final jt<String, ht> l = new jt<>();
    private final List<ik> m = new ArrayList();
    private long r = 10000;

    public id() {
        this.p = true;
        lg lgVarA = lg.a();
        this.n = ((Boolean) lgVarA.a("ProtonEnabled")).booleanValue();
        lgVarA.a("ProtonEnabled", (lh.a) this);
        kc.a(4, f233a, "initSettings, protonEnabled = " + this.n);
        this.o = (String) lgVarA.a("ProtonConfigUrl");
        lgVarA.a("ProtonConfigUrl", (lh.a) this);
        kc.a(4, f233a, "initSettings, protonConfigUrl = " + this.o);
        this.p = ((Boolean) lgVarA.a("analyticsEnabled")).booleanValue();
        lgVarA.a("analyticsEnabled", (lh.a) this);
        kc.a(4, f233a, "initSettings, AnalyticsEnabled = " + this.p);
        jy.a().a("com.flurry.android.sdk.IdProviderFinishedEvent", this.d);
        jy.a().a("com.flurry.android.sdk.IdProviderUpdatedAdvertisingId", this.e);
        jy.a().a("com.flurry.android.sdk.NetworkStateEvent", this.f);
        this.i = new jv<>(jo.a().c().getFileStreamPath(o()), ".yflurryprotonconfig.", 1, new la<ib>() { // from class: com.flurry.sdk.id.7
            @Override // com.flurry.sdk.la
            public kx<ib> a(int i) {
                return new ib.a();
            }
        });
        this.j = new jv<>(jo.a().c().getFileStreamPath(p()), ".yflurryprotonreport.", 1, new la<List<ik>>() { // from class: com.flurry.sdk.id.8
            @Override // com.flurry.sdk.la
            public kx<List<ik>> a(int i) {
                return new kw(new ik.a());
            }
        });
        jo.a().b(new lr() { // from class: com.flurry.sdk.id.9
            @Override // com.flurry.sdk.lr
            public void a() {
                id.this.j();
            }
        });
        jo.a().b(new lr() { // from class: com.flurry.sdk.id.10
            @Override // com.flurry.sdk.lr
            public void a() {
                id.this.l();
            }
        });
    }

    public void a() {
        jo.a().c(this.c);
        jy.a().b("com.flurry.android.sdk.NetworkStateEvent", this.f);
        jy.a().b("com.flurry.android.sdk.IdProviderUpdatedAdvertisingId", this.e);
        jy.a().b("com.flurry.android.sdk.IdProviderFinishedEvent", this.d);
        ij.b();
        lg.a().b("ProtonEnabled", (lh.a) this);
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        switch (str) {
            case "ProtonEnabled":
                this.n = ((Boolean) obj).booleanValue();
                kc.a(4, f233a, "onSettingUpdate, protonEnabled = " + this.n);
                break;
            case "ProtonConfigUrl":
                this.o = (String) obj;
                kc.a(4, f233a, "onSettingUpdate, protonConfigUrl = " + this.o);
                break;
            case "analyticsEnabled":
                this.p = ((Boolean) obj).booleanValue();
                kc.a(4, f233a, "onSettingUpdate, AnalyticsEnabled = " + this.p);
                break;
            default:
                kc.a(6, f233a, "onSettingUpdate internal error!");
                break;
        }
    }

    public synchronized void b() {
        if (this.n) {
            lp.b();
            Cif.f247a = jb.a().d();
            this.v = false;
            g();
        }
    }

    public synchronized void c() {
        if (this.n) {
            lp.b();
            b(jb.a().d());
            k();
        }
    }

    public synchronized void a(long j) {
        if (this.n) {
            lp.b();
            b(j);
            b("flurry.session_end", (Map<String, String>) null);
            jo.a().b(new lr() { // from class: com.flurry.sdk.id.11
                @Override // com.flurry.sdk.lr
                public void a() {
                    id.this.m();
                }
            });
        }
    }

    public synchronized void d() {
        if (this.n) {
            lp.b();
            k();
        }
    }

    public synchronized void a(String str, Map<String, String> map) {
        if (this.n) {
            lp.b();
            b(str, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        if (this.n) {
            lp.b();
            SharedPreferences sharedPreferences = jo.a().c().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0);
            if (sharedPreferences.getBoolean("com.flurry.android.flurryAppInstall", true)) {
                b("flurry.app_install", (Map<String, String>) null);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("com.flurry.android.flurryAppInstall", false);
                editorEdit.commit();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:4:0x0004, B:8:0x000a, B:10:0x0011, B:12:0x001b, B:15:0x002a, B:17:0x002e, B:19:0x0032, B:31:0x00b4, B:33:0x00c4, B:35:0x00d0, B:36:0x00db, B:38:0x00eb, B:20:0x003d, B:22:0x0052, B:24:0x005f, B:25:0x0061, B:39:0x00fd), top: B:41:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:4:0x0004, B:8:0x000a, B:10:0x0011, B:12:0x001b, B:15:0x002a, B:17:0x002e, B:19:0x0032, B:31:0x00b4, B:33:0x00c4, B:35:0x00d0, B:36:0x00db, B:38:0x00eb, B:20:0x003d, B:22:0x0052, B:24:0x005f, B:25:0x0061, B:39:0x00fd), top: B:41:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0004, B:8:0x000a, B:10:0x0011, B:12:0x001b, B:15:0x002a, B:17:0x002e, B:19:0x0032, B:31:0x00b4, B:33:0x00c4, B:35:0x00d0, B:36:0x00db, B:38:0x00eb, B:20:0x003d, B:22:0x0052, B:24:0x005f, B:25:0x0061, B:39:0x00fd), top: B:41:0x0004 }] */
    public synchronized void g() {
        byte[] bArrH;
        String str;
        if (this.n) {
            lp.b();
            if (this.q && jc.a().c()) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final boolean z = !jc.a().e();
                if (this.u != null) {
                    if (this.t != z) {
                        kc.a(3, f233a, "Limit ad tracking value has changed, purging");
                        this.u = null;
                    } else if (System.currentTimeMillis() < this.s + (this.u.b * 1000)) {
                        kc.a(3, f233a, "Cached Proton config valid, no need to refresh");
                        if (!this.v) {
                            this.v = true;
                            b("flurry.session_start", (Map<String, String>) null);
                        }
                    } else if (System.currentTimeMillis() >= this.s + (this.u.c * 1000)) {
                        kc.a(3, f233a, "Cached Proton config expired, purging");
                        this.u = null;
                        this.l.a();
                    }
                    jm.a().a(this);
                    kc.a(3, f233a, "Requesting proton config");
                    bArrH = h();
                    if (bArrH != null) {
                        kj kjVar = new kj();
                        if (TextUtils.isEmpty(this.o)) {
                            str = b;
                        } else {
                            str = this.o;
                        }
                        kjVar.a(str);
                        kjVar.d(FitnessStatusCodes.NEEDS_OAUTH_PERMISSIONS);
                        kjVar.a(kl.a.kPost);
                        kjVar.a("Content-Type", "application/x-flurry;version=2");
                        kjVar.a("Accept", "application/x-flurry;version=2");
                        kjVar.a("FM-Checksum", Integer.toString(kg.c(bArrH)));
                        kjVar.a((kx) new kt());
                        kjVar.b(new kt());
                        kjVar.a(bArrH);
                        kjVar.a((kj.a) new kj.a<byte[], byte[]>() { // from class: com.flurry.sdk.id.2
                            /* JADX WARN: Code duplicated, block: B:39:0x0146  */
                            @Override // com.flurry.sdk.kj.a
                            public void a(kj<byte[], byte[]> kjVar2, final byte[] bArr) {
                                long j;
                                hq hqVar;
                                hq hqVar2 = null;
                                int iH = kjVar2.h();
                                kc.a(3, id.f233a, "Proton config request: HTTP status code is:" + iH);
                                if (iH == 400 || iH == 406 || iH == 412 || iH == 415) {
                                    id.this.r = 10000L;
                                    return;
                                }
                                if (kjVar2.f() && bArr != null) {
                                    jo.a().b(new lr() { // from class: com.flurry.sdk.id.2.1
                                        @Override // com.flurry.sdk.lr
                                        public void a() {
                                            id.this.a(jCurrentTimeMillis, z, bArr);
                                        }
                                    });
                                    try {
                                        hqVar = (hq) id.this.h.d(bArr);
                                    } catch (Exception e) {
                                        kc.a(5, id.f233a, "Failed to decode proton config response: " + e);
                                        hqVar = null;
                                    }
                                    if (!id.this.a(hqVar)) {
                                        hqVar = null;
                                    }
                                    if (hqVar != null) {
                                        id.this.r = 10000L;
                                        id.this.s = jCurrentTimeMillis;
                                        id.this.t = z;
                                        id.this.u = hqVar;
                                        id.this.i();
                                        if (!id.this.v) {
                                            id.this.v = true;
                                            id.this.b("flurry.session_start", (Map<String, String>) null);
                                        }
                                        id.this.f();
                                    }
                                    hqVar2 = hqVar;
                                }
                                if (hqVar2 == null) {
                                    long j2 = id.this.r << 1;
                                    if (iH == 429) {
                                        List<String> listB = kjVar2.b("Retry-After");
                                        if (listB.isEmpty()) {
                                            j = j2;
                                        } else {
                                            String str2 = listB.get(0);
                                            kc.a(3, id.f233a, "Server returned retry time: " + str2);
                                            try {
                                                j = Long.parseLong(str2) * 1000;
                                            } catch (NumberFormatException e2) {
                                                kc.a(3, id.f233a, "Server returned nonsensical retry time");
                                                j = j2;
                                            }
                                        }
                                    } else {
                                        j = j2;
                                    }
                                    id.this.r = j;
                                    kc.a(3, id.f233a, "Proton config request failed, backing off: " + id.this.r + "ms");
                                    jo.a().b(id.this.c, id.this.r);
                                }
                            }
                        });
                        jm.a().a(this, kjVar);
                    }
                } else {
                    jm.a().a(this);
                    kc.a(3, f233a, "Requesting proton config");
                    bArrH = h();
                    if (bArrH != null) {
                        kj kjVar2 = new kj();
                        if (TextUtils.isEmpty(this.o)) {
                            str = b;
                        } else {
                            str = this.o;
                        }
                        kjVar2.a(str);
                        kjVar2.d(FitnessStatusCodes.NEEDS_OAUTH_PERMISSIONS);
                        kjVar2.a(kl.a.kPost);
                        kjVar2.a("Content-Type", "application/x-flurry;version=2");
                        kjVar2.a("Accept", "application/x-flurry;version=2");
                        kjVar2.a("FM-Checksum", Integer.toString(kg.c(bArrH)));
                        kjVar2.a((kx) new kt());
                        kjVar2.b(new kt());
                        kjVar2.a(bArrH);
                        kjVar2.a((kj.a) new kj.a<byte[], byte[]>() { // from class: com.flurry.sdk.id.2
                            /* JADX WARN: Code duplicated, block: B:39:0x0146  */
                            @Override // com.flurry.sdk.kj.a
                            public void a(kj<byte[], byte[]> kjVar3, final byte[] bArr) {
                                long j;
                                hq hqVar;
                                hq hqVar2 = null;
                                int iH = kjVar3.h();
                                kc.a(3, id.f233a, "Proton config request: HTTP status code is:" + iH);
                                if (iH == 400 || iH == 406 || iH == 412 || iH == 415) {
                                    id.this.r = 10000L;
                                    return;
                                }
                                if (kjVar3.f() && bArr != null) {
                                    jo.a().b(new lr() { // from class: com.flurry.sdk.id.2.1
                                        @Override // com.flurry.sdk.lr
                                        public void a() {
                                            id.this.a(jCurrentTimeMillis, z, bArr);
                                        }
                                    });
                                    try {
                                        hqVar = (hq) id.this.h.d(bArr);
                                    } catch (Exception e) {
                                        kc.a(5, id.f233a, "Failed to decode proton config response: " + e);
                                        hqVar = null;
                                    }
                                    if (!id.this.a(hqVar)) {
                                        hqVar = null;
                                    }
                                    if (hqVar != null) {
                                        id.this.r = 10000L;
                                        id.this.s = jCurrentTimeMillis;
                                        id.this.t = z;
                                        id.this.u = hqVar;
                                        id.this.i();
                                        if (!id.this.v) {
                                            id.this.v = true;
                                            id.this.b("flurry.session_start", (Map<String, String>) null);
                                        }
                                        id.this.f();
                                    }
                                    hqVar2 = hqVar;
                                }
                                if (hqVar2 == null) {
                                    long j2 = id.this.r << 1;
                                    if (iH == 429) {
                                        List<String> listB = kjVar3.b("Retry-After");
                                        if (listB.isEmpty()) {
                                            j = j2;
                                        } else {
                                            String str2 = listB.get(0);
                                            kc.a(3, id.f233a, "Server returned retry time: " + str2);
                                            try {
                                                j = Long.parseLong(str2) * 1000;
                                            } catch (NumberFormatException e2) {
                                                kc.a(3, id.f233a, "Server returned nonsensical retry time");
                                                j = j2;
                                            }
                                        }
                                    } else {
                                        j = j2;
                                    }
                                    id.this.r = j;
                                    kc.a(3, id.f233a, "Proton config request failed, backing off: " + id.this.r + "ms");
                                    jo.a().b(id.this.c, id.this.r);
                                }
                            }
                        });
                        jm.a().a(this, kjVar2);
                    }
                }
            }
        }
    }

    private byte[] h() {
        try {
            hp hpVar = new hp();
            hpVar.f218a = jo.a().d();
            hpVar.b = lm.c(jo.a().c());
            hpVar.c = lm.d(jo.a().c());
            hpVar.d = jp.a();
            hpVar.e = 3;
            hpVar.f = jl.a().c();
            hpVar.g = !jc.a().e();
            hpVar.h = new hs();
            hpVar.h.f221a = new hm();
            hpVar.h.f221a.f215a = Build.MODEL;
            hpVar.h.f221a.b = Build.BRAND;
            hpVar.h.f221a.c = Build.ID;
            hpVar.h.f221a.d = Build.DEVICE;
            hpVar.h.f221a.e = Build.PRODUCT;
            hpVar.h.f221a.f = Build.VERSION.RELEASE;
            hpVar.i = new ArrayList();
            for (Map.Entry<jk, byte[]> entry : jc.a().h().entrySet()) {
                hr hrVar = new hr();
                hrVar.f220a = entry.getKey().d;
                if (entry.getKey().e) {
                    hrVar.b = new String(entry.getValue());
                } else {
                    hrVar.b = lp.b(entry.getValue());
                }
                hpVar.i.add(hrVar);
            }
            Location locationE = jg.a().e();
            if (locationE != null) {
                hpVar.j = new hw();
                hpVar.j.f224a = new hv();
                hpVar.j.f224a.f223a = lp.a(locationE.getLatitude(), 3);
                hpVar.j.f224a.b = lp.a(locationE.getLongitude(), 3);
                hpVar.j.f224a.c = (float) lp.a(locationE.getAccuracy(), 3);
            }
            String str = (String) lg.a().a("UserId");
            if (!str.equals("")) {
                hpVar.k = new hz();
                hpVar.k.f227a = str;
            }
            return this.g.a(hpVar);
        } catch (Exception e) {
            kc.a(5, f233a, "Proton config request failed with exception: " + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(hq hqVar) {
        if (hqVar == null) {
            return false;
        }
        if (!a(hqVar.e) || hqVar.e.e.equals("")) {
            kc.a(3, f233a, "Config response is missing required values.");
            return false;
        }
        return true;
    }

    private boolean a(ho hoVar) {
        if (hoVar != null && hoVar.f217a != null) {
            for (int i = 0; i < hoVar.f217a.size(); i++) {
                hn hnVar = hoVar.f217a.get(i);
                if (hnVar != null && (hnVar.b.equals("") || hnVar.f216a == -1 || hnVar.e.equals("") || !a(hnVar.c))) {
                    kc.a(3, f233a, "A callback template is missing required values");
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    private boolean a(List<ht> list) {
        if (list == null) {
            return true;
        }
        for (ht htVar : list) {
            if (htVar.f222a.equals("")) {
                kc.a(3, f233a, "An event is missing a name");
                return false;
            }
            if ((htVar instanceof hu) && ((hu) htVar).c.equals("")) {
                kc.a(3, f233a, "An event trigger is missing a param name");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        List<hn> list;
        List<ht> list2;
        if (this.u != null) {
            kc.a(5, f233a, "Processing config response");
            ij.a(this.u.e.c);
            ij.b(this.u.e.d * 1000);
            il.a().a(this.u.e.e);
            if (this.n) {
                lg.a().a("analyticsEnabled", (Object) Boolean.valueOf(this.u.f.b));
            }
            this.l.a();
            ho hoVar = this.u.e;
            if (hoVar != null && (list = hoVar.f217a) != null) {
                for (hn hnVar : list) {
                    if (hnVar != null && (list2 = hnVar.c) != null) {
                        for (ht htVar : list2) {
                            if (htVar != null && !TextUtils.isEmpty(htVar.f222a)) {
                                htVar.b = hnVar;
                                this.l.a(htVar.f222a, htVar);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str, Map<String, String> map) {
        io ioVar;
        boolean z;
        kc.a(3, f233a, "Event triggered: " + str);
        if (!this.p) {
            kc.e(f233a, "Analytics and pulse have been disabled.");
        } else if (this.u == null) {
            kc.a(3, f233a, "Config response is empty. No events to fire.");
        } else {
            lp.b();
            if (!TextUtils.isEmpty(str)) {
                List<ht> listA = this.l.a(str);
                if (listA == null || listA.size() == 0) {
                    kc.a(3, f233a, "No events to fire. Returning.");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z2 = map != null;
                    switch (str) {
                        case "flurry.session_start":
                            ioVar = io.SESSION_START;
                            break;
                        case "flurry.session_end":
                            ioVar = io.SESSION_END;
                            break;
                        case "flurry.app_install":
                            ioVar = io.INSTALL;
                            break;
                        default:
                            ioVar = io.APPLICATION_EVENT;
                            break;
                    }
                    HashMap map2 = new HashMap();
                    for (ht htVar : listA) {
                        boolean z3 = false;
                        if (htVar instanceof hu) {
                            kc.a(4, f233a, "Event contains triggers.");
                            String[] strArr = ((hu) htVar).d;
                            if (strArr == null) {
                                kc.a(4, f233a, "Template does not contain trigger values. Firing.");
                                z3 = true;
                            } else if (strArr.length == 0) {
                                kc.a(4, f233a, "Template does not contain trigger values. Firing.");
                                z3 = true;
                            } else if (map == null) {
                                kc.a(4, f233a, "Publisher has not passed in params list. Not firing.");
                            }
                            String str2 = map.get(((hu) htVar).c);
                            if (str2 == null) {
                                kc.a(4, f233a, "Publisher params has no value associated with proton key. Not firing.");
                            } else {
                                int i = 0;
                                while (true) {
                                    if (i >= strArr.length) {
                                        z = z3;
                                    } else if (!strArr[i].equals(str2)) {
                                        i++;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    kc.a(4, f233a, "Publisher params list does not match proton param values. Not firing.");
                                } else {
                                    kc.a(4, f233a, "Publisher params match proton values. Firing.");
                                }
                            }
                        }
                        hn hnVar = htVar.b;
                        if (hnVar == null) {
                            kc.a(3, f233a, "Template is empty. Not firing current event.");
                        } else {
                            kc.a(3, f233a, "Creating callback report for partner: " + hnVar.b);
                            HashMap map3 = new HashMap();
                            map3.put(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY, str);
                            map3.put("event_time_millis", String.valueOf(jCurrentTimeMillis));
                            String strA = this.k.a(hnVar.e, map3);
                            String strA2 = null;
                            if (hnVar.f != null) {
                                strA2 = this.k.a(hnVar.f, map3);
                            }
                            map2.put(Long.valueOf(hnVar.f216a), new ig(hnVar.b, hnVar.f216a, strA, System.currentTimeMillis() + 259200000, this.u.e.b, hnVar.g, hnVar.d, hnVar.j, hnVar.i, hnVar.h, strA2));
                        }
                    }
                    if (map2.size() != 0) {
                        ik ikVar = new ik(str, z2, jb.a().d(), jb.a().g(), ioVar, map2);
                        if ("flurry.session_end".equals(str)) {
                            kc.a(3, f233a, "Storing Pulse callbacks for event: " + str);
                            this.m.add(ikVar);
                        } else {
                            kc.a(3, f233a, "Firing Pulse callbacks for event: " + str);
                            ij.a().a(ikVar);
                        }
                    }
                }
            }
        }
    }

    private synchronized void b(long j) {
        Iterator<ik> it = this.m.iterator();
        while (it.hasNext()) {
            if (j == it.next().b()) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        hq hqVarD;
        ib ibVarA = this.i.a();
        if (ibVarA != null) {
            try {
                hqVarD = this.h.d(ibVarA.c());
            } catch (Exception e) {
                kc.a(5, f233a, "Failed to decode saved proton config response: " + e);
                this.i.b();
                hqVarD = null;
            }
            if (!a(hqVarD)) {
                hqVarD = null;
            }
            if (hqVarD != null) {
                kc.a(4, f233a, "Loaded saved proton config response");
                this.r = 10000L;
                this.s = ibVarA.a();
                this.t = ibVarA.b();
                this.u = hqVarD;
                i();
            }
        }
        this.q = true;
        jo.a().b(new lr() { // from class: com.flurry.sdk.id.3
            @Override // com.flurry.sdk.lr
            public void a() {
                id.this.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(long j, boolean z, byte[] bArr) {
        if (bArr != null) {
            kc.a(4, f233a, "Saving proton config response");
            ib ibVar = new ib();
            ibVar.a(j);
            ibVar.a(z);
            ibVar.a(bArr);
            this.i.a(ibVar);
        }
    }

    private synchronized void k() {
        if (!this.p) {
            kc.e(f233a, "Analytics disabled, not sending pulse reports.");
        } else {
            kc.a(4, f233a, "Sending " + this.m.size() + " queued reports.");
            for (ik ikVar : this.m) {
                kc.a(3, f233a, "Firing Pulse callbacks for event: " + ikVar.c());
                ij.a().a(ikVar);
            }
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l() {
        kc.a(4, f233a, "Loading queued report data.");
        List<ik> listA = this.j.a();
        if (listA != null) {
            this.m.addAll(listA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m() {
        kc.a(4, f233a, "Saving queued report data.");
        this.j.a(this.m);
    }

    private synchronized void n() {
        this.m.clear();
        this.j.b();
    }

    private String o() {
        return ".yflurryprotonconfig." + Long.toString(lp.i(jo.a().d()), 16);
    }

    private String p() {
        return ".yflurryprotonreport." + Long.toString(lp.i(jo.a().d()), 16);
    }
}
