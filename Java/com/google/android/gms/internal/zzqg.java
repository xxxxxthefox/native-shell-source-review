package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class zzqg extends zzqj implements Place {
    private final String zzanM;
    private boolean zzaoI;
    private final zzqf zzaoL;

    public zzqg(DataHolder dataHolder, int i, Context context) {
        super(dataHolder, i);
        this.zzaoL = context != null ? zzqf.zzab(context) : null;
        this.zzaoI = zzj("place_is_logging_enabled", false);
        this.zzanM = zzz("place_id", "");
    }

    private void zzcn(String str) {
        if (!this.zzaoI || this.zzaoL == null) {
            return;
        }
        this.zzaoL.zzy(this.zzanM, str);
    }

    @Override // com.google.android.gms.location.places.Place
    public CharSequence getAddress() {
        zzcn("getAddress");
        return zzz("place_address", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public String getId() {
        zzcn("getId");
        return this.zzanM;
    }

    @Override // com.google.android.gms.location.places.Place
    public LatLng getLatLng() {
        zzcn("getLatLng");
        return (LatLng) zza("place_lat_lng", LatLng.CREATOR);
    }

    @Override // com.google.android.gms.location.places.Place
    public Locale getLocale() {
        zzcn("getLocale");
        String strZzz = zzz("place_locale", "");
        return !TextUtils.isEmpty(strZzz) ? new Locale(strZzz) : Locale.getDefault();
    }

    @Override // com.google.android.gms.location.places.Place
    public CharSequence getName() {
        zzcn("getName");
        return zzz("place_name", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public CharSequence getPhoneNumber() {
        zzcn("getPhoneNumber");
        return zzz("place_phone_number", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public List<Integer> getPlaceTypes() {
        zzcn("getPlaceTypes");
        return zza("place_types", Collections.emptyList());
    }

    @Override // com.google.android.gms.location.places.Place
    public int getPriceLevel() {
        zzcn("getPriceLevel");
        return zzC("place_price_level", -1);
    }

    @Override // com.google.android.gms.location.places.Place
    public float getRating() {
        zzcn("getRating");
        return zza("place_rating", -1.0f);
    }

    @Override // com.google.android.gms.location.places.Place
    public LatLngBounds getViewport() {
        zzcn("getViewport");
        return (LatLngBounds) zza("place_viewport", LatLngBounds.CREATOR);
    }

    @Override // com.google.android.gms.location.places.Place
    public Uri getWebsiteUri() {
        zzcn("getWebsiteUri");
        String strZzz = zzz("place_website_uri", null);
        if (strZzz == null) {
            return null;
        }
        return Uri.parse(strZzz);
    }

    @Override // com.google.android.gms.location.places.Place
    public boolean zzpI() {
        zzcn("isPermanentlyClosed");
        return zzj("place_is_permanently_closed", false);
    }

    public float zzpO() {
        zzcn("getLevelNumber");
        return zza("place_level_number", 0.0f);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzpV, reason: merged with bridge method [inline-methods] */
    public Place freeze() {
        zzpy.zza zzaVarZzY = new zzpy.zza().zzY(this.zzaoI);
        this.zzaoI = false;
        zzpy zzpyVarZzpW = zzaVarZzY.zzcq(getAddress().toString()).zzp(zzb("place_attributions", Collections.emptyList())).zzco(getId()).zzX(zzpI()).zza(getLatLng()).zzc(zzpO()).zzcp(getName().toString()).zzcr(getPhoneNumber().toString()).zzfH(getPriceLevel()).zzd(getRating()).zzo(getPlaceTypes()).zza(getViewport()).zzk(getWebsiteUri()).zzpW();
        zzpyVarZzpW.setLocale(getLocale());
        zzpyVarZzpW.zza(this.zzaoL);
        return zzpyVarZzpW;
    }
}
