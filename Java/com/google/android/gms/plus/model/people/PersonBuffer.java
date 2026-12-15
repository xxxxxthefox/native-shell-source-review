package com.google.android.gms.plus.model.people;

import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zze;
import com.google.android.gms.internal.zztw;
import com.google.android.gms.internal.zzuh;

/* JADX INFO: loaded from: classes.dex */
public final class PersonBuffer extends AbstractDataBuffer<Person> {
    private final zze<zztw> zzawE;

    public PersonBuffer(DataHolder dataHolder) {
        super(dataHolder);
        if (dataHolder.zziu() == null || !dataHolder.zziu().getBoolean("com.google.android.gms.plus.IsSafeParcelable", false)) {
            this.zzawE = null;
        } else {
            this.zzawE = new zze<>(dataHolder, zztw.CREATOR);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public Person get(int position) {
        return this.zzawE != null ? (Person) this.zzawE.get(position) : new zzuh(this.zzMd, position);
    }
}
