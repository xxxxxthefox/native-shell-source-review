package com.flurry.sdk;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f312a = ja.class.getName();

    public static String a(String str) {
        String str2 = "a=" + jo.a().d();
        if (!TextUtils.isEmpty(str)) {
            return String.format("%s&%s", str2, "cid=" + b(str));
        }
        return str2;
    }

    private static String b(String str) {
        byte[] bArr = null;
        if (str != null && str.trim().length() > 0) {
            try {
                byte[] bArrF = lp.f(str);
                if (bArrF != null && bArrF.length == 20) {
                    try {
                        kc.a(5, f312a, "syndication hashedId is:" + new String(bArrF));
                    } catch (Exception e) {
                        bArr = bArrF;
                        kc.a(6, f312a, "Exception in getHashedSyndicationIdString()");
                    }
                } else {
                    kc.a(6, f312a, "sha1 is not 20 bytes long: " + Arrays.toString(bArrF));
                    bArrF = null;
                }
                bArr = bArrF;
            } catch (Exception e2) {
            }
        }
        return lp.a(bArr);
    }
}
