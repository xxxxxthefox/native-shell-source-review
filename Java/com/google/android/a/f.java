package com.google.android.a;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: compiled from: IMASDK */
    class a {
        private String b;
        private boolean c;

        public a(String str, boolean z) {
            this.b = str;
            this.c = z;
        }

        public String a() {
            return this.b;
        }

        public boolean b() {
            return this.c;
        }
    }

    public static f a(String str, Context context) {
        com.google.android.a.a aVar = new com.google.android.a.a();
        a(str, context, aVar);
        return new f(context, aVar, new l(239));
    }

    protected f(Context context, i iVar, j jVar) {
        super(context, iVar, jVar);
    }

    a g(Context context) throws GooglePlayServicesNotAvailableException, IOException {
        String strA;
        int i = 0;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            String id = advertisingIdInfo.getId();
            if (id == null || !id.matches("^[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}$")) {
                strA = id;
            } else {
                byte[] bArr = new byte[16];
                int i2 = 0;
                while (i < id.length()) {
                    if (i == 8 || i == 13 || i == 18 || i == 23) {
                        i++;
                    }
                    bArr[i2] = (byte) ((Character.digit(id.charAt(i), 16) << 4) + Character.digit(id.charAt(i + 1), 16));
                    i2++;
                    i += 2;
                }
                strA = this.c.a(bArr, true);
            }
            return new a(strA, advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (GooglePlayServicesRepairableException e) {
            throw new IOException(e);
        } catch (SecurityException e2) {
            throw new IOException(e2);
        }
    }

    @Override // com.google.android.a.e, com.google.android.a.d
    protected void b(Context context) {
        super.b(context);
        try {
            try {
                a aVarG = g(context);
                a(28, aVarG.b() ? 1L : 0L);
                String strA = aVarG.a();
                if (strA != null) {
                    a(26, 5L);
                    a(24, strA);
                }
            } catch (GooglePlayServicesNotAvailableException e) {
                a(24, d(context));
            }
        } catch (e.a e2) {
        } catch (IOException e3) {
        }
    }
}
