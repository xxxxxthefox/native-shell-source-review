package com.google.android.gms.common.data;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzg<T> extends AbstractDataBuffer<T> {
    private boolean zzOi;
    private ArrayList<Integer> zzOj;

    protected zzg(DataHolder dataHolder) {
        super(dataHolder);
        this.zzOi = false;
    }

    private void zziC() {
        synchronized (this) {
            if (!this.zzOi) {
                int count = this.zzMd.getCount();
                this.zzOj = new ArrayList<>();
                if (count > 0) {
                    this.zzOj.add(0);
                    String strZziB = zziB();
                    String strZzc = this.zzMd.zzc(strZziB, 0, this.zzMd.zzax(0));
                    int i = 1;
                    while (i < count) {
                        int iZzax = this.zzMd.zzax(i);
                        String strZzc2 = this.zzMd.zzc(strZziB, i, iZzax);
                        if (strZzc2 == null) {
                            throw new NullPointerException("Missing value for markerColumn: " + strZziB + ", at row: " + i + ", for window: " + iZzax);
                        }
                        if (strZzc2.equals(strZzc)) {
                            strZzc2 = strZzc;
                        } else {
                            this.zzOj.add(Integer.valueOf(i));
                        }
                        i++;
                        strZzc = strZzc2;
                    }
                }
                this.zzOi = true;
            }
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int position) {
        zziC();
        return zzj(zzaA(position), zzaB(position));
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zziC();
        return this.zzOj.size();
    }

    int zzaA(int i) {
        if (i < 0 || i >= this.zzOj.size()) {
            throw new IllegalArgumentException("Position " + i + " is out of bounds for this buffer");
        }
        return this.zzOj.get(i).intValue();
    }

    protected int zzaB(int i) {
        if (i < 0 || i == this.zzOj.size()) {
            return 0;
        }
        int count = i == this.zzOj.size() + (-1) ? this.zzMd.getCount() - this.zzOj.get(i).intValue() : this.zzOj.get(i + 1).intValue() - this.zzOj.get(i).intValue();
        if (count != 1) {
            return count;
        }
        int iZzaA = zzaA(i);
        int iZzax = this.zzMd.zzax(iZzaA);
        String strZziD = zziD();
        if (strZziD == null || this.zzMd.zzc(strZziD, iZzaA, iZzax) != null) {
            return count;
        }
        return 0;
    }

    protected abstract String zziB();

    protected String zziD() {
        return null;
    }

    protected abstract T zzj(int i, int i2);
}
