package com.google.android.gms.internal;

import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzqj extends com.google.android.gms.common.data.zzd {
    private final String TAG;

    public zzqj(DataHolder dataHolder, int i) {
        super(dataHolder, i);
        this.TAG = "SafeDataBufferRef";
    }

    protected int zzC(String str, int i) {
        return (!zzba(str) || zzbc(str)) ? i : getInteger(str);
    }

    protected float zza(String str, float f) {
        return (!zzba(str) || zzbc(str)) ? f : getFloat(str);
    }

    protected <E extends SafeParcelable> E zza(String str, Parcelable.Creator<E> creator) {
        byte[] bArrZzd = zzd(str, null);
        if (bArrZzd == null) {
            return null;
        }
        return (E) com.google.android.gms.common.internal.safeparcel.zzc.zza(bArrZzd, creator);
    }

    protected <E extends SafeParcelable> List<E> zza(String str, Parcelable.Creator<E> creator, List<E> list) {
        byte[] bArrZzd = zzd(str, null);
        if (bArrZzd == null) {
            return list;
        }
        try {
            zzwo zzwoVarZzr = zzwo.zzr(bArrZzd);
            if (zzwoVarZzr.zzaHn == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(zzwoVarZzr.zzaHn.length);
            byte[][] bArr = zzwoVarZzr.zzaHn;
            for (byte[] bArr2 : bArr) {
                arrayList.add(com.google.android.gms.common.internal.safeparcel.zzc.zza(bArr2, creator));
            }
            return arrayList;
        } catch (zzwx e) {
            if (!Log.isLoggable("SafeDataBufferRef", 6)) {
                return list;
            }
            Log.e("SafeDataBufferRef", "Cannot parse byte[]", e);
            return list;
        }
    }

    protected List<Integer> zza(String str, List<Integer> list) {
        byte[] bArrZzd = zzd(str, null);
        if (bArrZzd == null) {
            return list;
        }
        try {
            zzwo zzwoVarZzr = zzwo.zzr(bArrZzd);
            if (zzwoVarZzr.zzaHm == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(zzwoVarZzr.zzaHm.length);
            for (int i = 0; i < zzwoVarZzr.zzaHm.length; i++) {
                arrayList.add(Integer.valueOf(zzwoVarZzr.zzaHm[i]));
            }
            return arrayList;
        } catch (zzwx e) {
            if (!Log.isLoggable("SafeDataBufferRef", 6)) {
                return list;
            }
            Log.e("SafeDataBufferRef", "Cannot parse byte[]", e);
            return list;
        }
    }

    protected List<String> zzb(String str, List<String> list) {
        byte[] bArrZzd = zzd(str, null);
        if (bArrZzd == null) {
            return list;
        }
        try {
            zzwo zzwoVarZzr = zzwo.zzr(bArrZzd);
            return zzwoVarZzr.zzaHl != null ? Arrays.asList(zzwoVarZzr.zzaHl) : list;
        } catch (zzwx e) {
            if (!Log.isLoggable("SafeDataBufferRef", 6)) {
                return list;
            }
            Log.e("SafeDataBufferRef", "Cannot parse byte[]", e);
            return list;
        }
    }

    protected byte[] zzd(String str, byte[] bArr) {
        return (!zzba(str) || zzbc(str)) ? bArr : getByteArray(str);
    }

    protected boolean zzj(String str, boolean z) {
        return (!zzba(str) || zzbc(str)) ? z : getBoolean(str);
    }

    protected String zzz(String str, String str2) {
        return (!zzba(str) || zzbc(str)) ? str2 : getString(str);
    }
}
