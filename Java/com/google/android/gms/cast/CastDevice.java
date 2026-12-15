package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zzjv;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CastDevice implements SafeParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new zzb();
    private final int zzFG;
    private String zzIE;
    String zzIF;
    private Inet4Address zzIG;
    private String zzIH;
    private String zzII;
    private String zzIJ;
    private int zzIK;
    private List<WebImage> zzIL;
    private int zzIM;
    private int zzrX;

    private CastDevice() {
        this(3, null, null, null, null, null, -1, new ArrayList(), 0, -1);
    }

    CastDevice(int versionCode, String deviceId, String hostAddress, String friendlyName, String modelName, String deviceVersion, int servicePort, List<WebImage> icons, int capabilities, int status) {
        this.zzFG = versionCode;
        this.zzIE = deviceId;
        this.zzIF = hostAddress;
        if (this.zzIF != null) {
            try {
                InetAddress byName = InetAddress.getByName(this.zzIF);
                if (byName instanceof Inet4Address) {
                    this.zzIG = (Inet4Address) byName;
                }
            } catch (UnknownHostException e) {
                this.zzIG = null;
            }
        }
        this.zzIH = friendlyName;
        this.zzII = modelName;
        this.zzIJ = deviceVersion;
        this.zzIK = servicePort;
        this.zzIL = icons;
        this.zzIM = capabilities;
        this.zzrX = status;
    }

    public static CastDevice getFromBundle(Bundle extras) {
        if (extras == null) {
            return null;
        }
        extras.setClassLoader(CastDevice.class.getClassLoader());
        return (CastDevice) extras.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        if (getDeviceId() == null) {
            return castDevice.getDeviceId() == null;
        }
        return zzjv.zza(this.zzIE, castDevice.zzIE) && zzjv.zza(this.zzIG, castDevice.zzIG) && zzjv.zza(this.zzII, castDevice.zzII) && zzjv.zza(this.zzIH, castDevice.zzIH) && zzjv.zza(this.zzIJ, castDevice.zzIJ) && this.zzIK == castDevice.zzIK && zzjv.zza(this.zzIL, castDevice.zzIL) && this.zzIM == castDevice.zzIM && this.zzrX == castDevice.zzrX;
    }

    public int getCapabilities() {
        return this.zzIM;
    }

    public String getDeviceId() {
        return this.zzIE;
    }

    public String getDeviceVersion() {
        return this.zzIJ;
    }

    public String getFriendlyName() {
        return this.zzIH;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    public WebImage getIcon(int preferredWidth, int preferredHeight) {
        WebImage webImage;
        WebImage webImage2 = null;
        if (this.zzIL.isEmpty()) {
            return null;
        }
        if (preferredWidth <= 0 || preferredHeight <= 0) {
            return this.zzIL.get(0);
        }
        WebImage webImage3 = null;
        for (WebImage webImage4 : this.zzIL) {
            int width = webImage4.getWidth();
            int height = webImage4.getHeight();
            if (width < preferredWidth || height < preferredHeight) {
                if (width >= preferredWidth || height >= preferredHeight || (webImage2 != null && (webImage2.getWidth() >= width || webImage2.getHeight() >= height))) {
                    webImage4 = webImage2;
                    webImage = webImage3;
                } else {
                    webImage = webImage3;
                }
            } else if (webImage3 == null || (webImage3.getWidth() > width && webImage3.getHeight() > height)) {
                WebImage webImage5 = webImage2;
                webImage = webImage4;
                webImage4 = webImage5;
            } else {
                webImage4 = webImage2;
                webImage = webImage3;
            }
            webImage3 = webImage;
            webImage2 = webImage4;
        }
        if (webImage3 == null) {
            webImage3 = webImage2 != null ? webImage2 : this.zzIL.get(0);
        }
        return webImage3;
    }

    public List<WebImage> getIcons() {
        return Collections.unmodifiableList(this.zzIL);
    }

    public Inet4Address getIpAddress() {
        return this.zzIG;
    }

    public String getModelName() {
        return this.zzII;
    }

    public int getServicePort() {
        return this.zzIK;
    }

    public int getStatus() {
        return this.zzrX;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public boolean hasIcons() {
        return !this.zzIL.isEmpty();
    }

    public int hashCode() {
        if (this.zzIE == null) {
            return 0;
        }
        return this.zzIE.hashCode();
    }

    public boolean isOnLocalNetwork() {
        return !this.zzIE.startsWith("__cast_nearby__");
    }

    public boolean isSameDevice(CastDevice castDevice) {
        if (castDevice == null) {
            return false;
        }
        if (getDeviceId() == null) {
            return castDevice.getDeviceId() == null;
        }
        return zzjv.zza(getDeviceId(), castDevice.getDeviceId());
    }

    public void putInBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", this);
    }

    public String toString() {
        return String.format("\"%s\" (%s)", this.zzIH, this.zzIE);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzb.zza(this, out, flags);
    }
}
