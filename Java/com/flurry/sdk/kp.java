package com.flurry.sdk;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class kp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f382a;
    kr c;
    Set<String> b = new HashSet();
    protected String d = "defaultDataKey_";
    private jx<jh> e = new jx<jh>() { // from class: com.flurry.sdk.kp.1
        @Override // com.flurry.sdk.jx
        public void a(jh jhVar) {
            kc.a(4, kp.this.f382a, "onNetworkStateChanged : isNetworkEnable = " + jhVar.f325a);
            if (jhVar.f325a) {
                kp.this.e();
            }
        }
    };

    public interface a {
        void a();
    }

    protected abstract void a(byte[] bArr, String str, String str2);

    public kp(String str, String str2) {
        this.f382a = str2;
        jy.a().a("com.flurry.android.sdk.NetworkStateEvent", this.e);
        a(str);
    }

    protected void a(lr lrVar) {
        jo.a().b(lrVar);
    }

    protected void a(final String str) {
        a(new lr() { // from class: com.flurry.sdk.kp.2
            @Override // com.flurry.sdk.lr
            public void a() {
                kp.this.c = new kr(str);
            }
        });
    }

    public void b(byte[] bArr, String str, String str2) {
        a(bArr, str, str2, null);
    }

    public void a(byte[] bArr, String str, String str2, a aVar) {
        if (bArr == null || bArr.length == 0) {
            kc.a(6, this.f382a, "Report that has to be sent is EMPTY or NULL");
        } else {
            c(bArr, str, str2);
            a(aVar);
        }
    }

    public int d() {
        return this.b.size();
    }

    protected void c(final byte[] bArr, final String str, final String str2) {
        a(new lr() { // from class: com.flurry.sdk.kp.3
            @Override // com.flurry.sdk.lr
            public void a() throws Throwable {
                kp.this.d(bArr, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        a((a) null);
    }

    protected void a(final a aVar) {
        a(new lr() { // from class: com.flurry.sdk.kp.4
            @Override // com.flurry.sdk.lr
            public void a() {
                kp.this.g();
                if (aVar != null) {
                    aVar.a();
                }
            }
        });
    }

    protected boolean f() {
        return d() <= 5;
    }

    public String a(String str, String str2) {
        return this.d + str + "_" + str2;
    }

    protected void d(byte[] bArr, String str, String str2) throws Throwable {
        String strA = a(str, str2);
        kq kqVar = new kq(bArr);
        String strA2 = kqVar.a();
        new jv(jo.a().c().getFileStreamPath(kq.a(strA2)), ".yflurrydatasenderblock.", 1, new la<kq>() { // from class: com.flurry.sdk.kp.5
            @Override // com.flurry.sdk.la
            public kx<kq> a(int i) {
                return new kq.a();
            }
        }).a(kqVar);
        kc.a(5, this.f382a, "Saving Block File " + strA2 + " at " + jo.a().c().getFileStreamPath(kq.a(strA2)));
        this.c.a(kqVar, strA);
    }

    protected void g() {
        if (!ji.a().c()) {
            kc.a(5, this.f382a, "Reports were not sent! No Internet connection!");
            return;
        }
        List<String> listA = this.c.a();
        if (listA == null || listA.isEmpty()) {
            kc.a(4, this.f382a, "No more reports to send.");
            return;
        }
        for (String str : listA) {
            if (f()) {
                List<String> listC = this.c.c(str);
                kc.a(4, this.f382a, "Number of not sent blocks = " + listC.size());
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= listC.size()) {
                        break;
                    }
                    String str2 = listC.get(i2);
                    if (!this.b.contains(str2)) {
                        if (!f()) {
                            break;
                        }
                        kq kqVar = (kq) new jv(jo.a().c().getFileStreamPath(kq.a(str2)), ".yflurrydatasenderblock.", 1, new la<kq>() { // from class: com.flurry.sdk.kp.6
                            @Override // com.flurry.sdk.la
                            public kx<kq> a(int i3) {
                                return new kq.a();
                            }
                        }).a();
                        if (kqVar == null) {
                            kc.a(6, this.f382a, "Internal ERROR! Cannot read!");
                            this.c.a(str2, str);
                        } else {
                            byte[] bArrB = kqVar.b();
                            if (bArrB == null || bArrB.length == 0) {
                                kc.a(6, this.f382a, "Internal ERROR! Report is empty!");
                                this.c.a(str2, str);
                            } else {
                                kc.a(5, this.f382a, "Reading block info " + str2);
                                this.b.add(str2);
                                a(bArrB, str2, str);
                            }
                        }
                    }
                    i = i2 + 1;
                }
            } else {
                return;
            }
        }
    }

    protected void a(final String str, final String str2, int i) {
        a(new lr() { // from class: com.flurry.sdk.kp.7
            @Override // com.flurry.sdk.lr
            public void a() {
                if (!kp.this.c.a(str, str2)) {
                    kc.a(6, kp.this.f382a, "Internal error. Block wasn't deleted with id = " + str);
                }
                if (!kp.this.b.remove(str)) {
                    kc.a(6, kp.this.f382a, "Internal error. Block with id = " + str + " was not in progress state");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(final String str, String str2) {
        a(new lr() { // from class: com.flurry.sdk.kp.8
            @Override // com.flurry.sdk.lr
            public void a() {
                if (!kp.this.b.remove(str)) {
                    kc.a(6, kp.this.f382a, "Internal error. Block with id = " + str + " was not in progress state");
                }
            }
        });
    }

    protected void c(String str, String str2) {
        if (!this.c.a(str, str2)) {
            kc.a(6, this.f382a, "Internal error. Block wasn't deleted with id = " + str);
        }
        if (!this.b.remove(str)) {
            kc.a(6, this.f382a, "Internal error. Block with id = " + str + " was not in progress state");
        }
    }
}
