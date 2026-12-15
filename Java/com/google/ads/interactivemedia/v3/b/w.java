package com.google.ads.interactivemedia.v3.b;

import android.os.Handler;
import android.os.Message;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class w implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f582a;
    protected final long b;
    protected boolean c;
    private List<b> d;

    /* JADX INFO: compiled from: IMASDK */
    public interface b {
        void a(VideoProgressUpdate videoProgressUpdate);
    }

    public abstract VideoProgressUpdate a();

    w(long j) {
        this(null, j);
    }

    w(a aVar, long j) {
        this.c = false;
        this.d = new ArrayList(1);
        this.b = j;
        if (aVar != null) {
            this.f582a = aVar;
        } else {
            this.f582a = new a(new Handler(this));
        }
    }

    public void a(b bVar) {
        this.d.add(bVar);
    }

    public void b(b bVar) {
        this.d.remove(bVar);
    }

    public void b() {
        d();
    }

    public void c() {
        this.c = false;
        this.f582a.c(2);
    }

    private void d() {
        if (!this.c) {
            this.c = true;
            this.f582a.b(1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        switch (msg.what) {
            case 1:
                VideoProgressUpdate videoProgressUpdateA = a();
                Iterator<b> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().a(videoProgressUpdateA);
                }
                this.f582a.a(1, this.b);
                return true;
            case 2:
                this.f582a.a(1);
                return true;
            default:
                return true;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f583a;

        public a(Handler handler) {
            this.f583a = handler;
        }

        protected void a(int i) {
            this.f583a.removeMessages(i);
        }

        protected boolean b(int i) {
            return this.f583a.sendEmptyMessage(i);
        }

        protected boolean a(int i, long j) {
            return this.f583a.sendEmptyMessageDelayed(i, j);
        }

        protected boolean c(int i) {
            return this.f583a.sendMessageAtFrontOfQueue(Message.obtain(this.f583a, i));
        }
    }
}
