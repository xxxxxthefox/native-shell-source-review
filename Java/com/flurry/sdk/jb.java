package com.flurry.sdk;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class jb implements kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f313a = jb.class.getSimpleName();

    public static synchronized jb a() {
        return (jb) jo.a().a(jb.class);
    }

    @Override // com.flurry.sdk.kf
    public void a(Context context) {
        lb.a(jn.class);
        jy.a();
        lk.a();
        lg.a();
        jq.a();
        ji.a();
        jc.a();
        jj.a();
        jg.a();
        jc.a();
        jl.a();
        jf.a();
        jm.a();
    }

    @Override // com.flurry.sdk.kf
    public void b() {
        jm.b();
        jf.b();
        jl.b();
        jc.b();
        jg.b();
        jj.b();
        jc.b();
        ji.b();
        jq.b();
        lg.b();
        lk.b();
        jy.b();
        lb.b(jn.class);
    }

    public String c() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return null;
        }
        return jnVarM.b();
    }

    public long d() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return 0L;
        }
        return jnVarM.c();
    }

    public long e() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return 0L;
        }
        return jnVarM.d();
    }

    public long f() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return -1L;
        }
        return jnVarM.e();
    }

    public long g() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return 0L;
        }
        return jnVarM.g();
    }

    public long h() {
        jn jnVarM = m();
        if (jnVarM == null) {
            return 0L;
        }
        return jnVarM.f();
    }

    public void a(String str) {
        jn jnVarM = m();
        if (jnVarM != null) {
            jnVarM.a(str);
        }
    }

    public String i() {
        jn jnVarM = m();
        if (jnVarM != null) {
            return jnVarM.h();
        }
        return null;
    }

    public void b(String str) {
        jn jnVarM = m();
        if (jnVarM != null) {
            jnVarM.b(str);
        }
    }

    public String j() {
        jn jnVarM = m();
        if (jnVarM != null) {
            return jnVarM.i();
        }
        return null;
    }

    public void a(String str, String str2) {
        jn jnVarM = m();
        if (jnVarM != null) {
            jnVarM.a(str, str2);
        }
    }

    public Map<String, String> k() {
        jn jnVarM = m();
        if (jnVarM != null) {
            return jnVarM.j();
        }
        return null;
    }

    public ji.a l() {
        return ji.a().d();
    }

    private jn m() {
        return a(ld.a().e());
    }

    private jn a(lb lbVar) {
        if (lbVar == null) {
            return null;
        }
        return (jn) lbVar.c(jn.class);
    }
}
