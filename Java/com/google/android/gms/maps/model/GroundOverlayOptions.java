package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.internal.zzaa;

/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions implements SafeParcelable {
    public static final zze CREATOR = new zze();
    public static final float NO_DIMENSION = -1.0f;
    private final int zzFG;
    private float zzaqU;
    private float zzarb;
    private boolean zzarc;
    private BitmapDescriptor zzare;
    private LatLng zzarf;
    private float zzarg;
    private float zzarh;
    private LatLngBounds zzari;
    private float zzarj;
    private float zzark;
    private float zzarl;

    public GroundOverlayOptions() {
        this.zzarc = true;
        this.zzarj = 0.0f;
        this.zzark = 0.5f;
        this.zzarl = 0.5f;
        this.zzFG = 1;
    }

    GroundOverlayOptions(int versionCode, IBinder wrappedImage, LatLng location, float width, float height, LatLngBounds bounds, float bearing, float zIndex, boolean visible, float transparency, float anchorU, float anchorV) {
        this.zzarc = true;
        this.zzarj = 0.0f;
        this.zzark = 0.5f;
        this.zzarl = 0.5f;
        this.zzFG = versionCode;
        this.zzare = new BitmapDescriptor(com.google.android.gms.dynamic.zzd.zza.zzau(wrappedImage));
        this.zzarf = location;
        this.zzarg = width;
        this.zzarh = height;
        this.zzari = bounds;
        this.zzaqU = bearing;
        this.zzarb = zIndex;
        this.zzarc = visible;
        this.zzarj = transparency;
        this.zzark = anchorU;
        this.zzarl = anchorV;
    }

    private GroundOverlayOptions zza(LatLng latLng, float f, float f2) {
        this.zzarf = latLng;
        this.zzarg = f;
        this.zzarh = f2;
        return this;
    }

    public GroundOverlayOptions anchor(float u, float v) {
        this.zzark = u;
        this.zzarl = v;
        return this;
    }

    public GroundOverlayOptions bearing(float bearing) {
        this.zzaqU = ((bearing % 360.0f) + 360.0f) % 360.0f;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAnchorU() {
        return this.zzark;
    }

    public float getAnchorV() {
        return this.zzarl;
    }

    public float getBearing() {
        return this.zzaqU;
    }

    public LatLngBounds getBounds() {
        return this.zzari;
    }

    public float getHeight() {
        return this.zzarh;
    }

    public BitmapDescriptor getImage() {
        return this.zzare;
    }

    public LatLng getLocation() {
        return this.zzarf;
    }

    public float getTransparency() {
        return this.zzarj;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public float getWidth() {
        return this.zzarg;
    }

    public float getZIndex() {
        return this.zzarb;
    }

    public GroundOverlayOptions image(BitmapDescriptor image) {
        this.zzare = image;
        return this;
    }

    public boolean isVisible() {
        return this.zzarc;
    }

    public GroundOverlayOptions position(LatLng location, float width) {
        com.google.android.gms.common.internal.zzx.zza(this.zzari == null, "Position has already been set using positionFromBounds");
        com.google.android.gms.common.internal.zzx.zzb(location != null, "Location must be specified");
        com.google.android.gms.common.internal.zzx.zzb(width >= 0.0f, "Width must be non-negative");
        return zza(location, width, -1.0f);
    }

    public GroundOverlayOptions position(LatLng location, float width, float height) {
        com.google.android.gms.common.internal.zzx.zza(this.zzari == null, "Position has already been set using positionFromBounds");
        com.google.android.gms.common.internal.zzx.zzb(location != null, "Location must be specified");
        com.google.android.gms.common.internal.zzx.zzb(width >= 0.0f, "Width must be non-negative");
        com.google.android.gms.common.internal.zzx.zzb(height >= 0.0f, "Height must be non-negative");
        return zza(location, width, height);
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds bounds) {
        com.google.android.gms.common.internal.zzx.zza(this.zzarf == null, "Position has already been set using position: " + this.zzarf);
        this.zzari = bounds;
        return this;
    }

    public GroundOverlayOptions transparency(float transparency) {
        com.google.android.gms.common.internal.zzx.zzb(transparency >= 0.0f && transparency <= 1.0f, "Transparency must be in the range [0..1]");
        this.zzarj = transparency;
        return this;
    }

    public GroundOverlayOptions visible(boolean visible) {
        this.zzarc = visible;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        if (zzaa.zzqF()) {
            zzf.zza(this, out, flags);
        } else {
            zze.zza(this, out, flags);
        }
    }

    public GroundOverlayOptions zIndex(float zIndex) {
        this.zzarb = zIndex;
        return this;
    }

    IBinder zzqH() {
        return this.zzare.zzqe().asBinder();
    }
}
