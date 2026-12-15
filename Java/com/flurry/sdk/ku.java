package com.flurry.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ku<ObjectType> implements kx<ObjectType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final kx<ObjectType> f405a;

    public ku(kx<ObjectType> kxVar) {
        this.f405a = kxVar;
    }

    @Override // com.flurry.sdk.kx
    public void a(OutputStream outputStream, ObjectType objecttype) throws IOException {
        if (this.f405a != null && outputStream != null && objecttype != null) {
            this.f405a.a(outputStream, objecttype);
        }
    }

    @Override // com.flurry.sdk.kx
    public ObjectType b(InputStream inputStream) throws IOException {
        if (this.f405a == null || inputStream == null) {
            return null;
        }
        return this.f405a.b(inputStream);
    }
}
