package com.google.android.gms.fitness;

import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zza {
    public static String zzbH(String str) {
        if (str.equals(Scopes.FITNESS_ACTIVITY_READ)) {
            return Scopes.FITNESS_ACTIVITY_READ_WRITE;
        }
        if (str.equals(Scopes.FITNESS_LOCATION_READ)) {
            return Scopes.FITNESS_LOCATION_READ_WRITE;
        }
        if (str.equals(Scopes.FITNESS_BODY_READ)) {
            return Scopes.FITNESS_BODY_READ_WRITE;
        }
        return str.equals("https://www.googleapis.com/auth/fitness.nutrition.read") ? "https://www.googleapis.com/auth/fitness.nutrition.write" : str;
    }

    public static List<String> zzj(List<String> list) {
        HashSet hashSet = new HashSet(list.size());
        for (String str : list) {
            String strZzbH = zzbH(str);
            if (strZzbH.equals(str) || !list.contains(strZzbH)) {
                hashSet.add(str);
            }
        }
        return new ArrayList(hashSet);
    }
}
