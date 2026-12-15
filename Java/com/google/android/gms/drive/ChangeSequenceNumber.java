package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.drive.internal.zzam;
import com.google.android.gms.internal.zzwy;

/* JADX INFO: loaded from: classes.dex */
public class ChangeSequenceNumber implements SafeParcelable {
    public static final Parcelable.Creator<ChangeSequenceNumber> CREATOR = new zza();
    final int zzFG;
    final long zzRR;
    final long zzRS;
    final long zzRT;
    private volatile String zzRU = null;

    ChangeSequenceNumber(int versionCode, long sequenceNumber, long databaseInstanceId, long accountId) {
        zzx.zzO(sequenceNumber != -1);
        zzx.zzO(databaseInstanceId != -1);
        zzx.zzO(accountId != -1);
        this.zzFG = versionCode;
        this.zzRR = sequenceNumber;
        this.zzRS = databaseInstanceId;
        this.zzRT = accountId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String encodeToString() {
        if (this.zzRU == null) {
            this.zzRU = "ChangeSequenceNumber:" + Base64.encodeToString(zzkn(), 10);
        }
        return this.zzRU;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ChangeSequenceNumber)) {
            return false;
        }
        ChangeSequenceNumber changeSequenceNumber = (ChangeSequenceNumber) obj;
        return changeSequenceNumber.zzRS == this.zzRS && changeSequenceNumber.zzRT == this.zzRT && changeSequenceNumber.zzRR == this.zzRR;
    }

    public int hashCode() {
        return (String.valueOf(this.zzRR) + String.valueOf(this.zzRS) + String.valueOf(this.zzRT)).hashCode();
    }

    public String toString() {
        return encodeToString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zza.zza(this, out, flags);
    }

    final byte[] zzkn() {
        zzam zzamVar = new zzam();
        zzamVar.versionCode = this.zzFG;
        zzamVar.zzUF = this.zzRR;
        zzamVar.zzUG = this.zzRS;
        zzamVar.zzUH = this.zzRT;
        return zzwy.zzf(zzamVar);
    }
}
