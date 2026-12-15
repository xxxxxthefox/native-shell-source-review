package com.google.android.gms.internal;

import android.os.Binder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzby {
    Collection<zzbw> zzqf = new ArrayList();
    Collection<zzbx<String>> zzqg = new ArrayList();

    public void zza(zzbw zzbwVar) {
        this.zzqf.add(zzbwVar);
    }

    public void zza(zzbx<String> zzbxVar) {
        this.zzqg.add(zzbxVar);
    }

    public List<String> zzca() {
        ArrayList arrayList = new ArrayList();
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Iterator<zzbx<String>> it = this.zzqg.iterator();
            while (it.hasNext()) {
                String str = it.next().zzbZ().get();
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return arrayList;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    public List<String> zzcb() {
        ArrayList arrayList = new ArrayList();
        Iterator<zzbx<String>> it = this.zzqg.iterator();
        while (it.hasNext()) {
            String str = it.next().get();
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
