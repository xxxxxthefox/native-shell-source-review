package com.flurry.sdk;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f366a = kk.class.getSimpleName();
    private Timer b;
    private a c;
    private kl d;

    public kk(kl klVar) {
        this.d = klVar;
    }

    public synchronized void a(long j) {
        if (b()) {
            a();
        }
        this.b = new Timer("HttpRequestTimeoutTimer");
        this.c = new a();
        this.b.schedule(this.c, j);
        kc.a(3, f366a, "HttpRequestTimeoutTimer started: " + j + "MS");
    }

    public synchronized void a() {
        if (this.b != null) {
            this.b.cancel();
            this.b = null;
            kc.a(3, f366a, "HttpRequestTimeoutTimer stopped.");
        }
        this.c = null;
    }

    public boolean b() {
        return this.b != null;
    }

    class a extends TimerTask {
        private a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            kc.a(3, kk.f366a, "HttpRequest timed out. Cancelling.");
            kk.this.d.k();
        }
    }
}
