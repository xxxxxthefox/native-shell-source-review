package com.flurry.sdk;

import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f314a = jc.class.getSimpleName();
    private static jc b;
    private final Set<String> c = v();
    private final Map<jk, byte[]> d = new HashMap();
    private final jx<lc> e = new jx<lc>() { // from class: com.flurry.sdk.jc.1
        @Override // com.flurry.sdk.jx
        public void a(lc lcVar) {
            switch (AnonymousClass4.f319a[lcVar.c.ordinal()]) {
                case 1:
                    if (jc.this.c()) {
                        jo.a().b(new lr() { // from class: com.flurry.sdk.jc.1.1
                            @Override // com.flurry.sdk.lr
                            public void a() {
                                jc.this.j();
                            }
                        });
                    }
                    break;
            }
        }
    };
    private a f = a.NONE;
    private AdvertisingIdClient.Info g;
    private String h;
    private byte[] i;

    enum a {
        NONE,
        ADVERTISING,
        DEVICE,
        HASHED_IMEI,
        REPORTED_IDS,
        FINISHED
    }

    public static synchronized jc a() {
        if (b == null) {
            b = new jc();
        }
        return b;
    }

    public static void b() {
        b = null;
    }

    private jc() {
        jy.a().a("com.flurry.android.sdk.FlurrySessionEvent", this.e);
        jo.a().b(new lr() { // from class: com.flurry.sdk.jc.2
            @Override // com.flurry.sdk.lr
            public void a() {
                jc.this.i();
            }
        });
    }

    public boolean c() {
        return a.FINISHED.equals(this.f);
    }

    public String d() {
        if (this.g == null) {
            return null;
        }
        return this.g.getId();
    }

    public boolean e() {
        return this.g == null || !this.g.isLimitAdTrackingEnabled();
    }

    public String f() {
        return this.h;
    }

    public byte[] g() {
        return this.i;
    }

    public Map<jk, byte[]> h() {
        return Collections.unmodifiableMap(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        while (!a.FINISHED.equals(this.f)) {
            switch (this.f) {
                case NONE:
                    this.f = a.ADVERTISING;
                    break;
                case ADVERTISING:
                    this.f = a.DEVICE;
                    break;
                case DEVICE:
                    this.f = a.HASHED_IMEI;
                    break;
                case HASHED_IMEI:
                    this.f = a.REPORTED_IDS;
                    break;
                case REPORTED_IDS:
                    this.f = a.FINISHED;
                    break;
            }
            try {
                switch (this.f) {
                    case ADVERTISING:
                        j();
                        break;
                    case DEVICE:
                        k();
                        break;
                    case HASHED_IMEI:
                        l();
                        break;
                    case REPORTED_IDS:
                        x();
                        break;
                }
            } catch (Exception e) {
                kc.a(4, f314a, "Exception during id fetch:" + this.f + ", " + e);
            }
        }
        jy.a().a(new jd());
    }

    /* JADX INFO: renamed from: com.flurry.sdk.jc$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f319a;

        static {
            try {
                b[a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                b[a.ADVERTISING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                b[a.DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                b[a.HASHED_IMEI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                b[a.REPORTED_IDS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            f319a = new int[lc.a.values().length];
            try {
                f319a[lc.a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        lp.b();
        if (m()) {
            this.g = n();
            if (c()) {
                x();
                jy.a().a(new je());
            }
        }
    }

    private void k() {
        lp.b();
        this.h = o();
    }

    private void l() {
        if (jo.a().c().checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            w();
        }
    }

    private boolean m() {
        try {
            int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(jo.a().c());
            if (iIsGooglePlayServicesAvailable == 0) {
                return true;
            }
            kc.e(f314a, "Google Play Services not available - connection result: " + iIsGooglePlayServicesAvailable);
            return false;
        } catch (Exception e) {
            kc.b(f314a, "GOOGLE PLAY SERVICES EXCEPTION: " + e.getMessage());
            kc.b(f314a, "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return false;
        } catch (NoClassDefFoundError e2) {
            kc.b(f314a, "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return false;
        }
    }

    private AdvertisingIdClient.Info n() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(jo.a().c());
        } catch (Exception e) {
            kc.b(f314a, "GOOGLE PLAY SERVICES ERROR: " + e.getMessage());
            kc.b(f314a, "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        }
    }

    private String o() {
        String strP = p();
        return !TextUtils.isEmpty(strP) ? strP : q();
    }

    private String p() {
        String string = Settings.Secure.getString(jo.a().c().getContentResolver(), "android_id");
        if (a(string)) {
            return "AND" + string;
        }
        return null;
    }

    private String q() throws Throwable {
        String strS = s();
        if (TextUtils.isEmpty(strS)) {
            strS = t();
            if (TextUtils.isEmpty(strS)) {
                strS = r();
            }
            b(strS);
        }
        return strS;
    }

    private boolean a(String str) {
        return (TextUtils.isEmpty(str) || c(str.toLowerCase(Locale.US))) ? false : true;
    }

    private String r() {
        return "ID" + Long.toString(Double.doubleToLongBits(Math.random()) + ((System.nanoTime() + (lp.i(lm.c(jo.a().c())) * 37)) * 37), 16);
    }

    private void b(String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            File fileStreamPath = jo.a().c().getFileStreamPath(u());
            if (lo.a(fileStreamPath)) {
                a(str, fileStreamPath);
            }
        }
    }

    private void a(String str, File file) throws Throwable {
        DataOutputStream dataOutputStream;
        try {
            try {
                dataOutputStream = new DataOutputStream(new FileOutputStream(file));
                try {
                    a(str, dataOutputStream);
                    lp.a(dataOutputStream);
                } catch (Throwable th) {
                    th = th;
                    kc.a(6, f314a, "Error when saving deviceId", th);
                    lp.a(dataOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                lp.a(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.flurry.sdk.jc] */
    private String s() throws Throwable {
        DataInputStream dataInputStream;
        String strA = null;
        File fileStreamPath = jo.a().c().getFileStreamPath(u());
        if (fileStreamPath != null) {
            ?? Exists = fileStreamPath.exists();
            try {
                if (Exists != 0) {
                    try {
                        dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                        try {
                            strA = a(dataInputStream);
                            lp.a((Closeable) dataInputStream);
                            Exists = dataInputStream;
                        } catch (Throwable th) {
                            th = th;
                            kc.a(6, f314a, "Error when loading deviceId", th);
                            lp.a((Closeable) dataInputStream);
                            Exists = dataInputStream;
                        }
                    } catch (Throwable th2) {
                        Exists = 0;
                        th = th2;
                        lp.a((Closeable) Exists);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return strA;
    }

    private String t() throws Throwable {
        String[] list;
        DataInputStream dataInputStream;
        Throwable th;
        String strB = null;
        File filesDir = jo.a().c().getFilesDir();
        if (filesDir != null && (list = filesDir.list(new FilenameFilter() { // from class: com.flurry.sdk.jc.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith(".flurryagent.");
            }
        })) != null && list.length != 0) {
            File fileStreamPath = jo.a().c().getFileStreamPath(list[0]);
            if (fileStreamPath != null && fileStreamPath.exists()) {
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    try {
                        try {
                            strB = b(dataInputStream);
                            lp.a((Closeable) dataInputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            kc.a(6, f314a, "Error when loading deviceId", th);
                            lp.a((Closeable) dataInputStream);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lp.a((Closeable) dataInputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dataInputStream = null;
                }
            }
        }
        return strB;
    }

    private void a(String str, DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(1);
        dataOutput.writeUTF(str);
    }

    private String a(DataInput dataInput) throws IOException {
        if (1 != dataInput.readInt()) {
            return null;
        }
        return dataInput.readUTF();
    }

    private String b(DataInput dataInput) throws IOException {
        if (46586 != dataInput.readUnsignedShort() || 2 != dataInput.readUnsignedShort()) {
            return null;
        }
        dataInput.readUTF();
        return dataInput.readUTF();
    }

    private String u() {
        return ".flurryb.";
    }

    private boolean c(String str) {
        return this.c.contains(str);
    }

    private Set<String> v() {
        HashSet hashSet = new HashSet();
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        return Collections.unmodifiableSet(hashSet);
    }

    private void w() {
        String deviceId;
        TelephonyManager telephonyManager = (TelephonyManager) jo.a().c().getSystemService("phone");
        if (telephonyManager != null && (deviceId = telephonyManager.getDeviceId()) != null && deviceId.trim().length() > 0) {
            try {
                byte[] bArrF = lp.f(deviceId);
                if (bArrF != null && bArrF.length == 20) {
                    this.i = bArrF;
                } else {
                    kc.a(6, f314a, "sha1 is not 20 bytes long: " + Arrays.toString(bArrF));
                }
            } catch (Exception e) {
                kc.a(6, f314a, "Exception in generateHashedImei()");
            }
        }
    }

    private void x() {
        String strD = d();
        if (strD != null) {
            kc.a(3, f314a, "Fetched advertising id");
            this.d.put(jk.AndroidAdvertisingId, lp.e(strD));
        }
        String strF = f();
        if (strF != null) {
            kc.a(3, f314a, "Fetched device id");
            this.d.put(jk.DeviceId, lp.e(strF));
        }
        byte[] bArrG = g();
        if (bArrG != null) {
            kc.a(3, f314a, "Fetched hashed IMEI");
            this.d.put(jk.Sha1Imei, bArrG);
        }
    }
}
