package com.amazon.device.iap.internal.b.b;

import com.amazon.android.framework.exception.KiwiException;
import com.amazon.device.iap.internal.b.e;
import com.native.hybrid.BuildConfig;

/* JADX INFO: compiled from: PurchaseItemCommandV1.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public b(e eVar, String str) {
        super(eVar, BuildConfig.VERSION_NAME, str);
    }

    protected void preExecution() throws KiwiException {
        super.preExecution();
        com.amazon.device.iap.internal.c.b.a().b(c());
    }
}
