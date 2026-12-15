package com.google.android.gms.internal;

import com.google.android.gms.fitness.data.RawDataSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzmv {
    public static zzxd.zzc zzb(RawDataSet rawDataSet) {
        zzxd.zzc zzcVar = new zzxd.zzc();
        zzcVar.zzaID = rawDataSet.zzZJ;
        zzcVar.zzaIK = zzmu.zzl(rawDataSet.zzZM);
        zzcVar.zzaIx = rawDataSet.zzYF;
        return zzcVar;
    }

    public static zzxd.zzc[] zzm(List<RawDataSet> list) {
        zzxd.zzc[] zzcVarArr = new zzxd.zzc[list.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return zzcVarArr;
            }
            zzcVarArr[i2] = zzb(list.get(i2));
            i = i2 + 1;
        }
    }
}
