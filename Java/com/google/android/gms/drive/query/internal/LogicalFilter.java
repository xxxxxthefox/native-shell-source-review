package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.query.Filter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LogicalFilter extends AbstractFilter {
    public static final Parcelable.Creator<LogicalFilter> CREATOR = new zzj();
    final int zzFG;
    final List<FilterHolder> zzWK;
    private List<Filter> zzWr;
    final Operator zzWw;

    LogicalFilter(int versionCode, Operator operator, List<FilterHolder> filterHolders) {
        this.zzFG = versionCode;
        this.zzWw = operator;
        this.zzWK = filterHolders;
    }

    public LogicalFilter(Operator operator, Filter filter, Filter... additionalFilters) {
        this.zzFG = 1;
        this.zzWw = operator;
        this.zzWK = new ArrayList(additionalFilters.length + 1);
        this.zzWK.add(new FilterHolder(filter));
        this.zzWr = new ArrayList(additionalFilters.length + 1);
        this.zzWr.add(filter);
        for (Filter filter2 : additionalFilters) {
            this.zzWK.add(new FilterHolder(filter2));
            this.zzWr.add(filter2);
        }
    }

    public LogicalFilter(Operator operator, Iterable<Filter> filters) {
        this.zzFG = 1;
        this.zzWw = operator;
        this.zzWr = new ArrayList();
        this.zzWK = new ArrayList();
        for (Filter filter : filters) {
            this.zzWr.add(filter);
            this.zzWK.add(new FilterHolder(filter));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzj.zza(this, out, flags);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public <T> T zza(zzf<T> zzfVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<FilterHolder> it = this.zzWK.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFilter().zza(zzfVar));
        }
        return zzfVar.zzb(this.zzWw, arrayList);
    }
}
