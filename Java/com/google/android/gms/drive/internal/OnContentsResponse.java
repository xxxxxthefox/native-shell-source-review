package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes.dex */
public class OnContentsResponse implements SafeParcelable {
    public static final Parcelable.Creator<OnContentsResponse> CREATOR = new zzap();
    final int zzFG;
    final Contents zzTO;
    final boolean zzUP;

    OnContentsResponse(int versionCode, Contents contents, boolean outOfDate) {
        this.zzFG = versionCode;
        this.zzTO = contents;
        this.zzUP = outOfDate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzap.zza(this, dest, flags);
    }

    public Contents zzkL() {
        return this.zzTO;
    }

    public boolean zzkM() {
        return this.zzUP;
    }
}
