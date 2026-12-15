package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.internal.zzlv;
import com.google.android.gms.internal.zzlx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.apache.http.impl.client.DefaultHttpClient;

/* JADX INFO: loaded from: classes.dex */
class zzbx implements zzat {
    private static final String zzES = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final Context mContext;
    private final String zzEW;
    private long zzEY;
    private final int zzEZ;
    private final zzb zzazq;
    private volatile zzab zzazr;
    private final zzau zzazs;
    private zzlv zzmW;

    class zza implements zzcw.zza {
        zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzcw.zza
        public void zza(zzap zzapVar) {
            zzbx.this.zzH(zzapVar.zzgs());
        }

        @Override // com.google.android.gms.tagmanager.zzcw.zza
        public void zzb(zzap zzapVar) {
            zzbx.this.zzH(zzapVar.zzgs());
            zzbf.zzab("Permanent failure dispatching hitId: " + zzapVar.zzgs());
        }

        @Override // com.google.android.gms.tagmanager.zzcw.zza
        public void zzc(zzap zzapVar) {
            long jZztj = zzapVar.zztj();
            if (jZztj == 0) {
                zzbx.this.zzd(zzapVar.zzgs(), zzbx.this.zzmW.currentTimeMillis());
            } else if (jZztj + 14400000 < zzbx.this.zzmW.currentTimeMillis()) {
                zzbx.this.zzH(zzapVar.zzgs());
                zzbf.zzab("Giving up on failed hitId: " + zzapVar.zzgs());
            }
        }
    }

    class zzb extends SQLiteOpenHelper {
        private boolean zzFa;
        private long zzFb;

        zzb(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
            this.zzFb = 0L;
        }

        private void zza(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM gtm_hits WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : cursorRawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                cursorRawQuery.close();
                if (!hashSet.remove("hit_id") || !hashSet.remove("hit_url") || !hashSet.remove("hit_time") || !hashSet.remove("hit_first_send_time")) {
                    throw new SQLiteException("Database column missing");
                }
                if (!hashSet.isEmpty()) {
                    throw new SQLiteException("Database has extra columns");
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
                        zzbf.zzac("Error querying for table " + str);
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
            if (this.zzFa && this.zzFb + 3600000 > zzbx.this.zzmW.currentTimeMillis()) {
                throw new SQLiteException("Database creation failed");
            }
            SQLiteDatabase writableDatabase = null;
            this.zzFa = true;
            this.zzFb = zzbx.this.zzmW.currentTimeMillis();
            try {
                writableDatabase = super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzbx.this.mContext.getDatabasePath(zzbx.this.zzEW).delete();
            }
            if (writableDatabase == null) {
                writableDatabase = super.getWritableDatabase();
            }
            this.zzFa = false;
            return writableDatabase;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            zzak.zzam(db.getPath());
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
            if (zza("gtm_hits", db)) {
                zza(db);
            } else {
                db.execSQL(zzbx.zzES);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        }
    }

    zzbx(zzau zzauVar, Context context) {
        this(zzauVar, context, "gtm_urls.db", 2000);
    }

    zzbx(zzau zzauVar, Context context, String str, int i) {
        this.mContext = context.getApplicationContext();
        this.zzEW = str;
        this.zzazs = zzauVar;
        this.zzmW = zzlx.zzkc();
        this.zzazq = new zzb(this.mContext, this.zzEW);
        this.zzazr = new zzcw(new DefaultHttpClient(), this.mContext, new zza());
        this.zzEY = 0L;
        this.zzEZ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH(long j) {
        zzb(new String[]{String.valueOf(j)});
    }

    private SQLiteDatabase zzar(String str) {
        try {
            return this.zzazq.getWritableDatabase();
        } catch (SQLiteException e) {
            zzbf.zzac(str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzd(long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzar == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            sQLiteDatabaseZzar.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException e) {
            zzbf.zzac("Error setting HIT_FIRST_DISPATCH_TIME for hitId: " + j);
            zzH(j);
        }
    }

    private void zzg(long j, String str) {
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for putHit");
        if (sQLiteDatabaseZzar == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        try {
            sQLiteDatabaseZzar.insert("gtm_hits", null, contentValues);
            this.zzazs.zzD(false);
        } catch (SQLiteException e) {
            zzbf.zzac("Error storing hit");
        }
    }

    private void zzgy() throws Throwable {
        int iZzgA = (zzgA() - this.zzEZ) + 1;
        if (iZzgA > 0) {
            List<String> listZzM = zzM(iZzgA);
            zzbf.zzab("Store full, deleting " + listZzM.size() + " hits to make room.");
            zzb((String[]) listZzM.toArray(new String[0]));
        }
    }

    @Override // com.google.android.gms.tagmanager.zzat
    public void dispatch() throws Throwable {
        zzbf.zzab("GTM Dispatch running...");
        if (this.zzazr.zzfk()) {
            List<zzap> listZzN = zzN(40);
            if (listZzN.isEmpty()) {
                zzbf.zzab("...nothing to dispatch");
                this.zzazs.zzD(true);
            } else {
                this.zzazr.zzt(listZzN);
                if (zztv() > 0) {
                    zzct.zztR().dispatch();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    List<String> zzM(int i) throws Throwable {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzbf.zzac("Invalid maxHits specified. Skipping");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for peekHitIds.");
        if (sQLiteDatabaseZzar == null) {
            return arrayList;
        }
        try {
            cursorQuery = sQLiteDatabaseZzar.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
            try {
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
                    zzbf.zzac("Error in peekHits fetching hitIds: " + e.getMessage());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    public List<zzap> zzN(int i) throws Throwable {
        SQLiteException sQLiteException;
        Cursor cursor;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for peekHits");
        if (sQLiteDatabaseZzar == null) {
            return arrayList2;
        }
        Cursor cursor2 = null;
        try {
            Cursor cursorQuery = sQLiteDatabaseZzar.query("gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
            try {
                try {
                    ArrayList<zzap> arrayList3 = new ArrayList();
                    try {
                        if (cursorQuery.moveToFirst()) {
                            do {
                                arrayList3.add(new zzap(cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getLong(2)));
                            } while (cursorQuery.moveToNext());
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        try {
                            try {
                                Cursor cursorQuery2 = sQLiteDatabaseZzar.query("gtm_hits", new String[]{"hit_id", "hit_url"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                                try {
                                    if (cursorQuery2.moveToFirst()) {
                                        int i2 = 0;
                                        while (true) {
                                            if (((SQLiteCursor) cursorQuery2).getWindow().getNumRows() > 0) {
                                                ((zzap) arrayList3.get(i2)).zzaq(cursorQuery2.getString(1));
                                            } else {
                                                zzbf.zzac(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzap) arrayList3.get(i2)).zzgs())));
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
                                    return arrayList3;
                                } catch (SQLiteException e) {
                                    e = e;
                                    cursorQuery = cursorQuery2;
                                    zzbf.zzac("Error in peekHits fetching hit url: " + e.getMessage());
                                    ArrayList arrayList4 = new ArrayList();
                                    boolean z = false;
                                    for (zzap zzapVar : arrayList3) {
                                        if (TextUtils.isEmpty(zzapVar.zztk())) {
                                            if (z) {
                                                break;
                                            }
                                            z = true;
                                        }
                                        arrayList4.add(zzapVar);
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return arrayList4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursorQuery = cursorQuery2;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e3) {
                        sQLiteException = e3;
                        cursor = cursorQuery;
                        arrayList = arrayList3;
                        try {
                            zzbf.zzac("Error in peekHits fetching hitIds: " + sQLiteException.getMessage());
                            if (cursor == null) {
                                return arrayList;
                            }
                            cursor.close();
                            return arrayList;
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

    void zzb(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseZzar;
        if (strArr == null || strArr.length == 0 || (sQLiteDatabaseZzar = zzar("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            sQLiteDatabaseZzar.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
            this.zzazs.zzD(zzgA() == 0);
        } catch (SQLiteException e) {
            zzbf.zzac("Error deleting hits");
        }
    }

    @Override // com.google.android.gms.tagmanager.zzat
    public void zzf(long j, String str) throws Throwable {
        zzgz();
        zzgy();
        zzg(j, str);
    }

    int zzgA() {
        Cursor cursorRawQuery = null;
        int i = 0;
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for getNumStoredHits.");
        try {
            if (sQLiteDatabaseZzar != null) {
                try {
                    cursorRawQuery = sQLiteDatabaseZzar.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                    i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                } catch (SQLiteException e) {
                    zzbf.zzac("Error getting numStoredHits");
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    int zzgz() {
        long jCurrentTimeMillis = this.zzmW.currentTimeMillis();
        if (jCurrentTimeMillis <= this.zzEY + 86400000) {
            return 0;
        }
        this.zzEY = jCurrentTimeMillis;
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for deleteStaleHits.");
        if (sQLiteDatabaseZzar == null) {
            return 0;
        }
        int iDelete = sQLiteDatabaseZzar.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzmW.currentTimeMillis() - 2592000000L)});
        this.zzazs.zzD(zzgA() == 0);
        return iDelete;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    int zztv() throws Throwable {
        Cursor cursor;
        int count;
        Cursor cursor2 = null;
        SQLiteDatabase sQLiteDatabaseZzar = zzar("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzar == null) {
            return 0;
        }
        try {
            Cursor cursorQuery = sQLiteDatabaseZzar.query("gtm_hits", new String[]{"hit_id", "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
            try {
                count = cursorQuery.getCount();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e) {
                cursor = cursorQuery;
                try {
                    zzbf.zzac("Error getting num untried hits");
                    if (cursor != null) {
                        cursor.close();
                        count = 0;
                    } else {
                        count = 0;
                    }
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
        return count;
    }
}
