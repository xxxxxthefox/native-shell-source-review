package com.amazon.device.iap.internal.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: CursorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f196a = b.class.getName() + "_PREFS";

    public static String a(String str) {
        d.a((Object) str, "userId");
        Context contextB = com.amazon.device.iap.internal.d.d().b();
        d.a(contextB, "context");
        return contextB.getSharedPreferences(f196a, 0).getString(str, null);
    }

    public static void a(String str, String str2) {
        d.a((Object) str, "userId");
        Context contextB = com.amazon.device.iap.internal.d.d().b();
        d.a(contextB, "context");
        SharedPreferences.Editor editorEdit = contextB.getSharedPreferences(f196a, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
