package com.google.android.gms.tagmanager;

import android.content.Context;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class zzdf extends zzdc {
    private static Map<String, String> zzaBG;
    private static Map<String, String> zzaBH;
    private final Set<String> zzaBI;
    private final zzdb zzaBJ;
    private final DataLayer zzaxx;
    private static final String ID = com.google.android.gms.internal.zza.UNIVERSAL_ANALYTICS.toString();
    private static final String zzaBu = com.google.android.gms.internal.zzb.ACCOUNT.toString();
    private static final String zzaBv = com.google.android.gms.internal.zzb.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzaBw = com.google.android.gms.internal.zzb.ENABLE_ECOMMERCE.toString();
    private static final String zzaBx = com.google.android.gms.internal.zzb.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzaBy = com.google.android.gms.internal.zzb.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzaBz = com.google.android.gms.internal.zzb.ANALYTICS_FIELDS.toString();
    private static final String zzaBA = com.google.android.gms.internal.zzb.TRACK_TRANSACTION.toString();
    private static final String zzaBB = com.google.android.gms.internal.zzb.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzaBC = com.google.android.gms.internal.zzb.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List<String> zzaBD = Arrays.asList(ProductAction.ACTION_DETAIL, ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, ProductAction.ACTION_PURCHASE, ProductAction.ACTION_REFUND);
    private static final Pattern zzaBE = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzaBF = Pattern.compile("metric(\\d+)");

    public zzdf(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new zzdb(context));
    }

    zzdf(Context context, DataLayer dataLayer, zzdb zzdbVar) {
        super(ID, new String[0]);
        this.zzaxx = dataLayer;
        this.zzaBJ = zzdbVar;
        this.zzaBI = new HashSet();
        this.zzaBI.add("");
        this.zzaBI.add(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        this.zzaBI.add("false");
    }

    private Double zzB(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Cannot convert the object to Double: " + e.getMessage());
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        throw new RuntimeException("Cannot convert the object to Double: " + obj.toString());
    }

    private Integer zzC(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Cannot convert the object to Integer: " + e.getMessage());
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        throw new RuntimeException("Cannot convert the object to Integer: " + obj.toString());
    }

    private Promotion zzR(Map<String, String> map) {
        Promotion promotion = new Promotion();
        String str = map.get(ShareConstants.WEB_DIALOG_PARAM_ID);
        if (str != null) {
            promotion.setId(String.valueOf(str));
        }
        String str2 = map.get("name");
        if (str2 != null) {
            promotion.setName(String.valueOf(str2));
        }
        String str3 = map.get("creative");
        if (str3 != null) {
            promotion.setCreative(String.valueOf(str3));
        }
        String str4 = map.get("position");
        if (str4 != null) {
            promotion.setPosition(String.valueOf(str4));
        }
        return promotion;
    }

    private Product zzS(Map<String, Object> map) {
        Product product = new Product();
        Object obj = map.get(ShareConstants.WEB_DIALOG_PARAM_ID);
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zzC(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzB(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zzC(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzaBE.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException e) {
                    zzbf.zzac("illegal number in custom dimension value: " + str);
                }
            } else {
                Matcher matcher2 = zzaBF.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzC(map.get(str)).intValue());
                    } catch (NumberFormatException e2) {
                        zzbf.zzac("illegal number in custom metric value: " + str);
                    }
                }
            }
        }
        return product;
    }

    private Map<String, String> zzT(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzaBB);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzaBG == null) {
            HashMap map2 = new HashMap();
            map2.put("transactionId", "&ti");
            map2.put("transactionAffiliation", "&ta");
            map2.put("transactionTax", "&tt");
            map2.put("transactionShipping", "&ts");
            map2.put("transactionTotal", "&tr");
            map2.put("transactionCurrency", "&cu");
            zzaBG = map2;
        }
        return zzaBG;
    }

    private Map<String, String> zzU(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzaBC);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzaBH == null) {
            HashMap map2 = new HashMap();
            map2.put("name", "&in");
            map2.put(com.amazon.device.iap.model.Product.SKU, "&ic");
            map2.put("category", "&iv");
            map2.put("price", "&ip");
            map2.put("quantity", "&iq");
            map2.put("currency", "&cu");
            zzaBH = map2;
        }
        return zzaBH;
    }

    private void zza(Tracker tracker, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzdt = zzdt("transactionId");
        if (strZzdt == null) {
            zzbf.zzZ("Cannot find transactionId in data layer.");
            return;
        }
        LinkedList linkedList = new LinkedList();
        try {
            Map<String, String> mapZzm = zzm(map.get(zzaBz));
            mapZzm.put("&t", "transaction");
            for (Map.Entry<String, String> entry : zzT(map).entrySet()) {
                zzb(mapZzm, entry.getValue(), zzdt(entry.getKey()));
            }
            linkedList.add(mapZzm);
            List<Map<String, String>> listZzdu = zzdu("transactionProducts");
            if (listZzdu != null) {
                for (Map<String, String> map2 : listZzdu) {
                    if (map2.get("name") == null) {
                        zzbf.zzZ("Unable to send transaction item hit due to missing 'name' field.");
                        return;
                    }
                    Map<String, String> mapZzm2 = zzm(map.get(zzaBz));
                    mapZzm2.put("&t", "item");
                    mapZzm2.put("&ti", strZzdt);
                    for (Map.Entry<String, String> entry2 : zzU(map).entrySet()) {
                        zzb(mapZzm2, entry2.getValue(), map2.get(entry2.getKey()));
                    }
                    linkedList.add(mapZzm2);
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                tracker.send((Map) it.next());
            }
        } catch (IllegalArgumentException e) {
            zzbf.zzb("Unable to send transaction", e);
        }
    }

    private void zzb(Tracker tracker, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        Map map2;
        boolean z;
        HitBuilders.HitBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
        Map<String, String> mapZzm = zzm(map.get(zzaBz));
        screenViewBuilder.setAll(mapZzm);
        if (zzf(map, zzaBx)) {
            Object obj = this.zzaxx.get("ecommerce");
            map2 = obj instanceof Map ? (Map) obj : null;
        } else {
            Object objZzl = zzde.zzl(map.get(zzaBy));
            map2 = objZzl instanceof Map ? (Map) objZzl : null;
        }
        if (map2 != null) {
            String str = mapZzm.get("&cu");
            if (str == null) {
                str = (String) map2.get("currencyCode");
            }
            if (str != null) {
                screenViewBuilder.set("&cu", str);
            }
            Object obj2 = map2.get("impressions");
            if (obj2 instanceof List) {
                for (Map<String, Object> map3 : (List) obj2) {
                    try {
                        screenViewBuilder.addImpression(zzS(map3), (String) map3.get("list"));
                    } catch (RuntimeException e) {
                        zzbf.zzZ("Failed to extract a product from DataLayer. " + e.getMessage());
                    }
                }
            }
            List list = map2.containsKey("promoClick") ? (List) ((Map) map2.get("promoClick")).get("promotions") : map2.containsKey("promoView") ? (List) ((Map) map2.get("promoView")).get("promotions") : null;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        screenViewBuilder.addPromotion(zzR((Map) it.next()));
                    } catch (RuntimeException e2) {
                        zzbf.zzZ("Failed to extract a promotion from DataLayer. " + e2.getMessage());
                    }
                }
                if (map2.containsKey("promoClick")) {
                    screenViewBuilder.set("&promoa", "click");
                    z = false;
                } else {
                    screenViewBuilder.set("&promoa", Promotion.ACTION_VIEW);
                    z = true;
                }
            } else {
                z = true;
            }
            if (z) {
                for (String str2 : zzaBD) {
                    if (map2.containsKey(str2)) {
                        Map map4 = (Map) map2.get(str2);
                        List list2 = (List) map4.get("products");
                        if (list2 != null) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    screenViewBuilder.addProduct(zzS((Map) it2.next()));
                                } catch (RuntimeException e3) {
                                    zzbf.zzZ("Failed to extract a product from DataLayer. " + e3.getMessage());
                                }
                            }
                        }
                        try {
                            screenViewBuilder.setProductAction(map4.containsKey("actionField") ? zzd(str2, (Map) map4.get("actionField")) : new ProductAction(str2));
                            break;
                        } catch (RuntimeException e4) {
                            zzbf.zzZ("Failed to extract a product action from DataLayer. " + e4.getMessage());
                            break;
                        }
                    }
                }
            }
        }
        tracker.send(screenViewBuilder.build());
    }

    private void zzb(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private Map<String, String> zzc(com.google.android.gms.internal.zzd.zza zzaVar) {
        Object objZzl = zzde.zzl(zzaVar);
        if (!(objZzl instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objZzl).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private ProductAction zzd(String str, Map<String, Object> map) {
        ProductAction productAction = new ProductAction(str);
        Object obj = map.get(ShareConstants.WEB_DIALOG_PARAM_ID);
        if (obj != null) {
            productAction.setTransactionId(String.valueOf(obj));
        }
        Object obj2 = map.get("affiliation");
        if (obj2 != null) {
            productAction.setTransactionAffiliation(String.valueOf(obj2));
        }
        Object obj3 = map.get("coupon");
        if (obj3 != null) {
            productAction.setTransactionCouponCode(String.valueOf(obj3));
        }
        Object obj4 = map.get("list");
        if (obj4 != null) {
            productAction.setProductActionList(String.valueOf(obj4));
        }
        Object obj5 = map.get("option");
        if (obj5 != null) {
            productAction.setCheckoutOptions(String.valueOf(obj5));
        }
        Object obj6 = map.get("revenue");
        if (obj6 != null) {
            productAction.setTransactionRevenue(zzB(obj6).doubleValue());
        }
        Object obj7 = map.get("tax");
        if (obj7 != null) {
            productAction.setTransactionTax(zzB(obj7).doubleValue());
        }
        Object obj8 = map.get("shipping");
        if (obj8 != null) {
            productAction.setTransactionShipping(zzB(obj8).doubleValue());
        }
        Object obj9 = map.get("step");
        if (obj9 != null) {
            productAction.setCheckoutStep(zzC(obj9).intValue());
        }
        return productAction;
    }

    private String zzdt(String str) {
        Object obj = this.zzaxx.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private List<Map<String, String>> zzdu(String str) {
        Object obj = this.zzaxx.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            throw new IllegalArgumentException("transactionProducts should be of type List.");
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof Map)) {
                throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
            }
        }
        return (List) obj;
    }

    private boolean zzf(Map<String, com.google.android.gms.internal.zzd.zza> map, String str) {
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(str);
        if (zzaVar == null) {
            return false;
        }
        return zzde.zzk(zzaVar).booleanValue();
    }

    private Map<String, String> zzm(com.google.android.gms.internal.zzd.zza zzaVar) {
        Map<String, String> mapZzc;
        if (zzaVar != null && (mapZzc = zzc(zzaVar)) != null) {
            String str = mapZzc.get("&aip");
            if (str != null && this.zzaBI.contains(str.toLowerCase())) {
                mapZzc.remove("&aip");
            }
            return mapZzc;
        }
        return new HashMap();
    }

    @Override // com.google.android.gms.tagmanager.zzdc, com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ com.google.android.gms.internal.zzd.zza zzH(Map map) {
        return super.zzH(map);
    }

    @Override // com.google.android.gms.tagmanager.zzdc
    public void zzJ(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        Tracker trackerZzdl = this.zzaBJ.zzdl("_GTM_DEFAULT_TRACKER_");
        trackerZzdl.enableAdvertisingIdCollection(zzf(map, "collect_adid"));
        if (zzf(map, zzaBw)) {
            zzb(trackerZzdl, map);
            return;
        }
        if (zzf(map, zzaBv)) {
            trackerZzdl.send(zzm(map.get(zzaBz)));
        } else if (zzf(map, zzaBA)) {
            zza(trackerZzdl, map);
        } else {
            zzbf.zzac("Ignoring unknown tag.");
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdc, com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ boolean zzsD() {
        return super.zzsD();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ String zzth() {
        return super.zzth();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ Set zzti() {
        return super.zzti();
    }
}
