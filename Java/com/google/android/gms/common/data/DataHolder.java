package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DataHolder implements SafeParcelable {
    public static final zzf CREATOR = new zzf();
    private static final zza zzOc = new zza(new String[0], null) { // from class: com.google.android.gms.common.data.DataHolder.1
    };
    boolean mClosed;
    private final int zzFG;
    private final int zzLs;
    private final String[] zzNU;
    Bundle zzNV;
    private final CursorWindow[] zzNW;
    private final Bundle zzNX;
    int[] zzNY;
    int zzNZ;
    private Object zzOa;
    private boolean zzOb;

    public static class zza {
        private final String[] zzNU;
        private final ArrayList<HashMap<String, Object>> zzOd;
        private final String zzOe;
        private final HashMap<Object, Integer> zzOf;
        private boolean zzOg;
        private String zzOh;

        private zza(String[] strArr, String str) {
            this.zzNU = (String[]) zzx.zzl(strArr);
            this.zzOd = new ArrayList<>();
            this.zzOe = str;
            this.zzOf = new HashMap<>();
            this.zzOg = false;
            this.zzOh = null;
        }
    }

    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    DataHolder(int versionCode, String[] columns, CursorWindow[] windows, int statusCode, Bundle metadata) {
        this.mClosed = false;
        this.zzOb = true;
        this.zzFG = versionCode;
        this.zzNU = columns;
        this.zzNW = windows;
        this.zzLs = statusCode;
        this.zzNX = metadata;
    }

    private DataHolder(zza builder, int statusCode, Bundle metadata) {
        this(builder.zzNU, zza(builder, -1), statusCode, metadata);
    }

    public DataHolder(String[] columns, CursorWindow[] windows, int statusCode, Bundle metadata) {
        this.mClosed = false;
        this.zzOb = true;
        this.zzFG = 1;
        this.zzNU = (String[]) zzx.zzl(columns);
        this.zzNW = (CursorWindow[]) zzx.zzl(windows);
        this.zzLs = statusCode;
        this.zzNX = metadata;
        zziy();
    }

    public static DataHolder zza(int i, Bundle bundle) {
        return new DataHolder(zzOc, i, bundle);
    }

    private static CursorWindow[] zza(zza zzaVar, int i) {
        int i2;
        boolean z;
        CursorWindow cursorWindow;
        if (zzaVar.zzNU.length == 0) {
            return new CursorWindow[0];
        }
        List listSubList = (i < 0 || i >= zzaVar.zzOd.size()) ? zzaVar.zzOd : zzaVar.zzOd.subList(0, i);
        int size = listSubList.size();
        CursorWindow cursorWindow2 = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow2);
        cursorWindow2.setNumColumns(zzaVar.zzNU.length);
        int i3 = 0;
        boolean z2 = false;
        while (i3 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    Log.d("DataHolder", "Allocating additional cursor window for large data set (row " + i3 + ")");
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i3);
                    cursorWindow2.setNumColumns(zzaVar.zzNU.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) listSubList.get(i3);
                boolean zPutDouble = true;
                for (int i4 = 0; i4 < zzaVar.zzNU.length && zPutDouble; i4++) {
                    String str = zzaVar.zzNU[i4];
                    Object obj = map.get(str);
                    if (obj == null) {
                        zPutDouble = cursorWindow2.putNull(i3, i4);
                    } else if (obj instanceof String) {
                        zPutDouble = cursorWindow2.putString((String) obj, i3, i4);
                    } else if (obj instanceof Long) {
                        zPutDouble = cursorWindow2.putLong(((Long) obj).longValue(), i3, i4);
                    } else if (obj instanceof Integer) {
                        zPutDouble = cursorWindow2.putLong(((Integer) obj).intValue(), i3, i4);
                    } else if (obj instanceof Boolean) {
                        zPutDouble = cursorWindow2.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i3, i4);
                    } else if (obj instanceof byte[]) {
                        zPutDouble = cursorWindow2.putBlob((byte[]) obj, i3, i4);
                    } else if (obj instanceof Double) {
                        zPutDouble = cursorWindow2.putDouble(((Double) obj).doubleValue(), i3, i4);
                    } else {
                        if (!(obj instanceof Float)) {
                            throw new IllegalArgumentException("Unsupported object for column " + str + ": " + obj);
                        }
                        zPutDouble = cursorWindow2.putDouble(((Float) obj).floatValue(), i3, i4);
                    }
                }
                if (zPutDouble) {
                    i2 = i3;
                    z = false;
                    cursorWindow = cursorWindow2;
                } else {
                    if (z2) {
                        throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    Log.d("DataHolder", "Couldn't populate window data for row " + i3 + " - allocating new window.");
                    cursorWindow2.freeLastRow();
                    CursorWindow cursorWindow3 = new CursorWindow(false);
                    cursorWindow3.setStartPosition(i3);
                    cursorWindow3.setNumColumns(zzaVar.zzNU.length);
                    arrayList.add(cursorWindow3);
                    i2 = i3 - 1;
                    cursorWindow = cursorWindow3;
                    z = true;
                }
                z2 = z;
                cursorWindow2 = cursorWindow;
                i3 = i2 + 1;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((CursorWindow) arrayList.get(i5)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    public static DataHolder zzay(int i) {
        return zza(i, (Bundle) null);
    }

    private void zzg(String str, int i) {
        if (this.zzNV == null || !this.zzNV.containsKey(str)) {
            throw new IllegalArgumentException("No such column: " + str);
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.zzNZ) {
            throw new CursorIndexOutOfBoundsException(i, this.zzNZ);
        }
    }

    public void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                for (int i = 0; i < this.zzNW.length; i++) {
                    this.zzNW[i].close();
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void finalize() throws Throwable {
        try {
            if (this.zzOb && this.zzNW.length > 0 && !isClosed()) {
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (" + (this.zzOa == null ? "internal object: " + toString() : this.zzOa.toString()) + ")");
                close();
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.zzNZ;
    }

    public int getStatusCode() {
        return this.zzLs;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzf.zza(this, dest, flags);
    }

    public long zza(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].getLong(i, this.zzNV.getInt(str));
    }

    public void zza(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        zzg(str, i);
        this.zzNW[i2].copyStringToBuffer(i, this.zzNV.getInt(str), charArrayBuffer);
    }

    public int zzax(int i) {
        int i2 = 0;
        zzx.zzN(i >= 0 && i < this.zzNZ);
        while (i2 < this.zzNY.length) {
            if (i < this.zzNY[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == this.zzNY.length ? i2 - 1 : i2;
    }

    public int zzb(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].getInt(i, this.zzNV.getInt(str));
    }

    public boolean zzba(String str) {
        return this.zzNV.containsKey(str);
    }

    public String zzc(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].getString(i, this.zzNV.getInt(str));
    }

    public boolean zzd(String str, int i, int i2) {
        zzg(str, i);
        return Long.valueOf(this.zzNW[i2].getLong(i, this.zzNV.getInt(str))).longValue() == 1;
    }

    public float zze(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].getFloat(i, this.zzNV.getInt(str));
    }

    public byte[] zzf(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].getBlob(i, this.zzNV.getInt(str));
    }

    public Uri zzg(String str, int i, int i2) {
        String strZzc = zzc(str, i, i2);
        if (strZzc == null) {
            return null;
        }
        return Uri.parse(strZzc);
    }

    public void zzg(Object obj) {
        this.zzOa = obj;
    }

    public boolean zzh(String str, int i, int i2) {
        zzg(str, i);
        return this.zzNW[i2].isNull(i, this.zzNV.getInt(str));
    }

    CursorWindow[] zziA() {
        return this.zzNW;
    }

    public Bundle zziu() {
        return this.zzNX;
    }

    public void zziy() {
        this.zzNV = new Bundle();
        for (int i = 0; i < this.zzNU.length; i++) {
            this.zzNV.putInt(this.zzNU[i], i);
        }
        this.zzNY = new int[this.zzNW.length];
        int numRows = 0;
        for (int i2 = 0; i2 < this.zzNW.length; i2++) {
            this.zzNY[i2] = numRows;
            numRows += this.zzNW[i2].getNumRows() - (numRows - this.zzNW[i2].getStartPosition());
        }
        this.zzNZ = numRows;
    }

    String[] zziz() {
        return this.zzNU;
    }
}
