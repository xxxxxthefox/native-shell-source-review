package com.google.android.gms.location;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzb implements SafeParcelable {
    private final int zzFG;
    private final List<Integer> zzame;
    private static final List<Integer> zzama = Collections.unmodifiableList(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18));
    private static final List<Integer> zzamb = Collections.unmodifiableList(Arrays.asList(1, 18));
    private static final List<Integer> zzamc = Collections.unmodifiableList(Arrays.asList(2, 4, 6, 8, 10, 12, 14, 16));
    private static final List<Integer> zzamd = Collections.unmodifiableList(Arrays.asList(3, 5, 7, 9, 11, 13, 15, 17));
    public static final zzc CREATOR = new zzc();

    zzb(int i, List<Integer> list) {
        this.zzFG = i;
        this.zzame = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzc.zza(this, out, flags);
    }

    public List<Integer> zzpq() {
        return this.zzame;
    }
}
