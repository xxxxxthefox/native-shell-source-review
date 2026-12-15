package com.google.android.gms.location.places;

import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes.dex */
public final class PlacesOptions implements Api.ApiOptions.Optional {
    public final String zzaob;

    public static class Builder {
        private String zzaoc;

        public PlacesOptions build() {
            return new PlacesOptions(this);
        }
    }

    private PlacesOptions(Builder builder) {
        this.zzaob = builder.zzaoc;
    }
}
