package com.jirbo.adcolony;

import com.facebook.GraphResponse;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareConstants;
import com.immersion.hapticmediasdk.HapticContentSDK;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class u implements ADCDownload.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f753a;
    ArrayList<a> b = new ArrayList<>();
    ArrayList<a> c = new ArrayList<>();
    int d = 0;
    boolean e = false;

    u(d dVar) {
        this.f753a = dVar;
    }

    void a(String str, AdColonyAd adColonyAd) {
        if (this.f753a != null && this.f753a.b != null && this.f753a.b.j != null && this.f753a.b.j.n != null && this.f753a.b.j.n.a(str) != null) {
            l.f711a.a("Ad request for zone ").b((Object) str);
            n.ab abVarA = this.f753a.b.j.n.a(str);
            if (abVarA != null && abVarA.h != null && abVarA.h.f718a != null) {
                ADCData.g gVar = new ADCData.g();
                if (com.jirbo.adcolony.a.ac == 0) {
                    gVar.b("request_denied", false);
                } else {
                    gVar.b("request_denied", true);
                }
                gVar.b("request_denied_reason", com.jirbo.adcolony.a.ac);
                a(ShareConstants.WEB_DIALOG_RESULT_PARAM_REQUEST_ID, abVarA.h.f718a, gVar, adColonyAd);
                l.f711a.a("Tracking ad request - URL : ").b((Object) abVarA.h.f718a);
            }
        }
    }

    void a(String str, ADCData.g gVar) {
        n.f fVar = this.f753a.b.j.k;
        if (fVar != null) {
            a(str, fVar.h.e(str), gVar);
        }
        n.w wVar = this.f753a.b.j.l;
        if (wVar != null) {
            a(str, wVar.d.get(str));
        }
    }

    void b(String str, AdColonyAd adColonyAd) {
        a(str, (ADCData.g) null, adColonyAd);
    }

    void a(String str, ADCData.g gVar, AdColonyAd adColonyAd) {
        if (str == null) {
            l.d.b((Object) "No such event type:").b((Object) str);
            return;
        }
        if (str.equals("start") || str.equals("native_start")) {
            com.jirbo.adcolony.a.l.e.i++;
        }
        if (gVar == null) {
            gVar = new ADCData.g();
            gVar.b("replay", adColonyAd.s);
        }
        gVar.b("s_imp_count", com.jirbo.adcolony.a.l.e.i);
        a(str, adColonyAd.i.t.D.e(str), gVar, adColonyAd);
        a(str, adColonyAd.i.q.C.get(str));
    }

    void a(String str, String str2, ADCData.g gVar) {
        a(str, str2, gVar, null);
    }

    void a(String str, String str2, ADCData.g gVar, AdColonyAd adColonyAd) {
        if (str2 != null && !str2.equals("")) {
            if (gVar == null) {
                gVar = new ADCData.g();
            }
            String strB = ab.b();
            if (adColonyAd != null) {
                gVar.b("asi", adColonyAd.l);
            }
            gVar.b("sid", this.f753a.e.j);
            gVar.b("guid", strB);
            gVar.b("guid_key", ab.b(strB + "DUBu6wJ27y6xs7VWmNDw67DD"));
            a aVar = new a();
            aVar.f754a = str;
            aVar.b = str2;
            l.f711a.b((Object) "EVENT ---------------------------");
            l.f711a.a("EVENT - TYPE = ").b((Object) str);
            l.f711a.a("EVENT - URL  = ").b((Object) str2);
            aVar.c = gVar.q();
            if (str.equals("reward_v4vc")) {
                aVar.d = gVar.e("v4vc_name");
                aVar.h = gVar.g("v4vc_amount");
            }
            this.b.add(aVar);
            this.e = true;
            com.jirbo.adcolony.a.r = true;
        }
    }

    void a(String str, ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < arrayList.size()) {
                    String str2 = arrayList.get(i2);
                    a aVar = new a();
                    aVar.f754a = str;
                    aVar.b = str2;
                    aVar.k = true;
                    this.b.add(aVar);
                    i = i2 + 1;
                } else {
                    this.e = true;
                    com.jirbo.adcolony.a.r = true;
                    return;
                }
            }
        }
    }

    void a(double d, AdColonyAd adColonyAd) {
        double d2 = adColonyAd.n;
        if (d >= d2) {
            if (d2 < 0.25d && d >= 0.25d) {
                if (AdColony.isZoneV4VC(adColonyAd.g) || !adColonyAd.k.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)) {
                    b("first_quartile", adColonyAd);
                } else {
                    b("native_first_quartile", adColonyAd);
                }
            }
            if (d2 < 0.5d && d >= 0.5d) {
                if (AdColony.isZoneV4VC(adColonyAd.g) || !adColonyAd.k.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)) {
                    b("midpoint", adColonyAd);
                } else {
                    b("native_midpoint", adColonyAd);
                }
            }
            if (d2 < 0.75d && d >= 0.75d) {
                if (AdColony.isZoneV4VC(adColonyAd.g) || !adColonyAd.k.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)) {
                    b("third_quartile", adColonyAd);
                } else {
                    b("native_third_quartile", adColonyAd);
                }
            }
            if (d2 < 1.0d && d >= 1.0d && !adColonyAd.k.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)) {
                l.f711a.a("Tracking ad event - complete");
                ADCData.g gVar = new ADCData.g();
                if (adColonyAd.r) {
                    gVar.b("ad_slot", adColonyAd.h.k.d);
                } else {
                    gVar.b("ad_slot", adColonyAd.h.k.d);
                }
                gVar.b("replay", adColonyAd.s);
                a("complete", gVar, adColonyAd);
            }
            adColonyAd.n = d;
        }
    }

    void a() {
        b();
        this.d = 0;
    }

    void b() {
        com.jirbo.adcolony.a.r = true;
        ADCData.c cVarC = k.c(new f("tracking_info.txt"));
        if (cVarC != null) {
            this.b.clear();
            for (int i = 0; i < cVarC.i(); i++) {
                ADCData.g gVarB = cVarC.b(i);
                a aVar = new a();
                aVar.f754a = gVarB.e("type");
                aVar.b = gVarB.e("url");
                aVar.c = gVarB.a("payload", (String) null);
                aVar.f = gVarB.g("attempts");
                aVar.k = gVarB.h("third_party");
                if (aVar.f754a.equals("v4vc_callback") || aVar.f754a.equals("reward_v4vc")) {
                    aVar.d = gVarB.e("v4vc_name");
                    aVar.h = gVarB.g("v4vc_amount");
                }
                this.b.add(aVar);
            }
        }
        l.f711a.a("Loaded ").a(this.b.size()).b((Object) " events");
    }

    void c() {
        this.c.clear();
        this.c.addAll(this.b);
        this.b.clear();
        ADCData.c cVar = new ADCData.c();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.c.size()) {
                a aVar = this.c.get(i2);
                if (!aVar.i) {
                    this.b.add(aVar);
                    ADCData.g gVar = new ADCData.g();
                    gVar.b("type", aVar.f754a);
                    gVar.b("url", aVar.b);
                    if (aVar.c != null) {
                        gVar.b("payload", aVar.c);
                    }
                    gVar.b("attempts", aVar.f);
                    if (aVar.d != null) {
                        gVar.b("v4vc_name", aVar.d);
                        gVar.b("v4vc_amount", aVar.h);
                    }
                    if (aVar.k) {
                        gVar.b("third_party", true);
                    }
                    cVar.a(gVar);
                }
                i = i2 + 1;
            } else {
                this.c.clear();
                l.f711a.a("Saving tracking_info (").a(this.b.size()).b((Object) " events)");
                k.a(new f("tracking_info.txt"), cVar);
                return;
            }
        }
    }

    void d() {
        if (this.e) {
            this.e = false;
            c();
        }
        e();
    }

    void e() {
        if (this.b.size() != 0) {
            while (this.b.size() > 1000) {
                this.b.remove(this.b.size() - 1);
            }
            if (q.c()) {
                double dC = ab.c();
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 < this.b.size()) {
                        a aVar = this.b.get(i2);
                        if (aVar.e < dC && !aVar.j) {
                            if (this.d != 5) {
                                this.d++;
                                aVar.j = true;
                                if (aVar.f754a.equals("v4vc_callback")) {
                                    com.jirbo.adcolony.a.Y.add(aVar.b);
                                }
                                ADCDownload aDCDownloadA = new ADCDownload(this.f753a, aVar.b, this).a(aVar);
                                if (aVar.k) {
                                    aDCDownloadA.h = true;
                                }
                                if (aVar.c != null) {
                                    aDCDownloadA.a("application/json", aVar.c);
                                }
                                l.b.a("Submitting '").a(aVar.f754a).b((Object) "' event.");
                                aDCDownloadA.b();
                                com.jirbo.adcolony.a.r = true;
                            } else {
                                return;
                            }
                        }
                        i = i2 + 1;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.jirbo.adcolony.ADCDownload.Listener
    public void on_download_finished(ADCDownload download) {
        int i = HapticContentSDK.f15b04440444044404440444;
        com.jirbo.adcolony.a.r = true;
        this.e = true;
        this.d--;
        a aVar = (a) download.e;
        l.f711a.a("on_download_finished - event.type = ").b((Object) aVar.f754a);
        aVar.j = false;
        boolean zEquals = download.i;
        if (zEquals && aVar.c != null) {
            ADCData.g gVarB = k.b(download.n);
            if (gVarB != null) {
                zEquals = gVarB.e("status").equals(GraphResponse.SUCCESS_KEY);
                if (zEquals && aVar.f754a.equals("reward_v4vc")) {
                    if (gVarB.h("v4vc_status")) {
                        String strE = gVarB.e("v4vc_callback");
                        if (strE.length() > 0) {
                            a aVar2 = new a();
                            aVar2.f754a = "v4vc_callback";
                            aVar2.b = strE;
                            aVar2.d = aVar.d;
                            aVar2.h = aVar.h;
                            this.b.add(aVar2);
                        } else {
                            if (com.jirbo.adcolony.a.K != null) {
                                com.jirbo.adcolony.a.K.o = true;
                            }
                            l.f711a.b((Object) "Client-side V4VC success");
                        }
                    } else {
                        l.f711a.b((Object) "Client-side V4VC failure");
                    }
                }
            } else {
                zEquals = false;
            }
        }
        if (zEquals && aVar.f754a.equals("v4vc_callback")) {
            l.f711a.b((Object) "v4vc_callback response:").b((Object) download.n);
            if (download.n.indexOf("vc_success") != -1) {
                if (com.jirbo.adcolony.a.K != null) {
                    com.jirbo.adcolony.a.K.o = true;
                }
                l.f711a.b((Object) "v4vc_callback success");
                this.f753a.a(true, aVar.d, aVar.h);
            } else if (download.n.indexOf("vc_decline") != -1 || download.n.indexOf("vc_noreward") != -1) {
                l.c.a("Server-side V4VC failure: ").b((Object) download.c);
                l.f711a.b((Object) "v4vc_callback declined");
                this.f753a.a(false, "", 0);
            } else {
                l.c.a("Server-side V4VC failure: ").b((Object) download.c);
                zEquals = false;
            }
        }
        if (zEquals) {
            l.f711a.a("Event submission SUCCESS for type: ").b((Object) aVar.f754a);
            aVar.i = true;
        } else {
            l.f711a.a("Event submission FAILED for type: ").a(aVar.f754a).a(" on try ").b(aVar.f + 1);
            aVar.f++;
            if (aVar.f >= 24) {
                l.d.b((Object) "Discarding event after 24 attempts to report.");
                aVar.i = true;
                if (aVar.f754a.equals("v4vc_callback")) {
                    this.f753a.a(false, "", 0);
                }
            } else {
                int i2 = aVar.g > 0 ? aVar.g * 3 : 20;
                if (i2 <= 10000) {
                    i = i2;
                }
                l.f711a.a("Retrying in ").a(i).a(" seconds (attempt ").a(aVar.f).b((Object) ")");
                aVar.g = i;
                aVar.e = ab.c() + ((double) i);
            }
        }
        if (!this.f753a.e.b) {
            c();
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f754a;
        String b;
        String c;
        String d;
        double e;
        int f;
        int g;
        int h;
        boolean i;
        boolean j;
        boolean k;

        a() {
        }
    }
}
