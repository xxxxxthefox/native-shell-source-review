package com.google.android.gms.fitness;

import android.content.Intent;
import android.os.Build;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzmz;
import com.google.android.gms.internal.zzna;
import com.google.android.gms.internal.zznb;
import com.google.android.gms.internal.zznc;
import com.google.android.gms.internal.zznd;
import com.google.android.gms.internal.zzne;
import com.google.android.gms.internal.zznf;
import com.google.android.gms.internal.zzny;
import com.google.android.gms.internal.zzoa;
import com.google.android.gms.internal.zzob;
import com.google.android.gms.internal.zzoc;
import com.google.android.gms.internal.zzod;
import com.google.android.gms.internal.zzoe;
import com.google.android.gms.internal.zzof;
import com.google.android.gms.internal.zzog;
import com.google.android.gms.internal.zzoi;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class Fitness {
    public static final String ACTION_TRACK = "vnd.google.fitness.TRACK";
    public static final String ACTION_VIEW = "vnd.google.fitness.VIEW";
    public static final String ACTION_VIEW_GOAL = "vnd.google.fitness.VIEW_GOAL";
    public static final String EXTRA_END_TIME = "vnd.google.fitness.end_time";
    public static final String EXTRA_START_TIME = "vnd.google.fitness.start_time";
    public static final Api.zzc<zzmz> zzYd = new Api.zzc<>();
    public static final Api.zzc<zzna> zzYe = new Api.zzc<>();
    public static final Api.zzc<zznb> zzYf = new Api.zzc<>();
    public static final Api.zzc<zznc> zzYg = new Api.zzc<>();
    public static final Api.zzc<zznd> zzYh = new Api.zzc<>();
    public static final Api.zzc<zzne> zzYi = new Api.zzc<>();
    public static final Api.zzc<zznf> zzYj = new Api.zzc<>();

    @Deprecated
    public static final Void API = null;
    public static final Api<Api.ApiOptions.NoOptions> SENSORS_API = new Api<>(new zzne.zzb(), zzYi, new Scope[0]);
    public static final SensorsApi SensorsApi = new zzof();
    public static final Api<Api.ApiOptions.NoOptions> RECORDING_API = new Api<>(new zznd.zzb(), zzYh, new Scope[0]);
    public static final RecordingApi RecordingApi = new zzoe();
    public static final Api<Api.ApiOptions.NoOptions> SESSIONS_API = new Api<>(new zznf.zzb(), zzYj, new Scope[0]);
    public static final SessionsApi SessionsApi = new zzog();
    public static final Api<Api.ApiOptions.NoOptions> HISTORY_API = new Api<>(new zznb.zzb(), zzYf, new Scope[0]);
    public static final HistoryApi HistoryApi = new zzoc();
    public static final Api<Api.ApiOptions.NoOptions> CONFIG_API = new Api<>(new zzna.zzb(), zzYe, new Scope[0]);
    public static final ConfigApi ConfigApi = new zzob();
    public static final Api<Api.ApiOptions.NoOptions> BLE_API = new Api<>(new zzmz.zzb(), zzYd, new Scope[0]);
    public static final BleApi BleApi = zzll();
    public static final Api<Api.ApiOptions.NoOptions> zzSe = new Api<>(new zznc.zza(), zzYg, new Scope[0]);
    public static final zzny zzYk = new zzod();
    public static final Scope SCOPE_ACTIVITY_READ = new Scope(Scopes.FITNESS_ACTIVITY_READ);
    public static final Scope SCOPE_ACTIVITY_READ_WRITE = new Scope(Scopes.FITNESS_ACTIVITY_READ_WRITE);
    public static final Scope SCOPE_LOCATION_READ = new Scope(Scopes.FITNESS_LOCATION_READ);
    public static final Scope SCOPE_LOCATION_READ_WRITE = new Scope(Scopes.FITNESS_LOCATION_READ_WRITE);
    public static final Scope SCOPE_BODY_READ = new Scope(Scopes.FITNESS_BODY_READ);
    public static final Scope SCOPE_BODY_READ_WRITE = new Scope(Scopes.FITNESS_BODY_READ_WRITE);
    public static final Scope zzYl = new Scope("https://www.googleapis.com/auth/fitness.nutrition.read");
    public static final Scope zzYm = new Scope("https://www.googleapis.com/auth/fitness.nutrition.write");

    private Fitness() {
    }

    public static long getEndTime(Intent intent, TimeUnit timeUnit) {
        long longExtra = intent.getLongExtra(EXTRA_END_TIME, -1L);
        if (longExtra == -1) {
            return -1L;
        }
        return timeUnit.convert(longExtra, TimeUnit.MILLISECONDS);
    }

    public static long getStartTime(Intent intent, TimeUnit timeUnit) {
        long longExtra = intent.getLongExtra(EXTRA_START_TIME, -1L);
        if (longExtra == -1) {
            return -1L;
        }
        return timeUnit.convert(longExtra, TimeUnit.MILLISECONDS);
    }

    private static BleApi zzll() {
        return Build.VERSION.SDK_INT >= 18 ? new zzoa() : new zzoi();
    }
}
