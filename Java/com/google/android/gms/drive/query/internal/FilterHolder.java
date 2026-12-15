package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.drive.query.Filter;

/* JADX INFO: loaded from: classes.dex */
public class FilterHolder implements SafeParcelable {
    public static final Parcelable.Creator<FilterHolder> CREATOR = new zzd();
    final int zzFG;
    final ComparisonFilter<?> zzWA;
    final FieldOnlyFilter zzWB;
    final LogicalFilter zzWC;
    final NotFilter zzWD;
    final InFilter<?> zzWE;
    final MatchAllFilter zzWF;
    final HasFilter zzWG;
    final FullTextSearchFilter zzWH;
    private final Filter zzWI;

    FilterHolder(int versionCode, ComparisonFilter<?> comparisonField, FieldOnlyFilter fieldOnlyFilter, LogicalFilter logicalFilter, NotFilter notFilter, InFilter<?> containsFilter, MatchAllFilter matchAllFilter, HasFilter<?> hasFilter, FullTextSearchFilter fullTextSearchFilter) {
        this.zzFG = versionCode;
        this.zzWA = comparisonField;
        this.zzWB = fieldOnlyFilter;
        this.zzWC = logicalFilter;
        this.zzWD = notFilter;
        this.zzWE = containsFilter;
        this.zzWF = matchAllFilter;
        this.zzWG = hasFilter;
        this.zzWH = fullTextSearchFilter;
        if (this.zzWA != null) {
            this.zzWI = this.zzWA;
            return;
        }
        if (this.zzWB != null) {
            this.zzWI = this.zzWB;
            return;
        }
        if (this.zzWC != null) {
            this.zzWI = this.zzWC;
            return;
        }
        if (this.zzWD != null) {
            this.zzWI = this.zzWD;
            return;
        }
        if (this.zzWE != null) {
            this.zzWI = this.zzWE;
            return;
        }
        if (this.zzWF != null) {
            this.zzWI = this.zzWF;
        } else if (this.zzWG != null) {
            this.zzWI = this.zzWG;
        } else {
            if (this.zzWH == null) {
                throw new IllegalArgumentException("At least one filter must be set.");
            }
            this.zzWI = this.zzWH;
        }
    }

    public FilterHolder(Filter filter) {
        zzx.zzb(filter, "Null filter.");
        this.zzFG = 2;
        this.zzWA = filter instanceof ComparisonFilter ? (ComparisonFilter) filter : null;
        this.zzWB = filter instanceof FieldOnlyFilter ? (FieldOnlyFilter) filter : null;
        this.zzWC = filter instanceof LogicalFilter ? (LogicalFilter) filter : null;
        this.zzWD = filter instanceof NotFilter ? (NotFilter) filter : null;
        this.zzWE = filter instanceof InFilter ? (InFilter) filter : null;
        this.zzWF = filter instanceof MatchAllFilter ? (MatchAllFilter) filter : null;
        this.zzWG = filter instanceof HasFilter ? (HasFilter) filter : null;
        this.zzWH = filter instanceof FullTextSearchFilter ? (FullTextSearchFilter) filter : null;
        if (this.zzWA == null && this.zzWB == null && this.zzWC == null && this.zzWD == null && this.zzWE == null && this.zzWF == null && this.zzWG == null && this.zzWH == null) {
            throw new IllegalArgumentException("Invalid filter type.");
        }
        this.zzWI = filter;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Filter getFilter() {
        return this.zzWI;
    }

    public String toString() {
        return String.format("FilterHolder[%s]", this.zzWI);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzd.zza(this, out, flags);
    }
}
