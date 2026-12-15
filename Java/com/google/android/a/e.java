package com.google.android.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends d {
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Method k;
    private static Method l;
    private static Method m;
    private static String n;
    private static String o;
    private static String p;
    private static k r;
    private static long q = 0;
    static boolean d = false;

    /* JADX INFO: compiled from: IMASDK */
    static class a extends Exception {
        public a() {
        }

        public a(Throwable th) {
            super(th);
        }
    }

    protected static synchronized void a(String str, Context context, i iVar) {
        if (!d) {
            try {
                r = new k(iVar, null);
                n = str;
                g(context);
                q = b().longValue();
                d = true;
            } catch (a e2) {
            } catch (UnsupportedOperationException e3) {
            }
        }
    }

    protected e(Context context, i iVar, j jVar) {
        super(context, iVar, jVar);
    }

    @Override // com.google.android.a.d
    protected void b(Context context) {
        try {
            try {
                a(1, c());
            } catch (IOException e2) {
                return;
            }
        } catch (a e3) {
        }
        try {
            a(2, a());
        } catch (a e4) {
        }
        try {
            long jLongValue = b().longValue();
            a(25, jLongValue);
            if (q != 0) {
                a(17, jLongValue - q);
                a(23, q);
            }
        } catch (a e5) {
        }
        try {
            ArrayList<Long> arrayListE = e(context);
            a(31, arrayListE.get(0).longValue());
            a(32, arrayListE.get(1).longValue());
        } catch (a e6) {
        }
        try {
            a(33, d().longValue());
        } catch (a e7) {
        }
        try {
            a(27, a(context, this.c));
        } catch (a e8) {
        }
        try {
            a(29, b(context, this.c));
        } catch (a e9) {
        }
        try {
            int[] iArrF = f(context);
            a(5, iArrF[0]);
            a(6, iArrF[1]);
        } catch (a e10) {
        }
    }

    @Override // com.google.android.a.d
    protected void c(Context context) {
        try {
            try {
                a(2, a());
            } catch (a e2) {
            }
            try {
                a(1, c());
            } catch (a e3) {
            }
            try {
                a(25, b().longValue());
            } catch (a e4) {
            }
            try {
                ArrayList<Long> arrayListA = a(this.f597a, this.b);
                a(14, arrayListA.get(0).longValue());
                a(15, arrayListA.get(1).longValue());
                if (arrayListA.size() >= 3) {
                    a(16, arrayListA.get(2).longValue());
                }
            } catch (a e5) {
            }
        } catch (IOException e6) {
        }
    }

    static String a() throws a {
        if (n == null) {
            throw new a();
        }
        return n;
    }

    static Long b() throws a {
        if (e == null) {
            throw new a();
        }
        try {
            return (Long) e.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String d(Context context) throws a {
        if (j == null) {
            throw new a();
        }
        try {
            String str = (String) j.invoke(null, context);
            if (str == null) {
                throw new a();
            }
            return str;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String c() throws a {
        if (g == null) {
            throw new a();
        }
        try {
            return (String) g.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static ArrayList<Long> a(MotionEvent motionEvent, DisplayMetrics displayMetrics) throws a {
        if (i == null || motionEvent == null) {
            throw new a();
        }
        try {
            return (ArrayList) i.invoke(null, motionEvent, displayMetrics);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String a(Context context, i iVar) throws a {
        if (o != null) {
            return o;
        }
        if (h == null) {
            throw new a();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) h.invoke(null, context);
            if (byteBuffer == null) {
                throw new a();
            }
            o = iVar.a(byteBuffer.array(), true);
            return o;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static ArrayList<Long> e(Context context) throws a {
        if (l == null) {
            throw new a();
        }
        try {
            ArrayList<Long> arrayList = (ArrayList) l.invoke(null, context);
            if (arrayList == null || arrayList.size() != 2) {
                throw new a();
            }
            return arrayList;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String b(Context context, i iVar) throws a {
        if (p != null) {
            return p;
        }
        if (k == null) {
            throw new a();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) k.invoke(null, context);
            if (byteBuffer == null) {
                throw new a();
            }
            p = iVar.a(byteBuffer.array(), true);
            return p;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static Long d() throws a {
        if (f == null) {
            throw new a();
        }
        try {
            return (Long) f.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static int[] f(Context context) throws a {
        if (m == null) {
            throw new a();
        }
        try {
            return (int[]) m.invoke(null, context);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    private static String b(byte[] bArr, String str) throws a {
        try {
            return new String(r.a(bArr, str), "UTF-8");
        } catch (k.a e2) {
            throw new a(e2);
        } catch (UnsupportedEncodingException e3) {
            throw new a(e3);
        }
    }

    private static void g(Context context) throws a {
        try {
            byte[] bArrA = r.a(m.a());
            byte[] bArrA2 = r.a(bArrA, m.b());
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                throw new a();
            }
            File file = cacheDir;
            File fileCreateTempFile = File.createTempFile("ads", ".jar", file);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(bArrA2, 0, bArrA2.length);
            fileOutputStream.close();
            try {
                DexClassLoader dexClassLoader = new DexClassLoader(fileCreateTempFile.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
                Class clsLoadClass = dexClassLoader.loadClass(b(bArrA, m.e()));
                Class clsLoadClass2 = dexClassLoader.loadClass(b(bArrA, m.q()));
                Class clsLoadClass3 = dexClassLoader.loadClass(b(bArrA, m.k()));
                Class clsLoadClass4 = dexClassLoader.loadClass(b(bArrA, m.i()));
                Class clsLoadClass5 = dexClassLoader.loadClass(b(bArrA, m.s()));
                Class clsLoadClass6 = dexClassLoader.loadClass(b(bArrA, m.g()));
                Class clsLoadClass7 = dexClassLoader.loadClass(b(bArrA, m.o()));
                Class clsLoadClass8 = dexClassLoader.loadClass(b(bArrA, m.m()));
                Class clsLoadClass9 = dexClassLoader.loadClass(b(bArrA, m.c()));
                e = clsLoadClass.getMethod(b(bArrA, m.f()), new Class[0]);
                f = clsLoadClass2.getMethod(b(bArrA, m.r()), new Class[0]);
                g = clsLoadClass3.getMethod(b(bArrA, m.l()), new Class[0]);
                h = clsLoadClass4.getMethod(b(bArrA, m.j()), Context.class);
                i = clsLoadClass5.getMethod(b(bArrA, m.t()), MotionEvent.class, DisplayMetrics.class);
                j = clsLoadClass6.getMethod(b(bArrA, m.h()), Context.class);
                k = clsLoadClass7.getMethod(b(bArrA, m.p()), Context.class);
                l = clsLoadClass8.getMethod(b(bArrA, m.n()), Context.class);
                m = clsLoadClass9.getMethod(b(bArrA, m.d()), Context.class);
            } finally {
                String name = fileCreateTempFile.getName();
                fileCreateTempFile.delete();
                new File(file, name.replace(".jar", ".dex")).delete();
            }
        } catch (k.a e2) {
            throw new a(e2);
        } catch (FileNotFoundException e3) {
            throw new a(e3);
        } catch (IOException e4) {
            throw new a(e4);
        } catch (ClassNotFoundException e5) {
            throw new a(e5);
        } catch (NoSuchMethodException e6) {
            throw new a(e6);
        } catch (NullPointerException e7) {
            throw new a(e7);
        }
    }
}
