package com.google.android.gms.internal;

import com.google.android.gms.fitness.data.RawDataPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzmu {
    public static RawDataPoint zza(zzxc.zzd[] zzdVarArr, zzxd.zzb zzbVar) {
        return new RawDataPoint(4, zzbVar.zzaIA, zzmt.zza(zzbVar), zzmx.zza(zzdVarArr, zzbVar.zzaIC), zzbVar.zzaID, zzbVar.zzaIF, zzmt.zzb(zzbVar), zzmt.zzc(zzbVar));
    }

    public static List<RawDataPoint> zza(zzxc.zzd[] zzdVarArr, zzxd.zzb[] zzbVarArr) {
        ArrayList arrayList = new ArrayList(zzbVarArr.length);
        for (zzxd.zzb zzbVar : zzbVarArr) {
            arrayList.add(zza(zzdVarArr, zzbVar));
        }
        return arrayList;
    }

    public static zzxd.zzb zzb(RawDataPoint rawDataPoint) {
        zzxd.zzb zzbVar = new zzxd.zzb();
        zzbVar.zzaIA = rawDataPoint.zzYG;
        zzbVar.zzaIC = zzmx.zza(rawDataPoint.zzYI);
        zzbVar.zzaID = rawDataPoint.zzZJ;
        zzbVar.zzaIF = rawDataPoint.zzZK;
        zzbVar.zzaIB = rawDataPoint.zzYH;
        zzbVar.zzaIH = rawDataPoint.zzYK;
        zzbVar.zzaII = rawDataPoint.zzYL;
        return zzbVar;
    }

    public static zzxd.zzb[] zzl(List<RawDataPoint> list) {
        zzxd.zzb[] zzbVarArr = new zzxd.zzb[list.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return zzbVarArr;
            }
            zzbVarArr[i2] = zzb(list.get(i2));
            i = i2 + 1;
        }
    }
}
