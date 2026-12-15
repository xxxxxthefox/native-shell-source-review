package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.wearable.MessageEvent;

/* JADX INFO: loaded from: classes.dex */
public class zzal implements SafeParcelable, MessageEvent {
    public static final Parcelable.Creator<zzal> CREATOR = new zzam();
    final int zzFG;
    private final int zzRV;
    private final String zzaGw;
    private final byte[] zzakd;
    private final String zzanN;

    zzal(int i, int i2, String str, byte[] bArr, String str2) {
        this.zzFG = i;
        this.zzRV = i2;
        this.zzaGw = str;
        this.zzakd = bArr;
        this.zzanN = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public byte[] getData() {
        return this.zzakd;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public String getPath() {
        return this.zzaGw;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public int getRequestId() {
        return this.zzRV;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public String getSourceNodeId() {
        return this.zzanN;
    }

    public String toString() {
        return "MessageEventParcelable[" + this.zzRV + "," + this.zzaGw + ", size=" + (this.zzakd == null ? "null" : Integer.valueOf(this.zzakd.length)) + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzam.zza(this, dest, flags);
    }
}
