package com.native.client;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.PurchasingService;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductDataResponse;
import com.amazon.device.iap.model.PurchaseResponse;
import com.amazon.device.iap.model.PurchaseUpdatesResponse;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.UserDataResponse;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpPostRequest;
import com.native.client.signup.SignUpResult;
import com.native.iab.IabHelper;
import com.native.iab.IabResult;
import com.native.iab.Inventory;
import com.native.iab.Purchase;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class StoreManager {
    protected static final String PENDING_PURCHASE_AMAZON_RECEIPT_ID = "AmazonReceiptIDForPendingAmazonPurchase";
    protected static final String PENDING_PURCHASE_AMAZON_USER_ID = "AmazonUserIDForPendingAmazonPurchase";
    protected static final String PENDING_PURCHASE_NATIVE_USER_NAME = "NativeUserNameForPendingAmazonPurchase";
    protected static final String TAG = "StoreManager";
    private static StoreManager storeMgr = null;
    private NativeActivity mActivity;
    private Context mContext;
    private IabHelper mGoogleIABHelper;
    private String mProductId = null;
    private String mUserName = "";
    private long mPlayerPtr = 0;
    private boolean bDebugPurchasing = false;
    public StoreManagerType iabStoreType = StoreManagerType.IAB_UNKNOWN;
    IabHelper.QueryInventoryFinishedListener mGotInventoryListener = new IabHelper.QueryInventoryFinishedListener() { // from class: com.native.client.StoreManager.3
        @Override // com.native.iab.IabHelper.QueryInventoryFinishedListener
        public void onQueryInventoryFinished(IabResult result, Inventory inventory) {
            StoreManager.this.printLogMessage("Query inventory finished.");
            if (StoreManager.this.mGoogleIABHelper != null) {
                if (result.isFailure()) {
                    StoreManager.this.printLogMessage("Failed to query inventory: " + result);
                    return;
                }
                StoreManager.this.printLogMessage("Query inventory was successful.");
                List<Purchase> purchases = inventory.getAllPurchases();
                ListIterator<Purchase> it = purchases.listIterator(purchases.size());
                while (it.hasPrevious()) {
                    Purchase purchase = it.previous();
                    if (StoreManager.this.mUserName.equals(purchase.getDeveloperPayload())) {
                        StoreManager.this.verifyDeveloperPayload(purchase, true);
                    }
                }
                if (StoreManager.this.bDebugPurchasing) {
                    StoreManager.this.mGoogleIABHelper.consumeAsync(purchases, (IabHelper.OnConsumeMultiFinishedListener) null);
                }
            }
        }
    };
    IabHelper.OnIabPurchaseFinishedListener mPurchaseFinishedListener = new IabHelper.OnIabPurchaseFinishedListener() { // from class: com.native.client.StoreManager.4
        @Override // com.native.iab.IabHelper.OnIabPurchaseFinishedListener
        public void onIabPurchaseFinished(IabResult result, Purchase purchase) {
            StoreManager.this.printLogMessage("Purchase finished: " + result + ", purchase: " + purchase);
            if (StoreManager.this.mGoogleIABHelper != null) {
                if (result.isFailure()) {
                    Utils.alertExclusively("Purchasing cancelled: " + result);
                    StoreManager.this.grantPendingPurchases();
                    ActivityGlView.inGamePurchaseFinished(false, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
                    return;
                }
                StoreManager.this.verifyDeveloperPayload(purchase, false);
            }
        }
    };
    IabHelper.OnConsumeFinishedListener mConsumeFinishedListener = new IabHelper.OnConsumeFinishedListener() { // from class: com.native.client.StoreManager.5
        @Override // com.native.iab.IabHelper.OnConsumeFinishedListener
        public void onConsumeFinished(Purchase purchase, IabResult result) {
            StoreManager.this.printLogMessage("Consumption finished. Purchase: " + purchase + ", result: " + result);
            if (StoreManager.this.mGoogleIABHelper != null) {
                if (result.isSuccess()) {
                    Utils.alertExclusively("Purchase successful, your product will be delivered shortly.");
                    ActivityGlView.inGamePurchaseFinished(true, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
                } else {
                    Utils.alertExclusively("Error while purchasing. Receipt verification failed: " + result);
                    ActivityGlView.inGamePurchaseFinished(false, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
                }
                StoreManager.this.resetPurchaseData();
                StoreManager.this.printLogMessage("End consumption flow.");
            }
        }
    };
    private SharedPreferences mKeyValues = NativeSettings.mKeyValues;

    private enum StoreManagerType {
        IAB_GOOGLE,
        IAB_AMAZON,
        IAB_NONE,
        IAB_UNKNOWN
    }

    void printLogMessage(String message) {
        if (this.bDebugPurchasing) {
            Log.d(TAG, message);
        }
    }

    protected StoreManager(Context ctx) {
        this.mContext = ctx;
        this.mGoogleIABHelper = new IabHelper(this.mContext, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0gQsTOERl7cAXlms9RMRN+XhTyE9h1oX/Wubr0x6FthR6gqktjdHOJ7ge6RR5Tbdpnv9/uhBMjk2hZOG/UktG8gxHbC0FZYdgm2T56tZrkpmodVk3+jN4gPBDIDhSPoKPIbu0dCbiTNOudL68nJVj+jRZI3nk4UDATTktWL7mzHkkt2B9BvKoA7MLJdGVhOSQzMgcTycI14em75apxWliIUDPz11L2USvIddTT+oPvRqLGe+BmIIvS5rCqdEqpLN4G0Qn6ioCw5R6I+kBy0cDY1604Vs5/FEPI+fSk48Kme+peiX+hGVlPF6ZZ9jF6yT/vAjpvn/DEEwkMMa7JnmhwIDAQAB");
        this.mGoogleIABHelper.enableDebugLogging(this.bDebugPurchasing);
        this.mGoogleIABHelper.startSetup(new IabHelper.OnIabSetupFinishedListener() { // from class: com.native.client.StoreManager.1
            @Override // com.native.iab.IabHelper.OnIabSetupFinishedListener
            public void onIabSetupFinished(IabResult result) {
                if (!result.isSuccess()) {
                    StoreManager.this.printLogMessage("Google IAB is not setup");
                    StoreManager.this.mGoogleIABHelper = null;
                    StoreManager.this.iabStoreType = StoreManagerType.IAB_NONE;
                    return;
                }
                StoreManager.this.printLogMessage("Google IAB is setup");
                StoreManager.this.iabStoreType = StoreManagerType.IAB_GOOGLE;
            }
        });
    }

    public static StoreManager getStoreManager(Context ctx) {
        if (storeMgr == null) {
            storeMgr = new StoreManager(ctx);
        }
        return storeMgr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean internalDoInAppPurchase() {
        try {
            if (this.mGoogleIABHelper != null && this.iabStoreType == StoreManagerType.IAB_GOOGLE) {
                printLogMessage("Do Google Purchase Initiate");
                this.mGoogleIABHelper.launchPurchaseFlow(this.mActivity, this.mProductId.toString(), GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED, this.mPurchaseFinishedListener, this.mUserName);
            } else if (this.iabStoreType == StoreManagerType.IAB_AMAZON) {
                String pendingAmazonPurchaseUserName = this.mKeyValues.getString(PENDING_PURCHASE_NATIVE_USER_NAME, "");
                if (pendingAmazonPurchaseUserName.isEmpty()) {
                    printLogMessage("Do Amazon Purchase Initiate");
                    PurchasingService.purchase(this.mProductId.toString());
                } else {
                    Utils.alertExclusively("There is a pending Purchase with NATIVE User Name. Please login with User Name: " + pendingAmazonPurchaseUserName);
                    grantPendingPurchases();
                }
            }
            return true;
        } catch (IllegalStateException e) {
            Utils.alertUnexpectedError("StoreManager IllegalStateException");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetPurchaseData() {
        this.mUserName = "";
        this.mActivity = null;
        this.mProductId = "";
        this.mPlayerPtr = 0L;
        SharedPreferences.Editor editor = this.mKeyValues.edit();
        editor.remove(PENDING_PURCHASE_NATIVE_USER_NAME);
        editor.remove(PENDING_PURCHASE_AMAZON_USER_ID);
        editor.remove(PENDING_PURCHASE_AMAZON_RECEIPT_ID);
        editor.apply();
    }

    public boolean doInAppPurchaseForProduct(NativeActivity activity, String productId, String userName, long playerPtr) {
        this.mUserName = userName;
        this.mActivity = activity;
        this.mProductId = productId;
        this.mPlayerPtr = playerPtr;
        if (!purchasingEnabled()) {
            return false;
        }
        String params = NativeSettings.validatePurchaseParams(this.mProductId);
        doCommonValidationCheck(params);
        return true;
    }

    public void grantPendingPurchases() {
        if (this.mGoogleIABHelper != null && this.iabStoreType == StoreManagerType.IAB_GOOGLE) {
            printLogMessage("Do Amazon Purchase GrantPending");
            this.mGoogleIABHelper.queryInventoryAsync(this.mGotInventoryListener);
        } else if (this.iabStoreType == StoreManagerType.IAB_AMAZON) {
            printLogMessage("Do Amazon Purchase GrantPending");
            PurchasingService.getPurchaseUpdates(true);
        }
    }

    public boolean doInAppPurchaseForUrl(NativeActivity activity, String urlString, String userName) {
        this.mUserName = userName;
        this.mActivity = activity;
        Uri uriObject = Uri.parse(urlString);
        this.mProductId = uriObject.getQueryParameter(ShareConstants.WEB_DIALOG_PARAM_ID);
        if (!purchasingEnabled()) {
            return false;
        }
        String params = NativeSettings.validatePurchaseParams(this.mProductId);
        doCommonValidationCheck(params);
        return true;
    }

    private void doCommonValidationCheck(String params) {
        RbxHttpPostRequest req = new RbxHttpPostRequest(NativeSettings.validatePurchaseUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.StoreManager.2
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                try {
                    String responseStr = response.responseBodyAsString();
                    if (!responseStr.isEmpty()) {
                        if (responseStr.equals(SignUpResult.StatusOK)) {
                            StoreManager.this.internalDoInAppPurchase();
                        } else if (responseStr.equals("Error")) {
                            Utils.alert(R.string.PurchaseValidateError);
                        } else if (response.equals("Retry")) {
                            Utils.alert(responseStr);
                        } else if (responseStr.equals("Limit")) {
                            Utils.alert(R.string.PurchaseValidateLimit);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        req.execute();
    }

    public boolean handleActivityResult(int requestCode, int resultCode, Intent data) {
        printLogMessage("onActivityResult(" + requestCode + "," + resultCode + "," + data);
        return this.iabStoreType == StoreManagerType.IAB_GOOGLE && this.mGoogleIABHelper != null && this.mGoogleIABHelper.handleActivityResult(requestCode, resultCode, data);
    }

    public void handleActivityResume() {
        if (this.iabStoreType == StoreManagerType.IAB_AMAZON) {
            printLogMessage("Handle Activity Resume");
            PurchasingService.getUserData();
            grantPendingPurchases();
        }
    }

    boolean purchasingEnabled() {
        if (this.mUserName.isEmpty()) {
            return false;
        }
        if (this.iabStoreType != StoreManagerType.IAB_AMAZON && this.iabStoreType != StoreManagerType.IAB_GOOGLE) {
            return false;
        }
        return true;
    }

    void verifyDeveloperPayload(Purchase p, boolean isRetry) {
        launchVerifyPurchaseReceipt(this.mActivity, this, p, this.mGoogleIABHelper, isRetry, isRetry ? null : this.mConsumeFinishedListener, "", "", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchVerifyPurchaseReceipt(NativeActivity activity, final StoreManager storeManager, final Purchase purchase, final IabHelper iabHelper, final boolean isRetry, final IabHelper.OnConsumeFinishedListener consumeFinishedListener, final String amazonReceiptId, String amazonUserId, final AmazonPurchasingListener amazonListener) {
        String url = "";
        if (storeManager.iabStoreType == StoreManagerType.IAB_GOOGLE) {
            url = NativeSettings.verifyPurchaseReceiptUrlForGoogle(purchase, isRetry);
        } else if (storeManager.iabStoreType == StoreManagerType.IAB_AMAZON) {
            url = NativeSettings.verifyPurchaseReceiptUrlForAmazon(amazonReceiptId, amazonUserId, isRetry);
        }
        RbxHttpPostRequest verifyPurchaseReq = new RbxHttpPostRequest(url, "", null, new OnRbxHttpRequestFinished() { // from class: com.native.client.StoreManager.6
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                if (response.responseBodyAsString().isEmpty()) {
                    Utils.alertIfNetworkNotConnected();
                    Log.d(StoreManager.TAG, "Response NULL");
                    return;
                }
                try {
                    if (response.responseBodyAsString().equals(SignUpResult.StatusOK)) {
                        if (StoreManager.this.verifySuccessResponse(storeManager, iabHelper, purchase, consumeFinishedListener, amazonListener, amazonReceiptId, isRetry)) {
                        }
                    } else if (response.responseBodyAsString().equals("error") || response.responseBodyAsString().equals("Error")) {
                        StoreManager.this.verifyErrorResponse();
                    } else if (response.responseBodyAsString().equals("Bogus") || response.responseBodyAsString().equals("bogus")) {
                        StoreManager.verifyBogusResponse(storeManager, iabHelper, purchase, consumeFinishedListener, amazonListener, isRetry);
                    }
                } catch (Exception e) {
                }
            }
        });
        verifyPurchaseReq.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean verifySuccessResponse(StoreManager storeManager, IabHelper iabHelper, Purchase purchase, IabHelper.OnConsumeFinishedListener consumeFinishedListener, AmazonPurchasingListener amazonListener, String amazonReceiptId, boolean isRetry) {
        Utils.sendAnalytics(TAG, "PurchaseOK");
        Log.d(TAG, "Receipt Verification Successful");
        if (storeManager.iabStoreType == StoreManagerType.IAB_GOOGLE) {
            iabHelper.consumeAsync(purchase, consumeFinishedListener);
        } else if (storeManager.iabStoreType == StoreManagerType.IAB_AMAZON) {
            amazonListener.consumePurchase(amazonReceiptId, isRetry);
        } else {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyErrorResponse() {
        Log.e(TAG, "NATIVE Billing service is down");
        Utils.sendAnalytics(TAG, "PurchaseFailedDueToBillingServiceFailed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void verifyBogusResponse(StoreManager storeManager, IabHelper iabHelper, Purchase purchase, IabHelper.OnConsumeFinishedListener consumeFinishedListener, AmazonPurchasingListener amazonListener, boolean isRetry) {
        Log.e(TAG, "Bogus Amazon Receipt");
        Utils.sendAnalytics(TAG, "BogusAmazonReceiptDetected");
        if (storeManager.iabStoreType == StoreManagerType.IAB_GOOGLE) {
            iabHelper.consumeAsync(purchase, consumeFinishedListener);
        } else if (storeManager.iabStoreType == StoreManagerType.IAB_AMAZON) {
            amazonListener.consumePurchase("", isRetry);
        }
    }

    public void destroy() {
        if (this.mGoogleIABHelper != null) {
            this.mGoogleIABHelper.dispose();
        }
        this.mGoogleIABHelper = null;
        storeMgr = null;
    }

    public class AmazonPurchasingListener implements PurchasingListener {
        private static final String TAG = "AmazonPurchasingListener";
        private boolean rvsProductionMode;
        private String currentUserId = null;
        private String currentMarketplace = null;

        public AmazonPurchasingListener() {
            this.rvsProductionMode = false;
            this.rvsProductionMode = PurchasingService.IS_SANDBOX_MODE ? false : true;
            StoreManager.this.iabStoreType = StoreManagerType.IAB_AMAZON;
        }

        @Override // com.amazon.device.iap.PurchasingListener
        public void onUserDataResponse(UserDataResponse response) {
            UserDataResponse.RequestStatus status = response.getRequestStatus();
            switch (status) {
                case SUCCESSFUL:
                    this.currentUserId = response.getUserData().getUserId();
                    this.currentMarketplace = response.getUserData().getMarketplace();
                    StoreManager.this.iabStoreType = StoreManagerType.IAB_AMAZON;
                    break;
                case FAILED:
                case NOT_SUPPORTED:
                    StoreManager.this.iabStoreType = StoreManagerType.IAB_NONE;
                    break;
            }
        }

        @Override // com.amazon.device.iap.PurchasingListener
        public void onProductDataResponse(ProductDataResponse response) {
            switch (response.getRequestStatus()) {
                case SUCCESSFUL:
                    for (String s : response.getUnavailableSkus()) {
                        StoreManager.this.printLogMessage("Unavailable SKU:" + s);
                    }
                    Map<String, Product> products = response.getProductData();
                    for (String key : products.keySet()) {
                        Product product = products.get(key);
                        StoreManager.this.printLogMessage(String.format("Product: %s\n Type: %s\n SKU: %s\n Price: %s\n Description: %s\n", product.getTitle(), product.getProductType(), product.getSku(), product.getPrice(), product.getDescription()));
                    }
                    break;
                case FAILED:
                    StoreManager.this.printLogMessage("ProductDataRequestStatus: FAILED");
                    break;
            }
        }

        @Override // com.amazon.device.iap.PurchasingListener
        public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse response) {
            StoreManager.this.printLogMessage("Purchase Update Response");
            String pendingAmazonPurchaseNativeUserName = StoreManager.this.mKeyValues.getString(StoreManager.PENDING_PURCHASE_NATIVE_USER_NAME, "");
            switch (response.getRequestStatus()) {
                case SUCCESSFUL:
                    for (Receipt receipt : response.getReceipts()) {
                        String receiptId = receipt.getReceiptId();
                        String userId = response.getUserData().getUserId();
                        StoreManager.this.printLogMessage("Amazon: receiptID: " + receiptId + "userID: " + userId);
                        if (StoreManager.this.mUserName.isEmpty() || (!pendingAmazonPurchaseNativeUserName.equals(StoreManager.this.mUserName) && !pendingAmazonPurchaseNativeUserName.isEmpty())) {
                            SharedPreferences.Editor editor = StoreManager.this.mKeyValues.edit();
                            editor.putString(StoreManager.PENDING_PURCHASE_AMAZON_USER_ID, userId);
                            editor.putString(StoreManager.PENDING_PURCHASE_AMAZON_RECEIPT_ID, receiptId);
                            editor.apply();
                        } else {
                            StoreManager.this.printLogMessage("Sending Retry Receipt for verification: receiptID: " + receiptId + "userID: " + userId);
                            StoreManager.this.launchVerifyPurchaseReceipt(StoreManager.this.mActivity, StoreManager.storeMgr, null, null, true, null, receiptId, userId, this);
                        }
                    }
                    break;
                case FAILED:
                    StoreManager.this.printLogMessage("On Purchase Update Response Status Failed");
                    break;
                default:
                    String pendingAmazonPurchaseUserID = StoreManager.this.mKeyValues.getString(StoreManager.PENDING_PURCHASE_AMAZON_USER_ID, "");
                    String pendingAmazonPurchaseReceiptID = StoreManager.this.mKeyValues.getString(StoreManager.PENDING_PURCHASE_AMAZON_RECEIPT_ID, "");
                    if (!StoreManager.this.mUserName.isEmpty() && !pendingAmazonPurchaseReceiptID.isEmpty() && !pendingAmazonPurchaseUserID.isEmpty()) {
                        if (pendingAmazonPurchaseNativeUserName.equals(StoreManager.this.mUserName) || pendingAmazonPurchaseNativeUserName.isEmpty()) {
                            StoreManager.this.printLogMessage("Sending Retry Receipt for verification: receiptID: " + pendingAmazonPurchaseReceiptID + "userID: " + pendingAmazonPurchaseUserID);
                            StoreManager.this.launchVerifyPurchaseReceipt(StoreManager.this.mActivity, StoreManager.storeMgr, null, null, true, null, pendingAmazonPurchaseReceiptID, pendingAmazonPurchaseUserID, this);
                        }
                        break;
                    }
                    break;
            }
        }

        @Override // com.amazon.device.iap.PurchasingListener
        public void onPurchaseResponse(PurchaseResponse response) {
            PurchaseResponse.RequestStatus status = response.getRequestStatus();
            if (status != PurchaseResponse.RequestStatus.SUCCESSFUL) {
                ActivityGlView.inGamePurchaseFinished(false, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
                return;
            }
            Receipt receipt = response.getReceipt();
            String receiptId = receipt.getReceiptId();
            String userId = response.getUserData().getUserId();
            SharedPreferences.Editor editor = StoreManager.this.mKeyValues.edit();
            editor.putString(StoreManager.PENDING_PURCHASE_NATIVE_USER_NAME, StoreManager.this.mUserName);
            editor.apply();
            if (!StoreManager.this.mUserName.isEmpty()) {
                StoreManager.this.printLogMessage("Sending Fresh Receipt for verification: receiptID: " + receiptId + "userID: " + userId);
                StoreManager.this.launchVerifyPurchaseReceipt(StoreManager.this.mActivity, StoreManager.storeMgr, null, null, false, null, receiptId, userId, this);
            }
        }

        public void consumePurchase(String receiptId, boolean isRetry) {
            StoreManager.this.printLogMessage("Consuming Receipt: receiptID: " + receiptId);
            if (!receiptId.isEmpty()) {
                StoreManager.this.printLogMessage("Fulfilled: receiptID: " + receiptId);
                PurchasingService.notifyFulfillment(receiptId, FulfillmentResult.FULFILLED);
                if (!isRetry) {
                    Utils.alertExclusively("Purchase successful, your product will be delivered shortly.");
                }
                ActivityGlView.inGamePurchaseFinished(true, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
            } else {
                ActivityGlView.inGamePurchaseFinished(false, StoreManager.this.mPlayerPtr, StoreManager.this.mProductId);
            }
            StoreManager.this.resetPurchaseData();
            StoreManager.this.printLogMessage("End consumption flow.");
        }
    }
}
