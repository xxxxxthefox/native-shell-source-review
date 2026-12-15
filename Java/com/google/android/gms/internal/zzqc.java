package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.PlaceLikelihood;

/* JADX INFO: loaded from: classes.dex */
public class zzqc extends zzqj implements PlaceLikelihood {
    private final Context mContext;

    public zzqc(DataHolder dataHolder, int i, Context context) {
        super(dataHolder, i);
        this.mContext = context;
    }

    @Override // com.google.android.gms.location.places.PlaceLikelihood
    public float getLikelihood() {
        return zza("place_likelihood", -1.0f);
    }

    @Override // com.google.android.gms.location.places.PlaceLikelihood
    public Place getPlace() {
        return new zzqg(this.zzMd, this.zzNQ, this.mContext);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzpX, reason: merged with bridge method [inline-methods] */
    public PlaceLikelihood freeze() {
        return zzqa.zza((zzpy) getPlace().freeze(), getLikelihood());
    }
}
