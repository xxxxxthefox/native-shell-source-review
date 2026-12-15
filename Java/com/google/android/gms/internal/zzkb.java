package com.google.android.gms.internal;

import com.google.android.gms.common.api.Api;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: classes.dex */
public final class zzkb {
    public static final Api.zzc<zzju> zzGR = new Api.zzc<>();
    public static final String zzKO = zzjv.zzaL("com.google.cast.receiver");
    public static final String zzKP = zzjv.zzaL("com.google.cast.tp.connection");
    public static final Charset zzKQ;

    static {
        Charset charsetForName = null;
        try {
            charsetForName = Charset.forName("UTF-8");
        } catch (IllegalCharsetNameException e) {
        } catch (UnsupportedCharsetException e2) {
        }
        zzKQ = charsetForName;
    }
}
