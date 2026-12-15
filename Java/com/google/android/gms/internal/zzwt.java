package com.google.android.gms.internal;

import com.google.android.gms.internal.zzws;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzwt<M extends zzws<M>, T> {
    public final int tag;
    protected final int type;
    protected final Class<T> zzaHC;
    protected final boolean zzaHD;

    private zzwt(int i, Class<T> cls, int i2, boolean z) {
        this.type = i;
        this.zzaHC = cls;
        this.tag = i2;
        this.zzaHD = z;
    }

    @Deprecated
    public static <M extends zzws<M>, T extends zzwy> zzwt<M, T> zza(int i, Class<T> cls, int i2) {
        return new zzwt<>(i, cls, i2, false);
    }

    private T zzy(List<zzxa> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzxa zzxaVar = list.get(i);
            if (zzxaVar.zzaHN.length != 0) {
                zza(zzxaVar, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        T tCast = this.zzaHC.cast(Array.newInstance(this.zzaHC.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(tCast, i2, arrayList.get(i2));
        }
        return tCast;
    }

    private T zzz(List<zzxa> list) {
        if (list.isEmpty()) {
            return null;
        }
        return this.zzaHC.cast(zzz(zzwq.zzt(list.get(list.size() - 1).zzaHN)));
    }

    int zzF(Object obj) {
        return this.zzaHD ? zzG(obj) : zzH(obj);
    }

    protected int zzG(Object obj) {
        int iZzH = 0;
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                iZzH += zzH(Array.get(obj, i));
            }
        }
        return iZzH;
    }

    protected int zzH(Object obj) {
        int iZziI = zzxb.zziI(this.tag);
        switch (this.type) {
            case 10:
                return zzwr.zzb(iZziI, (zzwy) obj);
            case 11:
                return zzwr.zzc(iZziI, (zzwy) obj);
            default:
                throw new IllegalArgumentException("Unknown type " + this.type);
        }
    }

    protected void zza(zzxa zzxaVar, List<Object> list) {
        list.add(zzz(zzwq.zzt(zzxaVar.zzaHN)));
    }

    void zza(Object obj, zzwr zzwrVar) throws IOException {
        if (this.zzaHD) {
            zzc(obj, zzwrVar);
        } else {
            zzb(obj, zzwrVar);
        }
    }

    protected void zzb(Object obj, zzwr zzwrVar) {
        try {
            zzwrVar.zziA(this.tag);
            switch (this.type) {
                case 10:
                    int iZziI = zzxb.zziI(this.tag);
                    zzwrVar.zzb((zzwy) obj);
                    zzwrVar.zzC(iZziI, 4);
                    return;
                case 11:
                    zzwrVar.zzc((zzwy) obj);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown type " + this.type);
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    protected void zzc(Object obj, zzwr zzwrVar) {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (obj2 != null) {
                zzb(obj2, zzwrVar);
            }
        }
    }

    final T zzx(List<zzxa> list) {
        if (list == null) {
            return null;
        }
        return this.zzaHD ? zzy(list) : zzz(list);
    }

    protected Object zzz(zzwq zzwqVar) {
        Class componentType = this.zzaHD ? this.zzaHC.getComponentType() : this.zzaHC;
        try {
            switch (this.type) {
                case 10:
                    zzwy zzwyVar = (zzwy) componentType.newInstance();
                    zzwqVar.zza(zzwyVar, zzxb.zziI(this.tag));
                    return zzwyVar;
                case 11:
                    zzwy zzwyVar2 = (zzwy) componentType.newInstance();
                    zzwqVar.zza(zzwyVar2);
                    return zzwyVar2;
                default:
                    throw new IllegalArgumentException("Unknown type " + this.type);
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException("Error creating instance of class " + componentType, e2);
        } catch (InstantiationException e3) {
            throw new IllegalArgumentException("Error creating instance of class " + componentType, e3);
        }
    }
}
