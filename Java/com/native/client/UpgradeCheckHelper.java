package com.native.client;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeCheckHelper {
    private static final String TAG = "UpgradeCheckHelper";
    private static UpgradeStatus upgradeStatus;
    private static NativeActivity mActivity = null;
    private static AlertDialog alert = null;

    enum UpgradeStatus {
        UnKnown,
        Recommended,
        Required,
        NotRequired
    }

    public static void checkForUpdate(final NativeActivity activity) {
        alert = null;
        upgradeStatus = UpgradeStatus.UnKnown;
        RbxHttpGetRequest upgradeCheck = new RbxHttpGetRequest(NativeSettings.upgradeCheckUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.UpgradeCheckHelper.1
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                UpgradeCheckHelper.evaluateResponse(response, activity);
            }
        });
        upgradeCheck.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void evaluateResponse(HttpResponse response, NativeActivity activity) {
        try {
            JSONObject mJson = new JSONObject(response.responseBodyAsString());
            JSONObject dataJsonObj = mJson.getJSONObject(ShareConstants.WEB_DIALOG_PARAM_DATA);
            if (dataJsonObj != null) {
                String status = dataJsonObj.getString("UpgradeAction");
                if (status.equals("Required")) {
                    upgradeStatus = UpgradeStatus.Required;
                } else if (status.equals("Recommended")) {
                    upgradeStatus = UpgradeStatus.Recommended;
                } else {
                    upgradeStatus = UpgradeStatus.NotRequired;
                }
                if (activity != null) {
                    showUpdateDialogIfRequired(activity);
                }
            }
        } catch (Exception e) {
        }
    }

    public static UpgradeStatus showUpdateDialogIfRequired(NativeActivity activity) {
        if (upgradeStatus == UpgradeStatus.Required && alert == null) {
            mActivity = activity;
            alert = new AlertDialog.Builder(activity).setTitle("NATIVE Upgrade").setMessage(R.string.UpgradeBodyString).setPositiveButton("Upgrade", new DialogInterface.OnClickListener() { // from class: com.native.client.UpgradeCheckHelper.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    String appPackageName = UpgradeCheckHelper.mActivity.getPackageName();
                    try {
                        UpgradeCheckHelper.mActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + appPackageName)));
                    } catch (ActivityNotFoundException e) {
                        UpgradeCheckHelper.mActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                }
            }).setCancelable(false).show();
        } else if (upgradeStatus == UpgradeStatus.Recommended && alert == null) {
            mActivity = activity;
            alert = new AlertDialog.Builder(activity).setTitle("NATIVE Upgrade").setMessage(R.string.UpgradeBodyString).setPositiveButton("Upgrade", new DialogInterface.OnClickListener() { // from class: com.native.client.UpgradeCheckHelper.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    String appPackageName = UpgradeCheckHelper.mActivity.getPackageName();
                    try {
                        UpgradeCheckHelper.mActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + appPackageName)));
                    } catch (ActivityNotFoundException e) {
                        UpgradeCheckHelper.mActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                }
            }).setNegativeButton("Not Now", new DialogInterface.OnClickListener() { // from class: com.native.client.UpgradeCheckHelper.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                }
            }).show();
        } else if (alert != null && !alert.isShowing()) {
            alert.show();
        }
        return upgradeStatus;
    }
}
