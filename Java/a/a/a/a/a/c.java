package a.a.a.a.a;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<Set<d>> f157a = new ThreadLocal<>();
    private final int b;
    private int c;

    static Set<d> a() {
        return f157a.get();
    }

    static boolean a(Object obj) {
        Set<d> setA = a();
        return setA != null && setA.contains(new d(obj));
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0058 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.lang.Object r6, java.lang.Class<?> r7, a.a.a.a.a.c r8, boolean r9, java.lang.String[] r10) {
        /*
            boolean r0 = a(r6)
            if (r0 == 0) goto L7
        L6:
            return
        L7:
            b(r6)     // Catch: java.lang.Throwable -> L58
            java.lang.reflect.Field[] r1 = r7.getDeclaredFields()     // Catch: java.lang.Throwable -> L58
            r0 = 1
            java.lang.reflect.AccessibleObject.setAccessible(r1, r0)     // Catch: java.lang.Throwable -> L58
            int r2 = r1.length     // Catch: java.lang.Throwable -> L58
            r0 = 0
        L14:
            if (r0 >= r2) goto L5d
            r3 = r1[r0]     // Catch: java.lang.Throwable -> L58
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L58
            boolean r4 = a.a.a.a.a.b(r10, r4)     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L4c
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L58
            r5 = 36
            int r4 = r4.indexOf(r5)     // Catch: java.lang.Throwable -> L58
            r5 = -1
            if (r4 != r5) goto L4c
            if (r9 != 0) goto L3b
            int r4 = r3.getModifiers()     // Catch: java.lang.Throwable -> L58
            boolean r4 = java.lang.reflect.Modifier.isTransient(r4)     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L4c
        L3b:
            int r4 = r3.getModifiers()     // Catch: java.lang.Throwable -> L58
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L4c
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.IllegalAccessException -> L4f java.lang.Throwable -> L58
            r8.d(r3)     // Catch: java.lang.IllegalAccessException -> L4f java.lang.Throwable -> L58
        L4c:
            int r0 = r0 + 1
            goto L14
        L4f:
            r0 = move-exception
            java.lang.InternalError r0 = new java.lang.InternalError     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = "Unexpected IllegalAccessException"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L58:
            r0 = move-exception
            c(r6)
            throw r0
        L5d:
            c(r6)
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.a.a.a.c.a(java.lang.Object, java.lang.Class, a.a.a.a.a.c, boolean, java.lang.String[]):void");
    }

    public static <T> int a(int i, int i2, T t, boolean z, Class<? super T> cls, String... strArr) {
        if (t == null) {
            throw new IllegalArgumentException("The object to build a hash code for must not be null");
        }
        c cVar = new c(i, i2);
        Class<?> superclass = t.getClass();
        a(t, superclass, cVar, z, strArr);
        while (superclass.getSuperclass() != null && superclass != cls) {
            superclass = superclass.getSuperclass();
            a(t, superclass, cVar, z, strArr);
        }
        return cVar.b();
    }

    public static int a(Object obj, String... strArr) {
        return a(17, 37, obj, false, null, strArr);
    }

    static void b(Object obj) {
        synchronized (c.class) {
            if (a() == null) {
                f157a.set(new HashSet());
            }
        }
        a().add(new d(obj));
    }

    static void c(Object obj) {
        Set<d> setA = a();
        if (setA != null) {
            setA.remove(new d(obj));
            synchronized (c.class) {
                Set<d> setA2 = a();
                if (setA2 != null && setA2.isEmpty()) {
                    f157a.remove();
                }
            }
        }
    }

    public c() {
        this.c = 0;
        this.b = 37;
        this.c = 17;
    }

    public c(int i, int i2) {
        this.c = 0;
        if (i % 2 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires an odd initial value");
        }
        if (i2 % 2 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires an odd multiplier");
        }
        this.b = i2;
        this.c = i;
    }

    public c a(boolean z) {
        this.c = (z ? 0 : 1) + (this.b * this.c);
        return this;
    }

    public c a(boolean[] zArr) {
        if (zArr == null) {
            this.c *= this.b;
        } else {
            for (boolean z : zArr) {
                a(z);
            }
        }
        return this;
    }

    public c a(byte b) {
        this.c = (this.c * this.b) + b;
        return this;
    }

    public c a(byte[] bArr) {
        if (bArr == null) {
            this.c *= this.b;
        } else {
            for (byte b : bArr) {
                a(b);
            }
        }
        return this;
    }

    public c a(char c) {
        this.c = (this.c * this.b) + c;
        return this;
    }

    public c a(char[] cArr) {
        if (cArr == null) {
            this.c *= this.b;
        } else {
            for (char c : cArr) {
                a(c);
            }
        }
        return this;
    }

    public c a(double d) {
        return a(Double.doubleToLongBits(d));
    }

    public c a(double[] dArr) {
        if (dArr == null) {
            this.c *= this.b;
        } else {
            for (double d : dArr) {
                a(d);
            }
        }
        return this;
    }

    public c a(float f) {
        this.c = (this.c * this.b) + Float.floatToIntBits(f);
        return this;
    }

    public c a(float[] fArr) {
        if (fArr == null) {
            this.c *= this.b;
        } else {
            for (float f : fArr) {
                a(f);
            }
        }
        return this;
    }

    public c a(int i) {
        this.c = (this.c * this.b) + i;
        return this;
    }

    public c a(int[] iArr) {
        if (iArr == null) {
            this.c *= this.b;
        } else {
            for (int i : iArr) {
                a(i);
            }
        }
        return this;
    }

    public c a(long j) {
        this.c = (this.c * this.b) + ((int) ((j >> 32) ^ j));
        return this;
    }

    public c a(long[] jArr) {
        if (jArr == null) {
            this.c *= this.b;
        } else {
            for (long j : jArr) {
                a(j);
            }
        }
        return this;
    }

    public c d(Object obj) {
        if (obj == null) {
            this.c *= this.b;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof long[]) {
                a((long[]) obj);
            } else if (obj instanceof int[]) {
                a((int[]) obj);
            } else if (obj instanceof short[]) {
                a((short[]) obj);
            } else if (obj instanceof char[]) {
                a((char[]) obj);
            } else if (obj instanceof byte[]) {
                a((byte[]) obj);
            } else if (obj instanceof double[]) {
                a((double[]) obj);
            } else if (obj instanceof float[]) {
                a((float[]) obj);
            } else if (obj instanceof boolean[]) {
                a((boolean[]) obj);
            } else {
                a((Object[]) obj);
            }
        } else {
            this.c = (this.c * this.b) + obj.hashCode();
        }
        return this;
    }

    public c a(Object[] objArr) {
        if (objArr == null) {
            this.c *= this.b;
        } else {
            for (Object obj : objArr) {
                d(obj);
            }
        }
        return this;
    }

    public c a(short s) {
        this.c = (this.c * this.b) + s;
        return this;
    }

    public c a(short[] sArr) {
        if (sArr == null) {
            this.c *= this.b;
        } else {
            for (short s : sArr) {
                a(s);
            }
        }
        return this;
    }

    public int b() {
        return this.c;
    }

    public int hashCode() {
        return b();
    }
}
