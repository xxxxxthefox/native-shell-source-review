package com.flurry.sdk;

import com.immersion.hapticmediasdk.HapticContentSDK;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class kl extends ls {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f368a = kl.class.getSimpleName();
    private String b;
    private a c;
    private int f;
    private int g;
    private c l;
    private HttpURLConnection m;
    private boolean n;
    private boolean o;
    private boolean p;
    private Exception s;
    private boolean w;
    private boolean z;
    private int d = HapticContentSDK.f15b04440444044404440444;
    private int e = 15000;
    private boolean j = true;
    private final jt<String, String> k = new jt<>();
    private long q = -1;
    private long r = -1;
    private int t = -1;
    private final jt<String, String> u = new jt<>();
    private final Object v = new Object();
    private int x = 25000;
    private kk y = new kk(this);

    public interface c {
        void a(kl klVar);

        void a(kl klVar, InputStream inputStream) throws Exception;

        void a(kl klVar, OutputStream outputStream) throws Exception;
    }

    public static class b implements c {
        @Override // com.flurry.sdk.kl.c
        public void a(kl klVar, OutputStream outputStream) throws Exception {
        }

        @Override // com.flurry.sdk.kl.c
        public void a(kl klVar, InputStream inputStream) throws Exception {
        }

        @Override // com.flurry.sdk.kl.c
        public void a(kl klVar) {
        }
    }

    public enum a {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public String toString() {
            switch (this) {
                case kPost:
                    return "POST";
                case kPut:
                    return "PUT";
                case kDelete:
                    return "DELETE";
                case kHead:
                    return "HEAD";
                case kGet:
                    return "GET";
                default:
                    return null;
            }
        }
    }

    public void a(String str) {
        this.b = str;
    }

    public String b() {
        return this.b;
    }

    public void a(a aVar) {
        this.c = aVar;
    }

    public long c() {
        return this.r;
    }

    public void a(int i) {
        this.d = i;
    }

    public void b(int i) {
        this.e = i;
    }

    public void a(boolean z) {
        this.w = z;
    }

    public void c(int i) {
        this.x = i;
    }

    public boolean d() {
        return this.z || (this.s != null && (this.s instanceof SocketTimeoutException));
    }

    public void b(boolean z) {
        this.j = z;
    }

    public void c(boolean z) {
        this.p = z;
    }

    public void a(String str, String str2) {
        this.k.a(str, str2);
    }

    public void a(c cVar) {
        this.l = cVar;
    }

    public boolean e() {
        boolean z;
        synchronized (this.v) {
            z = this.o;
        }
        return z;
    }

    public boolean f() {
        return !i() && g();
    }

    public boolean g() {
        return this.t >= 200 && this.t < 400 && !this.z;
    }

    public int h() {
        return this.t;
    }

    public boolean i() {
        return this.s != null;
    }

    public Exception j() {
        return this.s;
    }

    public List<String> b(String str) {
        if (str == null) {
            return null;
        }
        return this.u.a(str);
    }

    public void k() {
        kc.a(3, f368a, "Timeout (" + (System.currentTimeMillis() - this.q) + "MS) for url: " + this.b);
        this.t = 629;
        this.z = true;
        s();
        l();
    }

    public void l() {
        kc.a(3, f368a, "Cancelling http request: " + this.b);
        synchronized (this.v) {
            this.o = true;
        }
        u();
    }

    public void c(String str) {
        if (this.u != null && this.u.c(str)) {
            this.u.b(str);
        }
    }

    @Override // com.flurry.sdk.lr
    public void a() {
        try {
            if (this.b == null) {
                return;
            }
            if (!ji.a().c()) {
                kc.a(3, f368a, "Network not available, aborting http request: " + this.b);
                return;
            }
            if (this.c == null || a.kUnknown.equals(this.c)) {
                this.c = a.kGet;
            }
            r();
            kc.a(4, f368a, "HTTP status: " + this.t + " for url: " + this.b);
        } catch (Exception e) {
            kc.a(4, f368a, "HTTP status: " + this.t + " for url: " + this.b);
            kc.a(3, f368a, "Exception during http request: " + this.b, e);
            this.g = this.m.getReadTimeout();
            this.f = this.m.getConnectTimeout();
            this.s = e;
        } finally {
            this.y.a();
            s();
        }
    }

    @Override // com.flurry.sdk.ls
    public void m() {
        l();
    }

    private void r() throws Exception {
        BufferedOutputStream bufferedOutputStream;
        InputStream inputStream;
        Closeable closeable = null;
        if (this.o) {
            return;
        }
        this.b = lp.a(this.b);
        try {
            this.m = (HttpURLConnection) new URL(this.b).openConnection();
            this.m.setConnectTimeout(this.d);
            this.m.setReadTimeout(this.e);
            this.m.setRequestMethod(this.c.toString());
            this.m.setInstanceFollowRedirects(this.j);
            this.m.setDoOutput(a.kPost.equals(this.c));
            this.m.setDoInput(true);
            for (Map.Entry<String, String> entry : this.k.b()) {
                this.m.addRequestProperty(entry.getKey(), entry.getValue());
            }
            if (!a.kGet.equals(this.c) && !a.kPost.equals(this.c)) {
                this.m.setRequestProperty("Accept-Encoding", "");
            }
            if (this.o) {
                t();
                return;
            }
            if (a.kPost.equals(this.c)) {
                try {
                    OutputStream outputStream = this.m.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                        try {
                            a(bufferedOutputStream);
                            lp.a(bufferedOutputStream);
                            lp.a(outputStream);
                        } catch (Throwable th) {
                            th = th;
                            closeable = outputStream;
                            lp.a(bufferedOutputStream);
                            lp.a(closeable);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = null;
                        closeable = outputStream;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                }
            }
            if (this.p) {
                this.q = System.currentTimeMillis();
            }
            if (this.w) {
                this.y.a(this.x);
            }
            this.t = this.m.getResponseCode();
            if (this.p && this.q != -1) {
                this.r = System.currentTimeMillis() - this.q;
            }
            this.y.a();
            for (Map.Entry<String, List<String>> entry2 : this.m.getHeaderFields().entrySet()) {
                Iterator<String> it = entry2.getValue().iterator();
                while (it.hasNext()) {
                    this.u.a(entry2.getKey(), it.next());
                }
            }
            if (!a.kGet.equals(this.c) && !a.kPost.equals(this.c)) {
                t();
                return;
            }
            if (this.o) {
                t();
                return;
            }
            try {
                InputStream inputStream2 = this.m.getInputStream();
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream2);
                    try {
                        a(bufferedInputStream);
                        lp.a((Closeable) bufferedInputStream);
                        lp.a((Closeable) inputStream2);
                        t();
                    } catch (Throwable th4) {
                        th = th4;
                        closeable = bufferedInputStream;
                        inputStream = inputStream2;
                        lp.a(closeable);
                        lp.a((Closeable) inputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = inputStream2;
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
            }
        } catch (Throwable th7) {
            t();
            throw th7;
        }
    }

    private void a(OutputStream outputStream) throws Exception {
        if (this.l != null && !e() && outputStream != null) {
            this.l.a(this, outputStream);
        }
    }

    private void a(InputStream inputStream) throws Exception {
        if (this.l != null && !e() && inputStream != null) {
            this.l.a(this, inputStream);
        }
    }

    private void s() {
        if (this.l != null && !e()) {
            this.l.a(this);
        }
    }

    private void t() {
        if (!this.n) {
            this.n = true;
            if (this.m != null) {
                this.m.disconnect();
            }
        }
    }

    private void u() {
        if (!this.n) {
            this.n = true;
            if (this.m != null) {
                new Thread() { // from class: com.flurry.sdk.kl.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            if (kl.this.m != null) {
                                kl.this.m.disconnect();
                            }
                        } catch (Throwable th) {
                        }
                    }
                }.start();
            }
        }
    }
}
