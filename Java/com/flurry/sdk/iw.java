package com.flurry.sdk;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class iw {
    private static final String b = iw.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f287a;

    public static class a implements kx<iw> {
        @Override // com.flurry.sdk.kx
        public void a(OutputStream outputStream, iw iwVar) throws IOException {
            if (outputStream != null && iwVar != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.iw.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                };
                int length = 0;
                if (iwVar.f287a != null) {
                    length = iwVar.f287a.length;
                }
                dataOutputStream.writeShort(length);
                if (length > 0) {
                    dataOutputStream.write(iwVar.f287a);
                }
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.kx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public iw b(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.iw.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            };
            iw iwVar = new iw();
            int unsignedShort = dataInputStream.readUnsignedShort();
            if (unsignedShort > 0) {
                byte[] bArr = new byte[unsignedShort];
                dataInputStream.readFully(bArr);
                iwVar.f287a = bArr;
            }
            return iwVar;
        }
    }

    private iw() {
    }

    public iw(byte[] bArr) {
        this.f287a = bArr;
    }

    public iw(ix ixVar) throws Throwable {
        DataOutputStream dataOutputStream;
        int i;
        DataOutputStream dataOutputStream2 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(7);
                dataOutputStream.writeUTF(ixVar.a());
                dataOutputStream.writeLong(ixVar.b());
                dataOutputStream.writeLong(ixVar.c());
                dataOutputStream.writeLong(ixVar.d());
                dataOutputStream.writeBoolean(true);
                dataOutputStream.writeByte(-1);
                if (TextUtils.isEmpty(ixVar.f())) {
                    dataOutputStream.writeBoolean(false);
                } else {
                    dataOutputStream.writeBoolean(true);
                    dataOutputStream.writeUTF(ixVar.f());
                }
                if (TextUtils.isEmpty(ixVar.g())) {
                    dataOutputStream.writeBoolean(false);
                } else {
                    dataOutputStream.writeBoolean(true);
                    dataOutputStream.writeUTF(ixVar.g());
                }
                Map<String, String> mapH = ixVar.h();
                if (mapH == null) {
                    dataOutputStream.writeShort(0);
                } else {
                    dataOutputStream.writeShort(mapH.size());
                    for (Map.Entry<String, String> entry : mapH.entrySet()) {
                        dataOutputStream.writeUTF(entry.getKey());
                        dataOutputStream.writeUTF(entry.getValue());
                    }
                }
                Map<String, String> mapE = ixVar.e();
                if (mapE == null) {
                    dataOutputStream.writeShort(0);
                } else {
                    dataOutputStream.writeShort(mapE.size());
                    for (Map.Entry<String, String> entry2 : mapE.entrySet()) {
                        dataOutputStream.writeUTF(entry2.getKey());
                        dataOutputStream.writeUTF(entry2.getValue());
                        dataOutputStream.writeByte(0);
                    }
                }
                dataOutputStream.writeUTF(ixVar.i());
                dataOutputStream.writeUTF(ixVar.j());
                dataOutputStream.writeByte(ixVar.k());
                dataOutputStream.writeByte(ixVar.l());
                dataOutputStream.writeUTF(ixVar.m());
                if (ixVar.n() == null) {
                    dataOutputStream.writeBoolean(false);
                } else {
                    dataOutputStream.writeBoolean(true);
                    dataOutputStream.writeDouble(lp.a(ixVar.n().getLatitude(), 3));
                    dataOutputStream.writeDouble(lp.a(ixVar.n().getLongitude(), 3));
                    dataOutputStream.writeFloat(ixVar.n().getAccuracy());
                }
                dataOutputStream.writeInt(ixVar.o());
                dataOutputStream.writeByte(-1);
                dataOutputStream.writeByte(-1);
                dataOutputStream.writeByte(ixVar.p());
                if (ixVar.q() == null) {
                    dataOutputStream.writeBoolean(false);
                } else {
                    dataOutputStream.writeBoolean(true);
                    dataOutputStream.writeLong(ixVar.q().longValue());
                }
                Map<String, is> mapR = ixVar.r();
                if (mapR == null) {
                    dataOutputStream.writeShort(0);
                } else {
                    dataOutputStream.writeShort(mapR.size());
                    for (Map.Entry<String, is> entry3 : mapR.entrySet()) {
                        dataOutputStream.writeUTF(entry3.getKey());
                        dataOutputStream.writeInt(entry3.getValue().f281a);
                    }
                }
                List<it> listS = ixVar.s();
                if (listS == null) {
                    dataOutputStream.writeShort(0);
                } else {
                    dataOutputStream.writeShort(listS.size());
                    Iterator<it> it = listS.iterator();
                    while (it.hasNext()) {
                        dataOutputStream.write(it.next().e());
                    }
                }
                dataOutputStream.writeBoolean(ixVar.t());
                List<ir> listV = ixVar.v();
                if (listV != null) {
                    int i2 = 0;
                    int iA = 0;
                    int i3 = 0;
                    while (true) {
                        if (i2 >= listV.size()) {
                            i = i3;
                            break;
                        }
                        iA += listV.get(i2).a();
                        if (iA > 160000) {
                            kc.a(5, b, "Error Log size exceeded. No more event details logged.");
                            i = i3;
                            break;
                        } else {
                            i3++;
                            i2++;
                        }
                    }
                } else {
                    i = 0;
                }
                dataOutputStream.writeInt(ixVar.u());
                dataOutputStream.writeShort(i);
                for (int i4 = 0; i4 < i; i4++) {
                    dataOutputStream.write(listV.get(i4).b());
                }
                dataOutputStream.writeInt(-1);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeShort(0);
                this.f287a = byteArrayOutputStream.toByteArray();
                lp.a(dataOutputStream);
            } catch (IOException e) {
                e = e;
                dataOutputStream2 = dataOutputStream;
                try {
                    kc.a(6, b, "", e);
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

    public byte[] a() {
        return this.f287a;
    }
}
