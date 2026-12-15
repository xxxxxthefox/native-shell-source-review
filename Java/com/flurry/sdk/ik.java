package com.flurry.sdk;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ik {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f265a = il.class.getName();
    private long b;
    private long c = System.currentTimeMillis();
    private long d;
    private io e;
    private boolean f;
    private int g;
    private String h;
    private int i;
    private AtomicInteger j;
    private Map<Long, ig> k;

    public ik(String str, boolean z, long j, long j2, io ioVar, Map<Long, ig> map) {
        this.h = str;
        this.f = z;
        this.b = j;
        this.d = j2;
        this.e = ioVar;
        this.k = map;
        if (map != null) {
            Iterator<Long> it = map.keySet().iterator();
            while (it.hasNext()) {
                map.get(it.next()).a(this);
            }
            this.i = map.size();
        } else {
            this.i = 0;
        }
        this.j = new AtomicInteger(0);
    }

    public int a() {
        return this.g;
    }

    public long b() {
        return this.b;
    }

    public String c() {
        return this.h;
    }

    public List<ig> d() {
        return this.k != null ? new ArrayList(this.k.values()) : Collections.emptyList();
    }

    public Map<Long, ig> e() {
        return this.k;
    }

    public void a(int i) {
        this.g = i;
    }

    public synchronized boolean f() {
        return this.j.intValue() >= this.i;
    }

    public synchronized void g() {
        this.j.incrementAndGet();
    }

    public static class a implements kx<ik> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        kw<ig> f266a = new kw<>(new ig.a());

        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, ik ikVar) throws IOException {
            if (outputStream != null && ikVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ik.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                dataOutputStream.writeLong(ikVar.b);
                dataOutputStream.writeLong(ikVar.c);
                dataOutputStream.writeLong(ikVar.d);
                dataOutputStream.writeInt(ikVar.e.a());
                dataOutputStream.writeBoolean(ikVar.f);
                dataOutputStream.writeInt(ikVar.g);
                if (ikVar.h != null) {
                    dataOutputStream.writeUTF(ikVar.h);
                } else {
                    dataOutputStream.writeUTF("");
                }
                dataOutputStream.writeInt(ikVar.i);
                dataOutputStream.writeInt(ikVar.j.intValue());
                dataOutputStream.flush();
                this.f266a.a(outputStream, ikVar.d());
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ik b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.ik.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            long j = dataInputStream.readLong();
            long j2 = dataInputStream.readLong();
            long j3 = dataInputStream.readLong();
            io ioVarA = io.a(dataInputStream.readInt());
            boolean z = dataInputStream.readBoolean();
            int i = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            int i2 = dataInputStream.readInt();
            int i3 = dataInputStream.readInt();
            ik ikVar = new ik(utf, z, j, j3, ioVarA, null);
            ikVar.c = j2;
            ikVar.g = i;
            ikVar.i = i2;
            ikVar.j = new AtomicInteger(i3);
            List<ig> listB = this.f266a.b(inputStream);
            if (listB != null) {
                ikVar.k = new HashMap();
                for (ig igVar : listB) {
                    igVar.b = ikVar;
                    ikVar.k.put(Long.valueOf(igVar.e()), igVar);
                }
            }
            return ikVar;
        }
    }

    public byte[] h() throws Throwable {
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(this.e.a());
                dataOutputStream.writeLong(this.b);
                dataOutputStream.writeLong(this.d);
                dataOutputStream.writeBoolean(this.f);
                if (this.f) {
                    dataOutputStream.writeShort(this.g);
                    dataOutputStream.writeUTF(this.h);
                }
                dataOutputStream.writeShort(this.k.size());
                if (this.k != null) {
                    for (Map.Entry<Long, ig> entry : this.k.entrySet()) {
                        ig value = entry.getValue();
                        dataOutputStream.writeLong(entry.getKey().longValue());
                        dataOutputStream.writeUTF(value.t());
                        dataOutputStream.writeShort(value.f250a.size());
                        for (ih ihVar : value.f250a) {
                            dataOutputStream.writeShort(ihVar.f254a);
                            dataOutputStream.writeLong(ihVar.b);
                            dataOutputStream.writeLong(ihVar.c);
                            dataOutputStream.writeBoolean(ihVar.d);
                            dataOutputStream.writeShort(ihVar.e);
                            dataOutputStream.writeShort(ihVar.f.a());
                            if ((ihVar.e < 200 || ihVar.e >= 400) && ihVar.g != null) {
                                byte[] bytes = ihVar.g.getBytes();
                                dataOutputStream.writeShort(bytes.length);
                                dataOutputStream.write(bytes);
                            }
                            dataOutputStream.writeShort(ihVar.h);
                            dataOutputStream.writeInt((int) ihVar.k);
                        }
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                lp.a(dataOutputStream);
                return byteArray;
            } catch (IOException e) {
                e = e;
                dataOutputStream2 = dataOutputStream;
                try {
                    kc.a(6, f265a, "Error when generating report", e);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    lp.a(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                lp.a(dataOutputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }
}
