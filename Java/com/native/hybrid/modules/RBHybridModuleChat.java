package com.native.hybrid.modules;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import com.native.hybrid.RBHybridCommand;
import com.native.hybrid.RBHybridModule;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModuleChat extends RBHybridModule {
    private static final String MODULE_ID = "Chat";
    private static final int NOTIFICATION_MANAGER_NEW_UNREAD_MESSAGE = 19;
    private static final int NOTIFICATION_MANAGER_REQUEST_ACTION_BAR_HEIGHT = 107;
    private static final int NOTIFICATION_MANAGER_REQUEST_KEYBOARD_HEIGHT = 108;
    private LocalBroadcastManager localBroadcastManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RBHybridModuleChat(LocalBroadcastManager localBroadcastManager) {
        super(MODULE_ID);
        this.localBroadcastManager = localBroadcastManager;
        registerFunction("newMessageNotification", new NewMessageNotification());
        registerFunction("getTopBarHeight", new GetTopBarHeight());
        registerFunction("getKeyboardHeight", new GetKeyboardHeight());
    }

    private class NewMessageNotification implements RBHybridModule.ModuleFunction {
        private NewMessageNotification() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            JSONObject params = command.getParams();
            if (params != null) {
                Bundle bParam = new Bundle();
                try {
                    Object numUnreadMessages = params.get("numUnreadMessages");
                    if (numUnreadMessages instanceof String) {
                        bParam.putInt("numUnreadMessages", Integer.parseInt((String) numUnreadMessages));
                    } else if (numUnreadMessages instanceof Integer) {
                        bParam.putInt("numUnreadMessages", params.getInt("numUnreadMessages"));
                    } else {
                        bParam.putInt("numUnreadMessages", 0);
                    }
                    Intent broadcast = new Intent();
                    broadcast.setAction("com.native.android.notificationmanager.POST");
                    broadcast.putExtra("notificationId", 19);
                    broadcast.putExtra("userParams", bParam);
                    RBHybridModuleChat.this.localBroadcastManager.sendBroadcast(broadcast);
                    command.executeCallback(true, null);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private class GetTopBarHeight implements RBHybridModule.ModuleFunction {
        private GetTopBarHeight() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(final RBHybridCommand command) {
            Log.i("SAM", "Inside GetTopBarHeight Java");
            Intent broadcast = new Intent();
            broadcast.setAction("com.native.android.notificationmanager.POST");
            broadcast.putExtra("notificationId", 107);
            RBHybridModuleChat.this.localBroadcastManager.sendBroadcast(broadcast);
            RBHybridModuleChat.this.localBroadcastManager.registerReceiver(new BroadcastReceiver() { // from class: com.native.hybrid.modules.RBHybridModuleChat.GetTopBarHeight.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Bundle data = intent.getBundleExtra("returnData");
                    int height = 0;
                    if (data != null) {
                        height = data.getInt("topBarHeight", 0);
                    }
                    JSONObject j = new JSONObject();
                    try {
                        j.put("topBarHeight", height);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    command.executeCallback(true, j);
                }
            }, new IntentFilter("com.native.hybrid.broadcastreceiver.RESPONSE.getTopBarHeight"));
        }
    }

    private class GetKeyboardHeight implements RBHybridModule.ModuleFunction {
        private GetKeyboardHeight() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            Intent broadcast = new Intent();
            broadcast.setAction("com.native.android.notificationmanager.POST");
            broadcast.putExtra("notificationId", 108);
            RBHybridModuleChat.this.localBroadcastManager.sendBroadcast(broadcast);
            JSONObject j = new JSONObject();
            try {
                j.put("keyboardHeight", 50);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            command.executeCallback(true, j);
        }
    }
}
