package com.amazon.device.iap.internal;

import android.content.Context;
import android.content.Intent;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.RequestId;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: PurchasingManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f191a = d.class.getSimpleName();
    private static d b = new d();
    private final c c = e.b();
    private Context d;
    private PurchasingListener e;

    private d() {
    }

    public PurchasingListener a() {
        return this.e;
    }

    public Context b() {
        return this.d;
    }

    private void e() {
        if (this.e == null) {
            throw new IllegalStateException("You must register a PurchasingListener before invoking this operation");
        }
    }

    public void a(Context context, PurchasingListener purchasingListener) {
        com.amazon.device.iap.internal.util.e.a(f191a, "PurchasingListener registered: " + purchasingListener);
        com.amazon.device.iap.internal.util.e.a(f191a, "PurchasingListener Context: " + context);
        if (purchasingListener == null || context == null) {
            throw new IllegalArgumentException("Neither PurchasingListener or its Context can be null");
        }
        this.d = context.getApplicationContext();
        this.e = purchasingListener;
    }

    public RequestId c() {
        e();
        RequestId requestId = new RequestId();
        this.c.a(requestId);
        return requestId;
    }

    public RequestId a(String str) {
        com.amazon.device.iap.internal.util.d.a((Object) str, Product.SKU);
        e();
        RequestId requestId = new RequestId();
        this.c.a(requestId, str);
        return requestId;
    }

    public RequestId a(Set<String> set) {
        com.amazon.device.iap.internal.util.d.a((Object) set, "skus");
        com.amazon.device.iap.internal.util.d.a((Collection<? extends Object>) set, "skus");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().trim().length() == 0) {
                throw new IllegalArgumentException("Empty SKU values are not allowed");
            }
        }
        if (set.size() > 100) {
            throw new IllegalArgumentException(set.size() + " SKUs were provided, but no more than 100 SKUs are allowed");
        }
        e();
        RequestId requestId = new RequestId();
        this.c.a(requestId, new LinkedHashSet(set));
        return requestId;
    }

    public RequestId a(boolean z) {
        e();
        RequestId requestId = new RequestId();
        this.c.a(requestId, z);
        return requestId;
    }

    public void a(String str, FulfillmentResult fulfillmentResult) {
        if (com.amazon.device.iap.internal.util.d.a(str)) {
            throw new IllegalArgumentException("Empty receiptId is not allowed");
        }
        com.amazon.device.iap.internal.util.d.a(fulfillmentResult, "fulfillmentResult");
        e();
        this.c.a(new RequestId(), str, fulfillmentResult);
    }

    public void a(Context context, Intent intent) {
        try {
            this.c.a(context, intent);
        } catch (Exception e) {
            com.amazon.device.iap.internal.util.e.b(f191a, "Error in onReceive: " + e);
        }
    }

    public static d d() {
        return b;
    }
}
