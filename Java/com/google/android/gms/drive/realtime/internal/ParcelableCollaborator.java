package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableCollaborator implements SafeParcelable {
    public static final Parcelable.Creator<ParcelableCollaborator> CREATOR = new zzp();
    final int zzFG;
    final String zzSJ;
    final boolean zzWX;
    final boolean zzWY;
    final String zzWZ;
    final String zzXa;
    final String zzXb;
    final String zzyL;

    ParcelableCollaborator(int versionCode, boolean isMe, boolean isAnonymous, String sessionId, String userId, String displayName, String color, String photoUrl) {
        this.zzFG = versionCode;
        this.zzWX = isMe;
        this.zzWY = isAnonymous;
        this.zzyL = sessionId;
        this.zzWZ = userId;
        this.zzSJ = displayName;
        this.zzXa = color;
        this.zzXb = photoUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ParcelableCollaborator) {
            return this.zzyL.equals(((ParcelableCollaborator) obj).zzyL);
        }
        return false;
    }

    public int hashCode() {
        return this.zzyL.hashCode();
    }

    public String toString() {
        return "Collaborator [isMe=" + this.zzWX + ", isAnonymous=" + this.zzWY + ", sessionId=" + this.zzyL + ", userId=" + this.zzWZ + ", displayName=" + this.zzSJ + ", color=" + this.zzXa + ", photoUrl=" + this.zzXb + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzp.zza(this, dest, flags);
    }
}
