package com.native.hybrid.modules;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import com.native.hybrid.RBHybridCommand;
import com.native.hybrid.RBHybridModule;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModuleGame extends RBHybridModule {
    private static final String MODULE_ID = "Game";
    private static final int NOTIFICATION_MANAGER_REQUEST_START_PLACEID = 101;
    private static final int NOTIFICATION_MANAGER_REQUEST_START_PLACEID_PARTY = 106;
    private LocalBroadcastManager localBroadcastManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RBHybridModuleGame(LocalBroadcastManager localBroadcastManager) {
        super(MODULE_ID);
        this.localBroadcastManager = localBroadcastManager;
        registerFunction("launchPartyForPlaceId", new LaunchGamePartyJoin());
        registerFunction("startWithPlaceID", new StartWithPlaceId());
    }

    private class StartWithPlaceId implements RBHybridModule.ModuleFunction {
        private StartWithPlaceId() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            String strPlaceID = command.getParams().optString("placeID");
            if (strPlaceID != null) {
                Bundle userParams = new Bundle();
                userParams.putInt("placeId", Integer.parseInt(strPlaceID));
                userParams.putInt("requestType", 0);
                Intent broadcast = new Intent();
                broadcast.setAction("com.native.android.notificationmanager.POST");
                broadcast.putExtra("notificationId", 101);
                broadcast.putExtra("userParams", userParams);
                RBHybridModuleGame.this.localBroadcastManager.sendBroadcast(broadcast);
                command.executeCallback(true, null);
                return;
            }
            command.executeCallback(false, null);
        }
    }

    private class LaunchGamePartyJoin implements RBHybridModule.ModuleFunction {
        private LaunchGamePartyJoin() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            JSONObject params = command.getParams();
            String placeId = params.optString("placeId", "");
            Bundle bParam = new Bundle();
            bParam.putString("placeId", placeId);
            bParam.putInt("requestType", 4);
            Intent broadcast = new Intent();
            broadcast.setAction("com.native.android.notificationmanager.POST");
            broadcast.putExtra("notificationId", 106);
            broadcast.putExtra("userParams", bParam);
            RBHybridModuleGame.this.localBroadcastManager.sendBroadcast(broadcast);
            command.executeCallback(true, null);
        }
    }
}
