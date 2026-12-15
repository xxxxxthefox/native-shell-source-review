package com.flurry.sdk;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public class iv extends kp implements lh.a {
    private static final String e = iv.class.getSimpleName();
    private static String f = "http://data.flurry.com/aap.do";
    private static String g = "https://data.flurry.com/aap.do";
    private String h;
    private boolean i;

    public iv() {
        this(null);
    }

    public iv(kp.a aVar) {
        super("Analytics", iv.class.getSimpleName());
        this.d = "AnalyticsData_";
        h();
        a(aVar);
    }

    private void h() {
        lg lgVarA = lg.a();
        this.i = ((Boolean) lgVarA.a("UseHttps")).booleanValue();
        lgVarA.a("UseHttps", (lh.a) this);
        kc.a(4, e, "initSettings, UseHttps = " + this.i);
        String str = (String) lgVarA.a("ReportUrl");
        lgVarA.a("ReportUrl", (lh.a) this);
        b(str);
        kc.a(4, e, "initSettings, ReportUrl = " + str);
    }

    public void a() {
        lg.a().b("UseHttps", (lh.a) this);
        lg.a().b("ReportUrl", (lh.a) this);
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        switch (str) {
            case "UseHttps":
                this.i = ((Boolean) obj).booleanValue();
                kc.a(4, e, "onSettingUpdate, UseHttps = " + this.i);
                break;
            case "ReportUrl":
                String str2 = (String) obj;
                b(str2);
                kc.a(4, e, "onSettingUpdate, ReportUrl = " + str2);
                break;
            default:
                kc.a(6, e, "onSettingUpdate internal error!");
                break;
        }
    }

    private void b(String str) {
        if (str != null && !str.endsWith(".do")) {
            kc.a(5, e, "overriding analytics agent report URL without an endpoint, are you sure?");
        }
        this.h = str;
    }

    String b() {
        if (this.h != null) {
            return this.h;
        }
        if (this.i) {
            return g;
        }
        return f;
    }

    @Override // com.flurry.sdk.kp
    protected void a(byte[] bArr, final String str, final String str2) {
        String strB = b();
        kc.a(4, e, "FlurryDataSender: start upload data " + bArr + " with id = " + str + " to " + strB);
        kj kjVar = new kj();
        kjVar.a(strB);
        kjVar.d(100000);
        kjVar.a(kl.a.kPost);
        kjVar.a("Content-Type", "application/octet-stream");
        kjVar.a((kx) new kt());
        kjVar.a(bArr);
        kjVar.a((kj.a) new kj.a<byte[], Void>() { // from class: com.flurry.sdk.iv.1
            @Override // com.flurry.sdk.kj.a
            public void a(kj<byte[], Void> kjVar2, Void r7) {
                final int iH = kjVar2.h();
                if (iH > 0) {
                    kc.e(iv.e, "Analytics report sent.");
                    kc.a(3, iv.e, "FlurryDataSender: report " + str + " sent. HTTP response: " + iH);
                    if (kc.c() <= 3 && kc.d()) {
                        jo.a().a(new Runnable() { // from class: com.flurry.sdk.iv.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(jo.a().c(), "SD HTTP Response Code: " + iH, 0).show();
                            }
                        });
                    }
                    iv.this.a(str, str2, iH);
                    iv.this.e();
                    return;
                }
                iv.this.b(str, str2);
            }
        });
        jm.a().a(this, kjVar);
    }

    @Override // com.flurry.sdk.kp
    protected void a(String str, String str2, final int i) {
        a(new lr() { // from class: com.flurry.sdk.iv.2
            @Override // com.flurry.sdk.lr
            public void a() {
                if (i == 200) {
                    hi.a().f();
                }
            }
        });
        super.a(str, str2, i);
    }
}
