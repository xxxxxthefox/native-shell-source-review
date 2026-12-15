package com.google.android.gms.analytics;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.zzik;
import com.google.android.gms.internal.zzlv;
import com.google.android.gms.internal.zzlx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.impl.client.DefaultHttpClient;

/* JADX INFO: loaded from: classes.dex */
class zzag implements zzd {
    private static final String zzES = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER);", "hits2", "hit_id", "hit_time", "hit_url", "hit_string", "hit_app_id");
    private static final String zzET = String.format("SELECT COUNT(*), MIN(%s), MAX(%s) FROM %s WHERE 1;", "hit_time", "hit_time", "hits2");
    private final Context mContext;
    private zzo zzBr;
    private volatile boolean zzBs;
    private final zze zzCb;
    private final zza zzEU;
    private volatile zzr zzEV;
    private final String zzEW;
    private zzaf zzEX;
    private long zzEY;
    private final int zzEZ;
    private zzlv zzmW;

    class zza extends SQLiteOpenHelper {
        private boolean zzFa;
        private long zzFb;

        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
            this.zzFb = 0L;
        }

        private void zza(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM hits2 WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : cursorRawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                cursorRawQuery.close();
                if (!hashSet.remove("hit_id") || !hashSet.remove("hit_url") || !hashSet.remove("hit_string") || !hashSet.remove("hit_time")) {
                    throw new SQLiteException("Database column missing");
                }
                boolean z = hashSet.remove("hit_app_id") ? false : true;
                if (!hashSet.isEmpty()) {
                    throw new SQLiteException("Database has extra columns");
                }
                if (z) {
                    sQLiteDatabase.execSQL("ALTER TABLE hits2 ADD COLUMN hit_app_id");
                }
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0048  */
        private boolean zza(String str, SQLiteDatabase sQLiteDatabase) throws Throwable {
            Cursor cursor;
            Cursor cursor2 = null;
            try {
                Cursor cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                try {
                    boolean zMoveToFirst = cursorQuery.moveToFirst();
                    if (cursorQuery == null) {
                        return zMoveToFirst;
                    }
                    cursorQuery.close();
                    return zMoveToFirst;
                } catch (SQLiteException e) {
                    cursor = cursorQuery;
                    try {
                        zzae.zzac("Error querying for table " + str);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        cursor2 = cursor;
                        th = th;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursorQuery;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (this.zzFa && this.zzFb + 3600000 > zzag.this.zzmW.currentTimeMillis()) {
                throw new SQLiteException("Database creation failed");
            }
            SQLiteDatabase writableDatabase = null;
            this.zzFa = true;
            this.zzFb = zzag.this.zzmW.currentTimeMillis();
            try {
                writableDatabase = super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzag.this.mContext.getDatabasePath(zzag.this.zzEW).delete();
            }
            if (writableDatabase == null) {
                writableDatabase = super.getWritableDatabase();
            }
            this.zzFa = false;
            return writableDatabase;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            zzt.zzam(db.getPath());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db) {
            if (Build.VERSION.SDK_INT < 15) {
                Cursor cursorRawQuery = db.rawQuery("PRAGMA journal_mode=memory", null);
                try {
                    cursorRawQuery.moveToFirst();
                    cursorRawQuery.close();
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            if (zza("hits2", db)) {
                zza(db);
            } else {
                db.execSQL(zzag.zzES);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        }
    }

    zzag(zze zzeVar, Context context, zzo zzoVar) {
        this(zzeVar, context, "google_analytics_v4.db", 2000, zzoVar);
    }

    zzag(zze zzeVar, Context context, String str, int i, zzo zzoVar) {
        this.zzBs = true;
        this.mContext = context.getApplicationContext();
        this.zzBr = zzoVar;
        this.zzEW = str;
        this.zzCb = zzeVar;
        this.zzmW = zzlx.zzkc();
        this.zzEU = new zza(this.mContext, this.zzEW);
        this.zzEV = new zzh(new DefaultHttpClient(), this.mContext, this.zzBr);
        this.zzEY = 0L;
        this.zzEZ = i;
    }

    static String zzD(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(zzac.encode(entry.getKey()) + "=" + zzac.encode(entry.getValue()));
        }
        return TextUtils.join("&", arrayList);
    }

    private synchronized void zza(Map<String, String> map, long j, String str) {
        long j2;
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for putHit");
        if (sQLiteDatabaseZzar != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_string", zzD(map));
            contentValues.put("hit_time", Long.valueOf(j));
            if (map.containsKey("AppUID")) {
                try {
                    j2 = Long.parseLong(map.get("AppUID"));
                } catch (NumberFormatException e) {
                    j2 = 0;
                }
            } else {
                j2 = 0;
            }
            contentValues.put("hit_app_id", Long.valueOf(j2));
            if (str == null) {
                str = "http://www.google-analytics.com/collect";
            }
            if (str.length() == 0) {
                zzae.zzac("Empty path: not sending hit");
            } else {
                contentValues.put("hit_url", str);
                try {
                    sQLiteDatabaseZzar.insert("hits2", null, contentValues);
                    this.zzCb.zzD(false);
                } catch (SQLiteException e2) {
                    zzae.zzac("Error storing hit");
                }
            }
        }
    }

    private void zza(Map<String, String> map, Collection<zzik> collection) {
        String strSubstring = "&_v".substring(1);
        if (collection != null) {
            for (zzik zzikVar : collection) {
                if ("appendVersion".equals(zzikVar.getId())) {
                    map.put(strSubstring, zzikVar.getValue());
                    return;
                }
            }
        }
    }

    private synchronized SQLiteDatabase zzar(String str) {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.zzEU.getWritableDatabase();
        } catch (SQLiteException e) {
            zzae.zzac(str);
            writableDatabase = null;
        }
        return writableDatabase;
    }

    private void zzgy() {
        int iZzgA = (zzgA() - this.zzEZ) + 1;
        if (iZzgA > 0) {
            List<String> listZzM = zzM(iZzgA);
            zzae.zzab("Store full, deleting " + listZzM.size() + " hits to make room.");
            zzb((String[]) listZzM.toArray(new String[0]));
        }
    }

    @Override // com.google.android.gms.analytics.zzd
    public void dispatch() {
        zzae.zzab("Dispatch running...");
        if (this.zzEV.zzfk()) {
            List<zzab> listZzN = zzN(20);
            if (listZzN.isEmpty()) {
                zzae.zzab("...nothing to dispatch");
                this.zzCb.zzD(true);
                return;
            }
            if (this.zzEX == null) {
                this.zzEX = new zzaf("_t=dispatch&_v=ma4.0.6", false);
            }
            int iZza = this.zzEV.zza(listZzN, this.zzEX, zzgA() <= listZzN.size());
            zzae.zzab("sent " + iZza + " of " + listZzN.size() + " hits");
            zzb(listZzN.subList(0, Math.min(iZza, listZzN.size())));
            if (iZza != listZzN.size() || zzgA() <= 0) {
                this.zzEX = null;
            } else {
                GoogleAnalytics.getInstance(this.mContext).dispatchLocalHits();
            }
        }
    }

    @Override // com.google.android.gms.analytics.zzd
    public void setDryRun(boolean dryRun) {
        this.zzBs = dryRun;
        if (this.zzEV != null) {
            this.zzEV.setDryRun(dryRun);
        }
    }

    synchronized List<String> zzM(int i) {
        ArrayList arrayList;
        Cursor cursorQuery;
        Cursor cursor = null;
        synchronized (this) {
            arrayList = new ArrayList();
            if (i <= 0) {
                zzae.zzac("Invalid maxHits specified. Skipping");
            } else {
                SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for peekHitIds.");
                try {
                    if (sQLiteDatabaseZzar != null) {
                        try {
                            cursorQuery = sQLiteDatabaseZzar.query("hits2", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    do {
                                        arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                                    } while (cursorQuery.moveToNext());
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                zzae.zzac("Error in peekHits fetching hitIds: " + e.getMessage());
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            cursorQuery = null;
                        } catch (Throwable th) {
                            th = th;
                            if (0 != 0) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[Catch: all -> 0x00fd, TRY_ENTER, TryCatch #9 {, blocks: (B:3:0x0001, B:16:0x0065, B:28:0x00d2, B:54:0x0165, B:61:0x0173, B:62:0x0176, B:34:0x00f8, B:41:0x0103, B:42:0x0106), top: B:82:0x0001 }] */
    public synchronized List<zzab> zzN(int i) {
        SQLiteException sQLiteException;
        Cursor cursor;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for peekHits");
        if (sQLiteDatabaseZzar == null) {
            arrayList = arrayList2;
        } else {
            Cursor cursor2 = null;
            try {
                Cursor cursorQuery = sQLiteDatabaseZzar.query("hits2", new String[]{"hit_id", "hit_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                try {
                    try {
                        ArrayList<zzab> arrayList3 = new ArrayList();
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    arrayList3.add(new zzab(null, cursorQuery.getLong(0), cursorQuery.getLong(1), ""));
                                } while (cursorQuery.moveToNext());
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            try {
                                try {
                                    Cursor cursorQuery2 = sQLiteDatabaseZzar.query("hits2", new String[]{"hit_id", "hit_string", "hit_url"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                                    try {
                                        if (cursorQuery2.moveToFirst()) {
                                            int i2 = 0;
                                            while (true) {
                                                if (((SQLiteCursor) cursorQuery2).getWindow().getNumRows() > 0) {
                                                    ((zzab) arrayList3.get(i2)).zzap(cursorQuery2.getString(1));
                                                    ((zzab) arrayList3.get(i2)).zzaq(cursorQuery2.getString(2));
                                                } else {
                                                    zzae.zzac(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzab) arrayList3.get(i2)).zzgs())));
                                                }
                                                int i3 = i2 + 1;
                                                if (!cursorQuery2.moveToNext()) {
                                                    break;
                                                }
                                                i2 = i3;
                                            }
                                        }
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                        }
                                        arrayList = arrayList3;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        cursorQuery = cursorQuery2;
                                        zzae.zzac("Error in peekHits fetching hitString: " + e.getMessage());
                                        ArrayList arrayList4 = new ArrayList();
                                        boolean z = false;
                                        for (zzab zzabVar : arrayList3) {
                                            if (TextUtils.isEmpty(zzabVar.zzgr())) {
                                                if (z) {
                                                    break;
                                                }
                                                z = true;
                                            }
                                            arrayList4.add(zzabVar);
                                        }
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        arrayList = arrayList4;
                                    } catch (Throwable th) {
                                        th = th;
                                        cursorQuery = cursorQuery2;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                            }
                        } catch (SQLiteException e3) {
                            sQLiteException = e3;
                            cursor = cursorQuery;
                            arrayList = arrayList3;
                            try {
                                zzae.zzac("Error in peekHits fetching hitIds: " + sQLiteException.getMessage());
                                if (cursor != null) {
                                    cursor.close();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursor;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                    } catch (SQLiteException e4) {
                        sQLiteException = e4;
                        cursor = cursorQuery;
                        arrayList = arrayList2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorQuery;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                sQLiteException = e5;
                cursor = null;
                arrayList = arrayList2;
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.analytics.zzd
    public void zza(Map<String, String> map, long j, String str, Collection<zzik> collection) {
        zzgz();
        zzgy();
        zza(map, collection);
        zza(map, j, str);
    }

    @Deprecated
    void zzb(Collection<zzab> collection) {
        if (collection == null || collection.isEmpty()) {
            zzae.zzac("Empty/Null collection passed to deleteHits.");
            return;
        }
        String[] strArr = new String[collection.size()];
        Iterator<zzab> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = String.valueOf(it.next().zzgs());
            i++;
        }
        zzb(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0008 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:10:0x000f, B:12:0x0017, B:13:0x0030, B:15:0x003d, B:18:0x0042, B:7:0x0008), top: B:26:0x0005, inners: #0 }] */
    synchronized void zzb(String[] strArr) {
        synchronized (this) {
            if (strArr == null) {
                zzae.zzac("Empty hitIds passed to deleteHits.");
            } else if (strArr.length == 0) {
                zzae.zzac("Empty hitIds passed to deleteHits.");
            } else {
                SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for deleteHits.");
                if (sQLiteDatabaseZzar != null) {
                    try {
                        sQLiteDatabaseZzar.delete("hits2", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
                        this.zzCb.zzD(zzgA() == 0);
                    } catch (SQLiteException e) {
                        zzae.zzac("Error deleting hits " + TextUtils.join(",", strArr));
                    }
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.analytics.zzd
    public zzr zzff() {
        return this.zzEV;
    }

    @Override // com.google.android.gms.analytics.zzd
    public synchronized Pair<Long, Long> zzfg() {
        Pair<Long, Long> pairCreate;
        Cursor cursorRawQuery = null;
        synchronized (this) {
            com.google.android.gms.common.internal.zzx.zzbe("getMinMaxHitTimes may not be called from the main thread");
            pairCreate = Pair.create(0L, 0L);
            SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for getMinMaxHitTimes.");
            try {
                if (sQLiteDatabaseZzar != null) {
                    try {
                        cursorRawQuery = sQLiteDatabaseZzar.rawQuery(zzET, null);
                        if (cursorRawQuery.moveToFirst()) {
                            pairCreate = Pair.create(Long.valueOf(cursorRawQuery.getLong(1)), Long.valueOf(cursorRawQuery.getLong(2)));
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException e) {
                        zzae.zzac("Error getting minMaxHitTimes");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return pairCreate;
    }

    synchronized int zzgA() {
        Cursor cursorRawQuery = null;
        int i = 0;
        synchronized (this) {
            SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for getNumStoredHits.");
            if (sQLiteDatabaseZzar != null) {
                try {
                    try {
                        cursorRawQuery = sQLiteDatabaseZzar.rawQuery("SELECT COUNT(*) from hits2", null);
                        i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException e) {
                        zzae.zzac("Error getting numStoredHits");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (Throwable th) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    synchronized int zzgz() {
        int i = 0;
        i = 0;
        synchronized (this) {
            long jCurrentTimeMillis = this.zzmW.currentTimeMillis();
            if (jCurrentTimeMillis > this.zzEY + 86400000) {
                this.zzEY = jCurrentTimeMillis;
                SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for deleteStaleHits.");
                if (sQLiteDatabaseZzar != null) {
                    int iDelete = sQLiteDatabaseZzar.delete("hits2", "HIT_TIME < ?", new String[]{Long.toString(this.zzmW.currentTimeMillis() - 2592000000L)});
                    this.zzCb.zzD(zzgA() == 0);
                    i = iDelete;
                }
            }
        }
        return i;
    }

    @Override // com.google.android.gms.analytics.zzd
    public synchronized void zzl(long j) {
        synchronized (this) {
            SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for clearHits");
            if (sQLiteDatabaseZzar != null) {
                if (j == 0) {
                    sQLiteDatabaseZzar.delete("hits2", null, null);
                } else {
                    sQLiteDatabaseZzar.delete("hits2", "hit_app_id = ?", new String[]{Long.valueOf(j).toString()});
                }
                this.zzCb.zzD(zzgA() == 0);
            }
        }
    }
}
