package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ig extends kn {
    private static final String c = ig.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<ih> f250a;
    public ik b;
    private final int d = 1000;
    private final int e = 30000;
    private final long f;
    private final int g;
    private final int h;
    private final in i;
    private final Map<String, String> j;
    private long k;
    private int l;
    private int m;
    private String n;
    private String o;
    private boolean p;

    public ig(String str, long j, String str2, long j2, int i, int i2, in inVar, Map<String, String> map, int i3, int i4, String str3) {
        a(str2);
        a(j2);
        a_();
        this.o = str;
        this.f = j;
        c(i);
        this.g = i;
        this.h = i2;
        this.i = inVar;
        this.j = map;
        this.l = i3;
        this.m = i4;
        this.n = str3;
        this.k = 30000L;
        this.f250a = new ArrayList<>();
    }

    @Override // com.flurry.sdk.kn
    public void a_() {
        super.a_();
        if (super.r() != 1) {
            this.k *= 3;
        }
    }

    public synchronized void b() {
        this.b.g();
    }

    public boolean c() {
        return r() >= this.g;
    }

    public boolean a(int i) {
        return i > this.h;
    }

    public long e() {
        return this.f;
    }

    public in f() {
        return this.i;
    }

    public long g() {
        return this.k;
    }

    public Map<String, String> h() {
        return this.j;
    }

    public String i() {
        return this.o;
    }

    public int j() {
        return this.l;
    }

    public int k() {
        return this.m;
    }

    public String l() {
        return this.n;
    }

    public String m() {
        return this.b.c();
    }

    public boolean n() {
        return this.p;
    }

    public void a(boolean z) {
        this.p = z;
    }

    public void a(ik ikVar) {
        this.b = ikVar;
    }

    public void o() {
        Iterator<ih> it = this.f250a.iterator();
        while (it.hasNext()) {
            it.next().l = this;
        }
    }

    public void a(ih ihVar) {
        this.f250a.add(ihVar);
    }

    public static class a implements kx<ig> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        kw<ih> f251a = new kw<>(new ih.a());

        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, ig igVar) throws IOException {
            if (outputStream != null && igVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ig.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                if (igVar.o != null) {
                    dataOutputStream.writeUTF(igVar.o);
                } else {
                    dataOutputStream.writeUTF("");
                }
                if (igVar.t() != null) {
                    dataOutputStream.writeUTF(igVar.t());
                } else {
                    dataOutputStream.writeUTF("");
                }
                dataOutputStream.writeLong(igVar.p());
                dataOutputStream.writeInt(igVar.r());
                dataOutputStream.writeLong(igVar.f);
                dataOutputStream.writeInt(igVar.g);
                dataOutputStream.writeInt(igVar.h);
                dataOutputStream.writeInt(igVar.i.a());
                Map map = igVar.j;
                if (map != null) {
                    dataOutputStream.writeInt(igVar.j.size());
                    for (String str : igVar.j.keySet()) {
                        dataOutputStream.writeUTF(str);
                        dataOutputStream.writeUTF((String) map.get(str));
                    }
                } else {
                    dataOutputStream.writeInt(0);
                }
                dataOutputStream.writeLong(igVar.k);
                dataOutputStream.writeInt(igVar.l);
                dataOutputStream.writeInt(igVar.m);
                if (igVar.n != null) {
                    dataOutputStream.writeUTF(igVar.n);
                } else {
                    dataOutputStream.writeUTF("");
                }
                dataOutputStream.writeBoolean(igVar.p);
                dataOutputStream.flush();
                this.f251a.a(outputStream, (List<ih>) igVar.f250a);
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ig b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.ig.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            String utf = dataInputStream.readUTF();
            if (utf.equals("")) {
                utf = null;
            }
            String utf2 = dataInputStream.readUTF();
            long j = dataInputStream.readLong();
            int i = dataInputStream.readInt();
            long j2 = dataInputStream.readLong();
            int i2 = dataInputStream.readInt();
            int i3 = dataInputStream.readInt();
            in inVarA = in.a(dataInputStream.readInt());
            HashMap map = null;
            int i4 = dataInputStream.readInt();
            if (i4 != 0) {
                map = new HashMap();
                for (int i5 = 0; i5 < i4; i5++) {
                    map.put(dataInputStream.readUTF(), dataInputStream.readUTF());
                }
            }
            long j3 = dataInputStream.readLong();
            int i6 = dataInputStream.readInt();
            int i7 = dataInputStream.readInt();
            String utf3 = dataInputStream.readUTF();
            if (utf3.equals("")) {
                utf3 = null;
            }
            boolean z = dataInputStream.readBoolean();
            ig igVar = new ig(utf, j2, utf2, j, i2, i3, inVarA, map, i6, i7, utf3);
            igVar.k = j3;
            igVar.p = z;
            igVar.b(i);
            igVar.f250a = (ArrayList) this.f251a.b(inputStream);
            igVar.o();
            return igVar;
        }
    }
}
