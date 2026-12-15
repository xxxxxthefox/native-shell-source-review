package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zze<T extends SafeParcelable> extends AbstractDataBuffer<T> {
    private static final String[] zzNS = {ShareConstants.WEB_DIALOG_PARAM_DATA};
    private final Parcelable.Creator<T> zzNT;

    public zze(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.zzNT = creator;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    /* JADX INFO: renamed from: zzaw, reason: merged with bridge method [inline-methods] */
    public T get(int i) {
        byte[] bArrZzf = this.zzMd.zzf(ShareConstants.WEB_DIALOG_PARAM_DATA, i, this.zzMd.zzax(i));
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrZzf, 0, bArrZzf.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = this.zzNT.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }
}
