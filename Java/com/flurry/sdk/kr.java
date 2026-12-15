package com.flurry.sdk;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class kr {
    String b;
    LinkedHashMap<String, List<String>> c;
    private static final String d = kr.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer f394a = 50;

    public kr(String str) throws Throwable {
        a(str);
    }

    void a(String str) throws Throwable {
        this.b = str + "Main";
        e(this.b);
    }

    private void e(String str) throws Throwable {
        this.c = new LinkedHashMap<>();
        ArrayList<String> arrayList = new ArrayList();
        if (j(str)) {
            List<String> listK = k(str);
            if (listK != null && listK.size() > 0) {
                arrayList.addAll(listK);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f((String) it.next());
                }
            }
            i(str);
        } else {
            List list = (List) new jv(jo.a().c().getFileStreamPath(g(this.b)), str, 1, new la<List<ks>>() { // from class: com.flurry.sdk.kr.1
                @Override // com.flurry.sdk.la
                public kx<List<ks>> a(int i) {
                    return new kw(new ks.a());
                }
            }).a();
            if (list == null) {
                kc.c(d, "New main file also not found. returning..");
                return;
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((ks) it2.next()).a());
                }
            }
        }
        for (String str2 : arrayList) {
            List<String> listH = h(str2);
            if (listH != null) {
                this.c.put(str2, listH);
            }
        }
    }

    private void f(String str) throws Throwable {
        List<String> listK = k(str);
        if (listK == null) {
            kc.c(d, "No old file to replace");
            return;
        }
        for (String str2 : listK) {
            byte[] bArrM = m(str2);
            if (bArrM == null) {
                kc.a(6, d, "File does not exist");
            } else {
                a(str2, bArrM);
                l(str2);
            }
        }
        if (listK != null) {
            a(str, listK, ".YFlurrySenderIndex.info.");
            i(str);
        }
    }

    private String g(String str) {
        return ".YFlurrySenderIndex.info." + str;
    }

    private synchronized void c() {
        LinkedList linkedList = new LinkedList(this.c.keySet());
        b();
        if (!linkedList.isEmpty()) {
            a(this.b, linkedList, this.b);
        }
    }

    public synchronized void a(kq kqVar, String str) {
        List<String> linkedList;
        boolean z = false;
        synchronized (this) {
            kc.a(4, d, "addBlockInfo" + str);
            String strA = kqVar.a();
            List<String> list = this.c.get(str);
            if (list == null) {
                kc.a(4, d, "New Data Key");
                linkedList = new LinkedList();
                z = true;
            } else {
                linkedList = list;
            }
            linkedList.add(strA);
            if (linkedList.size() > f394a.intValue()) {
                b(linkedList.get(0));
                linkedList.remove(0);
            }
            this.c.put(str, linkedList);
            a(str, linkedList, ".YFlurrySenderIndex.info.");
            if (z) {
                c();
            }
        }
    }

    boolean b(String str) {
        return new jv(jo.a().c().getFileStreamPath(kq.a(str)), ".yflurrydatasenderblock.", 1, new la<kq>() { // from class: com.flurry.sdk.kr.2
            @Override // com.flurry.sdk.la
            public kx<kq> a(int i) {
                return new kq.a();
            }
        }).b();
    }

    public boolean a(String str, String str2) {
        List<String> list = this.c.get(str2);
        boolean zRemove = false;
        if (list != null) {
            b(str);
            zRemove = list.remove(str);
        }
        if (list != null && !list.isEmpty()) {
            this.c.put(str2, list);
            a(str2, list, ".YFlurrySenderIndex.info.");
        } else {
            d(str2);
        }
        return zRemove;
    }

    public List<String> a() {
        return new ArrayList(this.c.keySet());
    }

    public List<String> c(String str) {
        return this.c.get(str);
    }

    public synchronized boolean d(String str) {
        boolean zB;
        lp.b();
        jv jvVar = new jv(jo.a().c().getFileStreamPath(g(str)), ".YFlurrySenderIndex.info.", 1, new la<List<ks>>() { // from class: com.flurry.sdk.kr.3
            @Override // com.flurry.sdk.la
            public kx<List<ks>> a(int i) {
                return new kw(new ks.a());
            }
        });
        List<String> listC = c(str);
        if (listC != null) {
            kc.a(4, d, "discardOutdatedBlocksForDataKey: notSentBlocks = " + listC.size());
            for (String str2 : listC) {
                b(str2);
                kc.a(4, d, "discardOutdatedBlocksForDataKey: removed block = " + str2);
            }
        }
        this.c.remove(str);
        zB = jvVar.b();
        c();
        return zB;
    }

    void b() {
        new jv(jo.a().c().getFileStreamPath(g(this.b)), ".YFlurrySenderIndex.info.", 1, new la<List<ks>>() { // from class: com.flurry.sdk.kr.4
            @Override // com.flurry.sdk.la
            public kx<List<ks>> a(int i) {
                return new kw(new ks.a());
            }
        }).b();
    }

    private synchronized List<String> h(String str) {
        ArrayList arrayList;
        lp.b();
        kc.a(5, d, "Reading Index File for " + str + " file name:" + jo.a().c().getFileStreamPath(g(str)));
        List list = (List) new jv(jo.a().c().getFileStreamPath(g(str)), ".YFlurrySenderIndex.info.", 1, new la<List<ks>>() { // from class: com.flurry.sdk.kr.5
            @Override // com.flurry.sdk.la
            public kx<List<ks>> a(int i) {
                return new kw(new ks.a());
            }
        }).a();
        arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ks) it.next()).a());
        }
        return arrayList;
    }

    private synchronized void a(String str, byte[] bArr) {
        lp.b();
        kc.a(5, d, "Saving Block File for " + str + " file name:" + jo.a().c().getFileStreamPath(kq.a(str)));
        new jv(jo.a().c().getFileStreamPath(kq.a(str)), ".yflurrydatasenderblock.", 1, new la<kq>() { // from class: com.flurry.sdk.kr.6
            @Override // com.flurry.sdk.la
            public kx<kq> a(int i) {
                return new kq.a();
            }
        }).a(new kq(bArr));
    }

    private void i(String str) {
        lp.b();
        kc.a(5, d, "Deleting Index File for " + str + " file name:" + jo.a().c().getFileStreamPath(".FlurrySenderIndex.info." + str));
        File fileStreamPath = jo.a().c().getFileStreamPath(".FlurrySenderIndex.info." + str);
        if (fileStreamPath.exists()) {
            kc.a(5, d, "Found file for " + str + ". Deleted - " + fileStreamPath.delete());
        }
    }

    private synchronized void a(String str, List<String> list, String str2) {
        lp.b();
        kc.a(5, d, "Saving Index File for " + str + " file name:" + jo.a().c().getFileStreamPath(g(str)));
        jv jvVar = new jv(jo.a().c().getFileStreamPath(g(str)), str2, 1, new la<List<ks>>() { // from class: com.flurry.sdk.kr.7
            @Override // com.flurry.sdk.la
            public kx<List<ks>> a(int i) {
                return new kw(new ks.a());
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ks(it.next()));
        }
        jvVar.a(arrayList);
    }

    private synchronized boolean j(String str) {
        File fileStreamPath;
        fileStreamPath = jo.a().c().getFileStreamPath(".FlurrySenderIndex.info." + str);
        kc.a(5, d, "isOldIndexFilePresent: for " + str + fileStreamPath.exists());
        return fileStreamPath.exists();
    }

    private synchronized List<String> k(String str) {
        ArrayList arrayList;
        DataInputStream dataInputStream;
        Throwable th;
        ArrayList arrayList2 = null;
        synchronized (this) {
            lp.b();
            kc.a(5, d, "Reading Index File for " + str + " file name:" + jo.a().c().getFileStreamPath(".FlurrySenderIndex.info." + str));
            File fileStreamPath = jo.a().c().getFileStreamPath(".FlurrySenderIndex.info." + str);
            if (fileStreamPath.exists()) {
                kc.a(5, d, "Reading Index File for " + str + " Found file.");
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    try {
                        try {
                            int unsignedShort = dataInputStream.readUnsignedShort();
                            if (unsignedShort == 0) {
                                lp.a((Closeable) dataInputStream);
                            } else {
                                arrayList = new ArrayList(unsignedShort);
                                for (int i = 0; i < unsignedShort; i++) {
                                    try {
                                        int unsignedShort2 = dataInputStream.readUnsignedShort();
                                        kc.a(4, d, "read iter " + i + " dataLength = " + unsignedShort2);
                                        byte[] bArr = new byte[unsignedShort2];
                                        dataInputStream.readFully(bArr);
                                        arrayList.add(new String(bArr));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        kc.a(6, d, "Error when loading persistent file", th);
                                        lp.a((Closeable) dataInputStream);
                                        arrayList2 = arrayList;
                                        return arrayList2;
                                    }
                                }
                                if (dataInputStream.readUnsignedShort() == 0) {
                                }
                                lp.a((Closeable) dataInputStream);
                            }
                        } catch (Throwable th3) {
                            arrayList = null;
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        lp.a((Closeable) dataInputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    dataInputStream = null;
                    lp.a((Closeable) dataInputStream);
                    throw th;
                }
            } else {
                kc.a(5, d, "Agent cache file doesn't exist.");
                arrayList = null;
            }
            arrayList2 = arrayList;
        }
        return arrayList2;
    }

    private void l(String str) {
        lp.b();
        kc.a(5, d, "Deleting  block File for " + str + " file name:" + jo.a().c().getFileStreamPath(".flurrydatasenderblock." + str));
        File fileStreamPath = jo.a().c().getFileStreamPath(".flurrydatasenderblock." + str);
        if (fileStreamPath.exists()) {
            kc.a(5, d, "Found file for " + str + ". Deleted - " + fileStreamPath.delete());
        }
    }

    private byte[] m(String str) throws Throwable {
        DataInputStream dataInputStream;
        Throwable th;
        byte[] bArr = null;
        lp.b();
        kc.a(5, d, "Reading block File for " + str + " file name:" + jo.a().c().getFileStreamPath(".flurrydatasenderblock." + str));
        File fileStreamPath = jo.a().c().getFileStreamPath(".flurrydatasenderblock." + str);
        if (fileStreamPath.exists()) {
            kc.a(5, d, "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    try {
                        int unsignedShort = dataInputStream.readUnsignedShort();
                        if (unsignedShort == 0) {
                            lp.a((Closeable) dataInputStream);
                        } else {
                            bArr = new byte[unsignedShort];
                            dataInputStream.readFully(bArr);
                            if (dataInputStream.readUnsignedShort() == 0) {
                            }
                            lp.a((Closeable) dataInputStream);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        kc.a(6, d, "Error when loading persistent file", th);
                        lp.a((Closeable) dataInputStream);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    lp.a((Closeable) dataInputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                dataInputStream = null;
                th = th4;
                lp.a((Closeable) dataInputStream);
                throw th;
            }
        } else {
            kc.a(4, d, "Agent cache file doesn't exist.");
        }
        return bArr;
    }
}
