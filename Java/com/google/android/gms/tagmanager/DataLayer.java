package com.google.android.gms.tagmanager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class DataLayer {
    public static final String EVENT_KEY = "event";
    public static final Object OBJECT_NOT_PRESENT = new Object();
    static final String[] zzayd = "gtm.lifetime".toString().split("\\.");
    private static final Pattern zzaye = Pattern.compile("(\\d+)\\s*([smhd]?)");
    private final ConcurrentHashMap<zzb, Integer> zzayf;
    private final Map<String, Object> zzayg;
    private final ReentrantLock zzayh;
    private final LinkedList<Map<String, Object>> zzayi;
    private final zzc zzayj;
    private final CountDownLatch zzayk;

    static final class zza {
        public final String zzqd;
        public final Object zzzt;

        zza(String str, Object obj) {
            this.zzqd = str;
            this.zzzt = obj;
        }

        public boolean equals(Object o) {
            if (!(o instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) o;
            return this.zzqd.equals(zzaVar.zzqd) && this.zzzt.equals(zzaVar.zzzt);
        }

        public int hashCode() {
            return Arrays.hashCode(new Integer[]{Integer.valueOf(this.zzqd.hashCode()), Integer.valueOf(this.zzzt.hashCode())});
        }

        public String toString() {
            return "Key: " + this.zzqd + " value: " + this.zzzt.toString();
        }
    }

    interface zzb {
        void zzI(Map<String, Object> map);
    }

    interface zzc {

        public interface zza {
            void zzq(List<zza> list);
        }

        void zza(zza zzaVar);

        void zza(List<zza> list, long j);

        void zzcW(String str);
    }

    DataLayer() {
        this(new zzc() { // from class: com.google.android.gms.tagmanager.DataLayer.1
            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zza(zzc.zza zzaVar) {
                zzaVar.zzq(new ArrayList());
            }

            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zza(List<zza> list, long j) {
            }

            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zzcW(String str) {
            }
        });
    }

    DataLayer(zzc persistentStore) {
        this.zzayj = persistentStore;
        this.zzayf = new ConcurrentHashMap<>();
        this.zzayg = new HashMap();
        this.zzayh = new ReentrantLock();
        this.zzayi = new LinkedList<>();
        this.zzayk = new CountDownLatch(1);
        zzsU();
    }

    public static List<Object> listOf(Object... objects) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objects) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static Map<String, Object> mapOf(Object... objects) {
        if (objects.length % 2 != 0) {
            throw new IllegalArgumentException("expected even number of key-value pairs");
        }
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= objects.length) {
                return map;
            }
            if (!(objects[i2] instanceof String)) {
                throw new IllegalArgumentException("key is not a string: " + objects[i2]);
            }
            map.put((String) objects[i2], objects[i2 + 1]);
            i = i2 + 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzK(Map<String, Object> map) {
        this.zzayh.lock();
        try {
            this.zzayi.offer(map);
            if (this.zzayh.getHoldCount() == 1) {
                zzsV();
            }
            zzL(map);
        } finally {
            this.zzayh.unlock();
        }
    }

    private void zzL(Map<String, Object> map) {
        Long lZzM = zzM(map);
        if (lZzM == null) {
            return;
        }
        List<zza> listZzO = zzO(map);
        listZzO.remove("gtm.lifetime");
        this.zzayj.zza(listZzO, lZzM.longValue());
    }

    private Long zzM(Map<String, Object> map) {
        Object objZzN = zzN(map);
        if (objZzN == null) {
            return null;
        }
        return zzcV(objZzN.toString());
    }

    private Object zzN(Map<String, Object> map) {
        String[] strArr = zzayd;
        int length = strArr.length;
        int i = 0;
        Object obj = map;
        while (i < length) {
            String str = strArr[i];
            if (!(obj instanceof Map)) {
                return null;
            }
            i++;
            obj = ((Map) obj).get(str);
        }
        return obj;
    }

    private List<zza> zzO(Map<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        zza(map, "", arrayList);
        return arrayList;
    }

    private void zzP(Map<String, Object> map) {
        synchronized (this.zzayg) {
            for (String str : map.keySet()) {
                zza(zzc(str, map.get(str)), this.zzayg);
            }
        }
        zzQ(map);
    }

    private void zzQ(Map<String, Object> map) {
        Iterator<zzb> it = this.zzayf.keySet().iterator();
        while (it.hasNext()) {
            it.next().zzI(map);
        }
    }

    private void zza(Map<String, Object> map, String str, Collection<zza> collection) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String str2 = str + (str.length() == 0 ? "" : ".") + entry.getKey();
            if (entry.getValue() instanceof Map) {
                zza((Map) entry.getValue(), str2, collection);
            } else if (!str2.equals("gtm.lifetime")) {
                collection.add(new zza(str2, entry.getValue()));
            }
        }
    }

    static Long zzcV(String str) {
        long j;
        Matcher matcher = zzaye.matcher(str);
        if (!matcher.matches()) {
            zzbf.zzaa("unknown _lifetime: " + str);
            return null;
        }
        try {
            j = Long.parseLong(matcher.group(1));
        } catch (NumberFormatException e) {
            zzbf.zzac("illegal number in _lifetime value: " + str);
            j = 0;
        }
        if (j <= 0) {
            zzbf.zzaa("non-positive _lifetime: " + str);
            return null;
        }
        String strGroup = matcher.group(2);
        if (strGroup.length() == 0) {
            return Long.valueOf(j);
        }
        switch (strGroup.charAt(0)) {
            case 'd':
                return Long.valueOf(j * 1000 * 60 * 60 * 24);
            case 'h':
                return Long.valueOf(j * 1000 * 60 * 60);
            case 'm':
                return Long.valueOf(j * 1000 * 60);
            case 's':
                return Long.valueOf(j * 1000);
            default:
                zzbf.zzac("unknown units in _lifetime: " + str);
                return null;
        }
    }

    private void zzsU() {
        this.zzayj.zza(new zzc.zza() { // from class: com.google.android.gms.tagmanager.DataLayer.2
            @Override // com.google.android.gms.tagmanager.DataLayer.zzc.zza
            public void zzq(List<zza> list) {
                for (zza zzaVar : list) {
                    DataLayer.this.zzK(DataLayer.this.zzc(zzaVar.zzqd, zzaVar.zzzt));
                }
                DataLayer.this.zzayk.countDown();
            }
        });
    }

    private void zzsV() {
        int i = 0;
        do {
            int i2 = i;
            Map<String, Object> mapPoll = this.zzayi.poll();
            if (mapPoll == null) {
                return;
            }
            zzP(mapPoll);
            i = i2 + 1;
        } while (i <= 500);
        this.zzayi.clear();
        throw new RuntimeException("Seems like an infinite loop of pushing to the data layer");
    }

    public Object get(String key) {
        synchronized (this.zzayg) {
            Map<String, Object> map = this.zzayg;
            String[] strArrSplit = key.split("\\.");
            int length = strArrSplit.length;
            Object obj = map;
            int i = 0;
            while (i < length) {
                String str = strArrSplit[i];
                if (!(obj instanceof Map)) {
                    return null;
                }
                Object obj2 = ((Map) obj).get(str);
                if (obj2 == null) {
                    return null;
                }
                i++;
                obj = obj2;
            }
            return obj;
        }
    }

    public void push(String key, Object value) {
        push(zzc(key, value));
    }

    public void push(Map<String, Object> update) {
        try {
            this.zzayk.await();
        } catch (InterruptedException e) {
            zzbf.zzac("DataLayer.push: unexpected InterruptedException");
        }
        zzK(update);
    }

    public void pushEvent(String eventName, Map<String, Object> update) {
        HashMap map = new HashMap(update);
        map.put("event", eventName);
        push(map);
    }

    public String toString() {
        String string;
        synchronized (this.zzayg) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : this.zzayg.entrySet()) {
                sb.append(String.format("{\n\tKey: %s\n\tValue: %s\n}\n", entry.getKey(), entry.getValue()));
            }
            string = sb.toString();
        }
        return string;
    }

    void zza(zzb zzbVar) {
        this.zzayf.put(zzbVar, 0);
    }

    void zza(Map<String, Object> map, Map<String, Object> map2) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                if (!(map2.get(str) instanceof List)) {
                    map2.put(str, new ArrayList());
                }
                zzb((List) obj, (List) map2.get(str));
            } else if (obj instanceof Map) {
                if (!(map2.get(str) instanceof Map)) {
                    map2.put(str, new HashMap());
                }
                zza((Map<String, Object>) obj, (Map<String, Object>) map2.get(str));
            } else {
                map2.put(str, obj);
            }
        }
    }

    void zzb(List<Object> list, List<Object> list2) {
        while (list2.size() < list.size()) {
            list2.add(null);
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return;
            }
            Object obj = list.get(i2);
            if (obj instanceof List) {
                if (!(list2.get(i2) instanceof List)) {
                    list2.set(i2, new ArrayList());
                }
                zzb((List) obj, (List) list2.get(i2));
            } else if (obj instanceof Map) {
                if (!(list2.get(i2) instanceof Map)) {
                    list2.set(i2, new HashMap());
                }
                zza((Map<String, Object>) obj, (Map<String, Object>) list2.get(i2));
            } else if (obj != OBJECT_NOT_PRESENT) {
                list2.set(i2, obj);
            }
            i = i2 + 1;
        }
    }

    Map<String, Object> zzc(String str, Object obj) {
        HashMap map = new HashMap();
        String[] strArrSplit = str.toString().split("\\.");
        int i = 0;
        HashMap map2 = map;
        while (i < strArrSplit.length - 1) {
            HashMap map3 = new HashMap();
            map2.put(strArrSplit[i], map3);
            i++;
            map2 = map3;
        }
        map2.put(strArrSplit[strArrSplit.length - 1], obj);
        return map;
    }

    void zzcU(String str) {
        push(str, null);
        this.zzayj.zzcW(str);
    }
}
