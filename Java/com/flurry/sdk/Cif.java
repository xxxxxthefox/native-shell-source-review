package com.flurry.sdk;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.flurry.sdk.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Cif extends ko<ig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f247a;
    private static final String b = Cif.class.getSimpleName();

    public Cif() {
        a(30000L);
    }

    @Override // com.flurry.sdk.ko
    protected jv<List<ig>> a() {
        return new jv<>(jo.a().c().getFileStreamPath(".yflurryanpulsecallbackreporter"), ".yflurryanpulsecallbackreporter", 2, new la<List<ig>>() { // from class: com.flurry.sdk.if.1
            @Override // com.flurry.sdk.la
            public kx<List<ig>> a(int i) {
                return new kw(new ig.a());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.flurry.sdk.ko
    public void a(final ig igVar) {
        kc.a(3, b, "Sending next pulse report to " + igVar.i() + " at: " + igVar.t());
        long jD = jb.a().d();
        if (jD == 0) {
            jD = f247a;
        }
        long jG = jb.a().g();
        if (jG == 0) {
            jG = System.currentTimeMillis() - jD;
        }
        final ih ihVar = new ih(igVar, jD, jG, igVar.r());
        kj kjVar = new kj();
        kjVar.a(igVar.t());
        kjVar.d(100000);
        if (igVar.f().equals(in.POST)) {
            kjVar.a((kx) new kt());
            if (igVar.l() != null) {
                kjVar.a(igVar.l().getBytes());
            }
            kjVar.a(kl.a.kPost);
        } else {
            kjVar.a(kl.a.kGet);
        }
        kjVar.a(igVar.j() * 1000);
        kjVar.b(igVar.k() * 1000);
        kjVar.c(true);
        kjVar.a(true);
        kjVar.c((igVar.j() + igVar.k()) * 1000);
        Map<String, String> mapH = igVar.h();
        if (mapH != null) {
            for (String str : igVar.h().keySet()) {
                kjVar.a(str, mapH.get(str));
            }
        }
        kjVar.b(false);
        kjVar.a((kj.a) new kj.a<byte[], String>() { // from class: com.flurry.sdk.if.2
            @Override // com.flurry.sdk.kj.a
            public void a(kj<byte[], String> kjVar2, String str2) {
                kc.a(3, Cif.b, "Pulse report to " + igVar.i() + " for " + igVar.m() + ", HTTP status code is: " + kjVar2.h());
                int iH = kjVar2.h();
                ihVar.a((int) kjVar2.c());
                ihVar.e = iH;
                if (!kjVar2.f()) {
                    Exception excJ = kjVar2.j();
                    if (!kjVar2.d()) {
                        kc.a(3, Cif.b, "Error occured when trying to connect to: " + igVar.i() + ". Exception: " + excJ.getMessage());
                        Cif.this.a(ihVar, igVar, str2);
                        return;
                    } else {
                        if (kjVar2.i()) {
                            kc.a(3, Cif.b, "Timeout occured when trying to connect to: " + igVar.i() + ". Exception: " + kjVar2.j().getMessage());
                        } else {
                            kc.a(3, Cif.b, "Manually managed http request timeout occured for: " + igVar.i());
                        }
                        Cif.this.b(ihVar, igVar);
                        return;
                    }
                }
                if (iH >= 200 && iH < 300) {
                    Cif.this.a(ihVar, igVar);
                } else if (iH < 300 || iH >= 400) {
                    kc.a(3, Cif.b, igVar.m() + " report failed sending to : " + igVar.i());
                    Cif.this.a(ihVar, igVar, str2);
                } else {
                    Cif.this.a(ihVar, igVar, kjVar2);
                }
            }
        });
        jm.a().a(this, kjVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ih ihVar, ig igVar) {
        kc.a(3, b, igVar.m() + " report sent successfully to : " + igVar.i());
        ij.a().a(ihVar);
        c(igVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ih ihVar, ig igVar, kj kjVar) {
        String strB = null;
        List<String> listB = kjVar.b("Location");
        if (listB != null && listB.size() > 0) {
            strB = lt.b(listB.get(0), igVar.s());
        }
        boolean zA = ij.a().a(ihVar, strB);
        if (zA) {
            kc.a(3, b, "Received redirect url. Retrying: " + strB);
        } else {
            kc.a(3, b, "Received redirect url. Retrying: " + zA);
        }
        if (zA) {
            igVar.c(strB);
            kjVar.a(strB);
            kjVar.c("Location");
            jm.a().a(this, kjVar);
            return;
        }
        c(igVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ih ihVar, ig igVar, String str) {
        boolean zB = ij.a().b(ihVar, str);
        kc.a(3, b, "Failed report retrying: " + zB);
        if (zB) {
            d(igVar);
        } else {
            c(igVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ih ihVar, ig igVar) {
        ij.a().b(ihVar);
        c(igVar);
    }

    @Override // com.flurry.sdk.ko
    protected synchronized void a(List<ig> list) {
        ij.a().d();
    }

    @Override // com.flurry.sdk.ko
    protected synchronized void b(List<ig> list) {
        List<ik> listE = ij.a().e();
        if (listE != null && listE.size() != 0) {
            kc.a(3, b, "Restoring " + listE.size() + " from report queue.");
            Iterator<ik> it = listE.iterator();
            while (it.hasNext()) {
                ij.a().b(it.next());
            }
            Iterator<ik> it2 = ij.a().c().iterator();
            while (it2.hasNext()) {
                for (ig igVar : it2.next().d()) {
                    if (!igVar.n()) {
                        kc.a(3, b, "Callback for " + igVar.m() + " to " + igVar.i() + " not completed.  Adding to reporter queue.");
                        list.add(igVar);
                    }
                }
            }
        }
    }
}
