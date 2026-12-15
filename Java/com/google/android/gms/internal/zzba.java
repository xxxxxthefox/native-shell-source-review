package com.google.android.gms.internal;

import android.content.Context;
import android.os.Parcel;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzba implements SafeParcelable {
    public static final zzbb CREATOR = new zzbb();
    public final int height;
    public final int heightPixels;
    public final int versionCode;
    public final int width;
    public final int widthPixels;
    public final String zzpa;
    public final boolean zzpb;
    public final zzba[] zzpc;

    public zzba() {
        this(2, "interstitial_mb", 0, 0, true, 0, 0, null);
    }

    zzba(int i, String str, int i2, int i3, boolean z, int i4, int i5, zzba[] zzbaVarArr) {
        this.versionCode = i;
        this.zzpa = str;
        this.height = i2;
        this.heightPixels = i3;
        this.zzpb = z;
        this.width = i4;
        this.widthPixels = i5;
        this.zzpc = zzbaVarArr;
    }

    public zzba(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    public zzba(Context context, AdSize[] adSizeArr) {
        int i;
        AdSize adSize = adSizeArr[0];
        this.versionCode = 2;
        this.zzpb = false;
        this.width = adSize.getWidth();
        this.height = adSize.getHeight();
        boolean z = this.width == -1;
        boolean z2 = this.height == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            this.widthPixels = zza(displayMetrics);
            i = (int) (this.widthPixels / displayMetrics.density);
        } else {
            int i2 = this.width;
            this.widthPixels = zzbe.zzbD().zza(displayMetrics, this.width);
            i = i2;
        }
        int iZzc = z2 ? zzc(displayMetrics) : this.height;
        this.heightPixels = zzbe.zzbD().zza(displayMetrics, iZzc);
        if (z || z2) {
            this.zzpa = i + "x" + iZzc + "_as";
        } else {
            this.zzpa = adSize.toString();
        }
        if (adSizeArr.length <= 1) {
            this.zzpc = null;
            return;
        }
        this.zzpc = new zzba[adSizeArr.length];
        for (int i3 = 0; i3 < adSizeArr.length; i3++) {
            this.zzpc[i3] = new zzba(context, adSizeArr[i3]);
        }
    }

    public zzba(zzba zzbaVar, zzba[] zzbaVarArr) {
        this(2, zzbaVar.zzpa, zzbaVar.height, zzbaVar.heightPixels, zzbaVar.zzpb, zzbaVar.width, zzbaVar.widthPixels, zzbaVarArr);
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return displayMetrics.widthPixels;
    }

    public static int zzb(DisplayMetrics displayMetrics) {
        return (int) (zzc(displayMetrics) * displayMetrics.density);
    }

    private static int zzc(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzbb.zza(this, out, flags);
    }

    public AdSize zzbB() {
        return com.google.android.gms.ads.zza.zza(this.width, this.height, this.zzpa);
    }
}
