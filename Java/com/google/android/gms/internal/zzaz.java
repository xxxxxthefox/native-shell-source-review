package com.google.android.gms.internal;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzaz {
    public static final zzaz zzoZ = new zzaz();

    protected zzaz() {
    }

    public static zzaz zzbA() {
        return zzoZ;
    }

    public zzax zza(Context context, zzbo zzboVar) {
        Date birthday = zzboVar.getBirthday();
        long time = birthday != null ? birthday.getTime() : -1L;
        String contentUrl = zzboVar.getContentUrl();
        int gender = zzboVar.getGender();
        Set<String> keywords = zzboVar.getKeywords();
        List listUnmodifiableList = !keywords.isEmpty() ? Collections.unmodifiableList(new ArrayList(keywords)) : null;
        boolean zIsTestDevice = zzboVar.isTestDevice(context);
        int iZzbL = zzboVar.zzbL();
        Location location = zzboVar.getLocation();
        Bundle networkExtrasBundle = zzboVar.getNetworkExtrasBundle(AdMobAdapter.class);
        boolean manualImpressionsEnabled = zzboVar.getManualImpressionsEnabled();
        String publisherProvidedId = zzboVar.getPublisherProvidedId();
        SearchAdRequest searchAdRequestZzbI = zzboVar.zzbI();
        return new zzax(5, time, networkExtrasBundle, gender, listUnmodifiableList, zIsTestDevice, iZzbL, manualImpressionsEnabled, publisherProvidedId, searchAdRequestZzbI != null ? new zzbs(searchAdRequestZzbI) : null, location, contentUrl, zzboVar.zzbK(), zzboVar.getCustomTargeting(), Collections.unmodifiableList(new ArrayList(zzboVar.zzbM())), zzboVar.zzbH());
    }
}
