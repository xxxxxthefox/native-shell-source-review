package com.google.android.gms.internal;

import android.support.v7.widget.ActivityChooserView;
import com.flurry.android.Constants;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzwq {
    private final byte[] buffer;
    private int zzaHr;
    private int zzaHs;
    private int zzaHt;
    private int zzaHu;
    private int zzaHv;
    private int zzaHx;
    private int zzaHw = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private int zzaHy = 64;
    private int zzaHz = 67108864;

    private zzwq(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzaHr = i;
        this.zzaHs = i + i2;
        this.zzaHu = i;
    }

    public static long zzK(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static zzwq zza(byte[] bArr, int i, int i2) {
        return new zzwq(bArr, i, i2);
    }

    public static int zzio(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static zzwq zzt(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    private void zzvF() {
        this.zzaHs += this.zzaHt;
        int i = this.zzaHs;
        if (i <= this.zzaHw) {
            this.zzaHt = 0;
        } else {
            this.zzaHt = i - this.zzaHw;
            this.zzaHs -= this.zzaHt;
        }
    }

    public int getPosition() {
        return this.zzaHu - this.zzaHr;
    }

    public byte[] readBytes() throws IOException {
        int iZzvB = zzvB();
        if (iZzvB > this.zzaHs - this.zzaHu || iZzvB <= 0) {
            return zzis(iZzvB);
        }
        byte[] bArr = new byte[iZzvB];
        System.arraycopy(this.buffer, this.zzaHu, bArr, 0, iZzvB);
        this.zzaHu = iZzvB + this.zzaHu;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(zzvE());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(zzvD());
    }

    public String readString() throws IOException {
        int iZzvB = zzvB();
        if (iZzvB > this.zzaHs - this.zzaHu || iZzvB <= 0) {
            return new String(zzis(iZzvB), "UTF-8");
        }
        String str = new String(this.buffer, this.zzaHu, iZzvB, "UTF-8");
        this.zzaHu = iZzvB + this.zzaHu;
        return str;
    }

    public void zza(zzwy zzwyVar) throws IOException {
        int iZzvB = zzvB();
        if (this.zzaHx >= this.zzaHy) {
            throw zzwx.zzvW();
        }
        int iZzip = zzip(iZzvB);
        this.zzaHx++;
        zzwyVar.zzb(this);
        zzim(0);
        this.zzaHx--;
        zziq(iZzip);
    }

    public void zza(zzwy zzwyVar, int i) throws IOException {
        if (this.zzaHx >= this.zzaHy) {
            throw zzwx.zzvW();
        }
        this.zzaHx++;
        zzwyVar.zzb(this);
        zzim(zzxb.zzD(i, 4));
        this.zzaHx--;
    }

    public void zzim(int i) throws zzwx {
        if (this.zzaHv != i) {
            throw zzwx.zzvU();
        }
    }

    public boolean zzin(int i) throws IOException {
        switch (zzxb.zziH(i)) {
            case 0:
                zzvx();
                return true;
            case 1:
                zzvE();
                return true;
            case 2:
                zzit(zzvB());
                return true;
            case 3:
                zzvv();
                zzim(zzxb.zzD(zzxb.zziI(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                zzvD();
                return true;
            default:
                throw zzwx.zzvV();
        }
    }

    public int zzip(int i) throws zzwx {
        if (i < 0) {
            throw zzwx.zzvR();
        }
        int i2 = this.zzaHu + i;
        int i3 = this.zzaHw;
        if (i2 > i3) {
            throw zzwx.zzvQ();
        }
        this.zzaHw = i2;
        zzvF();
        return i3;
    }

    public void zziq(int i) {
        this.zzaHw = i;
        zzvF();
    }

    public void zzir(int i) {
        if (i > this.zzaHu - this.zzaHr) {
            throw new IllegalArgumentException("Position " + i + " is beyond current " + (this.zzaHu - this.zzaHr));
        }
        if (i < 0) {
            throw new IllegalArgumentException("Bad position " + i);
        }
        this.zzaHu = this.zzaHr + i;
    }

    public byte[] zzis(int i) throws IOException {
        if (i < 0) {
            throw zzwx.zzvR();
        }
        if (this.zzaHu + i > this.zzaHw) {
            zzit(this.zzaHw - this.zzaHu);
            throw zzwx.zzvQ();
        }
        if (i > this.zzaHs - this.zzaHu) {
            throw zzwx.zzvQ();
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.buffer, this.zzaHu, bArr, 0, i);
        this.zzaHu += i;
        return bArr;
    }

    public void zzit(int i) throws IOException {
        if (i < 0) {
            throw zzwx.zzvR();
        }
        if (this.zzaHu + i > this.zzaHw) {
            zzit(this.zzaHw - this.zzaHu);
            throw zzwx.zzvQ();
        }
        if (i > this.zzaHs - this.zzaHu) {
            throw zzwx.zzvQ();
        }
        this.zzaHu += i;
    }

    public long zzvA() throws IOException {
        return zzK(zzvC());
    }

    public int zzvB() throws IOException {
        byte bZzvI = zzvI();
        if (bZzvI >= 0) {
            return bZzvI;
        }
        int i = bZzvI & 127;
        byte bZzvI2 = zzvI();
        if (bZzvI2 >= 0) {
            return i | (bZzvI2 << 7);
        }
        int i2 = i | ((bZzvI2 & 127) << 7);
        byte bZzvI3 = zzvI();
        if (bZzvI3 >= 0) {
            return i2 | (bZzvI3 << 14);
        }
        int i3 = i2 | ((bZzvI3 & 127) << 14);
        byte bZzvI4 = zzvI();
        if (bZzvI4 >= 0) {
            return i3 | (bZzvI4 << 21);
        }
        int i4 = i3 | ((bZzvI4 & 127) << 21);
        byte bZzvI5 = zzvI();
        int i5 = i4 | (bZzvI5 << 28);
        if (bZzvI5 >= 0) {
            return i5;
        }
        for (int i6 = 0; i6 < 5; i6++) {
            if (zzvI() >= 0) {
                return i5;
            }
        }
        throw zzwx.zzvS();
    }

    public long zzvC() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzvI = zzvI();
            j |= ((long) (bZzvI & 127)) << i;
            if ((bZzvI & 128) == 0) {
                return j;
            }
        }
        throw zzwx.zzvS();
    }

    public int zzvD() throws IOException {
        return (zzvI() & Constants.UNKNOWN) | ((zzvI() & Constants.UNKNOWN) << 8) | ((zzvI() & Constants.UNKNOWN) << 16) | ((zzvI() & Constants.UNKNOWN) << 24);
    }

    public long zzvE() throws IOException {
        byte bZzvI = zzvI();
        return ((((long) zzvI()) & 255) << 8) | (((long) bZzvI) & 255) | ((((long) zzvI()) & 255) << 16) | ((((long) zzvI()) & 255) << 24) | ((((long) zzvI()) & 255) << 32) | ((((long) zzvI()) & 255) << 40) | ((((long) zzvI()) & 255) << 48) | ((((long) zzvI()) & 255) << 56);
    }

    public int zzvG() {
        if (this.zzaHw == Integer.MAX_VALUE) {
            return -1;
        }
        return this.zzaHw - this.zzaHu;
    }

    public boolean zzvH() {
        return this.zzaHu == this.zzaHs;
    }

    public byte zzvI() throws IOException {
        if (this.zzaHu == this.zzaHs) {
            throw zzwx.zzvQ();
        }
        byte[] bArr = this.buffer;
        int i = this.zzaHu;
        this.zzaHu = i + 1;
        return bArr[i];
    }

    public int zzvu() throws IOException {
        if (zzvH()) {
            this.zzaHv = 0;
            return 0;
        }
        this.zzaHv = zzvB();
        if (this.zzaHv == 0) {
            throw zzwx.zzvT();
        }
        return this.zzaHv;
    }

    public void zzvv() throws IOException {
        int iZzvu;
        do {
            iZzvu = zzvu();
            if (iZzvu == 0) {
                return;
            }
        } while (zzin(iZzvu));
    }

    public long zzvw() throws IOException {
        return zzvC();
    }

    public int zzvx() throws IOException {
        return zzvB();
    }

    public boolean zzvy() throws IOException {
        return zzvB() != 0;
    }

    public int zzvz() throws IOException {
        return zzio(zzvB());
    }

    public byte[] zzx(int i, int i2) {
        if (i2 == 0) {
            return zzxb.zzaHV;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzaHr + i, bArr, 0, i2);
        return bArr;
    }
}
