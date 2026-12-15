package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzw {

    public static final class zza {
        private final List<String> zzQr;
        private final Object zzzF;

        private zza(Object obj) {
            this.zzzF = zzx.zzl(obj);
            this.zzQr = new ArrayList();
        }

        public String toString() {
            StringBuilder sbAppend = new StringBuilder(100).append(this.zzzF.getClass().getSimpleName()).append('{');
            int size = this.zzQr.size();
            for (int i = 0; i < size; i++) {
                sbAppend.append(this.zzQr.get(i));
                if (i < size - 1) {
                    sbAppend.append(", ");
                }
            }
            return sbAppend.append('}').toString();
        }

        public zza zza(String str, Object obj) {
            this.zzQr.add(((String) zzx.zzl(str)) + "=" + String.valueOf(obj));
            return this;
        }
    }

    public static boolean equal(Object a2, Object b) {
        return a2 == b || (a2 != null && a2.equals(b));
    }

    public static int hashCode(Object... objects) {
        return Arrays.hashCode(objects);
    }

    public static zza zzk(Object obj) {
        return new zza(obj);
    }
}
