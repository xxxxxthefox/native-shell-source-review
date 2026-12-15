package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzal {
    private int zzog;
    private final Object zznh = new Object();
    private List<zzak> zzoh = new LinkedList();

    public boolean zza(zzak zzakVar) {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzoh.contains(zzakVar);
        }
        return z;
    }

    public boolean zzb(zzak zzakVar) {
        boolean z;
        synchronized (this.zznh) {
            Iterator<zzak> it = this.zzoh.iterator();
            while (it.hasNext()) {
                zzak next = it.next();
                if (zzakVar != next && next.zzbm().equals(zzakVar.zzbm())) {
                    it.remove();
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public zzak zzbs() {
        int i;
        zzak zzakVar;
        zzak zzakVar2 = null;
        synchronized (this.zznh) {
            if (this.zzoh.size() == 0) {
                zzhx.zzY("Queue empty");
                return null;
            }
            if (this.zzoh.size() < 2) {
                zzak zzakVar3 = this.zzoh.get(0);
                zzakVar3.zzbn();
                return zzakVar3;
            }
            int i2 = Integer.MIN_VALUE;
            for (zzak zzakVar4 : this.zzoh) {
                int score = zzakVar4.getScore();
                if (score > i2) {
                    zzakVar = zzakVar4;
                    i = score;
                } else {
                    i = i2;
                    zzakVar = zzakVar2;
                }
                i2 = i;
                zzakVar2 = zzakVar;
            }
            this.zzoh.remove(zzakVar2);
            return zzakVar2;
        }
    }

    public void zzc(zzak zzakVar) {
        synchronized (this.zznh) {
            if (this.zzoh.size() >= 10) {
                zzhx.zzY("Queue is full, current size = " + this.zzoh.size());
                this.zzoh.remove(0);
            }
            int i = this.zzog;
            this.zzog = i + 1;
            zzakVar.zzc(i);
            this.zzoh.add(zzakVar);
        }
    }
}
