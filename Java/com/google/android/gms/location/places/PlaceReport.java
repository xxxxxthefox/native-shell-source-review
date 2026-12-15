package com.google.android.gms.location.places;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public class PlaceReport implements SafeParcelable {
    public static final PlaceReportCreator CREATOR = new PlaceReportCreator();
    private final String mTag;
    final int zzFG;
    private final String zzanM;
    private final String zzanN;

    PlaceReport(int versionCode, String placeId, String tag, String source) {
        this.zzFG = versionCode;
        this.zzanM = placeId;
        this.mTag = tag;
        this.zzanN = source;
    }

    public static PlaceReport create(String placeId, String tag) {
        return zzf(placeId, tag, "unknown");
    }

    private static boolean zzcm(String str) {
        switch (str) {
            case "unknown":
            case "userReported":
            case "inferredGeofencing":
            case "inferredRadioSignals":
            case "inferredReverseGeocoding":
                return true;
            default:
                return false;
        }
    }

    public static PlaceReport zzf(String str, String str2, String str3) {
        zzx.zzbn(str);
        zzx.zzbn(str2);
        zzx.zzbn(str3);
        zzx.zzb(zzcm(str3), "Invalid source");
        return new PlaceReport(1, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        PlaceReportCreator placeReportCreator = CREATOR;
        return 0;
    }

    public boolean equals(Object that) {
        if (!(that instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) that;
        return zzw.equal(this.zzanM, placeReport.zzanM) && zzw.equal(this.mTag, placeReport.mTag) && zzw.equal(this.zzanN, placeReport.zzanN);
    }

    public String getPlaceId() {
        return this.zzanM;
    }

    public String getSource() {
        return this.zzanN;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzanM, this.mTag, this.zzanN);
    }

    public String toString() {
        zzw.zza zzaVarZzk = zzw.zzk(this);
        zzaVarZzk.zza("placeId", this.zzanM);
        zzaVarZzk.zza("tag", this.mTag);
        if (!"unknown".equals(this.zzanN)) {
            zzaVarZzk.zza("source", this.zzanN);
        }
        return zzaVarZzk.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        PlaceReportCreator placeReportCreator = CREATOR;
        PlaceReportCreator.zza(this, out, flags);
    }
}
