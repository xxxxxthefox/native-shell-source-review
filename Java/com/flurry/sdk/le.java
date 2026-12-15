package com.flurry.sdk;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
class le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Timer f421a;
    private a b;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            le.this.a();
            new lf().b();
        }
    }

    le() {
    }

    public synchronized void a(long j) {
        if (b()) {
            a();
        }
        this.f421a = new Timer("FlurrySessionTimer");
        this.b = new a();
        this.f421a.schedule(this.b, j);
    }

    public synchronized void a() {
        if (this.f421a != null) {
            this.f421a.cancel();
            this.f421a = null;
        }
        this.b = null;
    }

    public boolean b() {
        return this.f421a != null;
    }
}
