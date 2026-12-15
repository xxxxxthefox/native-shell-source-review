package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.internal.zzaa;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions implements SafeParcelable {
    public static final zza CREATOR = new zza();
    private final int zzFG;
    private Boolean zzapJ;
    private Boolean zzapK;
    private int zzapL;
    private CameraPosition zzapM;
    private Boolean zzapN;
    private Boolean zzapO;
    private Boolean zzapP;
    private Boolean zzapQ;
    private Boolean zzapR;
    private Boolean zzapS;
    private Boolean zzapT;
    private Boolean zzapU;

    public GoogleMapOptions() {
        this.zzapL = -1;
        this.zzFG = 1;
    }

    GoogleMapOptions(int versionCode, byte zOrderOnTop, byte useViewLifecycleInFragment, int mapType, CameraPosition camera, byte zoomControlsEnabled, byte compassEnabled, byte scrollGesturesEnabled, byte zoomGesturesEnabled, byte tiltGesturesEnabled, byte rotateGesturesEnabled, byte liteMode, byte mapToolbarEnabled) {
        this.zzapL = -1;
        this.zzFG = versionCode;
        this.zzapJ = com.google.android.gms.maps.internal.zza.zza(zOrderOnTop);
        this.zzapK = com.google.android.gms.maps.internal.zza.zza(useViewLifecycleInFragment);
        this.zzapL = mapType;
        this.zzapM = camera;
        this.zzapN = com.google.android.gms.maps.internal.zza.zza(zoomControlsEnabled);
        this.zzapO = com.google.android.gms.maps.internal.zza.zza(compassEnabled);
        this.zzapP = com.google.android.gms.maps.internal.zza.zza(scrollGesturesEnabled);
        this.zzapQ = com.google.android.gms.maps.internal.zza.zza(zoomGesturesEnabled);
        this.zzapR = com.google.android.gms.maps.internal.zza.zza(tiltGesturesEnabled);
        this.zzapS = com.google.android.gms.maps.internal.zza.zza(rotateGesturesEnabled);
        this.zzapT = com.google.android.gms.maps.internal.zza.zza(liteMode);
        this.zzapU = com.google.android.gms.maps.internal.zza.zza(mapToolbarEnabled);
    }

    public static GoogleMapOptions createFromAttributes(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, com.google.android.gms.R.styleable.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_mapType)) {
            googleMapOptions.mapType(typedArrayObtainAttributes.getInt(com.google.android.gms.R.styleable.MapAttrs_mapType, -1));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_zOrderOnTop)) {
            googleMapOptions.zOrderOnTop(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_zOrderOnTop, false));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_useViewLifecycle)) {
            googleMapOptions.useViewLifecycleInFragment(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_useViewLifecycle, false));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiCompass)) {
            googleMapOptions.compassEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiCompass, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiRotateGestures)) {
            googleMapOptions.rotateGesturesEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiRotateGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiScrollGestures)) {
            googleMapOptions.scrollGesturesEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiScrollGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiTiltGestures)) {
            googleMapOptions.tiltGesturesEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiTiltGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiZoomGestures)) {
            googleMapOptions.zoomGesturesEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiZoomGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiZoomControls)) {
            googleMapOptions.zoomControlsEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiZoomControls, true));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_liteMode)) {
            googleMapOptions.liteMode(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_liteMode, false));
        }
        if (typedArrayObtainAttributes.hasValue(com.google.android.gms.R.styleable.MapAttrs_uiMapToolbar)) {
            googleMapOptions.mapToolbarEnabled(typedArrayObtainAttributes.getBoolean(com.google.android.gms.R.styleable.MapAttrs_uiMapToolbar, true));
        }
        googleMapOptions.camera(CameraPosition.createFromAttributes(context, attrs));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public GoogleMapOptions camera(CameraPosition camera) {
        this.zzapM = camera;
        return this;
    }

    public GoogleMapOptions compassEnabled(boolean enabled) {
        this.zzapO = Boolean.valueOf(enabled);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CameraPosition getCamera() {
        return this.zzapM;
    }

    public Boolean getCompassEnabled() {
        return this.zzapO;
    }

    public Boolean getLiteMode() {
        return this.zzapT;
    }

    public Boolean getMapToolbarEnabled() {
        return this.zzapU;
    }

    public int getMapType() {
        return this.zzapL;
    }

    public Boolean getRotateGesturesEnabled() {
        return this.zzapS;
    }

    public Boolean getScrollGesturesEnabled() {
        return this.zzapP;
    }

    public Boolean getTiltGesturesEnabled() {
        return this.zzapR;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.zzapK;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public Boolean getZOrderOnTop() {
        return this.zzapJ;
    }

    public Boolean getZoomControlsEnabled() {
        return this.zzapN;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.zzapQ;
    }

    public GoogleMapOptions liteMode(boolean enabled) {
        this.zzapT = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions mapToolbarEnabled(boolean enabled) {
        this.zzapU = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions mapType(int mapType) {
        this.zzapL = mapType;
        return this;
    }

    public GoogleMapOptions rotateGesturesEnabled(boolean enabled) {
        this.zzapS = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions scrollGesturesEnabled(boolean enabled) {
        this.zzapP = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions tiltGesturesEnabled(boolean enabled) {
        this.zzapR = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions useViewLifecycleInFragment(boolean useViewLifecycleInFragment) {
        this.zzapK = Boolean.valueOf(useViewLifecycleInFragment);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        if (zzaa.zzqF()) {
            zzb.zza(this, out, flags);
        } else {
            zza.zza(this, out, flags);
        }
    }

    public GoogleMapOptions zOrderOnTop(boolean zOrderOnTop) {
        this.zzapJ = Boolean.valueOf(zOrderOnTop);
        return this;
    }

    public GoogleMapOptions zoomControlsEnabled(boolean enabled) {
        this.zzapN = Boolean.valueOf(enabled);
        return this;
    }

    public GoogleMapOptions zoomGesturesEnabled(boolean enabled) {
        this.zzapQ = Boolean.valueOf(enabled);
        return this;
    }

    byte zzqh() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapJ);
    }

    byte zzqi() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapK);
    }

    byte zzqj() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapN);
    }

    byte zzqk() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapO);
    }

    byte zzql() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapP);
    }

    byte zzqm() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapQ);
    }

    byte zzqn() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapR);
    }

    byte zzqo() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapS);
    }

    byte zzqp() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapT);
    }

    byte zzqq() {
        return com.google.android.gms.maps.internal.zza.zzd(this.zzapU);
    }
}
