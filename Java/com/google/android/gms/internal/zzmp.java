package com.google.android.gms.internal;

import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzmp {
    public static final zzmp zzZU = new zzmp();

    public zzxc.zzc zzc(DataType dataType) {
        zzxc.zzc zzcVar = new zzxc.zzc();
        zzcVar.name = dataType.getName();
        List<Field> fields = dataType.getFields();
        zzcVar.zzaIf = new zzxc.zzd[fields.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= fields.size()) {
                return zzcVar;
            }
            zzcVar.zzaIf[i2] = zzmq.zzZV.zzb(fields.get(i2));
            i = i2 + 1;
        }
    }
}
