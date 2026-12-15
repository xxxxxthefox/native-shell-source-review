package com.flurry.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.flurry.android.FlurryEventRecordStatus;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class iy implements lh.a {
    private WeakReference<lb> k;
    private File l;
    private jv<List<iw>> m;
    private boolean n;
    private long o;
    private boolean p;
    private String q;
    private byte r;
    private Long s;
    private static final String f = iy.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f291a = 100;
    static int b = 10;
    static int c = 1000;
    static int d = 160000;
    static int e = 50;
    private final AtomicInteger g = new AtomicInteger(0);
    private final AtomicInteger h = new AtomicInteger(0);
    private final AtomicInteger i = new AtomicInteger(0);
    private final jx<lc> j = new jx<lc>() { // from class: com.flurry.sdk.iy.1
        @Override // com.flurry.sdk.jx
        public void a(lc lcVar) {
            if (iy.this.k == null || lcVar.b == iy.this.k.get()) {
                switch (AnonymousClass8.f307a[lcVar.c.ordinal()]) {
                    case 1:
                        iy.this.a(lcVar.b, lcVar.f413a.get());
                        break;
                    case 2:
                        iy.this.a(lcVar.f413a.get());
                        break;
                    case 3:
                        iy.this.b(lcVar.f413a.get());
                        break;
                    case 4:
                        jy.a().b("com.flurry.android.sdk.FlurrySessionEvent", iy.this.j);
                        iy.this.a(lcVar.d);
                        break;
                }
            }
        }
    };
    private final List<iw> t = new ArrayList();
    private final Map<String, List<String>> u = new HashMap();
    private final Map<String, String> v = new HashMap();
    private final Map<String, is> w = new HashMap();
    private final List<it> x = new ArrayList();
    private boolean y = true;
    private int z = 0;
    private final List<ir> A = new ArrayList();
    private int B = 0;
    private int C = 0;
    private boolean D = true;
    private final hj E = new hj();
    private final jx<jd> F = new jx<jd>() { // from class: com.flurry.sdk.iy.9
        @Override // com.flurry.sdk.jx
        public void a(jd jdVar) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.9.1
                @Override // com.flurry.sdk.lr
                public void a() {
                    iy.this.a(true, jb.a().d());
                }
            });
        }
    };

    /* JADX INFO: renamed from: com.flurry.sdk.iy$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f307a = new int[lc.a.values().length];

        static {
            try {
                f307a[lc.a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f307a[lc.a.START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f307a[lc.a.END.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f307a[lc.a.FINALIZE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public iy() {
        jy.a().a("com.flurry.android.sdk.FlurrySessionEvent", this.j);
    }

    public void a(lb lbVar, Context context) {
        this.k = new WeakReference<>(lbVar);
        lg lgVarA = lg.a();
        this.p = ((Boolean) lgVarA.a("LogEvents")).booleanValue();
        lgVarA.a("LogEvents", (lh.a) this);
        kc.a(4, f, "initSettings, LogEvents = " + this.p);
        this.q = (String) lgVarA.a("UserId");
        lgVarA.a("UserId", (lh.a) this);
        kc.a(4, f, "initSettings, UserId = " + this.q);
        this.r = ((Byte) lgVarA.a("Gender")).byteValue();
        lgVarA.a("Gender", (lh.a) this);
        kc.a(4, f, "initSettings, Gender = " + ((int) this.r));
        this.s = (Long) lgVarA.a("Age");
        lgVarA.a("Age", (lh.a) this);
        kc.a(4, f, "initSettings, BirthDate = " + this.s);
        this.D = ((Boolean) lgVarA.a("analyticsEnabled")).booleanValue();
        lgVarA.a("analyticsEnabled", (lh.a) this);
        kc.a(4, f, "initSettings, AnalyticsEnabled = " + this.D);
        this.l = context.getFileStreamPath(k());
        this.m = new jv<>(context.getFileStreamPath(l()), ".yflurryreport.", 1, new la<List<iw>>() { // from class: com.flurry.sdk.iy.10
            @Override // com.flurry.sdk.la
            public kx<List<iw>> a(int i) {
                return new kw(new iw.a());
            }
        });
        c(context);
        a(true);
        if (hi.a().c() != null) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.11
                @Override // com.flurry.sdk.lr
                public void a() {
                    hi.a().c().b();
                }
            });
        }
        jo.a().b(new lr() { // from class: com.flurry.sdk.iy.12
            @Override // com.flurry.sdk.lr
            public void a() {
                iy.this.i();
            }
        });
        jo.a().b(new lr() { // from class: com.flurry.sdk.iy.13
            @Override // com.flurry.sdk.lr
            public void a() {
                iy.this.m();
            }
        });
        if (jc.a().c()) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.14
                @Override // com.flurry.sdk.lr
                public void a() {
                    iy.this.a(true, jb.a().d());
                }
            });
        } else {
            jy.a().a("com.flurry.android.sdk.IdProviderFinishedEvent", this.F);
        }
    }

    public synchronized void a(Context context) {
        if (hi.a().e() != null) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.15
                @Override // com.flurry.sdk.lr
                public void a() {
                    hi.a().e().e();
                }
            });
        }
        if (this.D && hi.a().c() != null) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.16
                @Override // com.flurry.sdk.lr
                public void a() {
                    hi.a().c().c();
                }
            });
        }
    }

    public synchronized void b(Context context) {
        a(false);
        final long jD = jb.a().d();
        final long jF = jb.a().f();
        final long jH = jb.a().h();
        final int iA = jb.a().l().a();
        b(jb.a().f());
        if (this.D && hi.a().c() != null) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.2
                @Override // com.flurry.sdk.lr
                public void a() {
                    hi.a().c().a(jD);
                }
            });
        }
        jo.a().b(new lr() { // from class: com.flurry.sdk.iy.3
            @Override // com.flurry.sdk.lr
            public void a() {
                iy.this.n();
            }
        });
        if (jc.a().c()) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.4
                @Override // com.flurry.sdk.lr
                public void a() {
                    iw iwVarA = iy.this.a(jD, jF, jH, iA);
                    iy.this.t.clear();
                    iy.this.t.add(iwVarA);
                    iy.this.c();
                }
            });
        }
    }

    public synchronized void a(final long j) {
        jy.a().a(this.F);
        jo.a().b(new lr() { // from class: com.flurry.sdk.iy.5
            @Override // com.flurry.sdk.lr
            public void a() {
                if (iy.this.D && hi.a().c() != null) {
                    hi.a().c().d();
                }
                if (hi.a().e() != null) {
                    jo.a().b(new lr() { // from class: com.flurry.sdk.iy.5.1
                        @Override // com.flurry.sdk.lr
                        public void a() {
                            hi.a().e().d();
                        }
                    });
                }
            }
        });
        if (jc.a().c()) {
            jo.a().b(new lr() { // from class: com.flurry.sdk.iy.6
                @Override // com.flurry.sdk.lr
                public void a() {
                    iy.this.a(false, j);
                }
            });
        }
        lg.a().b("Gender", (lh.a) this);
        lg.a().b("UserId", (lh.a) this);
        lg.a().b("Age", (lh.a) this);
        lg.a().b("LogEvents", (lh.a) this);
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        switch (str) {
            case "LogEvents":
                this.p = ((Boolean) obj).booleanValue();
                kc.a(4, f, "onSettingUpdate, LogEvents = " + this.p);
                break;
            case "UserId":
                this.q = (String) obj;
                kc.a(4, f, "onSettingUpdate, UserId = " + this.q);
                break;
            case "Gender":
                this.r = ((Byte) obj).byteValue();
                kc.a(4, f, "onSettingUpdate, Gender = " + ((int) this.r));
                break;
            case "Age":
                this.s = (Long) obj;
                kc.a(4, f, "onSettingUpdate, Birthdate = " + this.s);
                break;
            case "analyticsEnabled":
                this.D = ((Boolean) obj).booleanValue();
                kc.a(4, f, "onSettingUpdate, AnalyticsEnabled = " + this.D);
                break;
            default:
                kc.a(6, f, "onSettingUpdate internal error!");
                break;
        }
    }

    public void a() {
        this.n = true;
    }

    private void c(Context context) {
        Bundle extras;
        if ((context instanceof Activity) && (extras = ((Activity) context).getIntent().getExtras()) != null) {
            kc.a(3, f, "Launch Options Bundle is present " + extras.toString());
            for (String str : extras.keySet()) {
                if (str != null) {
                    Object obj = extras.get(str);
                    String string = obj != null ? obj.toString() : "null";
                    this.u.put(str, new ArrayList(Arrays.asList(string)));
                    kc.a(3, f, "Launch options Key: " + str + ". Its value: " + string);
                }
            }
        }
    }

    @TargetApi(18)
    private void a(boolean z) {
        boolean z2;
        int intExtra;
        int i = -1;
        if (z) {
            this.v.put("boot.time", Long.toString(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 18) {
                this.v.put("disk.size.total.internal", Long.toString(statFs.getAvailableBlocksLong()));
                this.v.put("disk.size.available.internal", Long.toString(statFs.getAvailableBlocksLong()));
                this.v.put("disk.size.total.external", Long.toString(statFs2.getAvailableBlocksLong()));
                this.v.put("disk.size.available.external", Long.toString(statFs2.getAvailableBlocksLong()));
            } else {
                this.v.put("disk.size.total.internal", Long.toString(statFs.getAvailableBlocks()));
                this.v.put("disk.size.available.internal", Long.toString(statFs.getAvailableBlocks()));
                this.v.put("disk.size.total.external", Long.toString(statFs2.getAvailableBlocks()));
                this.v.put("disk.size.available.external", Long.toString(statFs2.getAvailableBlocks()));
            }
            this.v.put("carrier.name", jj.a().c());
            this.v.put("carrier.details", jj.a().d());
        }
        ActivityManager activityManager = (ActivityManager) jo.a().c().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        this.v.put("memory.available" + (z ? ".start" : ".end"), Long.toString(memoryInfo.availMem));
        if (Build.VERSION.SDK_INT >= 16) {
            this.v.put("memory.total" + (z ? ".start" : ".end"), Long.toString(memoryInfo.availMem));
        }
        Intent intentRegisterReceiver = jo.a().c().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
            z2 = intExtra2 == 2 || intExtra2 == 5;
            int intExtra3 = intentRegisterReceiver.getIntExtra("level", -1);
            intExtra = intentRegisterReceiver.getIntExtra("scale", -1);
            i = intExtra3;
        } else {
            z2 = false;
            intExtra = -1;
        }
        float f2 = i / intExtra;
        this.v.put("battery.charging" + (z ? ".start" : ".end"), Boolean.toString(z2));
        this.v.put("battery.remaining" + (z ? ".start" : ".end"), Float.toString(f2));
    }

    private synchronized void b(long j) {
        for (it itVar : this.x) {
            if (itVar.a() && !itVar.b()) {
                itVar.a(j);
            }
        }
    }

    synchronized iw a(long j, long j2, long j3, int i) {
        iw iwVar;
        ix ixVar = new ix();
        ixVar.a(jl.a().e());
        ixVar.a(j);
        ixVar.b(j2);
        ixVar.c(j3);
        ixVar.a(this.v);
        ixVar.b(jb.a().i());
        ixVar.c(jb.a().j());
        ixVar.b(jb.a().k());
        ixVar.d(jf.a().c());
        ixVar.e(jf.a().d());
        ixVar.a(i);
        ixVar.b(ln.j());
        ixVar.f(d());
        ixVar.a(jg.a().e());
        ixVar.c(h());
        ixVar.a(this.r);
        ixVar.a(this.s);
        ixVar.c(g());
        ixVar.a(e());
        ixVar.a(this.y);
        ixVar.b(f());
        ixVar.d(this.B);
        try {
            iwVar = new iw(ixVar);
        } catch (IOException e2) {
            kc.a(5, f, "Error creating analytics session report: " + e2);
            iwVar = null;
        }
        if (iwVar == null) {
            kc.e(f, "New session report wasn't created");
        }
        return iwVar;
    }

    public synchronized void b() {
        this.C++;
    }

    public synchronized FlurryEventRecordStatus a(String str, String str2, Map<String, String> map, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatusA;
        flurryEventRecordStatusA = FlurryEventRecordStatus.kFlurryEventFailed;
        if (map != null && !TextUtils.isEmpty(str2)) {
            map.put("\ue8ffsid+Tumblr", str2);
            flurryEventRecordStatusA = a(str, map, false);
            kc.a(5, f, "logEvent status for syndication:" + flurryEventRecordStatusA);
        }
        return flurryEventRecordStatusA;
    }

    public synchronized FlurryEventRecordStatus a(String str, Map<String, String> map, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatus;
        FlurryEventRecordStatus flurryEventRecordStatus2 = FlurryEventRecordStatus.kFlurryEventRecorded;
        if (!this.D) {
            flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventAnalyticsDisabled;
            kc.e(f, "Analytics has been disabled, not logging event.");
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - jb.a().e();
            final String strB = lp.b(str);
            if (strB.length() == 0) {
                flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
            } else {
                is isVar = this.w.get(strB);
                if (isVar == null) {
                    if (this.w.size() < f291a) {
                        is isVar2 = new is();
                        isVar2.f281a = 1;
                        this.w.put(strB, isVar2);
                        kc.e(f, "Event count started: " + strB);
                        flurryEventRecordStatus = flurryEventRecordStatus2;
                    } else {
                        kc.e(f, "Too many different events. Event not counted: " + strB);
                        flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventUniqueCountExceeded;
                    }
                } else {
                    isVar.f281a++;
                    kc.e(f, "Event count incremented: " + strB);
                    flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventRecorded;
                }
                if (this.p && this.x.size() < c && this.z < d) {
                    final Map<String, String> mapEmptyMap = map == null ? Collections.emptyMap() : map;
                    if (mapEmptyMap.size() > b) {
                        kc.e(f, "MaxEventParams exceeded: " + mapEmptyMap.size());
                        flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventParamsCountExceeded;
                    } else {
                        it itVar = new it(o(), strB, mapEmptyMap, jElapsedRealtime, z);
                        if (itVar.d() + this.z <= d) {
                            this.x.add(itVar);
                            this.z = itVar.d() + this.z;
                            flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventRecorded;
                            if (this.D && hi.a().c() != null) {
                                jo.a().b(new Runnable() { // from class: com.flurry.sdk.iy.7
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        hi.a().c().a(strB, mapEmptyMap);
                                    }
                                });
                            }
                        } else {
                            this.z = d;
                            this.y = false;
                            kc.e(f, "Event Log size exceeded. No more event details logged.");
                            flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventLogCountExceeded;
                        }
                    }
                } else {
                    this.y = false;
                }
            }
        }
        return flurryEventRecordStatus;
    }

    public synchronized void a(String str, Map<String, String> map) {
        for (it itVar : this.x) {
            if (itVar.a(str)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jb.a().e();
                if (map != null && map.size() > 0 && this.z < d) {
                    int iD = this.z - itVar.d();
                    HashMap map2 = new HashMap(itVar.c());
                    itVar.a(map);
                    if (itVar.d() + iD <= d) {
                        if (itVar.c().size() > b) {
                            kc.e(f, "MaxEventParams exceeded on endEvent: " + itVar.c().size());
                            itVar.b(map2);
                        } else {
                            this.z = iD + itVar.d();
                        }
                    } else {
                        itVar.b(map2);
                        this.y = false;
                        this.z = d;
                        kc.e(f, "Event Log size exceeded. No more event details logged.");
                    }
                }
                itVar.a(jElapsedRealtime);
                break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    public synchronized void a(String str, String str2, String str3, Throwable th) {
        boolean z;
        int i = 0;
        synchronized (this) {
            if (str == null) {
                z = false;
            } else if ("uncaught".equals(str)) {
                z = true;
            } else {
                z = false;
            }
            this.B++;
            if (this.A.size() < e) {
                ir irVar = new ir(p(), Long.valueOf(System.currentTimeMillis()).longValue(), str, str2, str3, th);
                this.A.add(irVar);
                kc.e(f, "Error logged: " + irVar.c());
            } else if (z) {
                while (true) {
                    int i2 = i;
                    if (i2 >= this.A.size()) {
                        break;
                    }
                    ir irVar2 = this.A.get(i2);
                    if (irVar2.c() == null || "uncaught".equals(irVar2.c())) {
                        i = i2 + 1;
                    } else {
                        this.A.set(i2, new ir(p(), Long.valueOf(System.currentTimeMillis()).longValue(), str, str2, str3, th));
                        break;
                    }
                }
            } else {
                kc.e(f, "Max errors logged. No more errors logged.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, long j) {
        byte[] bArrA;
        if (!this.D) {
            kc.a(3, f, "Analytics disabled, not sending agent report.");
        } else if (z || !this.t.isEmpty()) {
            kc.a(3, f, "generating agent report");
            try {
                bArrA = new iu(jo.a().d(), jl.a().e(), this.n, jc.a().e(), this.o, j, this.t, jc.a().h(), this.E.a(false), this.u, jq.a().c(), System.currentTimeMillis()).a();
            } catch (Exception e2) {
                kc.e(f, "Exception while generating report: " + e2);
                bArrA = null;
            }
            if (bArrA == null) {
                kc.e(f, "Error generating report");
            } else {
                kc.a(3, f, "generated report of size " + bArrA.length + " with " + this.t.size() + " reports.");
                hi.a().d().b(bArrA, jo.a().d(), "" + jp.a());
            }
            j();
        }
    }

    public synchronized void c() {
        kc.a(4, f, "Saving persistent agent data.");
        this.m.a(this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        kc.a(4, f, "Loading persistent session report data.");
        List<iw> listA = this.m.a();
        if (listA != null) {
            this.t.addAll(listA);
        } else if (this.l.exists()) {
            kc.a(4, f, "Legacy persistent agent data found, converting.");
            iz izVarA = hl.a(this.l);
            if (izVarA != null) {
                boolean zA = izVarA.a();
                long jB = izVarA.b();
                if (jB <= 0) {
                    jB = jb.a().d();
                }
                this.n = zA;
                this.o = jB;
                n();
                List<iw> listC = izVarA.c();
                if (listC != null) {
                    this.t.addAll(listC);
                }
            }
            this.l.delete();
            c();
        }
    }

    private void j() {
        this.t.clear();
        this.m.b();
    }

    private String k() {
        return ".flurryagent." + Integer.toString(jo.a().d().hashCode(), 16);
    }

    private String l() {
        return ".yflurryreport." + Long.toString(lp.i(jo.a().d()), 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        SharedPreferences sharedPreferences = jo.a().c().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0);
        this.n = sharedPreferences.getBoolean("com.flurry.sdk.previous_successful_report", false);
        this.o = sharedPreferences.getLong("com.flurry.sdk.initial_run_time", jb.a().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        SharedPreferences.Editor editorEdit = jo.a().c().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        editorEdit.putBoolean("com.flurry.sdk.previous_successful_report", this.n);
        editorEdit.putLong("com.flurry.sdk.initial_run_time", this.o);
        editorEdit.commit();
    }

    private int o() {
        return this.g.incrementAndGet();
    }

    private int p() {
        return this.h.incrementAndGet();
    }

    String d() {
        return this.q == null ? "" : this.q;
    }

    List<it> e() {
        return this.x;
    }

    List<ir> f() {
        return this.A;
    }

    Map<String, is> g() {
        return this.w;
    }

    int h() {
        return this.C;
    }
}
