package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzak implements SafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new zzal();
    private final int zzFG;
    private final String zzFO;
    private final Session zzYs;
    private final zznv zzaaN;

    zzak(int i, Session session, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzYs = session;
        this.zzaaN = iBinder == null ? null : zznv.zza.zzaS(iBinder);
        this.zzFO = str;
    }

    public zzak(Session session, zznv zznvVar, String str) {
        com.google.android.gms.common.internal.zzx.zzb(session.isOngoing(), "Cannot start a session which has already ended");
        this.zzFG = 2;
        this.zzYs = session;
        this.zzaaN = zznvVar;
        this.zzFO = str;
    }

    private boolean zzb(zzak zzakVar) {
        return com.google.android.gms.common.internal.zzw.equal(this.zzYs, zzakVar.zzYs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof zzak) && zzb((zzak) o));
    }

    public String getPackageName() {
        return this.zzFO;
    }

    public Session getSession() {
        return this.zzYs;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzYs);
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("session", this.zzYs).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzal.zza(this, dest, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }
}
