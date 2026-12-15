package com.google.android.gms.internal;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zzqw implements zzrc {
    private static final Uri zzarS;
    private final LogPrinter zzarT = new LogPrinter(4, "GA/LogCatTransport");

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("local");
        zzarS = builder.build();
    }

    @Override // com.google.android.gms.internal.zzrc
    public void zza(zzqx zzqxVar) {
        ArrayList arrayList = new ArrayList(zzqxVar.zzqQ());
        Collections.sort(arrayList, new Comparator<zzqy>() { // from class: com.google.android.gms.internal.zzqw.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
            public int compare(zzqy zzqyVar, zzqy zzqyVar2) {
                return zzqyVar.getClass().getCanonicalName().compareTo(zzqyVar2.getClass().getCanonicalName());
            }
        });
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String string = ((zzqy) it.next()).toString();
            if (!TextUtils.isEmpty(string)) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(string);
            }
        }
        this.zzarT.println(sb.toString());
    }

    @Override // com.google.android.gms.internal.zzrc
    public Uri zzqP() {
        return zzarS;
    }
}
