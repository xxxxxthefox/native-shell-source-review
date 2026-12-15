package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.internal.zzaa;

/* JADX INFO: loaded from: classes.dex */
public final class TileOverlayOptions implements SafeParcelable {
    public static final zzw CREATOR = new zzw();
    private final int zzFG;
    private com.google.android.gms.maps.model.internal.zzo zzarH;
    private TileProvider zzarI;
    private boolean zzarJ;
    private float zzarb;
    private boolean zzarc;

    public TileOverlayOptions() {
        this.zzarc = true;
        this.zzarJ = true;
        this.zzFG = 1;
    }

    TileOverlayOptions(int versionCode, IBinder delegate, boolean visible, float zIndex, boolean fadeIn) {
        this.zzarc = true;
        this.zzarJ = true;
        this.zzFG = versionCode;
        this.zzarH = com.google.android.gms.maps.model.internal.zzo.zza.zzcf(delegate);
        this.zzarI = this.zzarH == null ? null : new TileProvider() { // from class: com.google.android.gms.maps.model.TileOverlayOptions.1
            private final com.google.android.gms.maps.model.internal.zzo zzarK;

            {
                this.zzarK = TileOverlayOptions.this.zzarH;
            }

            @Override // com.google.android.gms.maps.model.TileProvider
            public Tile getTile(int x, int y, int zoom) {
                try {
                    return this.zzarK.getTile(x, y, zoom);
                } catch (RemoteException e) {
                    return null;
                }
            }
        };
        this.zzarc = visible;
        this.zzarb = zIndex;
        this.zzarJ = fadeIn;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TileOverlayOptions fadeIn(boolean fadeIn) {
        this.zzarJ = fadeIn;
        return this;
    }

    public boolean getFadeIn() {
        return this.zzarJ;
    }

    public TileProvider getTileProvider() {
        return this.zzarI;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public float getZIndex() {
        return this.zzarb;
    }

    public boolean isVisible() {
        return this.zzarc;
    }

    public TileOverlayOptions tileProvider(final TileProvider tileProvider) {
        this.zzarI = tileProvider;
        this.zzarH = this.zzarI == null ? null : new com.google.android.gms.maps.model.internal.zzo.zza() { // from class: com.google.android.gms.maps.model.TileOverlayOptions.2
            @Override // com.google.android.gms.maps.model.internal.zzo
            public Tile getTile(int x, int y, int zoom) {
                return tileProvider.getTile(x, y, zoom);
            }
        };
        return this;
    }

    public TileOverlayOptions visible(boolean visible) {
        this.zzarc = visible;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        if (zzaa.zzqF()) {
            zzx.zza(this, out, flags);
        } else {
            zzw.zza(this, out, flags);
        }
    }

    public TileOverlayOptions zIndex(float zIndex) {
        this.zzarb = zIndex;
        return this;
    }

    IBinder zzqK() {
        return this.zzarH.asBinder();
    }
}
