package com.google.android.gms.games.snapshot;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.zza;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public final class SnapshotMetadataChangeEntity extends SnapshotMetadataChange implements SafeParcelable {
    public static final SnapshotMetadataChangeCreator CREATOR = new SnapshotMetadataChangeCreator();
    private final int zzFG;
    private final String zzZO;
    private final Long zzakF;
    private final Uri zzakH;
    private final Long zzakI;
    private zza zzakJ;

    SnapshotMetadataChangeEntity() {
        this(5, null, null, null, null, null);
    }

    SnapshotMetadataChangeEntity(int versionCode, String description, Long playedTimeMillis, zza coverImage, Uri coverImageUri, Long progressValue) {
        this.zzFG = versionCode;
        this.zzZO = description;
        this.zzakI = playedTimeMillis;
        this.zzakJ = coverImage;
        this.zzakH = coverImageUri;
        this.zzakF = progressValue;
        if (this.zzakJ != null) {
            zzx.zza(this.zzakH == null, "Cannot set both a URI and an image");
        } else if (this.zzakH != null) {
            zzx.zza(this.zzakJ == null, "Cannot set both a URI and an image");
        }
    }

    SnapshotMetadataChangeEntity(String description, Long playedTimeMillis, zza coverImage, Uri coverImageUri, Long progressValue) {
        this(5, description, playedTimeMillis, coverImage, coverImageUri, progressValue);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadataChange
    public Bitmap getCoverImage() {
        if (this.zzakJ == null) {
            return null;
        }
        return this.zzakJ.zziv();
    }

    public Uri getCoverImageUri() {
        return this.zzakH;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadataChange
    public String getDescription() {
        return this.zzZO;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadataChange
    public Long getPlayedTimeMillis() {
        return this.zzakI;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadataChange
    public Long getProgressValue() {
        return this.zzakF;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        SnapshotMetadataChangeCreator.zza(this, out, flags);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadataChange
    public zza zzpc() {
        return this.zzakJ;
    }
}
