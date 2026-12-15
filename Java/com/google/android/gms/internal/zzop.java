package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzop {

    public static final class zza extends zzws<zza> {
        public C0111zza[] zzale;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzop$zza$zza, reason: collision with other inner class name */
        public static final class C0111zza extends zzws<C0111zza> {
            private static volatile C0111zza[] zzalf;
            public int viewId;
            public String zzalg;
            public String zzalh;

            public C0111zza() {
                zzph();
            }

            public static C0111zza[] zzpg() {
                if (zzalf == null) {
                    synchronized (zzww.zzaHL) {
                        if (zzalf == null) {
                            zzalf = new C0111zza[0];
                        }
                    }
                }
                return zzalf;
            }

            public boolean equals(Object o) {
                if (o == this) {
                    return true;
                }
                if (!(o instanceof C0111zza)) {
                    return false;
                }
                C0111zza c0111zza = (C0111zza) o;
                if (this.zzalg == null) {
                    if (c0111zza.zzalg != null) {
                        return false;
                    }
                } else if (!this.zzalg.equals(c0111zza.zzalg)) {
                    return false;
                }
                if (this.zzalh == null) {
                    if (c0111zza.zzalh != null) {
                        return false;
                    }
                } else if (!this.zzalh.equals(c0111zza.zzalh)) {
                    return false;
                }
                if (this.viewId == c0111zza.viewId) {
                    return zza(c0111zza);
                }
                return false;
            }

            public int hashCode() {
                return (((((((this.zzalg == null ? 0 : this.zzalg.hashCode()) + 527) * 31) + (this.zzalh != null ? this.zzalh.hashCode() : 0)) * 31) + this.viewId) * 31) + zzvL();
            }

            @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
            public void zza(zzwr zzwrVar) throws IOException {
                if (!this.zzalg.equals("")) {
                    zzwrVar.zzb(1, this.zzalg);
                }
                if (!this.zzalh.equals("")) {
                    zzwrVar.zzb(2, this.zzalh);
                }
                if (this.viewId != 0) {
                    zzwrVar.zzy(3, this.viewId);
                }
                super.zza(zzwrVar);
            }

            @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
            protected int zzc() {
                int iZzc = super.zzc();
                if (!this.zzalg.equals("")) {
                    iZzc += zzwr.zzj(1, this.zzalg);
                }
                if (!this.zzalh.equals("")) {
                    iZzc += zzwr.zzj(2, this.zzalh);
                }
                return this.viewId != 0 ? iZzc + zzwr.zzA(3, this.viewId) : iZzc;
            }

            @Override // com.google.android.gms.internal.zzwy
            /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
            public C0111zza zzb(zzwq zzwqVar) throws IOException {
                while (true) {
                    int iZzvu = zzwqVar.zzvu();
                    switch (iZzvu) {
                        case 0:
                            break;
                        case 10:
                            this.zzalg = zzwqVar.readString();
                            break;
                        case 18:
                            this.zzalh = zzwqVar.readString();
                            break;
                        case 24:
                            this.viewId = zzwqVar.zzvx();
                            break;
                        default:
                            if (!zza(zzwqVar, iZzvu)) {
                            }
                            break;
                    }
                }
                return this;
            }

            public C0111zza zzph() {
                this.zzalg = "";
                this.zzalh = "";
                this.viewId = 0;
                this.zzaHB = null;
                this.zzaHM = -1;
                return this;
            }
        }

        public zza() {
            zzpf();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            if (zzww.equals(this.zzale, zzaVar.zzale)) {
                return zza(zzaVar);
            }
            return false;
        }

        public int hashCode() {
            return ((zzww.hashCode(this.zzale) + 527) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzale != null && this.zzale.length > 0) {
                for (int i = 0; i < this.zzale.length; i++) {
                    C0111zza c0111zza = this.zzale[i];
                    if (c0111zza != null) {
                        zzwrVar.zza(1, c0111zza);
                    }
                }
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzale != null && this.zzale.length > 0) {
                for (int i = 0; i < this.zzale.length; i++) {
                    C0111zza c0111zza = this.zzale[i];
                    if (c0111zza != null) {
                        iZzc += zzwr.zzc(1, c0111zza);
                    }
                }
            }
            return iZzc;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        int iZzc = zzxb.zzc(zzwqVar, 10);
                        int length = this.zzale == null ? 0 : this.zzale.length;
                        C0111zza[] c0111zzaArr = new C0111zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzale, 0, c0111zzaArr, 0, length);
                        }
                        while (length < c0111zzaArr.length - 1) {
                            c0111zzaArr[length] = new C0111zza();
                            zzwqVar.zza(c0111zzaArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        c0111zzaArr[length] = new C0111zza();
                        zzwqVar.zza(c0111zzaArr[length]);
                        this.zzale = c0111zzaArr;
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }

        public zza zzpf() {
            this.zzale = C0111zza.zzpg();
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }
    }

    public static final class zzb extends zzws<zzb> {
        private static volatile zzb[] zzali;
        public String name;
        public zzd zzalj;

        public zzb() {
            zzpj();
        }

        public static zzb[] zzpi() {
            if (zzali == null) {
                synchronized (zzww.zzaHL) {
                    if (zzali == null) {
                        zzali = new zzb[0];
                    }
                }
            }
            return zzali;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) o;
            if (this.name == null) {
                if (zzbVar.name != null) {
                    return false;
                }
            } else if (!this.name.equals(zzbVar.name)) {
                return false;
            }
            if (this.zzalj == null) {
                if (zzbVar.zzalj != null) {
                    return false;
                }
            } else if (!this.zzalj.equals(zzbVar.zzalj)) {
                return false;
            }
            return zza(zzbVar);
        }

        public int hashCode() {
            return (((((this.name == null ? 0 : this.name.hashCode()) + 527) * 31) + (this.zzalj != null ? this.zzalj.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (!this.name.equals("")) {
                zzwrVar.zzb(1, this.name);
            }
            if (this.zzalj != null) {
                zzwrVar.zza(2, this.zzalj);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (!this.name.equals("")) {
                iZzc += zzwr.zzj(1, this.name);
            }
            return this.zzalj != null ? iZzc + zzwr.zzc(2, this.zzalj) : iZzc;
        }

        public zzb zzpj() {
            this.name = "";
            this.zzalj = null;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        this.name = zzwqVar.readString();
                        break;
                    case 18:
                        if (this.zzalj == null) {
                            this.zzalj = new zzd();
                        }
                        zzwqVar.zza(this.zzalj);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }
    }

    public static final class zzc extends zzws<zzc> {
        public String type;
        public zzb[] zzalk;

        public zzc() {
            zzpk();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) o;
            if (this.type == null) {
                if (zzcVar.type != null) {
                    return false;
                }
            } else if (!this.type.equals(zzcVar.type)) {
                return false;
            }
            if (zzww.equals(this.zzalk, zzcVar.zzalk)) {
                return zza(zzcVar);
            }
            return false;
        }

        public int hashCode() {
            return (((((this.type == null ? 0 : this.type.hashCode()) + 527) * 31) + zzww.hashCode(this.zzalk)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (!this.type.equals("")) {
                zzwrVar.zzb(1, this.type);
            }
            if (this.zzalk != null && this.zzalk.length > 0) {
                for (int i = 0; i < this.zzalk.length; i++) {
                    zzb zzbVar = this.zzalk[i];
                    if (zzbVar != null) {
                        zzwrVar.zza(2, zzbVar);
                    }
                }
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (!this.type.equals("")) {
                iZzc += zzwr.zzj(1, this.type);
            }
            if (this.zzalk == null || this.zzalk.length <= 0) {
                return iZzc;
            }
            int iZzc2 = iZzc;
            for (int i = 0; i < this.zzalk.length; i++) {
                zzb zzbVar = this.zzalk[i];
                if (zzbVar != null) {
                    iZzc2 += zzwr.zzc(2, zzbVar);
                }
            }
            return iZzc2;
        }

        public zzc zzpk() {
            this.type = "";
            this.zzalk = zzb.zzpi();
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 10:
                        this.type = zzwqVar.readString();
                        break;
                    case 18:
                        int iZzc = zzxb.zzc(zzwqVar, 18);
                        int length = this.zzalk == null ? 0 : this.zzalk.length;
                        zzb[] zzbVarArr = new zzb[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzalk, 0, zzbVarArr, 0, length);
                        }
                        while (length < zzbVarArr.length - 1) {
                            zzbVarArr[length] = new zzb();
                            zzwqVar.zza(zzbVarArr[length]);
                            zzwqVar.zzvu();
                            length++;
                        }
                        zzbVarArr[length] = new zzb();
                        zzwqVar.zza(zzbVarArr[length]);
                        this.zzalk = zzbVarArr;
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }
    }

    public static final class zzd extends zzws<zzd> {
        public String zzQN;
        public boolean zzall;
        public long zzalm;
        public double zzaln;
        public zzc zzalo;

        public zzd() {
            zzpl();
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof zzd)) {
                return false;
            }
            zzd zzdVar = (zzd) o;
            if (this.zzall != zzdVar.zzall) {
                return false;
            }
            if (this.zzQN == null) {
                if (zzdVar.zzQN != null) {
                    return false;
                }
            } else if (!this.zzQN.equals(zzdVar.zzQN)) {
                return false;
            }
            if (this.zzalm != zzdVar.zzalm || Double.doubleToLongBits(this.zzaln) != Double.doubleToLongBits(zzdVar.zzaln)) {
                return false;
            }
            if (this.zzalo == null) {
                if (zzdVar.zzalo != null) {
                    return false;
                }
            } else if (!this.zzalo.equals(zzdVar.zzalo)) {
                return false;
            }
            return zza(zzdVar);
        }

        public int hashCode() {
            int iHashCode = (((this.zzQN == null ? 0 : this.zzQN.hashCode()) + (((this.zzall ? 1231 : 1237) + 527) * 31)) * 31) + ((int) (this.zzalm ^ (this.zzalm >>> 32)));
            long jDoubleToLongBits = Double.doubleToLongBits(this.zzaln);
            return (((((iHashCode * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.zzalo != null ? this.zzalo.hashCode() : 0)) * 31) + zzvL();
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        public void zza(zzwr zzwrVar) throws IOException {
            if (this.zzall) {
                zzwrVar.zzb(1, this.zzall);
            }
            if (!this.zzQN.equals("")) {
                zzwrVar.zzb(2, this.zzQN);
            }
            if (this.zzalm != 0) {
                zzwrVar.zzb(3, this.zzalm);
            }
            if (Double.doubleToLongBits(this.zzaln) != Double.doubleToLongBits(0.0d)) {
                zzwrVar.zza(4, this.zzaln);
            }
            if (this.zzalo != null) {
                zzwrVar.zza(5, this.zzalo);
            }
            super.zza(zzwrVar);
        }

        @Override // com.google.android.gms.internal.zzws, com.google.android.gms.internal.zzwy
        protected int zzc() {
            int iZzc = super.zzc();
            if (this.zzall) {
                iZzc += zzwr.zzc(1, this.zzall);
            }
            if (!this.zzQN.equals("")) {
                iZzc += zzwr.zzj(2, this.zzQN);
            }
            if (this.zzalm != 0) {
                iZzc += zzwr.zzd(3, this.zzalm);
            }
            if (Double.doubleToLongBits(this.zzaln) != Double.doubleToLongBits(0.0d)) {
                iZzc += zzwr.zzb(4, this.zzaln);
            }
            return this.zzalo != null ? iZzc + zzwr.zzc(5, this.zzalo) : iZzc;
        }

        public zzd zzpl() {
            this.zzall = false;
            this.zzQN = "";
            this.zzalm = 0L;
            this.zzaln = 0.0d;
            this.zzalo = null;
            this.zzaHB = null;
            this.zzaHM = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzwy
        /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
        public zzd zzb(zzwq zzwqVar) throws IOException {
            while (true) {
                int iZzvu = zzwqVar.zzvu();
                switch (iZzvu) {
                    case 0:
                        break;
                    case 8:
                        this.zzall = zzwqVar.zzvy();
                        break;
                    case 18:
                        this.zzQN = zzwqVar.readString();
                        break;
                    case 24:
                        this.zzalm = zzwqVar.zzvw();
                        break;
                    case 33:
                        this.zzaln = zzwqVar.readDouble();
                        break;
                    case 42:
                        if (this.zzalo == null) {
                            this.zzalo = new zzc();
                        }
                        zzwqVar.zza(this.zzalo);
                        break;
                    default:
                        if (!zza(zzwqVar, iZzvu)) {
                        }
                        break;
                }
            }
            return this;
        }
    }
}
