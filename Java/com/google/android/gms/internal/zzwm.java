package com.google.android.gms.internal;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzwm {

    public static class zza {
        public final zzwn zzaGQ;
        public final List<Asset> zzaGR;

        public zza(zzwn zzwnVar, List<Asset> list) {
            this.zzaGQ = zzwnVar;
            this.zzaGR = list;
        }
    }

    private static int zza(String str, zzwn.zza.C0146zza[] c0146zzaArr) {
        int i = 14;
        for (zzwn.zza.C0146zza c0146zza : c0146zzaArr) {
            if (i != 14) {
                if (c0146zza.type != i) {
                    throw new IllegalArgumentException("The ArrayList elements should all be the same type, but ArrayList with key " + str + " contains items of type " + i + " and " + c0146zza.type);
                }
            } else if (c0146zza.type == 9 || c0146zza.type == 2 || c0146zza.type == 6) {
                i = c0146zza.type;
            } else if (c0146zza.type != 14) {
                throw new IllegalArgumentException("Unexpected TypedValue type: " + c0146zza.type + " for key " + str);
            }
        }
        return i;
    }

    static int zza(List<Asset> list, Asset asset) {
        list.add(asset);
        return list.size() - 1;
    }

    public static zza zza(DataMap dataMap) {
        zzwn zzwnVar = new zzwn();
        ArrayList arrayList = new ArrayList();
        zzwnVar.zzaGS = zza(dataMap, arrayList);
        return new zza(zzwnVar, arrayList);
    }

    private static zzwn.zza.C0146zza zza(List<Asset> list, Object obj) {
        int i;
        int i2 = 0;
        zzwn.zza.C0146zza c0146zza = new zzwn.zza.C0146zza();
        if (obj == null) {
            c0146zza.type = 14;
            return c0146zza;
        }
        c0146zza.zzaGW = new zzwn.zza.C0146zza.C0147zza();
        if (obj instanceof String) {
            c0146zza.type = 2;
            c0146zza.zzaGW.zzaGY = (String) obj;
        } else if (obj instanceof Integer) {
            c0146zza.type = 6;
            c0146zza.zzaGW.zzaHc = ((Integer) obj).intValue();
        } else if (obj instanceof Long) {
            c0146zza.type = 5;
            c0146zza.zzaGW.zzaHb = ((Long) obj).longValue();
        } else if (obj instanceof Double) {
            c0146zza.type = 3;
            c0146zza.zzaGW.zzaGZ = ((Double) obj).doubleValue();
        } else if (obj instanceof Float) {
            c0146zza.type = 4;
            c0146zza.zzaGW.zzaHa = ((Float) obj).floatValue();
        } else if (obj instanceof Boolean) {
            c0146zza.type = 8;
            c0146zza.zzaGW.zzaHe = ((Boolean) obj).booleanValue();
        } else if (obj instanceof Byte) {
            c0146zza.type = 7;
            c0146zza.zzaGW.zzaHd = ((Byte) obj).byteValue();
        } else if (obj instanceof byte[]) {
            c0146zza.type = 1;
            c0146zza.zzaGW.zzaGX = (byte[]) obj;
        } else if (obj instanceof String[]) {
            c0146zza.type = 11;
            c0146zza.zzaGW.zzaHh = (String[]) obj;
        } else if (obj instanceof long[]) {
            c0146zza.type = 12;
            c0146zza.zzaGW.zzaHi = (long[]) obj;
        } else if (obj instanceof float[]) {
            c0146zza.type = 15;
            c0146zza.zzaGW.zzaHj = (float[]) obj;
        } else if (obj instanceof Asset) {
            c0146zza.type = 13;
            c0146zza.zzaGW.zzaHk = zza(list, (Asset) obj);
        } else if (obj instanceof DataMap) {
            c0146zza.type = 9;
            DataMap dataMap = (DataMap) obj;
            Set<String> setKeySet = dataMap.keySet();
            zzwn.zza[] zzaVarArr = new zzwn.zza[setKeySet.size()];
            Iterator<String> it = setKeySet.iterator();
            while (true) {
                int i3 = i2;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                zzaVarArr[i3] = new zzwn.zza();
                zzaVarArr[i3].name = next;
                zzaVarArr[i3].zzaGU = zza(list, dataMap.get(next));
                i2 = i3 + 1;
            }
            c0146zza.zzaGW.zzaHf = zzaVarArr;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new RuntimeException("newFieldValueFromValue: unexpected value " + obj.getClass().getSimpleName());
            }
            c0146zza.type = 10;
            ArrayList arrayList = (ArrayList) obj;
            zzwn.zza.C0146zza[] c0146zzaArr = new zzwn.zza.C0146zza[arrayList.size()];
            Object obj2 = null;
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 14;
            while (i4 < size) {
                Object obj3 = arrayList.get(i4);
                zzwn.zza.C0146zza c0146zzaZza = zza(list, obj3);
                if (c0146zzaZza.type != 14 && c0146zzaZza.type != 2 && c0146zzaZza.type != 6 && c0146zzaZza.type != 9) {
                    throw new IllegalArgumentException("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a " + obj3.getClass());
                }
                if (i5 == 14 && c0146zzaZza.type != 14) {
                    i = c0146zzaZza.type;
                } else {
                    if (c0146zzaZza.type != i5) {
                        throw new IllegalArgumentException("ArrayList elements must all be of the sameclass, but this one contains a " + obj2.getClass() + " and a " + obj3.getClass());
                    }
                    obj3 = obj2;
                    i = i5;
                }
                c0146zzaArr[i4] = c0146zzaZza;
                i4++;
                i5 = i;
                obj2 = obj3;
            }
            c0146zza.zzaGW.zzaHg = c0146zzaArr;
        }
        return c0146zza;
    }

    public static DataMap zza(zza zzaVar) {
        DataMap dataMap = new DataMap();
        for (zzwn.zza zzaVar2 : zzaVar.zzaGQ.zzaGS) {
            zza(zzaVar.zzaGR, dataMap, zzaVar2.name, zzaVar2.zzaGU);
        }
        return dataMap;
    }

    private static ArrayList zza(List<Asset> list, zzwn.zza.C0146zza.C0147zza c0147zza, int i) {
        ArrayList arrayList = new ArrayList(c0147zza.zzaHg.length);
        for (zzwn.zza.C0146zza c0146zza : c0147zza.zzaHg) {
            if (c0146zza.type == 14) {
                arrayList.add(null);
            } else if (i == 9) {
                DataMap dataMap = new DataMap();
                zzwn.zza[] zzaVarArr = c0146zza.zzaGW.zzaHf;
                for (zzwn.zza zzaVar : zzaVarArr) {
                    zza(list, dataMap, zzaVar.name, zzaVar.zzaGU);
                }
                arrayList.add(dataMap);
            } else if (i == 2) {
                arrayList.add(c0146zza.zzaGW.zzaGY);
            } else {
                if (i != 6) {
                    throw new IllegalArgumentException("Unexpected typeOfArrayList: " + i);
                }
                arrayList.add(Integer.valueOf(c0146zza.zzaGW.zzaHc));
            }
        }
        return arrayList;
    }

    private static void zza(List<Asset> list, DataMap dataMap, String str, zzwn.zza.C0146zza c0146zza) {
        int i = c0146zza.type;
        if (i == 14) {
            dataMap.putString(str, null);
            return;
        }
        zzwn.zza.C0146zza.C0147zza c0147zza = c0146zza.zzaGW;
        if (i == 1) {
            dataMap.putByteArray(str, c0147zza.zzaGX);
            return;
        }
        if (i == 11) {
            dataMap.putStringArray(str, c0147zza.zzaHh);
            return;
        }
        if (i == 12) {
            dataMap.putLongArray(str, c0147zza.zzaHi);
            return;
        }
        if (i == 15) {
            dataMap.putFloatArray(str, c0147zza.zzaHj);
            return;
        }
        if (i == 2) {
            dataMap.putString(str, c0147zza.zzaGY);
            return;
        }
        if (i == 3) {
            dataMap.putDouble(str, c0147zza.zzaGZ);
            return;
        }
        if (i == 4) {
            dataMap.putFloat(str, c0147zza.zzaHa);
            return;
        }
        if (i == 5) {
            dataMap.putLong(str, c0147zza.zzaHb);
            return;
        }
        if (i == 6) {
            dataMap.putInt(str, c0147zza.zzaHc);
            return;
        }
        if (i == 7) {
            dataMap.putByte(str, (byte) c0147zza.zzaHd);
            return;
        }
        if (i == 8) {
            dataMap.putBoolean(str, c0147zza.zzaHe);
            return;
        }
        if (i == 13) {
            if (list == null) {
                throw new RuntimeException("populateBundle: unexpected type for: " + str);
            }
            dataMap.putAsset(str, list.get((int) c0147zza.zzaHk));
            return;
        }
        if (i == 9) {
            DataMap dataMap2 = new DataMap();
            for (zzwn.zza zzaVar : c0147zza.zzaHf) {
                zza(list, dataMap2, zzaVar.name, zzaVar.zzaGU);
            }
            dataMap.putDataMap(str, dataMap2);
            return;
        }
        if (i != 10) {
            throw new RuntimeException("populateBundle: unexpected type " + i);
        }
        int iZza = zza(str, c0147zza.zzaHg);
        ArrayList<Integer> arrayListZza = zza(list, c0147zza, iZza);
        if (iZza == 14) {
            dataMap.putStringArrayList(str, arrayListZza);
            return;
        }
        if (iZza == 9) {
            dataMap.putDataMapArrayList(str, arrayListZza);
        } else if (iZza == 2) {
            dataMap.putStringArrayList(str, arrayListZza);
        } else {
            if (iZza != 6) {
                throw new IllegalStateException("Unexpected typeOfArrayList: " + iZza);
            }
            dataMap.putIntegerArrayList(str, arrayListZza);
        }
    }

    private static zzwn.zza[] zza(DataMap dataMap, List<Asset> list) {
        Set<String> setKeySet = dataMap.keySet();
        zzwn.zza[] zzaVarArr = new zzwn.zza[setKeySet.size()];
        int i = 0;
        Iterator<String> it = setKeySet.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return zzaVarArr;
            }
            String next = it.next();
            Object obj = dataMap.get(next);
            zzaVarArr[i2] = new zzwn.zza();
            zzaVarArr[i2].name = next;
            zzaVarArr[i2].zzaGU = zza(list, obj);
            i = i2 + 1;
        }
    }
}
