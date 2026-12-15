package com.google.android.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MotionEvent f597a;
    protected DisplayMetrics b;
    protected i c;
    private j d;

    protected abstract void b(Context context);

    protected abstract void c(Context context);

    protected d(Context context, i iVar, j jVar) {
        this.c = iVar;
        this.d = jVar;
        try {
            this.b = context.getResources().getDisplayMetrics();
        } catch (UnsupportedOperationException e) {
            this.b = new DisplayMetrics();
            this.b.density = 1.0f;
        }
    }

    @Override // com.google.android.a.c
    public String a(Context context) {
        return a(context, null, false);
    }

    @Override // com.google.android.a.c
    public String a(Context context, String str) {
        return a(context, str, true);
    }

    private String a(Context context, String str, boolean z) {
        byte[] bArrB;
        try {
            synchronized (this) {
                a();
                if (z) {
                    c(context);
                } else {
                    b(context);
                }
                bArrB = b();
            }
            if (bArrB.length == 0) {
                return Integer.toString(5);
            }
            return a(bArrB, str);
        } catch (UnsupportedEncodingException e) {
            return Integer.toString(7);
        } catch (IOException e2) {
            return Integer.toString(3);
        } catch (NoSuchAlgorithmException e3) {
            return Integer.toString(7);
        }
    }

    protected void a(int i, long j) throws IOException {
        this.d.a(i, j);
    }

    protected void a(int i, String str) throws IOException {
        this.d.a(i, str);
    }

    private void a() {
        this.d.a();
    }

    private byte[] b() throws IOException {
        return this.d.b();
    }

    String a(byte[] bArr, String str) throws NoSuchAlgorithmException, IOException {
        byte[] bArrArray;
        if (bArr.length > 239) {
            a();
            a(20, 1L);
            bArr = b();
        }
        if (bArr.length < 239) {
            byte[] bArr2 = new byte[239 - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).array();
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(bArrArray);
        byte[] bArrArray2 = ByteBuffer.allocate(256).put(messageDigest.digest()).put(bArrArray).array();
        byte[] bArr3 = new byte[256];
        new b().a(bArrArray2, bArr3);
        if (str != null && str.length() > 0) {
            a(str, bArr3);
        }
        return this.c.a(bArr3, true);
    }

    void a(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (str.length() > 32) {
            str = str.substring(0, 32);
        }
        new com.google.b.a.a(str.getBytes("UTF-8")).a(bArr);
    }
}
