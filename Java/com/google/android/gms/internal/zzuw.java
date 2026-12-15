package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzuw implements SafeParcelable {
    public static final Parcelable.Creator<zzuw> CREATOR = new zzux();
    final int zzFG;
    final boolean zzawX;
    final List<Scope> zzawY;

    zzuw(int i, boolean z, List<Scope> list) {
        this.zzFG = i;
        this.zzawX = z;
        this.zzawY = list;
    }

    public zzuw(boolean z, Set<Scope> set) {
        this(1, z, zza(set));
    }

    private static List<Scope> zza(Set<Scope> set) {
        return set == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(set));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzux.zza(this, dest, flags);
    }
}
