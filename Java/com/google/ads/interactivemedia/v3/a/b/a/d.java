package com.google.ads.interactivemedia.v3.a.b.a;

import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.o;
import com.google.ads.interactivemedia.v3.a.q;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.ads.interactivemedia.v3.a.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Reader f456a = new Reader() { // from class: com.google.ads.interactivemedia.v3.a.b.a.d.1
        @Override // java.io.Reader
        public int read(char[] buffer, int offset, int count) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object b = new Object();
    private final List<Object> c;

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void a() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.BEGIN_ARRAY);
        this.c.add(((com.google.ads.interactivemedia.v3.a.i) q()).iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void b() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.END_ARRAY);
        r();
        r();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void c() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.BEGIN_OBJECT);
        this.c.add(((o) q()).o().iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void d() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.END_OBJECT);
        r();
        r();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public boolean e() throws IOException {
        com.google.ads.interactivemedia.v3.a.d.b bVarF = f();
        return (bVarF == com.google.ads.interactivemedia.v3.a.d.b.END_OBJECT || bVarF == com.google.ads.interactivemedia.v3.a.d.b.END_ARRAY) ? false : true;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public com.google.ads.interactivemedia.v3.a.d.b f() throws IOException {
        if (this.c.isEmpty()) {
            return com.google.ads.interactivemedia.v3.a.d.b.END_DOCUMENT;
        }
        Object objQ = q();
        if (objQ instanceof Iterator) {
            boolean z = this.c.get(this.c.size() - 2) instanceof o;
            Iterator it = (Iterator) objQ;
            if (!it.hasNext()) {
                return z ? com.google.ads.interactivemedia.v3.a.d.b.END_OBJECT : com.google.ads.interactivemedia.v3.a.d.b.END_ARRAY;
            }
            if (z) {
                return com.google.ads.interactivemedia.v3.a.d.b.NAME;
            }
            this.c.add(it.next());
            return f();
        }
        if (objQ instanceof o) {
            return com.google.ads.interactivemedia.v3.a.d.b.BEGIN_OBJECT;
        }
        if (objQ instanceof com.google.ads.interactivemedia.v3.a.i) {
            return com.google.ads.interactivemedia.v3.a.d.b.BEGIN_ARRAY;
        }
        if (objQ instanceof q) {
            q qVar = (q) objQ;
            if (qVar.q()) {
                return com.google.ads.interactivemedia.v3.a.d.b.STRING;
            }
            if (qVar.o()) {
                return com.google.ads.interactivemedia.v3.a.d.b.BOOLEAN;
            }
            if (qVar.p()) {
                return com.google.ads.interactivemedia.v3.a.d.b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objQ instanceof n) {
            return com.google.ads.interactivemedia.v3.a.d.b.NULL;
        }
        if (objQ == b) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new AssertionError();
    }

    private Object q() {
        return this.c.get(this.c.size() - 1);
    }

    private Object r() {
        return this.c.remove(this.c.size() - 1);
    }

    private void a(com.google.ads.interactivemedia.v3.a.d.b bVar) throws IOException {
        if (f() != bVar) {
            throw new IllegalStateException("Expected " + bVar + " but was " + f());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public String g() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) q()).next();
        this.c.add(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public String h() throws IOException {
        com.google.ads.interactivemedia.v3.a.d.b bVarF = f();
        if (bVarF != com.google.ads.interactivemedia.v3.a.d.b.STRING && bVarF != com.google.ads.interactivemedia.v3.a.d.b.NUMBER) {
            throw new IllegalStateException("Expected " + com.google.ads.interactivemedia.v3.a.d.b.STRING + " but was " + bVarF);
        }
        return ((q) r()).b();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public boolean i() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.BOOLEAN);
        return ((q) r()).f();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void j() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.NULL);
        r();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public double k() throws IOException {
        com.google.ads.interactivemedia.v3.a.d.b bVarF = f();
        if (bVarF != com.google.ads.interactivemedia.v3.a.d.b.NUMBER && bVarF != com.google.ads.interactivemedia.v3.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.ads.interactivemedia.v3.a.d.b.NUMBER + " but was " + bVarF);
        }
        double dC = ((q) q()).c();
        if (!p() && (Double.isNaN(dC) || Double.isInfinite(dC))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dC);
        }
        r();
        return dC;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public long l() throws IOException {
        com.google.ads.interactivemedia.v3.a.d.b bVarF = f();
        if (bVarF != com.google.ads.interactivemedia.v3.a.d.b.NUMBER && bVarF != com.google.ads.interactivemedia.v3.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.ads.interactivemedia.v3.a.d.b.NUMBER + " but was " + bVarF);
        }
        long jD = ((q) q()).d();
        r();
        return jD;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public int m() throws IOException {
        com.google.ads.interactivemedia.v3.a.d.b bVarF = f();
        if (bVarF != com.google.ads.interactivemedia.v3.a.d.b.NUMBER && bVarF != com.google.ads.interactivemedia.v3.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.ads.interactivemedia.v3.a.d.b.NUMBER + " but was " + bVarF);
        }
        int iE = ((q) q()).e();
        r();
        return iE;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.clear();
        this.c.add(b);
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public void n() throws IOException {
        if (f() == com.google.ads.interactivemedia.v3.a.d.b.NAME) {
            g();
        } else {
            r();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.a
    public String toString() {
        return getClass().getSimpleName();
    }

    public void o() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) q()).next();
        this.c.add(entry.getValue());
        this.c.add(new q((String) entry.getKey()));
    }
}
