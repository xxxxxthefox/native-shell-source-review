package com.native.hybrid.modules;

import android.content.Intent;
import com.facebook.share.internal.ShareConstants;
import com.native.hybrid.RBHybridCommand;
import com.native.hybrid.RBHybridModule;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModuleSocial extends RBHybridModule {
    private static final String MODULE_ID = "Social";

    public RBHybridModuleSocial() {
        super(MODULE_ID);
        registerFunction("presentShareDialog", new PresentShareDialog());
    }

    private class PresentShareDialog implements RBHybridModule.ModuleFunction {
        private PresentShareDialog() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            JSONObject params = command.getParams();
            String text = params.optString("text", "");
            String link = params.optString(ShareConstants.WEB_DIALOG_PARAM_LINK);
            params.optString("imageURL");
            Intent sendIntent = new Intent();
            sendIntent.setAction("android.intent.action.SEND");
            sendIntent.setType("text/plain");
            sendIntent.putExtra("android.intent.extra.TEXT", text + " " + link);
            sendIntent.putExtra("android.intent.extra.TITLE", text);
            sendIntent.putExtra("android.intent.extra.SUBJECT", text);
            Intent chooserIntent = Intent.createChooser(sendIntent, null);
            command.getContext().startActivity(chooserIntent);
            command.executeCallback(true, null);
        }
    }
}
