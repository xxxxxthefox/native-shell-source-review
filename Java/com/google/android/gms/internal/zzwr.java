package com.google.android.gms.internal;

import android.support.v4.media.TransportMediator;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes.dex */
public final class zzwr {
    private final ByteBuffer zzaHA;

    public static class zza extends IOException {
        zza(int i, int i2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + i + " limit " + i2 + ").");
        }
    }

    private zzwr(ByteBuffer byteBuffer) {
        this.zzaHA = byteBuffer;
    }

    private zzwr(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    public static int zzA(int i, int i2) {
        return zziz(i) + zziw(i2);
    }

    public static int zzB(int i, int i2) {
        return zziz(i) + zzix(i2);
    }

    public static int zzN(long j) {
        return zzQ(j);
    }

    public static int zzO(long j) {
        return zzQ(zzS(j));
    }

    public static int zzQ(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (Long.MIN_VALUE & j) == 0 ? 9 : 10;
    }

    public static long zzS(long j) {
        return (j << 1) ^ (j >> 63);
    }

    private static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int i2 = i;
        int iZza = length;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 2048) {
                iZza += zza(charSequence, i2);
                break;
            }
            i2++;
            iZza = ((127 - cCharAt) >>> 31) + iZza;
        }
        if (iZza < length) {
            throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iZza) + 4294967296L));
        }
        return iZza;
    }

    private static int zza(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = i;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i3) < 65536) {
                        throw new IllegalArgumentException("Unpaired surrogate at index " + i3);
                    }
                    i3++;
                }
            }
            i3++;
        }
        return i2;
    }

    private static int zza(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int length = charSequence.length();
        int i4 = 0;
        int i5 = i + i2;
        while (i4 < length && i4 + i < i5) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt >= 128) {
                break;
            }
            bArr[i + i4] = (byte) cCharAt;
            i4++;
        }
        if (i4 == length) {
            return i + length;
        }
        int i6 = i + i4;
        while (i4 < length) {
            char cCharAt2 = charSequence.charAt(i4);
            if (cCharAt2 < 128 && i6 < i5) {
                i3 = i6 + 1;
                bArr[i6] = (byte) cCharAt2;
            } else if (cCharAt2 < 2048 && i6 <= i5 - 2) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                i3 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i6 > i5 - 3) {
                    if (i6 > i5 - 4) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i6);
                    }
                    if (i4 + 1 != charSequence.length()) {
                        i4++;
                        char cCharAt3 = charSequence.charAt(i4);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            int i8 = i6 + 1;
                            bArr[i6] = (byte) ((codePoint >>> 18) | 240);
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i10 = i9 + 1;
                            bArr[i9] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i3 = i10 + 1;
                            bArr[i10] = (byte) ((codePoint & 63) | 128);
                        }
                    }
                    throw new IllegalArgumentException("Unpaired surrogate at index " + (i4 - 1));
                }
                int i11 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i12 = i11 + 1;
                bArr[i11] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i3 = i12 + 1;
                bArr[i12] = (byte) ((cCharAt2 & '?') | 128);
            }
            i4++;
            i6 = i3;
        }
        return i6;
    }

    private static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            zzb(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(zza(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int zzai(boolean z) {
        return 1;
    }

    public static int zzb(int i, double d) {
        return zziz(i) + zzf(d);
    }

    public static int zzb(int i, zzwy zzwyVar) {
        return (zziz(i) * 2) + zzd(zzwyVar);
    }

    public static int zzb(int i, byte[] bArr) {
        return zziz(i) + zzw(bArr);
    }

    public static zzwr zzb(byte[] bArr, int i, int i2) {
        return new zzwr(bArr, i, i2);
    }

    private static void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    if (i + 1 != charSequence.length()) {
                        i++;
                        char cCharAt2 = charSequence.charAt(i);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                        }
                    }
                    throw new IllegalArgumentException("Unpaired surrogate at index " + (i - 1));
                }
                byteBuffer.put((byte) ((cCharAt >>> '\f') | 480));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | 128));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            }
            i++;
        }
    }

    public static int zzc(int i, float f) {
        return zziz(i) + zzg(f);
    }

    public static int zzc(int i, zzwy zzwyVar) {
        return zziz(i) + zze(zzwyVar);
    }

    public static int zzc(int i, boolean z) {
        return zziz(i) + zzai(z);
    }

    public static int zzd(int i, long j) {
        return zziz(i) + zzN(j);
    }

    public static int zzd(zzwy zzwyVar) {
        return zzwyVar.zzvY();
    }

    public static int zzdM(String str) {
        int iZza = zza(str);
        return iZza + zziB(iZza);
    }

    public static int zze(int i, long j) {
        return zziz(i) + zzO(j);
    }

    public static int zze(zzwy zzwyVar) {
        int iZzvY = zzwyVar.zzvY();
        return iZzvY + zziB(iZzvY);
    }

    public static int zzf(double d) {
        return 8;
    }

    public static int zzg(float f) {
        return 4;
    }

    public static int zziB(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return ((-268435456) & i) == 0 ? 4 : 5;
    }

    public static int zziD(int i) {
        return (i << 1) ^ (i >> 31);
    }

    public static int zziw(int i) {
        if (i >= 0) {
            return zziB(i);
        }
        return 10;
    }

    public static int zzix(int i) {
        return zziB(zziD(i));
    }

    public static int zziz(int i) {
        return zziB(zzxb.zzD(i, 0));
    }

    public static int zzj(int i, String str) {
        return zziz(i) + zzdM(str);
    }

    public static zzwr zzu(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public static int zzw(byte[] bArr) {
        return zziB(bArr.length) + bArr.length;
    }

    public void zzC(int i, int i2) throws IOException {
        zziA(zzxb.zzD(i, i2));
    }

    public void zzL(long j) throws IOException {
        zzP(j);
    }

    public void zzM(long j) throws IOException {
        zzP(zzS(j));
    }

    public void zzP(long j) throws IOException {
        while (((-128) & j) != 0) {
            zziy((((int) j) & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            j >>>= 7;
        }
        zziy((int) j);
    }

    public void zzR(long j) throws IOException {
        zziy(((int) j) & 255);
        zziy(((int) (j >> 8)) & 255);
        zziy(((int) (j >> 16)) & 255);
        zziy(((int) (j >> 24)) & 255);
        zziy(((int) (j >> 32)) & 255);
        zziy(((int) (j >> 40)) & 255);
        zziy(((int) (j >> 48)) & 255);
        zziy(((int) (j >> 56)) & 255);
    }

    public void zza(int i, double d) throws IOException {
        zzC(i, 1);
        zze(d);
    }

    public void zza(int i, zzwy zzwyVar) throws IOException {
        zzC(i, 2);
        zzc(zzwyVar);
    }

    public void zza(int i, byte[] bArr) throws IOException {
        zzC(i, 2);
        zzv(bArr);
    }

    public void zzah(boolean z) throws IOException {
        zziy(z ? 1 : 0);
    }

    public void zzb(byte b) throws IOException {
        if (!this.zzaHA.hasRemaining()) {
            throw new zza(this.zzaHA.position(), this.zzaHA.limit());
        }
        this.zzaHA.put(b);
    }

    public void zzb(int i, float f) throws IOException {
        zzC(i, 5);
        zzf(f);
    }

    public void zzb(int i, long j) throws IOException {
        zzC(i, 0);
        zzL(j);
    }

    public void zzb(int i, String str) throws IOException {
        zzC(i, 2);
        zzdL(str);
    }

    public void zzb(int i, boolean z) throws IOException {
        zzC(i, 0);
        zzah(z);
    }

    public void zzb(zzwy zzwyVar) throws IOException {
        zzwyVar.zza(this);
    }

    public void zzc(int i, long j) throws IOException {
        zzC(i, 0);
        zzM(j);
    }

    public void zzc(zzwy zzwyVar) throws IOException {
        zziA(zzwyVar.zzvX());
        zzwyVar.zza(this);
    }

    public void zzc(byte[] bArr, int i, int i2) throws IOException {
        if (this.zzaHA.remaining() < i2) {
            throw new zza(this.zzaHA.position(), this.zzaHA.limit());
        }
        this.zzaHA.put(bArr, i, i2);
    }

    public void zzdL(String str) throws IOException {
        try {
            int iZziB = zziB(str.length());
            if (iZziB != zziB(str.length() * 3)) {
                zziA(zza(str));
                zza(str, this.zzaHA);
                return;
            }
            int iPosition = this.zzaHA.position();
            this.zzaHA.position(iPosition + iZziB);
            zza(str, this.zzaHA);
            int iPosition2 = this.zzaHA.position();
            this.zzaHA.position(iPosition);
            zziA((iPosition2 - iPosition) - iZziB);
            this.zzaHA.position(iPosition2);
        } catch (BufferOverflowException e) {
            throw new zza(this.zzaHA.position(), this.zzaHA.limit());
        }
    }

    public void zze(double d) throws IOException {
        zzR(Double.doubleToLongBits(d));
    }

    public void zzf(float f) throws IOException {
        zziC(Float.floatToIntBits(f));
    }

    public void zziA(int i) throws IOException {
        while ((i & (-128)) != 0) {
            zziy((i & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            i >>>= 7;
        }
        zziy(i);
    }

    public void zziC(int i) throws IOException {
        zziy(i & 255);
        zziy((i >> 8) & 255);
        zziy((i >> 16) & 255);
        zziy((i >> 24) & 255);
    }

    public void zziu(int i) throws IOException {
        if (i >= 0) {
            zziA(i);
        } else {
            zzP(i);
        }
    }

    public void zziv(int i) throws IOException {
        zziA(zziD(i));
    }

    public void zziy(int i) throws IOException {
        zzb((byte) i);
    }

    public void zzv(byte[] bArr) throws IOException {
        zziA(bArr.length);
        zzx(bArr);
    }

    public int zzvJ() {
        return this.zzaHA.remaining();
    }

    public void zzvK() {
        if (zzvJ() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public void zzx(byte[] bArr) throws IOException {
        zzc(bArr, 0, bArr.length);
    }

    public void zzy(int i, int i2) throws IOException {
        zzC(i, 0);
        zziu(i2);
    }

    public void zzz(int i, int i2) throws IOException {
        zzC(i, 0);
        zziv(i2);
    }
}
