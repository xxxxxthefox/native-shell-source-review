package com.google.android.gms.internal;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public class zzap {
    private final int zzoB;
    private final zzao zzoD = new zzar();
    private final int zzoA = 6;
    private final int zzoC = 0;

    static class zza {
        ByteArrayOutputStream zzoF = new ByteArrayOutputStream(4096);
        Base64OutputStream zzoG = new Base64OutputStream(this.zzoF, 10);

        /* JADX WARN: Multi-variable type inference failed */
        public String toString() {
            String string;
            try {
                this.zzoG.close();
            } catch (IOException e) {
                zzhx.zzb("HashManager: Unable to convert to Base64.", e);
            }
            try {
                this.zzoF.close();
                string = this.zzoF.toString();
            } catch (IOException e2) {
                zzhx.zzb("HashManager: Unable to convert to Base64.", e2);
                string = "";
            } finally {
                this.zzoF = null;
                this.zzoG = null;
            }
            return string;
        }

        public void write(byte[] data) throws IOException {
            this.zzoG.write(data);
        }
    }

    public zzap(int i) {
        this.zzoB = i;
    }

    private String zzm(String str) {
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zza zzaVarZzbz = zzbz();
        Arrays.sort(strArrSplit, new Comparator<String>() { // from class: com.google.android.gms.internal.zzap.1
            @Override // java.util.Comparator
            public int compare(String s1, String s2) {
                return s2.length() - s1.length();
            }
        });
        for (int i = 0; i < strArrSplit.length && i < this.zzoB; i++) {
            if (strArrSplit[i].trim().length() != 0) {
                try {
                    zzaVarZzbz.write(this.zzoD.zzl(strArrSplit[i]));
                } catch (IOException e) {
                    zzhx.zzb("Error while writing hash to byteStream", e);
                }
            }
        }
        return zzaVarZzbz.toString();
    }

    public String zza(ArrayList<String> arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().toLowerCase(Locale.US));
            stringBuffer.append('\n');
        }
        switch (this.zzoC) {
            case 0:
                return zzn(stringBuffer.toString());
            case 1:
                return zzm(stringBuffer.toString());
            default:
                return "";
        }
    }

    zza zzbz() {
        return new zza();
    }

    String zzn(String str) {
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zza zzaVarZzbz = zzbz();
        PriorityQueue priorityQueue = new PriorityQueue(this.zzoB, new Comparator<zzas.zza>() { // from class: com.google.android.gms.internal.zzap.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
            public int compare(zzas.zza zzaVar, zzas.zza zzaVar2) {
                return (int) (zzaVar.value - zzaVar2.value);
            }
        });
        for (String str2 : strArrSplit) {
            String[] strArrZzp = zzaq.zzp(str2);
            if (strArrZzp.length >= this.zzoA) {
                zzas.zza(strArrZzp, this.zzoB, this.zzoA, (PriorityQueue<zzas.zza>) priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzaVarZzbz.write(this.zzoD.zzl(((zzas.zza) it.next()).zzoI));
            } catch (IOException e) {
                zzhx.zzb("Error while writing hash to byteStream", e);
            }
        }
        return zzaVarZzbz.toString();
    }
}
