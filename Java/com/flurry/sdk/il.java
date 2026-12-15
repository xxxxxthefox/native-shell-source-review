package com.flurry.sdk;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public class il {
    private static final String b = il.class.getName();
    private static il c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f269a;
    private jv<List<im>> d;
    private List<im> e;
    private boolean f;

    private il() {
    }

    public static synchronized il a() {
        if (c == null) {
            c = new il();
            c.e();
        }
        return c;
    }

    private void e() {
        this.d = new jv<>(jo.a().c().getFileStreamPath(f()), ".yflurrypulselogging.", 1, new la<List<im>>() { // from class: com.flurry.sdk.il.1
            @Override // com.flurry.sdk.la
            public kx<List<im>> a(int i) {
                return new kw(new im.a());
            }
        });
        this.f = ((Boolean) lg.a().a("UseHttps")).booleanValue();
        kc.a(4, b, "initSettings, UseHttps = " + this.f);
        this.e = this.d.a();
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    public synchronized void a(ik ikVar) {
        try {
            this.e.add(new im(ikVar.h()));
            kc.a(4, b, "Saving persistent Pulse logging data.");
            this.d.a(this.e);
        } catch (IOException e) {
            kc.a(6, b, "Error when generating pulse log report in addReport part");
        }
    }

    public byte[] b() throws Throwable {
        DataOutputStream dataOutputStream;
        byte[] byteArray;
        DataOutputStream dataOutputStream2 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                if (this.e == null || this.e.isEmpty()) {
                    byteArray = byteArrayOutputStream.toByteArray();
                    lp.a(dataOutputStream);
                } else {
                    dataOutputStream.writeShort(1);
                    dataOutputStream.writeShort(1);
                    dataOutputStream.writeLong(System.currentTimeMillis());
                    dataOutputStream.writeUTF(jo.a().d());
                    dataOutputStream.writeUTF(jl.a().e());
                    dataOutputStream.writeShort(jp.a());
                    dataOutputStream.writeShort(3);
                    dataOutputStream.writeUTF(jl.a().d());
                    dataOutputStream.writeBoolean(jc.a().e());
                    ArrayList<hr> arrayList = new ArrayList();
                    for (Map.Entry<jk, byte[]> entry : jc.a().h().entrySet()) {
                        hr hrVar = new hr();
                        hrVar.f220a = entry.getKey().d;
                        if (entry.getKey().e) {
                            hrVar.b = new String(entry.getValue());
                        } else {
                            hrVar.b = lp.b(entry.getValue());
                        }
                        arrayList.add(hrVar);
                    }
                    dataOutputStream.writeShort(arrayList.size());
                    for (hr hrVar2 : arrayList) {
                        dataOutputStream.writeShort(hrVar2.f220a);
                        byte[] bytes = hrVar2.b.getBytes();
                        dataOutputStream.writeShort(bytes.length);
                        dataOutputStream.write(bytes);
                    }
                    dataOutputStream.writeShort(6);
                    dataOutputStream.writeShort(ie.MODEL.a());
                    dataOutputStream.writeUTF(Build.MODEL);
                    dataOutputStream.writeShort(ie.BRAND.a());
                    dataOutputStream.writeUTF(Build.BOARD);
                    dataOutputStream.writeShort(ie.ID.a());
                    dataOutputStream.writeUTF(Build.ID);
                    dataOutputStream.writeShort(ie.DEVICE.a());
                    dataOutputStream.writeUTF(Build.DEVICE);
                    dataOutputStream.writeShort(ie.PRODUCT.a());
                    dataOutputStream.writeUTF(Build.PRODUCT);
                    dataOutputStream.writeShort(ie.VERSION_RELEASE.a());
                    dataOutputStream.writeUTF(Build.VERSION.RELEASE);
                    dataOutputStream.writeShort(this.e.size());
                    for (int i = 0; i < this.e.size(); i++) {
                        dataOutputStream.write(this.e.get(i).a());
                    }
                    byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                    CRC32 crc32 = new CRC32();
                    crc32.update(byteArray2);
                    dataOutputStream.writeInt((int) crc32.getValue());
                    byteArray = byteArrayOutputStream.toByteArray();
                    lp.a(dataOutputStream);
                }
                return byteArray;
            } catch (IOException e) {
                e = e;
                dataOutputStream2 = dataOutputStream;
                try {
                    kc.a(6, b, "Error when generating report", e);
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

    public synchronized void a(byte[] bArr) {
        if (!ji.a().c()) {
            kc.a(5, b, "Reports were not sent! No Internet connection!");
        } else if (bArr == null || bArr.length == 0) {
            kc.a(3, b, "No report need be sent");
        } else {
            String strG = g();
            kc.a(4, b, "PulseLoggingManager: start upload data " + bArr + " to " + strG);
            kj kjVar = new kj();
            kjVar.a(strG);
            kjVar.d(100000);
            kjVar.a(kl.a.kPost);
            kjVar.b(true);
            kjVar.a("Content-Type", "application/octet-stream");
            kjVar.a((kx) new kt());
            kjVar.a(bArr);
            kjVar.a((kj.a) new kj.a<byte[], Void>() { // from class: com.flurry.sdk.il.2
                @Override // com.flurry.sdk.kj.a
                public void a(kj<byte[], Void> kjVar2, Void r7) throws Throwable {
                    int iH = kjVar2.h();
                    if (iH <= 0) {
                        kc.e(il.b, "Server Error: " + iH);
                        return;
                    }
                    if (iH < 200 || iH >= 300) {
                        kc.a(3, il.b, "Pulse logging report sent unsuccessfully, HTTP response:" + iH);
                        return;
                    }
                    kc.a(3, il.b, "Pulse logging report sent successfully HTTP response:" + iH);
                    il.this.e.clear();
                    il.this.d.a(il.this.e);
                }
            });
            jm.a().a(this, kjVar);
        }
    }

    public synchronized void c() {
        try {
            a(b());
        } catch (IOException e) {
            kc.a(6, b, "Report not send due to exception in generate data");
        }
    }

    private String f() {
        return ".yflurrypulselogging." + Long.toString(lp.i(jo.a().d()), 16);
    }

    private String g() {
        if (this.f269a != null) {
            return this.f269a;
        }
        if (this.f) {
            return "https://data.flurry.com/pcr.do";
        }
        return "https://data.flurry.com/pcr.do";
    }

    public void a(String str) {
        if (str != null && !str.endsWith(".do")) {
            kc.a(5, b, "overriding analytics agent report URL without an endpoint, are you sure?");
        }
        this.f269a = str;
    }
}
