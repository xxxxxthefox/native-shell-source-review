package com.google.android.gms.internal;

import android.support.v7.widget.helper.ItemTouchHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzak {
    private final int zznW;
    private final int zznX;
    private final int zznY;
    private final zzap zznZ;
    private int zzoe;
    private final Object zznh = new Object();
    private ArrayList<String> zzoa = new ArrayList<>();
    private int zzob = 0;
    private int zzoc = 0;
    private int zzod = 0;
    private String zzof = "";

    public zzak(int i, int i2, int i3, int i4) {
        this.zznW = i;
        this.zznX = i2;
        this.zznY = i3;
        this.zznZ = new zzap(i4);
    }

    private String zza(ArrayList<String> arrayList, int i) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            stringBuffer.append(' ');
            if (stringBuffer.length() > i) {
                break;
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        String string = stringBuffer.toString();
        return string.length() >= i ? string.substring(0, i) : string;
    }

    private void zzj(String str) {
        if (str == null || str.length() < this.zznY) {
            return;
        }
        synchronized (this.zznh) {
            this.zzoa.add(str);
            this.zzob += str.length();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zzak)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        zzak zzakVar = (zzak) obj;
        return zzakVar.zzbm() != null && zzakVar.zzbm().equals(zzbm());
    }

    public int getScore() {
        return this.zzoe;
    }

    public int hashCode() {
        return zzbm().hashCode();
    }

    public String toString() {
        return "ActivityContent fetchId: " + this.zzoc + " score:" + this.zzoe + " total_length:" + this.zzob + "\n text: " + zza(this.zzoa, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION) + "\n signture: " + this.zzof;
    }

    int zza(int i, int i2) {
        return (this.zznW * i) + (this.zznX * i2);
    }

    public boolean zzbl() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzod == 0;
        }
        return z;
    }

    public String zzbm() {
        return this.zzof;
    }

    public void zzbn() {
        synchronized (this.zznh) {
            this.zzoe -= 100;
        }
    }

    public void zzbo() {
        synchronized (this.zznh) {
            this.zzod--;
        }
    }

    public void zzbp() {
        synchronized (this.zznh) {
            this.zzod++;
        }
    }

    public void zzbq() {
        synchronized (this.zznh) {
            int iZza = zza(this.zzob, this.zzoc);
            if (iZza > this.zzoe) {
                this.zzoe = iZza;
                this.zzof = this.zznZ.zza(this.zzoa);
            }
        }
    }

    int zzbr() {
        return this.zzob;
    }

    public void zzc(int i) {
        this.zzoc = i;
    }

    public void zzh(String str) {
        zzj(str);
        synchronized (this.zznh) {
            if (this.zzod < 0) {
                zzhx.zzY("ActivityContent: negative number of WebViews.");
            }
            zzbq();
        }
    }

    public void zzi(String str) {
        zzj(str);
    }
}
