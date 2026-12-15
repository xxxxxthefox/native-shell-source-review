package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class zzkm extends zzkv<zza, Drawable> {

    public static final class zza {
        public final int zzPk;
        public final int zzPl;

        public zza(int i, int i2) {
            this.zzPk = i;
            this.zzPl = i2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zza zzaVar = (zza) obj;
            return zzaVar.zzPk == this.zzPk && zzaVar.zzPl == this.zzPl;
        }

        public int hashCode() {
            return com.google.android.gms.common.internal.zzw.hashCode(Integer.valueOf(this.zzPk), Integer.valueOf(this.zzPl));
        }
    }

    public zzkm() {
        super(10);
    }
}
