package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public class ll {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f427a = ll.class.getSimpleName();
    private long b = 1000;
    private boolean c = true;
    private boolean d = false;
    private lr e = new lr() { // from class: com.flurry.sdk.ll.1
        @Override // com.flurry.sdk.lr
        public void a() {
            new lj().b();
            if (ll.this.c && ll.this.d) {
                jo.a().b(ll.this.e, ll.this.b);
            }
        }
    };

    public void a(long j) {
        this.b = j;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public synchronized void a() {
        if (!this.d) {
            jo.a().b(this.e, this.b);
            this.d = true;
        }
    }

    public synchronized void b() {
        if (this.d) {
            jo.a().c(this.e);
            this.d = false;
        }
    }
}
