package com.google.android.gms.internal;

import android.os.Parcel;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.plus.PlusShare;
import com.google.android.gms.plus.model.people.Person;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zztw extends zzle implements Person {
    public static final zztx CREATOR = new zztx();
    private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
    String zzFA;
    final int zzFG;
    String zzIO;
    String zzSJ;
    final Set<Integer> zzauX;
    String zzavV;
    zza zzavW;
    String zzavX;
    String zzavY;
    int zzavZ;
    zzb zzawa;
    String zzawb;
    zzc zzawc;
    boolean zzawd;
    zzd zzawe;
    String zzawf;
    int zzawg;
    List<zzf> zzawh;
    List<zzg> zzawi;
    int zzawj;
    int zzawk;
    String zzawl;
    List<zzh> zzawm;
    boolean zzawn;
    int zzpo;
    String zzxX;

    public static final class zza extends zzle implements Person.AgeRange {
        public static final zzty CREATOR = new zzty();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        final int zzFG;
        final Set<Integer> zzauX;
        int zzawo;
        int zzawp;

        static {
            zzauW.put("max", zzld.zza.zzi("max", 2));
            zzauW.put("min", zzld.zza.zzi("min", 3));
        }

        public zza() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zza(Set<Integer> set, int i, int i2, int i3) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzawo = i2;
            this.zzawp = i3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzty zztyVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zza zzaVar = (zza) obj;
            for (zzld.zza<?, ?> zzaVar2 : zzauW.values()) {
                if (zza(zzaVar2)) {
                    if (zzaVar.zza(zzaVar2) && zzb(zzaVar2).equals(zzaVar.zzb(zzaVar2))) {
                    }
                    return false;
                }
                if (zzaVar.zza(zzaVar2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.AgeRange
        public int getMax() {
            return this.zzawo;
        }

        @Override // com.google.android.gms.plus.model.people.Person.AgeRange
        public int getMin() {
            return this.zzawp;
        }

        @Override // com.google.android.gms.plus.model.people.Person.AgeRange
        public boolean hasMax() {
            return this.zzauX.contains(2);
        }

        @Override // com.google.android.gms.plus.model.people.Person.AgeRange
        public boolean hasMin() {
            return this.zzauX.contains(3);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzty zztyVar = CREATOR;
            zzty.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return Integer.valueOf(this.zzawo);
                case 3:
                    return Integer.valueOf(this.zzawp);
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsg, reason: merged with bridge method [inline-methods] */
        public zza freeze() {
            return this;
        }
    }

    public static final class zzb extends zzle implements Person.Cover {
        public static final zztz CREATOR = new zztz();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        final int zzFG;
        final Set<Integer> zzauX;
        zza zzawq;
        C0134zzb zzawr;
        int zzaws;

        public static final class zza extends zzle implements Person.Cover.CoverInfo {
            public static final zzua CREATOR = new zzua();
            private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
            final int zzFG;
            final Set<Integer> zzauX;
            int zzawt;
            int zzawu;

            static {
                zzauW.put("leftImageOffset", zzld.zza.zzi("leftImageOffset", 2));
                zzauW.put("topImageOffset", zzld.zza.zzi("topImageOffset", 3));
            }

            public zza() {
                this.zzFG = 1;
                this.zzauX = new HashSet();
            }

            zza(Set<Integer> set, int i, int i2, int i3) {
                this.zzauX = set;
                this.zzFG = i;
                this.zzawt = i2;
                this.zzawu = i3;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                zzua zzuaVar = CREATOR;
                return 0;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof zza)) {
                    return false;
                }
                if (this == obj) {
                    return true;
                }
                zza zzaVar = (zza) obj;
                for (zzld.zza<?, ?> zzaVar2 : zzauW.values()) {
                    if (zza(zzaVar2)) {
                        if (zzaVar.zza(zzaVar2) && zzb(zzaVar2).equals(zzaVar.zzb(zzaVar2))) {
                        }
                        return false;
                    }
                    if (zzaVar.zza(zzaVar2)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverInfo
            public int getLeftImageOffset() {
                return this.zzawt;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverInfo
            public int getTopImageOffset() {
                return this.zzawu;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverInfo
            public boolean hasLeftImageOffset() {
                return this.zzauX.contains(2);
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverInfo
            public boolean hasTopImageOffset() {
                return this.zzauX.contains(3);
            }

            public int hashCode() {
                int iHashCode = 0;
                Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
                while (true) {
                    int i = iHashCode;
                    if (!it.hasNext()) {
                        return i;
                    }
                    zzld.zza<?, ?> next = it.next();
                    if (zza(next)) {
                        iHashCode = zzb(next).hashCode() + i + next.zzjG();
                    } else {
                        iHashCode = i;
                    }
                }
            }

            @Override // com.google.android.gms.common.data.Freezable
            public boolean isDataValid() {
                return true;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel out, int flags) {
                zzua zzuaVar = CREATOR;
                zzua.zza(this, out, flags);
            }

            @Override // com.google.android.gms.internal.zzld
            protected boolean zza(zzld.zza zzaVar) {
                return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
            }

            @Override // com.google.android.gms.internal.zzld
            protected Object zzb(zzld.zza zzaVar) {
                switch (zzaVar.zzjG()) {
                    case 2:
                        return Integer.valueOf(this.zzawt);
                    case 3:
                        return Integer.valueOf(this.zzawu);
                    default:
                        throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
                }
            }

            @Override // com.google.android.gms.internal.zzld
            /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
            public HashMap<String, zzld.zza<?, ?>> zzjz() {
                return zzauW;
            }

            @Override // com.google.android.gms.common.data.Freezable
            /* JADX INFO: renamed from: zzsi, reason: merged with bridge method [inline-methods] */
            public zza freeze() {
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.zztw$zzb$zzb, reason: collision with other inner class name */
        public static final class C0134zzb extends zzle implements Person.Cover.CoverPhoto {
            public static final zzub CREATOR = new zzub();
            private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
            final int zzFG;
            final Set<Integer> zzauX;
            int zzli;
            int zzlj;
            String zzxX;

            static {
                zzauW.put("height", zzld.zza.zzi("height", 2));
                zzauW.put("url", zzld.zza.zzl("url", 3));
                zzauW.put("width", zzld.zza.zzi("width", 4));
            }

            public C0134zzb() {
                this.zzFG = 1;
                this.zzauX = new HashSet();
            }

            C0134zzb(Set<Integer> set, int i, int i2, String str, int i3) {
                this.zzauX = set;
                this.zzFG = i;
                this.zzlj = i2;
                this.zzxX = str;
                this.zzli = i3;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                zzub zzubVar = CREATOR;
                return 0;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof C0134zzb)) {
                    return false;
                }
                if (this == obj) {
                    return true;
                }
                C0134zzb c0134zzb = (C0134zzb) obj;
                for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                    if (zza(zzaVar)) {
                        if (c0134zzb.zza(zzaVar) && zzb(zzaVar).equals(c0134zzb.zzb(zzaVar))) {
                        }
                        return false;
                    }
                    if (c0134zzb.zza(zzaVar)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public int getHeight() {
                return this.zzlj;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public String getUrl() {
                return this.zzxX;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public int getWidth() {
                return this.zzli;
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public boolean hasHeight() {
                return this.zzauX.contains(2);
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public boolean hasUrl() {
                return this.zzauX.contains(3);
            }

            @Override // com.google.android.gms.plus.model.people.Person.Cover.CoverPhoto
            public boolean hasWidth() {
                return this.zzauX.contains(4);
            }

            public int hashCode() {
                int iHashCode = 0;
                Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
                while (true) {
                    int i = iHashCode;
                    if (!it.hasNext()) {
                        return i;
                    }
                    zzld.zza<?, ?> next = it.next();
                    if (zza(next)) {
                        iHashCode = zzb(next).hashCode() + i + next.zzjG();
                    } else {
                        iHashCode = i;
                    }
                }
            }

            @Override // com.google.android.gms.common.data.Freezable
            public boolean isDataValid() {
                return true;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel out, int flags) {
                zzub zzubVar = CREATOR;
                zzub.zza(this, out, flags);
            }

            @Override // com.google.android.gms.internal.zzld
            protected boolean zza(zzld.zza zzaVar) {
                return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
            }

            @Override // com.google.android.gms.internal.zzld
            protected Object zzb(zzld.zza zzaVar) {
                switch (zzaVar.zzjG()) {
                    case 2:
                        return Integer.valueOf(this.zzlj);
                    case 3:
                        return this.zzxX;
                    case 4:
                        return Integer.valueOf(this.zzli);
                    default:
                        throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
                }
            }

            @Override // com.google.android.gms.internal.zzld
            /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
            public HashMap<String, zzld.zza<?, ?>> zzjz() {
                return zzauW;
            }

            @Override // com.google.android.gms.common.data.Freezable
            /* JADX INFO: renamed from: zzsj, reason: merged with bridge method [inline-methods] */
            public C0134zzb freeze() {
                return this;
            }
        }

        static {
            zzauW.put("coverInfo", zzld.zza.zza("coverInfo", 2, zza.class));
            zzauW.put("coverPhoto", zzld.zza.zza("coverPhoto", 3, C0134zzb.class));
            zzauW.put("layout", zzld.zza.zza("layout", 4, new zzla().zzh("banner", 0), false));
        }

        public zzb() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zzb(Set<Integer> set, int i, zza zzaVar, C0134zzb c0134zzb, int i2) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzawq = zzaVar;
            this.zzawr = c0134zzb;
            this.zzaws = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zztz zztzVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzb)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzb zzbVar = (zzb) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzbVar.zza(zzaVar) && zzb(zzaVar).equals(zzbVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzbVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public Person.Cover.CoverInfo getCoverInfo() {
            return this.zzawq;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public Person.Cover.CoverPhoto getCoverPhoto() {
            return this.zzawr;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public int getLayout() {
            return this.zzaws;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public boolean hasCoverInfo() {
            return this.zzauX.contains(2);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public boolean hasCoverPhoto() {
            return this.zzauX.contains(3);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Cover
        public boolean hasLayout() {
            return this.zzauX.contains(4);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zztz zztzVar = CREATOR;
            zztz.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return this.zzawq;
                case 3:
                    return this.zzawr;
                case 4:
                    return Integer.valueOf(this.zzaws);
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsh, reason: merged with bridge method [inline-methods] */
        public zzb freeze() {
            return this;
        }
    }

    public static final class zzc extends zzle implements Person.Image {
        public static final zzuc CREATOR = new zzuc();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        final int zzFG;
        final Set<Integer> zzauX;
        String zzxX;

        static {
            zzauW.put("url", zzld.zza.zzl("url", 2));
        }

        public zzc() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        public zzc(String str) {
            this.zzauX = new HashSet();
            this.zzFG = 1;
            this.zzxX = str;
            this.zzauX.add(2);
        }

        zzc(Set<Integer> set, int i, String str) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzxX = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzuc zzucVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzc)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzc zzcVar = (zzc) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzcVar.zza(zzaVar) && zzb(zzaVar).equals(zzcVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzcVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Image
        public String getUrl() {
            return this.zzxX;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Image
        public boolean hasUrl() {
            return this.zzauX.contains(2);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzuc zzucVar = CREATOR;
            zzuc.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return this.zzxX;
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsk, reason: merged with bridge method [inline-methods] */
        public zzc freeze() {
            return this;
        }
    }

    public static final class zzd extends zzle implements Person.Name {
        public static final zzud CREATOR = new zzud();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        final int zzFG;
        final Set<Integer> zzauX;
        String zzavv;
        String zzavy;
        String zzawv;
        String zzaww;
        String zzawx;
        String zzawy;

        static {
            zzauW.put("familyName", zzld.zza.zzl("familyName", 2));
            zzauW.put("formatted", zzld.zza.zzl("formatted", 3));
            zzauW.put("givenName", zzld.zza.zzl("givenName", 4));
            zzauW.put("honorificPrefix", zzld.zza.zzl("honorificPrefix", 5));
            zzauW.put("honorificSuffix", zzld.zza.zzl("honorificSuffix", 6));
            zzauW.put("middleName", zzld.zza.zzl("middleName", 7));
        }

        public zzd() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zzd(Set<Integer> set, int i, String str, String str2, String str3, String str4, String str5, String str6) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzavv = str;
            this.zzawv = str2;
            this.zzavy = str3;
            this.zzaww = str4;
            this.zzawx = str5;
            this.zzawy = str6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzud zzudVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzd)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzd zzdVar = (zzd) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzdVar.zza(zzaVar) && zzb(zzaVar).equals(zzdVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzdVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getFamilyName() {
            return this.zzavv;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getFormatted() {
            return this.zzawv;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getGivenName() {
            return this.zzavy;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getHonorificPrefix() {
            return this.zzaww;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getHonorificSuffix() {
            return this.zzawx;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public String getMiddleName() {
            return this.zzawy;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasFamilyName() {
            return this.zzauX.contains(2);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasFormatted() {
            return this.zzauX.contains(3);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasGivenName() {
            return this.zzauX.contains(4);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasHonorificPrefix() {
            return this.zzauX.contains(5);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasHonorificSuffix() {
            return this.zzauX.contains(6);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Name
        public boolean hasMiddleName() {
            return this.zzauX.contains(7);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzud zzudVar = CREATOR;
            zzud.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return this.zzavv;
                case 3:
                    return this.zzawv;
                case 4:
                    return this.zzavy;
                case 5:
                    return this.zzaww;
                case 6:
                    return this.zzawx;
                case 7:
                    return this.zzawy;
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsl, reason: merged with bridge method [inline-methods] */
        public zzd freeze() {
            return this;
        }
    }

    public static class zze {
        public static int zzcF(String str) {
            if (str.equals("person")) {
                return 0;
            }
            if (str.equals("page")) {
                return 1;
            }
            throw new IllegalArgumentException("Unknown objectType string: " + str);
        }
    }

    public static final class zzf extends zzle implements Person.Organizations {
        public static final zzue CREATOR = new zzue();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        String mName;
        final int zzFG;
        int zzJp;
        String zzSy;
        String zzZO;
        final Set<Integer> zzauX;
        String zzavK;
        String zzavu;
        String zzawA;
        boolean zzawB;
        String zzawz;

        static {
            zzauW.put("department", zzld.zza.zzl("department", 2));
            zzauW.put("description", zzld.zza.zzl("description", 3));
            zzauW.put("endDate", zzld.zza.zzl("endDate", 4));
            zzauW.put("location", zzld.zza.zzl("location", 5));
            zzauW.put("name", zzld.zza.zzl("name", 6));
            zzauW.put("primary", zzld.zza.zzk("primary", 7));
            zzauW.put("startDate", zzld.zza.zzl("startDate", 8));
            zzauW.put("title", zzld.zza.zzl("title", 9));
            zzauW.put("type", zzld.zza.zza("type", 10, new zzla().zzh("work", 0).zzh("school", 1), false));
        }

        public zzf() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zzf(Set<Integer> set, int i, String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, int i2) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzawz = str;
            this.zzZO = str2;
            this.zzavu = str3;
            this.zzawA = str4;
            this.mName = str5;
            this.zzawB = z;
            this.zzavK = str6;
            this.zzSy = str7;
            this.zzJp = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzue zzueVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzf)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzf zzfVar = (zzf) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzfVar.zza(zzaVar) && zzb(zzaVar).equals(zzfVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzfVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getDepartment() {
            return this.zzawz;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getDescription() {
            return this.zzZO;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getEndDate() {
            return this.zzavu;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getLocation() {
            return this.zzawA;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getName() {
            return this.mName;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getStartDate() {
            return this.zzavK;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public String getTitle() {
            return this.zzSy;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public int getType() {
            return this.zzJp;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasDepartment() {
            return this.zzauX.contains(2);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasDescription() {
            return this.zzauX.contains(3);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasEndDate() {
            return this.zzauX.contains(4);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasLocation() {
            return this.zzauX.contains(5);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasName() {
            return this.zzauX.contains(6);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasPrimary() {
            return this.zzauX.contains(7);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasStartDate() {
            return this.zzauX.contains(8);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasTitle() {
            return this.zzauX.contains(9);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean hasType() {
            return this.zzauX.contains(10);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Organizations
        public boolean isPrimary() {
            return this.zzawB;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzue zzueVar = CREATOR;
            zzue.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return this.zzawz;
                case 3:
                    return this.zzZO;
                case 4:
                    return this.zzavu;
                case 5:
                    return this.zzawA;
                case 6:
                    return this.mName;
                case 7:
                    return Boolean.valueOf(this.zzawB);
                case 8:
                    return this.zzavK;
                case 9:
                    return this.zzSy;
                case 10:
                    return Integer.valueOf(this.zzJp);
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsm, reason: merged with bridge method [inline-methods] */
        public zzf freeze() {
            return this;
        }
    }

    public static final class zzg extends zzle implements Person.PlacesLived {
        public static final zzuf CREATOR = new zzuf();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        String mValue;
        final int zzFG;
        final Set<Integer> zzauX;
        boolean zzawB;

        static {
            zzauW.put("primary", zzld.zza.zzk("primary", 2));
            zzauW.put("value", zzld.zza.zzl("value", 3));
        }

        public zzg() {
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zzg(Set<Integer> set, int i, boolean z, String str) {
            this.zzauX = set;
            this.zzFG = i;
            this.zzawB = z;
            this.mValue = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzuf zzufVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzg)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzg zzgVar = (zzg) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzgVar.zza(zzaVar) && zzb(zzaVar).equals(zzgVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzgVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.PlacesLived
        public String getValue() {
            return this.mValue;
        }

        @Override // com.google.android.gms.plus.model.people.Person.PlacesLived
        public boolean hasPrimary() {
            return this.zzauX.contains(2);
        }

        @Override // com.google.android.gms.plus.model.people.Person.PlacesLived
        public boolean hasValue() {
            return this.zzauX.contains(3);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.PlacesLived
        public boolean isPrimary() {
            return this.zzawB;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzuf zzufVar = CREATOR;
            zzuf.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 2:
                    return Boolean.valueOf(this.zzawB);
                case 3:
                    return this.mValue;
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsn, reason: merged with bridge method [inline-methods] */
        public zzg freeze() {
            return this;
        }
    }

    public static final class zzh extends zzle implements Person.Urls {
        public static final zzug CREATOR = new zzug();
        private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
        String mValue;
        final int zzFG;
        int zzJp;
        final Set<Integer> zzauX;
        String zzawC;
        private final int zzawD;

        static {
            zzauW.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, zzld.zza.zzl(PlusShare.KEY_CALL_TO_ACTION_LABEL, 5));
            zzauW.put("type", zzld.zza.zza("type", 6, new zzla().zzh("home", 0).zzh("work", 1).zzh("blog", 2).zzh(Scopes.PROFILE, 3).zzh("other", 4).zzh("otherProfile", 5).zzh("contributor", 6).zzh("website", 7), false));
            zzauW.put("value", zzld.zza.zzl("value", 4));
        }

        public zzh() {
            this.zzawD = 4;
            this.zzFG = 1;
            this.zzauX = new HashSet();
        }

        zzh(Set<Integer> set, int i, String str, int i2, String str2, int i3) {
            this.zzawD = 4;
            this.zzauX = set;
            this.zzFG = i;
            this.zzawC = str;
            this.zzJp = i2;
            this.mValue = str2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            zzug zzugVar = CREATOR;
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzh)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzh zzhVar = (zzh) obj;
            for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
                if (zza(zzaVar)) {
                    if (zzhVar.zza(zzaVar) && zzb(zzaVar).equals(zzhVar.zzb(zzaVar))) {
                    }
                    return false;
                }
                if (zzhVar.zza(zzaVar)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public String getLabel() {
            return this.zzawC;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public int getType() {
            return this.zzJp;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public String getValue() {
            return this.mValue;
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public boolean hasLabel() {
            return this.zzauX.contains(5);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public boolean hasType() {
            return this.zzauX.contains(6);
        }

        @Override // com.google.android.gms.plus.model.people.Person.Urls
        public boolean hasValue() {
            return this.zzauX.contains(4);
        }

        public int hashCode() {
            int iHashCode = 0;
            Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
            while (true) {
                int i = iHashCode;
                if (!it.hasNext()) {
                    return i;
                }
                zzld.zza<?, ?> next = it.next();
                if (zza(next)) {
                    iHashCode = zzb(next).hashCode() + i + next.zzjG();
                } else {
                    iHashCode = i;
                }
            }
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            zzug zzugVar = CREATOR;
            zzug.zza(this, out, flags);
        }

        @Override // com.google.android.gms.internal.zzld
        protected boolean zza(zzld.zza zzaVar) {
            return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
        }

        @Override // com.google.android.gms.internal.zzld
        protected Object zzb(zzld.zza zzaVar) {
            switch (zzaVar.zzjG()) {
                case 4:
                    return this.mValue;
                case 5:
                    return this.zzawC;
                case 6:
                    return Integer.valueOf(this.zzJp);
                default:
                    throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            }
        }

        @Override // com.google.android.gms.internal.zzld
        /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
        public HashMap<String, zzld.zza<?, ?>> zzjz() {
            return zzauW;
        }

        @Deprecated
        public int zzso() {
            return 4;
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzsp, reason: merged with bridge method [inline-methods] */
        public zzh freeze() {
            return this;
        }
    }

    static {
        zzauW.put("aboutMe", zzld.zza.zzl("aboutMe", 2));
        zzauW.put("ageRange", zzld.zza.zza("ageRange", 3, zza.class));
        zzauW.put("birthday", zzld.zza.zzl("birthday", 4));
        zzauW.put("braggingRights", zzld.zza.zzl("braggingRights", 5));
        zzauW.put("circledByCount", zzld.zza.zzi("circledByCount", 6));
        zzauW.put("cover", zzld.zza.zza("cover", 7, zzb.class));
        zzauW.put("currentLocation", zzld.zza.zzl("currentLocation", 8));
        zzauW.put("displayName", zzld.zza.zzl("displayName", 9));
        zzauW.put("gender", zzld.zza.zza("gender", 12, new zzla().zzh("male", 0).zzh("female", 1).zzh("other", 2), false));
        zzauW.put(ShareConstants.WEB_DIALOG_PARAM_ID, zzld.zza.zzl(ShareConstants.WEB_DIALOG_PARAM_ID, 14));
        zzauW.put("image", zzld.zza.zza("image", 15, zzc.class));
        zzauW.put("isPlusUser", zzld.zza.zzk("isPlusUser", 16));
        zzauW.put("language", zzld.zza.zzl("language", 18));
        zzauW.put("name", zzld.zza.zza("name", 19, zzd.class));
        zzauW.put("nickname", zzld.zza.zzl("nickname", 20));
        zzauW.put("objectType", zzld.zza.zza("objectType", 21, new zzla().zzh("person", 0).zzh("page", 1), false));
        zzauW.put("organizations", zzld.zza.zzb("organizations", 22, zzf.class));
        zzauW.put("placesLived", zzld.zza.zzb("placesLived", 23, zzg.class));
        zzauW.put("plusOneCount", zzld.zza.zzi("plusOneCount", 24));
        zzauW.put("relationshipStatus", zzld.zza.zza("relationshipStatus", 25, new zzla().zzh("single", 0).zzh("in_a_relationship", 1).zzh("engaged", 2).zzh("married", 3).zzh("its_complicated", 4).zzh("open_relationship", 5).zzh("widowed", 6).zzh("in_domestic_partnership", 7).zzh("in_civil_union", 8), false));
        zzauW.put("tagline", zzld.zza.zzl("tagline", 26));
        zzauW.put("url", zzld.zza.zzl("url", 27));
        zzauW.put("urls", zzld.zza.zzb("urls", 28, zzh.class));
        zzauW.put("verified", zzld.zza.zzk("verified", 29));
    }

    public zztw() {
        this.zzFG = 1;
        this.zzauX = new HashSet();
    }

    public zztw(String str, String str2, zzc zzcVar, int i, String str3) {
        this.zzFG = 1;
        this.zzauX = new HashSet();
        this.zzSJ = str;
        this.zzauX.add(9);
        this.zzFA = str2;
        this.zzauX.add(14);
        this.zzawc = zzcVar;
        this.zzauX.add(15);
        this.zzawg = i;
        this.zzauX.add(21);
        this.zzxX = str3;
        this.zzauX.add(27);
    }

    zztw(Set<Integer> set, int i, String str, zza zzaVar, String str2, String str3, int i2, zzb zzbVar, String str4, String str5, int i3, String str6, zzc zzcVar, boolean z, String str7, zzd zzdVar, String str8, int i4, List<zzf> list, List<zzg> list2, int i5, int i6, String str9, String str10, List<zzh> list3, boolean z2) {
        this.zzauX = set;
        this.zzFG = i;
        this.zzavV = str;
        this.zzavW = zzaVar;
        this.zzavX = str2;
        this.zzavY = str3;
        this.zzavZ = i2;
        this.zzawa = zzbVar;
        this.zzawb = str4;
        this.zzSJ = str5;
        this.zzpo = i3;
        this.zzFA = str6;
        this.zzawc = zzcVar;
        this.zzawd = z;
        this.zzIO = str7;
        this.zzawe = zzdVar;
        this.zzawf = str8;
        this.zzawg = i4;
        this.zzawh = list;
        this.zzawi = list2;
        this.zzawj = i5;
        this.zzawk = i6;
        this.zzawl = str9;
        this.zzxX = str10;
        this.zzawm = list3;
        this.zzawn = z2;
    }

    public static zztw zzj(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        zztw zztwVarCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return zztwVarCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zztx zztxVar = CREATOR;
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zztw)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        zztw zztwVar = (zztw) obj;
        for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
            if (zza(zzaVar)) {
                if (zztwVar.zza(zzaVar) && zzb(zzaVar).equals(zztwVar.zzb(zzaVar))) {
                }
                return false;
            }
            if (zztwVar.zza(zzaVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getAboutMe() {
        return this.zzavV;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public Person.AgeRange getAgeRange() {
        return this.zzavW;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getBirthday() {
        return this.zzavX;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getBraggingRights() {
        return this.zzavY;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public int getCircledByCount() {
        return this.zzavZ;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public Person.Cover getCover() {
        return this.zzawa;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getCurrentLocation() {
        return this.zzawb;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getDisplayName() {
        return this.zzSJ;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public int getGender() {
        return this.zzpo;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getId() {
        return this.zzFA;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public Person.Image getImage() {
        return this.zzawc;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getLanguage() {
        return this.zzIO;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public Person.Name getName() {
        return this.zzawe;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getNickname() {
        return this.zzawf;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public int getObjectType() {
        return this.zzawg;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public List<Person.Organizations> getOrganizations() {
        return (ArrayList) this.zzawh;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public List<Person.PlacesLived> getPlacesLived() {
        return (ArrayList) this.zzawi;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public int getPlusOneCount() {
        return this.zzawj;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public int getRelationshipStatus() {
        return this.zzawk;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getTagline() {
        return this.zzawl;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public String getUrl() {
        return this.zzxX;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public List<Person.Urls> getUrls() {
        return (ArrayList) this.zzawm;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasAboutMe() {
        return this.zzauX.contains(2);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasAgeRange() {
        return this.zzauX.contains(3);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasBirthday() {
        return this.zzauX.contains(4);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasBraggingRights() {
        return this.zzauX.contains(5);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasCircledByCount() {
        return this.zzauX.contains(6);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasCover() {
        return this.zzauX.contains(7);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasCurrentLocation() {
        return this.zzauX.contains(8);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasDisplayName() {
        return this.zzauX.contains(9);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasGender() {
        return this.zzauX.contains(12);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasId() {
        return this.zzauX.contains(14);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasImage() {
        return this.zzauX.contains(15);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasIsPlusUser() {
        return this.zzauX.contains(16);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasLanguage() {
        return this.zzauX.contains(18);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasName() {
        return this.zzauX.contains(19);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasNickname() {
        return this.zzauX.contains(20);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasObjectType() {
        return this.zzauX.contains(21);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasOrganizations() {
        return this.zzauX.contains(22);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasPlacesLived() {
        return this.zzauX.contains(23);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasPlusOneCount() {
        return this.zzauX.contains(24);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasRelationshipStatus() {
        return this.zzauX.contains(25);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasTagline() {
        return this.zzauX.contains(26);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasUrl() {
        return this.zzauX.contains(27);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasUrls() {
        return this.zzauX.contains(28);
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean hasVerified() {
        return this.zzauX.contains(29);
    }

    public int hashCode() {
        int iHashCode = 0;
        Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
        while (true) {
            int i = iHashCode;
            if (!it.hasNext()) {
                return i;
            }
            zzld.zza<?, ?> next = it.next();
            if (zza(next)) {
                iHashCode = zzb(next).hashCode() + i + next.zzjG();
            } else {
                iHashCode = i;
            }
        }
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean isPlusUser() {
        return this.zzawd;
    }

    @Override // com.google.android.gms.plus.model.people.Person
    public boolean isVerified() {
        return this.zzawn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zztx zztxVar = CREATOR;
        zztx.zza(this, out, flags);
    }

    @Override // com.google.android.gms.internal.zzld
    protected boolean zza(zzld.zza zzaVar) {
        return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
    }

    @Override // com.google.android.gms.internal.zzld
    protected Object zzb(zzld.zza zzaVar) {
        switch (zzaVar.zzjG()) {
            case 2:
                return this.zzavV;
            case 3:
                return this.zzavW;
            case 4:
                return this.zzavX;
            case 5:
                return this.zzavY;
            case 6:
                return Integer.valueOf(this.zzavZ);
            case 7:
                return this.zzawa;
            case 8:
                return this.zzawb;
            case 9:
                return this.zzSJ;
            case 10:
            case 11:
            case 13:
            case 17:
            default:
                throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            case 12:
                return Integer.valueOf(this.zzpo);
            case 14:
                return this.zzFA;
            case 15:
                return this.zzawc;
            case 16:
                return Boolean.valueOf(this.zzawd);
            case 18:
                return this.zzIO;
            case 19:
                return this.zzawe;
            case 20:
                return this.zzawf;
            case 21:
                return Integer.valueOf(this.zzawg);
            case 22:
                return this.zzawh;
            case 23:
                return this.zzawi;
            case 24:
                return Integer.valueOf(this.zzawj);
            case 25:
                return Integer.valueOf(this.zzawk);
            case 26:
                return this.zzawl;
            case 27:
                return this.zzxX;
            case 28:
                return this.zzawm;
            case 29:
                return Boolean.valueOf(this.zzawn);
        }
    }

    @Override // com.google.android.gms.internal.zzld
    /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
    public HashMap<String, zzld.zza<?, ?>> zzjz() {
        return zzauW;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzsf, reason: merged with bridge method [inline-methods] */
    public zztw freeze() {
        return this;
    }
}
