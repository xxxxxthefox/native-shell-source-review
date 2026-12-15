package com.google.ads.interactivemedia.v3.a.b.a;

import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.o;
import com.google.ads.interactivemedia.v3.a.q;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.ads.interactivemedia.v3.a.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Writer f457a = new Writer() { // from class: com.google.ads.interactivemedia.v3.a.b.a.e.1
        @Override // java.io.Writer
        public void write(char[] buffer, int offset, int counter) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final q b = new q("closed");
    private final List<com.google.ads.interactivemedia.v3.a.l> c;
    private String d;
    private com.google.ads.interactivemedia.v3.a.l e;

    public e() {
        super(f457a);
        this.c = new ArrayList();
        this.e = n.f525a;
    }

    public com.google.ads.interactivemedia.v3.a.l a() {
        if (!this.c.isEmpty()) {
            throw new IllegalStateException("Expected one JSON element but was " + this.c);
        }
        return this.e;
    }

    private com.google.ads.interactivemedia.v3.a.l j() {
        return this.c.get(this.c.size() - 1);
    }

    private void a(com.google.ads.interactivemedia.v3.a.l lVar) {
        if (this.d != null) {
            if (!lVar.j() || i()) {
                ((o) j()).a(this.d, lVar);
            }
            this.d = null;
            return;
        }
        if (this.c.isEmpty()) {
            this.e = lVar;
            return;
        }
        com.google.ads.interactivemedia.v3.a.l lVarJ = j();
        if (lVarJ instanceof com.google.ads.interactivemedia.v3.a.i) {
            ((com.google.ads.interactivemedia.v3.a.i) lVarJ).a(lVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c b() throws IOException {
        com.google.ads.interactivemedia.v3.a.i iVar = new com.google.ads.interactivemedia.v3.a.i();
        a(iVar);
        this.c.add(iVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c c() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof com.google.ads.interactivemedia.v3.a.i) {
            this.c.remove(this.c.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c d() throws IOException {
        o oVar = new o();
        a(oVar);
        this.c.add(oVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c e() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof o) {
            this.c.remove(this.c.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c a(String str) throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof o) {
            this.d = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c b(String str) throws IOException {
        if (str == null) {
            return f();
        }
        a(new q(str));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c f() throws IOException {
        a(n.f525a);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c a(boolean z) throws IOException {
        a(new q(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c a(long j) throws IOException {
        a(new q(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c
    public com.google.ads.interactivemedia.v3.a.d.c a(Number number) throws IOException {
        if (number == null) {
            return f();
        }
        if (!g()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a(new q(number));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.ads.interactivemedia.v3.a.d.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.c.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.c.add(b);
    }
}
