package com.amazon.device.iap.internal.b.c;

import android.os.RemoteException;
import com.amazon.android.framework.exception.KiwiException;
import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.model.PriceBuilder;
import com.amazon.device.iap.internal.model.ProductBuilder;
import com.amazon.device.iap.internal.model.ProductDataResponseBuilder;
import com.amazon.device.iap.model.Price;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductDataResponse;
import com.amazon.device.iap.model.ProductType;
import com.amazon.venezia.command.SuccessResult;
import com.native.hybrid.BuildConfig;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GetItemDataCommandV1.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    private static final String b = b.class.getSimpleName();

    public b(e eVar, Set<String> set) {
        super(eVar, BuildConfig.VERSION_NAME, set);
    }

    @Override // com.amazon.device.iap.internal.b.i
    protected boolean a(SuccessResult successResult) throws RemoteException, KiwiException {
        Map data = successResult.getData();
        com.amazon.device.iap.internal.util.e.a(b, "data: " + data);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap map = new HashMap();
        for (String str : this.f172a) {
            if (!data.containsKey(str)) {
                linkedHashSet.add(str);
            } else {
                try {
                    map.put(str, a(str, data));
                } catch (IllegalArgumentException e) {
                    linkedHashSet.add(str);
                    com.amazon.device.iap.internal.util.e.b(b, "Error parsing JSON for SKU " + str + ": " + e.getMessage());
                }
            }
        }
        e eVarB = b();
        eVarB.d().a(new ProductDataResponseBuilder().setRequestId(eVarB.c()).setRequestStatus(ProductDataResponse.RequestStatus.SUCCESSFUL).setUnavailableSkus(linkedHashSet).setProductData(map).build());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.amazon.device.iap.model.Product] */
    private Product a(String str, Map map) throws IllegalArgumentException {
        Price priceBuild;
        String strBuild = (String) map.get(str);
        try {
            JSONObject jSONObject = new JSONObject((String) strBuild);
            ProductType productTypeValueOf = ProductType.valueOf(jSONObject.getString("itemType").toUpperCase());
            String string = jSONObject.getString("description");
            String strOptString = jSONObject.optString("price");
            Locale locale = Locale.US;
            try {
                priceBuild = new PriceBuilder().setCurrency(Currency.getInstance(locale)).setValue(new BigDecimal(NumberFormat.getCurrencyInstance(locale).parse(strOptString).toString())).build();
            } catch (ParseException e) {
                com.amazon.device.iap.internal.util.e.b(b, "Error parsing price string " + strOptString + " to a Number: " + e.getMessage());
                priceBuild = null;
            }
            strBuild = new ProductBuilder().setSku(str).setProductType(productTypeValueOf).setDescription(string).setPrice(priceBuild).setSmallIconUrl(jSONObject.getString("iconUrl")).setTitle(jSONObject.getString("title")).build();
            return strBuild;
        } catch (JSONException e2) {
            throw new IllegalArgumentException("error in parsing json string" + strBuild);
        }
    }
}
