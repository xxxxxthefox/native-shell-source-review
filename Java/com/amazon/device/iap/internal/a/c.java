package com.amazon.device.iap.internal.a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.PurchasingService;
import com.amazon.device.iap.internal.model.PriceBuilder;
import com.amazon.device.iap.internal.model.ProductBuilder;
import com.amazon.device.iap.internal.model.ProductDataResponseBuilder;
import com.amazon.device.iap.internal.model.PurchaseResponseBuilder;
import com.amazon.device.iap.internal.model.PurchaseUpdatesResponseBuilder;
import com.amazon.device.iap.internal.model.ReceiptBuilder;
import com.amazon.device.iap.internal.model.UserDataBuilder;
import com.amazon.device.iap.internal.model.UserDataResponseBuilder;
import com.amazon.device.iap.internal.util.e;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.Price;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductDataResponse;
import com.amazon.device.iap.model.ProductType;
import com.amazon.device.iap.model.PurchaseResponse;
import com.amazon.device.iap.model.PurchaseUpdatesResponse;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.RequestId;
import com.amazon.device.iap.model.UserData;
import com.amazon.device.iap.model.UserDataResponse;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.drive.DriveFile;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SandboxRequestHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.amazon.device.iap.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f162a = c.class.getSimpleName();

    @Override // com.amazon.device.iap.internal.c
    public void a(RequestId requestId) {
        e.a(f162a, "sendGetUserDataRequest");
        a(requestId.toString());
    }

    private void a(String str) {
        try {
            Context contextB = com.amazon.device.iap.internal.d.d().b();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", str);
            jSONObject.put("packageName", contextB.getPackageName());
            jSONObject.put("sdkVersion", PurchasingService.SDK_VERSION);
            bundle.putString("userInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.appUserId");
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtras(bundle);
            contextB.startService(intent);
        } catch (JSONException e) {
            e.b(f162a, "Error in sendGetUserDataRequest.");
        }
    }

    @Override // com.amazon.device.iap.internal.c
    public void a(RequestId requestId, String str) {
        e.a(f162a, "sendPurchaseRequest");
        try {
            Context contextB = com.amazon.device.iap.internal.d.d().b();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Product.SKU, str);
            jSONObject.put("requestId", requestId.toString());
            jSONObject.put("packageName", contextB.getPackageName());
            jSONObject.put("sdkVersion", PurchasingService.SDK_VERSION);
            bundle.putString("purchaseInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.purchase");
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtras(bundle);
            contextB.startService(intent);
        } catch (JSONException e) {
            e.b(f162a, "Error in sendPurchaseRequest.");
        }
    }

    @Override // com.amazon.device.iap.internal.c
    public void a(RequestId requestId, Set<String> set) {
        e.a(f162a, "sendItemDataRequest");
        try {
            Context contextB = com.amazon.device.iap.internal.d.d().b();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray((Collection) set);
            jSONObject.put("requestId", requestId.toString());
            jSONObject.put("packageName", contextB.getPackageName());
            jSONObject.put("skus", jSONArray);
            jSONObject.put("sdkVersion", PurchasingService.SDK_VERSION);
            bundle.putString("itemDataInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.itemData");
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtras(bundle);
            contextB.startService(intent);
        } catch (JSONException e) {
            e.b(f162a, "Error in sendItemDataRequest.");
        }
    }

    @Override // com.amazon.device.iap.internal.c
    public void a(RequestId requestId, boolean z) {
        String str = "GET_USER_ID_FOR_PURCHASE_UPDATES_PREFIX:" + (z ? 1 : 0) + ":" + new RequestId().toString();
        e.a(f162a, "sendPurchaseUpdatesRequest/sendGetUserData first:" + str);
        a(str);
    }

    @Override // com.amazon.device.iap.internal.c
    public void a(RequestId requestId, String str, FulfillmentResult fulfillmentResult) {
        e.a(f162a, "sendNotifyPurchaseFulfilled");
        try {
            Context contextB = com.amazon.device.iap.internal.d.d().b();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", requestId.toString());
            jSONObject.put("packageName", contextB.getPackageName());
            jSONObject.put("receiptId", str);
            jSONObject.put("fulfillmentResult", fulfillmentResult);
            jSONObject.put("sdkVersion", PurchasingService.SDK_VERSION);
            bundle.putString("purchaseFulfilledInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.purchaseFulfilled");
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtras(bundle);
            contextB.startService(intent);
        } catch (JSONException e) {
            e.b(f162a, "Error in sendNotifyPurchaseFulfilled.");
        }
    }

    @Override // com.amazon.device.iap.internal.c
    public void a(Context context, Intent intent) {
        e.a(f162a, "handleResponse");
        try {
            String string = intent.getExtras().getString("responseType");
            if (string.equalsIgnoreCase("com.amazon.testclient.iap.purchase")) {
                g(intent);
            } else if (string.equalsIgnoreCase("com.amazon.testclient.iap.appUserId")) {
                e(intent);
            } else if (string.equalsIgnoreCase("com.amazon.testclient.iap.itemData")) {
                c(intent);
            } else if (string.equalsIgnoreCase("com.amazon.testclient.iap.purchaseUpdates")) {
                a(intent);
            }
        } catch (Exception e) {
            Log.e(f162a, "Error handling response.", e);
        }
    }

    protected void a(final Object obj) {
        com.amazon.device.iap.internal.util.d.a(obj, "response");
        Context contextB = com.amazon.device.iap.internal.d.d().b();
        final PurchasingListener purchasingListenerA = com.amazon.device.iap.internal.d.d().a();
        if (contextB == null || purchasingListenerA == null) {
            e.a(f162a, "PurchasingListener is not set. Dropping response: " + obj);
        } else {
            new Handler(contextB.getMainLooper()).post(new Runnable() { // from class: com.amazon.device.iap.internal.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (obj instanceof ProductDataResponse) {
                            purchasingListenerA.onProductDataResponse((ProductDataResponse) obj);
                        } else if (obj instanceof UserDataResponse) {
                            purchasingListenerA.onUserDataResponse((UserDataResponse) obj);
                        } else if (obj instanceof PurchaseUpdatesResponse) {
                            purchasingListenerA.onPurchaseUpdatesResponse((PurchaseUpdatesResponse) obj);
                        } else if (!(obj instanceof PurchaseResponse)) {
                            e.b(c.f162a, "Unknown response type:" + obj.getClass().getName());
                        } else {
                            purchasingListenerA.onPurchaseResponse((PurchaseResponse) obj);
                        }
                    } catch (Exception e) {
                        e.b(c.f162a, "Error in sendResponse: " + e);
                    }
                }
            });
        }
    }

    private void a(Intent intent) throws JSONException {
        PurchaseUpdatesResponse purchaseUpdatesResponseB = b(intent);
        if (purchaseUpdatesResponseB.getRequestStatus() == PurchaseUpdatesResponse.RequestStatus.SUCCESSFUL) {
            String strOptString = new JSONObject(intent.getStringExtra("purchaseUpdatesOutput")).optString("offset");
            Log.i(f162a, "Offset for PurchaseUpdatesResponse:" + strOptString);
            com.amazon.device.iap.internal.util.b.a(purchaseUpdatesResponseB.getUserData().getUserId(), strOptString);
        }
        a(purchaseUpdatesResponseB);
    }

    private PurchaseUpdatesResponse b(Intent intent) {
        Exception exc;
        UserData userData;
        RequestId requestId;
        ArrayList arrayList;
        PurchaseUpdatesResponse.RequestStatus requestStatus;
        boolean z;
        PurchaseUpdatesResponse.RequestStatus requestStatusValueOf = PurchaseUpdatesResponse.RequestStatus.FAILED;
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("purchaseUpdatesOutput"));
            RequestId requestIdFromString = RequestId.fromString(jSONObject.optString("requestId"));
            try {
                requestStatusValueOf = PurchaseUpdatesResponse.RequestStatus.valueOf(jSONObject.optString("status"));
                boolean zOptBoolean = jSONObject.optBoolean("isMore");
                try {
                    UserData userDataBuild = new UserDataBuilder().setUserId(jSONObject.optString("userId")).setMarketplace(jSONObject.optString("marketplace")).build();
                    try {
                        if (requestStatusValueOf == PurchaseUpdatesResponse.RequestStatus.SUCCESSFUL) {
                            arrayList = new ArrayList();
                            try {
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("receipts");
                                if (jSONArrayOptJSONArray != null) {
                                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                        try {
                                            arrayList.add(a(jSONObjectOptJSONObject));
                                        } catch (Exception e) {
                                            Log.e(f162a, "Failed to parse receipt from json:" + jSONObjectOptJSONObject);
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                requestStatus = requestStatusValueOf;
                                z = zOptBoolean;
                                userData = userDataBuild;
                                requestId = requestIdFromString;
                                exc = e2;
                                Log.e(f162a, "Error parsing purchase updates output", exc);
                                return new PurchaseUpdatesResponseBuilder().setRequestId(requestId).setRequestStatus(requestStatus).setUserData(userData).setReceipts(arrayList).setHasMore(z).build();
                            }
                        } else {
                            arrayList = null;
                        }
                        requestStatus = requestStatusValueOf;
                        z = zOptBoolean;
                        userData = userDataBuild;
                        requestId = requestIdFromString;
                    } catch (Exception e3) {
                        arrayList = null;
                        requestStatus = requestStatusValueOf;
                        z = zOptBoolean;
                        userData = userDataBuild;
                        requestId = requestIdFromString;
                        exc = e3;
                    }
                } catch (Exception e4) {
                    requestId = requestIdFromString;
                    exc = e4;
                    arrayList = null;
                    userData = null;
                    requestStatus = requestStatusValueOf;
                    z = zOptBoolean;
                }
            } catch (Exception e5) {
                userData = null;
                requestId = requestIdFromString;
                exc = e5;
                arrayList = null;
                requestStatus = requestStatusValueOf;
                z = false;
            }
        } catch (Exception e6) {
            exc = e6;
            userData = null;
            requestId = null;
            arrayList = null;
            requestStatus = requestStatusValueOf;
            z = false;
        }
        return new PurchaseUpdatesResponseBuilder().setRequestId(requestId).setRequestStatus(requestStatus).setUserData(userData).setReceipts(arrayList).setHasMore(z).build();
    }

    private void c(Intent intent) {
        a(d(intent));
    }

    private ProductDataResponse d(Intent intent) {
        Exception exc;
        LinkedHashSet linkedHashSet;
        ProductDataResponse.RequestStatus requestStatus;
        RequestId requestId;
        LinkedHashSet linkedHashSet2;
        HashMap map = null;
        ProductDataResponse.RequestStatus requestStatusValueOf = ProductDataResponse.RequestStatus.FAILED;
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("itemDataOutput"));
            RequestId requestIdFromString = RequestId.fromString(jSONObject.optString("requestId"));
            try {
                requestStatusValueOf = ProductDataResponse.RequestStatus.valueOf(jSONObject.optString("status"));
                if (requestStatusValueOf != ProductDataResponse.RequestStatus.FAILED) {
                    linkedHashSet = new LinkedHashSet();
                    try {
                        HashMap map2 = new HashMap();
                        try {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unavailableSkus");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    linkedHashSet.add(jSONArrayOptJSONArray.getString(i));
                                }
                            }
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("items");
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map2.put(next, a(next, jSONObjectOptJSONObject.optJSONObject(next)));
                                }
                            }
                            map = map2;
                            linkedHashSet2 = linkedHashSet;
                        } catch (Exception e) {
                            map = map2;
                            requestStatus = requestStatusValueOf;
                            requestId = requestIdFromString;
                            exc = e;
                            Log.e(f162a, "Error parsing item data output", exc);
                        }
                    } catch (Exception e2) {
                        requestStatus = requestStatusValueOf;
                        requestId = requestIdFromString;
                        exc = e2;
                    }
                } else {
                    linkedHashSet2 = null;
                }
                linkedHashSet = linkedHashSet2;
                requestStatus = requestStatusValueOf;
                requestId = requestIdFromString;
            } catch (Exception e3) {
                linkedHashSet = null;
                ProductDataResponse.RequestStatus requestStatus2 = requestStatusValueOf;
                requestId = requestIdFromString;
                exc = e3;
                requestStatus = requestStatus2;
            }
        } catch (Exception e4) {
            exc = e4;
            linkedHashSet = null;
            requestStatus = requestStatusValueOf;
            requestId = null;
        }
        return new ProductDataResponseBuilder().setRequestId(requestId).setRequestStatus(requestStatus).setProductData(map).setUnavailableSkus(linkedHashSet).build();
    }

    private Product a(String str, JSONObject jSONObject) throws JSONException {
        ProductType productTypeValueOf = ProductType.valueOf(jSONObject.optString("itemType"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("priceJson");
        Currency currency = Currency.getInstance(jSONObject2.optString("currency"));
        Price priceBuild = new PriceBuilder().setCurrency(currency).setValue(new BigDecimal(jSONObject2.optString("value"))).build();
        String strOptString = jSONObject.optString("title");
        String strOptString2 = jSONObject.optString("description");
        return new ProductBuilder().setSku(str).setProductType(productTypeValueOf).setDescription(strOptString2).setPrice(priceBuild).setSmallIconUrl(jSONObject.optString("smallIconUrl")).setTitle(strOptString).build();
    }

    private void e(Intent intent) {
        UserDataResponse userDataResponseF = f(intent);
        if (userDataResponseF.getRequestId() != null && userDataResponseF.getRequestId().toString().startsWith("GET_USER_ID_FOR_PURCHASE_UPDATES_PREFIX")) {
            if (userDataResponseF.getUserData() == null || com.amazon.device.iap.internal.util.d.a(userDataResponseF.getUserData().getUserId())) {
                Log.e(f162a, "No Userid found in userDataResponse" + userDataResponseF);
                a(new PurchaseUpdatesResponseBuilder().setRequestId(userDataResponseF.getRequestId()).setRequestStatus(PurchaseUpdatesResponse.RequestStatus.FAILED).setUserData(userDataResponseF.getUserData()).setReceipts(new ArrayList()).setHasMore(false).build());
                return;
            } else {
                Log.i(f162a, "sendGetPurchaseUpdates with user id" + userDataResponseF.getUserData().getUserId());
                a(userDataResponseF.getRequestId().toString(), userDataResponseF.getUserData().getUserId());
                return;
            }
        }
        a(userDataResponseF);
    }

    private void a(String str, String str2) {
        try {
            Context contextB = com.amazon.device.iap.internal.d.d().b();
            boolean zEquals = AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(str.substring("GET_USER_ID_FOR_PURCHASE_UPDATES_PREFIX".length() + 1, "GET_USER_ID_FOR_PURCHASE_UPDATES_PREFIX".length() + 2));
            String strA = com.amazon.device.iap.internal.util.b.a(str2);
            Log.i(f162a, "send PurchaseUpdates with user id:" + str2 + ";reset flag:" + zEquals + ", local cursor:" + strA + ", parsed from old requestId:" + str);
            RequestId requestId = new RequestId();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", requestId.toString());
            if (zEquals) {
                strA = null;
            }
            jSONObject.put("offset", strA);
            jSONObject.put("sdkVersion", PurchasingService.SDK_VERSION);
            jSONObject.put("packageName", contextB.getPackageName());
            bundle.putString("purchaseUpdatesInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.purchaseUpdates");
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtras(bundle);
            contextB.startService(intent);
        } catch (JSONException e) {
            e.b(f162a, "Error in sendPurchaseUpdatesRequest.");
        }
    }

    private UserDataResponse f(Intent intent) {
        RequestId requestIdFromString;
        Exception e;
        UserDataResponse.RequestStatus requestStatusValueOf;
        UserData userData;
        UserDataResponse.RequestStatus requestStatus;
        UserData userDataBuild = null;
        UserDataResponse.RequestStatus requestStatus2 = UserDataResponse.RequestStatus.FAILED;
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("userOutput"));
            requestIdFromString = RequestId.fromString(jSONObject.optString("requestId"));
            try {
                requestStatusValueOf = UserDataResponse.RequestStatus.valueOf(jSONObject.optString("status"));
                try {
                    if (requestStatusValueOf == UserDataResponse.RequestStatus.SUCCESSFUL) {
                        userDataBuild = new UserDataBuilder().setUserId(jSONObject.optString("userId")).setMarketplace(jSONObject.optString("marketplace")).build();
                    }
                    userData = userDataBuild;
                    requestStatus = requestStatusValueOf;
                } catch (Exception e2) {
                    e = e2;
                    Log.e(f162a, "Error parsing userid output", e);
                    UserDataResponse.RequestStatus requestStatus3 = requestStatusValueOf;
                    userData = null;
                    requestStatus = requestStatus3;
                }
            } catch (Exception e3) {
                requestStatusValueOf = requestStatus2;
                e = e3;
            }
        } catch (Exception e4) {
            requestIdFromString = null;
            e = e4;
            requestStatusValueOf = requestStatus2;
        }
        return new UserDataResponseBuilder().setRequestId(requestIdFromString).setRequestStatus(requestStatus).setUserData(userData).build();
    }

    private void g(Intent intent) {
        a(h(intent));
    }

    private PurchaseResponse h(Intent intent) {
        UserData userDataBuild;
        RequestId requestIdFromString;
        PurchaseResponse.RequestStatus requestStatusSafeValueOf;
        Exception e;
        Receipt receiptA = null;
        PurchaseResponse.RequestStatus requestStatus = PurchaseResponse.RequestStatus.FAILED;
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("purchaseOutput"));
            requestIdFromString = RequestId.fromString(jSONObject.optString("requestId"));
            try {
                userDataBuild = new UserDataBuilder().setUserId(jSONObject.optString("userId")).setMarketplace(jSONObject.optString("marketplace")).build();
                try {
                    requestStatusSafeValueOf = PurchaseResponse.RequestStatus.safeValueOf(jSONObject.optString("purchaseStatus"));
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("receipt");
                        if (jSONObjectOptJSONObject != null) {
                            receiptA = a(jSONObjectOptJSONObject);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        Log.e(f162a, "Error parsing purchase output", e);
                    }
                } catch (Exception e3) {
                    requestStatusSafeValueOf = requestStatus;
                    e = e3;
                }
            } catch (Exception e4) {
                userDataBuild = null;
                e = e4;
                requestStatusSafeValueOf = requestStatus;
            }
        } catch (Exception e5) {
            userDataBuild = null;
            requestIdFromString = null;
            requestStatusSafeValueOf = requestStatus;
            e = e5;
        }
        return new PurchaseResponseBuilder().setRequestId(requestIdFromString).setRequestStatus(requestStatusSafeValueOf).setUserData(userDataBuild).setReceipt(receiptA).build();
    }

    private Receipt a(JSONObject jSONObject) throws ParseException {
        String strOptString = jSONObject.optString("receiptId");
        String strOptString2 = jSONObject.optString(Product.SKU);
        ProductType productTypeValueOf = ProductType.valueOf(jSONObject.optString("itemType"));
        Date date = b.f161a.parse(jSONObject.optString("purchaseDate"));
        String strOptString3 = jSONObject.optString("cancelDate");
        return new ReceiptBuilder().setReceiptId(strOptString).setSku(strOptString2).setProductType(productTypeValueOf).setPurchaseDate(date).setCancelDate((strOptString3 == null || strOptString3.length() == 0) ? null : b.f161a.parse(strOptString3)).build();
    }
}
