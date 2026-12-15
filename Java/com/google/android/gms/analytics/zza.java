package com.google.android.gms.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.internal.zzra;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class zza implements zzq {
    private final zzra zzAM;
    private final zzk zzAN;
    private AdvertisingIdClient.Info zzAO;
    private long zzAP;
    private String zzAQ;
    private boolean zzAR = false;
    private Object zzAS = new Object();

    zza(zzra zzraVar, zzk zzkVar) {
        com.google.android.gms.common.internal.zzx.zzl(zzraVar);
        com.google.android.gms.common.internal.zzx.zzl(zzkVar);
        this.zzAM = zzraVar;
        this.zzAN = zzkVar;
    }

    static String zzB(Context context) {
        String str = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("gaClientIdData");
            byte[] bArr = new byte[128];
            int i = fileInputStreamOpenFileInput.read(bArr, 0, 128);
            if (fileInputStreamOpenFileInput.available() > 0) {
                zzae.zzac("Hash file seems corrupted, deleting it.");
                fileInputStreamOpenFileInput.close();
                context.deleteFile("gaClientIdData");
            } else if (i <= 0) {
                zzae.zzaa("Hash file is empty.");
                fileInputStreamOpenFileInput.close();
            } else {
                String str2 = new String(bArr, 0, i);
                try {
                    fileInputStreamOpenFileInput.close();
                    str = str2;
                } catch (FileNotFoundException e) {
                    str = str2;
                } catch (IOException e2) {
                    str = str2;
                    zzae.zzac("Error reading Hash file, deleting it.");
                    context.deleteFile("gaClientIdData");
                    return str;
                }
            }
        } catch (FileNotFoundException e3) {
        } catch (IOException e4) {
        }
        return str;
    }

    private boolean zza(AdvertisingIdClient.Info info, AdvertisingIdClient.Info info2) {
        String strZzfw;
        String id = info2 == null ? null : info2.getId();
        if (TextUtils.isEmpty(id)) {
            return true;
        }
        String value = this.zzAN.getValue("&cid");
        synchronized (this.zzAS) {
            if (!this.zzAR) {
                this.zzAQ = zzB(this.zzAM.getContext());
                this.zzAR = true;
            } else if (TextUtils.isEmpty(this.zzAQ)) {
                String id2 = info != null ? info.getId() : null;
                if (id2 == null) {
                    return zzai(id + value);
                }
                this.zzAQ = zzah(id2 + value);
            }
            String strZzah = zzah(id + value);
            if (TextUtils.isEmpty(strZzah)) {
                return false;
            }
            if (strZzah.equals(this.zzAQ)) {
                return true;
            }
            if (TextUtils.isEmpty(this.zzAQ)) {
                strZzfw = value;
            } else {
                zzae.zzab("Resetting the client id because Advertising Id changed.");
                strZzfw = this.zzAN.zzfw();
                zzae.zzab("New client Id: " + strZzfw);
            }
            return zzai(id + strZzfw);
        }
    }

    static String zzah(String str) {
        MessageDigest messageDigestZzav = zzan.zzav("MD5");
        if (messageDigestZzav == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZzav.digest(str.getBytes())));
    }

    private boolean zzai(String str) {
        try {
            String strZzah = zzah(str);
            zzae.zzab("Storing hashed adid.");
            FileOutputStream fileOutputStreamOpenFileOutput = this.zzAM.getContext().openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strZzah.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.zzAQ = strZzah;
            return true;
        } catch (FileNotFoundException e) {
            zzae.zzZ("Error creating hash file.");
            return false;
        } catch (IOException e2) {
            zzae.zzZ("Error writing to hash file.");
            return false;
        }
    }

    @Override // com.google.android.gms.analytics.zzq
    public String getValue(String field) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.zzAP) > 1000) {
            AdvertisingIdClient.Info infoZzeZ = zzeZ();
            if (zza(this.zzAO, infoZzeZ)) {
                this.zzAO = infoZzeZ;
            } else {
                this.zzAO = new AdvertisingIdClient.Info("", false);
            }
            this.zzAP = jCurrentTimeMillis;
        }
        if (this.zzAO != null) {
            if ("&adid".equals(field)) {
                return this.zzAO.getId();
            }
            if ("&ate".equals(field)) {
                return this.zzAO.isLimitAdTrackingEnabled() ? AppEventsConstants.EVENT_PARAM_VALUE_NO : AppEventsConstants.EVENT_PARAM_VALUE_YES;
            }
        }
        return null;
    }

    AdvertisingIdClient.Info zzeZ() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(this.zzAM.getContext());
        } catch (GooglePlayServicesNotAvailableException e) {
            zzae.zzac("GooglePlayServicesNotAvailableException getting Ad Id Info");
            return null;
        } catch (GooglePlayServicesRepairableException e2) {
            zzae.zzac("GooglePlayServicesRepairableException getting Ad Id Info");
            return null;
        } catch (IOException e3) {
            zzae.zzac("IOException getting Ad Id Info");
            return null;
        } catch (IllegalStateException e4) {
            zzae.zzac("IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.");
            return null;
        } catch (Throwable th) {
            zzae.zzac("Unknown exception. Could not get the ad Id.");
            return null;
        }
    }
}
