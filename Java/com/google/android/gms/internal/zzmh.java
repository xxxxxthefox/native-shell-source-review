package com.google.android.gms.internal;

import com.google.android.gms.common.api.Scope;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzmh {
    public static Scope[] zzi(List<String> list) {
        com.google.android.gms.common.internal.zzx.zzb(list, "scopeStrings can't be null.");
        Scope[] scopeArr = new Scope[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            scopeArr[i] = new Scope(list.get(i));
        }
        return scopeArr;
    }
}
