package com.amazon.device.iap.internal.b.h;

import android.os.RemoteException;
import com.amazon.android.framework.exception.KiwiException;
import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.b.i;
import com.amazon.venezia.command.SuccessResult;
import com.native.hybrid.BuildConfig;

/* JADX INFO: compiled from: SubmitMetricCommand.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f185a = a.class.getSimpleName();

    public a(e eVar, String str, String str2) {
        super(eVar, "submit_metric", BuildConfig.VERSION_NAME);
        a("metricName", str);
        a("metricAttributes", str2);
        b(false);
    }

    @Override // com.amazon.device.iap.internal.b.i
    protected boolean a(SuccessResult successResult) throws RemoteException, KiwiException {
        return true;
    }
}
