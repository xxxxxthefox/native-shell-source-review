package com.google.android.gms.games.internal;

import com.google.android.gms.common.internal.zzh;
import com.google.android.gms.internal.zzly;

/* JADX INFO: loaded from: classes.dex */
public abstract class GamesDowngradeableSafeParcel extends zzh {
    protected static boolean zzd(Integer num) {
        if (num == null) {
            return false;
        }
        return zzly.zzbe(num.intValue());
    }
}
