package com.google.android.gms.location.places;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class AutocompleteFilter implements SafeParcelable {
    public static final zzb CREATOR = new zzb();
    final int zzFG;
    final boolean zzanx;
    final List<Integer> zzany;
    private final Set<Integer> zzanz;

    AutocompleteFilter(int versionCode, boolean restrictToPlaces, Collection<Integer> placeTypes) {
        this.zzFG = versionCode;
        this.zzanx = restrictToPlaces;
        this.zzany = placeTypes == null ? Collections.emptyList() : new ArrayList<>(placeTypes);
        if (this.zzany.isEmpty()) {
            this.zzanz = Collections.emptySet();
        } else {
            this.zzanz = Collections.unmodifiableSet(new HashSet(this.zzany));
        }
    }

    public static AutocompleteFilter create(Collection<Integer> placeTypes) {
        return zza(true, placeTypes);
    }

    public static AutocompleteFilter zza(boolean z, Collection<Integer> collection) {
        return new AutocompleteFilter(0, z, collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzb zzbVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AutocompleteFilter)) {
            return false;
        }
        AutocompleteFilter autocompleteFilter = (AutocompleteFilter) object;
        return this.zzanz.equals(autocompleteFilter.zzanz) && this.zzanx == autocompleteFilter.zzanx;
    }

    public Set<Integer> getPlaceTypes() {
        return this.zzanz;
    }

    public int hashCode() {
        return zzw.hashCode(Boolean.valueOf(this.zzanx), this.zzanz);
    }

    public String toString() {
        zzw.zza zzaVarZzk = zzw.zzk(this);
        if (!this.zzanx) {
            zzaVarZzk.zza("restrictedToPlaces", Boolean.valueOf(this.zzanx));
        }
        zzaVarZzk.zza("placeTypes", this.zzanz);
        return zzaVarZzk.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzb zzbVar = CREATOR;
        zzb.zza(this, parcel, flags);
    }

    public boolean zzpF() {
        return this.zzanx;
    }
}
