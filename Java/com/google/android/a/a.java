package com.google.android.a;

import android.util.Base64;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
class a implements i {
    a() {
    }

    @Override // com.google.android.a.i
    public String a(byte[] bArr, boolean z) {
        return Base64.encodeToString(bArr, z ? 11 : 2);
    }

    @Override // com.google.android.a.i
    public byte[] a(String str, boolean z) throws IllegalArgumentException {
        return Base64.decode(str, z ? 11 : 2);
    }
}
