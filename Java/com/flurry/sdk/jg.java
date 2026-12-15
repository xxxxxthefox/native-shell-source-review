package com.flurry.sdk;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class jg implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jg f322a;
    private static final String b = jg.class.getSimpleName();
    private boolean g;
    private Location h;
    private Location l;
    private final int c = 3;
    private final long d = 10000;
    private final long e = 90000;
    private final long f = 0;
    private long i = 0;
    private boolean m = false;
    private int n = 0;
    private jx<lj> o = new jx<lj>() { // from class: com.flurry.sdk.jg.1
        @Override // com.flurry.sdk.jx
        public void a(lj ljVar) {
            if (jg.this.i > 0 && jg.this.i < System.currentTimeMillis()) {
                kc.a(4, jg.b, "No location received in 90 seconds , stopping LocationManager");
                jg.this.h();
            }
        }
    };
    private LocationManager j = (LocationManager) jo.a().c().getSystemService("location");
    private a k = new a();

    static /* synthetic */ int c(jg jgVar) {
        int i = jgVar.n + 1;
        jgVar.n = i;
        return i;
    }

    public static synchronized jg a() {
        if (f322a == null) {
            f322a = new jg();
        }
        return f322a;
    }

    public static void b() {
        if (f322a != null) {
            lg.a().b("ReportLocation", (lh.a) f322a);
            lg.a().b("ExplicitLocation", (lh.a) f322a);
        }
        f322a = null;
    }

    private jg() {
        lg lgVarA = lg.a();
        this.g = ((Boolean) lgVarA.a("ReportLocation")).booleanValue();
        lgVarA.a("ReportLocation", (lh.a) this);
        kc.a(4, b, "initSettings, ReportLocation = " + this.g);
        this.h = (Location) lgVarA.a("ExplicitLocation");
        lgVarA.a("ExplicitLocation", (lh.a) this);
        kc.a(4, b, "initSettings, ExplicitLocation = " + this.h);
    }

    public synchronized void c() {
        kc.a(4, b, "Location update requested");
        if (this.n < 3) {
            g();
        }
    }

    public synchronized void d() {
        kc.a(4, b, "Stop update location requested");
        h();
    }

    public Location e() {
        String strJ;
        Location location = null;
        if (this.h != null) {
            return this.h;
        }
        if (this.g) {
            Context contextC = jo.a().c();
            if (!a(contextC) && !b(contextC)) {
                return null;
            }
            if (a(contextC)) {
                strJ = i();
            } else {
                strJ = b(contextC) ? j() : null;
            }
            if (strJ != null) {
                Location locationB = b(strJ);
                if (locationB != null) {
                    this.l = locationB;
                }
                location = this.l;
            }
        }
        kc.a(4, b, "getLocation() = " + location);
        return location;
    }

    private void g() {
        if (!this.m && this.g && this.h == null) {
            Context contextC = jo.a().c();
            if (contextC.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || contextC.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                this.n = 0;
                String strJ = null;
                if (a(contextC)) {
                    strJ = i();
                } else if (b(contextC)) {
                    strJ = j();
                }
                a(strJ);
                this.l = b(strJ);
                this.i = System.currentTimeMillis() + 90000;
                k();
                this.m = true;
                kc.a(4, b, "LocationProvider started");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.m) {
            this.j.removeUpdates(this.k);
            this.n = 0;
            this.i = 0L;
            l();
            this.m = false;
            kc.a(4, b, "LocationProvider stopped");
        }
    }

    private String i() {
        return "passive";
    }

    private String j() {
        return "network";
    }

    private boolean a(Context context) {
        return context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private boolean b(Context context) {
        return context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.j.requestLocationUpdates(str, 10000L, 0.0f, this.k, Looper.getMainLooper());
        }
    }

    private Location b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.j.getLastKnownLocation(str);
    }

    private void k() {
        kc.a(4, b, "Register location timer");
        lk.a().a(this.o);
    }

    private void l() {
        kc.a(4, b, "Unregister location timer");
        lk.a().b(this.o);
    }

    class a implements LocationListener {
        public a() {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                jg.this.l = location;
            }
            if (jg.c(jg.this) >= 3) {
                kc.a(4, jg.b, "Max location reports reached, stopping");
                jg.this.h();
            }
        }
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        switch (str) {
            case "ReportLocation":
                this.g = ((Boolean) obj).booleanValue();
                kc.a(4, b, "onSettingUpdate, ReportLocation = " + this.g);
                break;
            case "ExplicitLocation":
                this.h = (Location) obj;
                kc.a(4, b, "onSettingUpdate, ExplicitLocation = " + this.h);
                break;
            default:
                kc.a(6, b, "LocationProvider internal error! Had to be LocationCriteria, ReportLocation or ExplicitLocation key.");
                break;
        }
    }
}
