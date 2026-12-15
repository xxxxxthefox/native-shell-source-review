package com.amazon.device.iap.internal.b.c;

import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.b.i;
import java.util.Set;

/* JADX INFO: compiled from: GetItemDataCommandBase.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Set<String> f172a;

    c(e eVar, String str, Set<String> set) {
        super(eVar, "getItem_data", str);
        this.f172a = set;
        a("skus", set);
    }
}
