package com.flurry.sdk;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class kj<RequestObjectType, ResponseObjectType> extends kl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a<RequestObjectType, ResponseObjectType> f364a;
    private RequestObjectType b;
    private ResponseObjectType c;
    private kx<RequestObjectType> d;
    private kx<ResponseObjectType> e;

    public interface a<RequestObjectType, ResponseObjectType> {
        void a(kj<RequestObjectType, ResponseObjectType> kjVar, ResponseObjectType responseobjecttype);
    }

    public void a(RequestObjectType requestobjecttype) {
        this.b = requestobjecttype;
    }

    public void a(kx<RequestObjectType> kxVar) {
        this.d = kxVar;
    }

    public void b(kx<ResponseObjectType> kxVar) {
        this.e = kxVar;
    }

    public void a(a<RequestObjectType, ResponseObjectType> aVar) {
        this.f364a = aVar;
    }

    @Override // com.flurry.sdk.kl, com.flurry.sdk.lr
    public void a() {
        r();
        super.a();
    }

    private void r() {
        a(new kl.c() { // from class: com.flurry.sdk.kj.1
            @Override // com.flurry.sdk.kl.c
            public void a(kl klVar, OutputStream outputStream) throws Exception {
                if (kj.this.b != null && kj.this.d != null) {
                    kj.this.d.a(outputStream, kj.this.b);
                }
            }

            @Override // com.flurry.sdk.kl.c
            public void a(kl klVar, InputStream inputStream) throws Exception {
                if (klVar.g() && kj.this.e != null) {
                    kj.this.c = kj.this.e.b(inputStream);
                }
            }

            @Override // com.flurry.sdk.kl.c
            public void a(kl klVar) {
                kj.this.s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (this.f364a != null && !e()) {
            this.f364a.a(this, this.c);
        }
    }
}
