package com.jirbo.adcolony;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class ag implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f684a;
    int b;
    int c;
    int d;

    ag() {
        this.f684a = "";
    }

    ag(String str) {
        this.f684a = "";
        this.f684a = str;
    }

    boolean a(ADCData.g gVar) {
        if (gVar == null) {
            return false;
        }
        this.f684a = gVar.a("uuid", "error");
        this.b = gVar.g("skipped_plays");
        this.c = gVar.g("play_order_index");
        return true;
    }

    ADCData.g a() {
        ADCData.g gVar = new ADCData.g();
        gVar.b("uuid", this.f684a);
        gVar.b("skipped_plays", this.b);
        gVar.b("play_order_index", this.c);
        return gVar;
    }
}
