package com.google.ads.interactivemedia.v3.b.b;

import android.util.Log;
import com.google.ads.interactivemedia.v3.api.Ad;
import java.net.URI;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f544a;
    public boolean b = false;
    public int[] c = {-2013265920, -2013265920};
    public int d = -1728053248;
    public int e = 1;
    public int f = 1728053247;
    public int g = 1;
    public String h = "Advertisement";
    public int i = -3355444;
    public String j = "Arial";
    public int k = 12;
    public int l = 4;
    public boolean m = true;
    public String n = "···";
    public String o;
    public int p;
    public float q;

    public d() {
        String strValueOf = String.valueOf(this.n);
        this.o = strValueOf.length() != 0 ? "Learn More ".concat(strValueOf) : new String("Learn More ");
        this.p = -3355444;
        this.q = 16.0f;
    }

    public static d a(Ad ad) {
        if (f544a != null) {
            return f544a;
        }
        d dVar = new d();
        dVar.b = ad.isSkippable();
        a(dVar, ad);
        return dVar;
    }

    static void a(d dVar, Ad ad) {
        String clickThruUrl = ((com.google.ads.interactivemedia.v3.b.a.a) ad).getClickThruUrl();
        try {
            if (com.google.a.a.d.a(clickThruUrl)) {
                throw new Exception();
            }
            new URI(clickThruUrl);
        } catch (Exception e) {
            String strValueOf = String.valueOf(clickThruUrl);
            Log.w("IMASDK", strValueOf.length() != 0 ? "Malformed clickthrough URL: ".concat(strValueOf) : new String("Malformed clickthrough URL: "));
            dVar.m = false;
        }
    }
}
