package com.amazon.device.iap.internal.b.d;

import com.amazon.android.framework.exception.KiwiException;
import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.b.i;

/* JADX INFO: compiled from: PurchaseUpdatesCommandBase.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f174a;

    b(e eVar, String str, boolean z) {
        super(eVar, "purchase_updates", str);
        this.f174a = z;
    }

    protected void preExecution() throws KiwiException {
        super.preExecution();
        a("cursor", this.f174a ? null : com.amazon.device.iap.internal.util.b.a((String) b().d().a("userId")));
    }
}
