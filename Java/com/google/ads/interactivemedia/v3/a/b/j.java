package com.google.ads.interactivemedia.v3.a.b;

import com.google.ads.interactivemedia.v3.a.l;
import com.google.ads.interactivemedia.v3.a.m;
import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.p;
import com.google.ads.interactivemedia.v3.a.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static l a(com.google.ads.interactivemedia.v3.a.d.a aVar) throws p {
        boolean z = true;
        try {
            aVar.f();
            z = false;
            return com.google.ads.interactivemedia.v3.a.b.a.l.P.b(aVar);
        } catch (com.google.ads.interactivemedia.v3.a.d.d e) {
            throw new t(e);
        } catch (EOFException e2) {
            if (z) {
                return n.f525a;
            }
            throw new t(e2);
        } catch (IOException e3) {
            throw new m(e3);
        } catch (NumberFormatException e4) {
            throw new t(e4);
        }
    }

    public static void a(l lVar, com.google.ads.interactivemedia.v3.a.d.c cVar) throws IOException {
        com.google.ads.interactivemedia.v3.a.b.a.l.P.a(cVar, lVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f505a;
        private final C0016a b;

        private a(Appendable appendable) {
            this.b = new C0016a();
            this.f505a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] chars, int offset, int length) throws IOException {
            this.b.f506a = chars;
            this.f505a.append(this.b, offset, offset + length);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f505a.append((char) i);
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* JADX INFO: renamed from: com.google.ads.interactivemedia.v3.a.b.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMASDK */
        static class C0016a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f506a;

            C0016a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f506a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f506a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int start, int end) {
                return new String(this.f506a, start, end - start);
            }
        }
    }
}
