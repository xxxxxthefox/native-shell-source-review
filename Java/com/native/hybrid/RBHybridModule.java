package com.native.hybrid;

import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModule {
    protected static final String CALLBACK_ACTION_TOP_BAR = ".getTopBarHeight";
    protected static final String NOTIFICATION_MANAGER_CALLBACK_ACTION = "com.native.hybrid.broadcastreceiver.RESPONSE";
    protected static final String NOTIFICATION_MANAGER_POST_ACTION = "com.native.android.notificationmanager.POST";
    static final String TAG = "RBHybridModule";
    private HashMap<String, ModuleFunction> mFunctions = new HashMap<>();
    private String mModuleID;

    /* JADX INFO: Access modifiers changed from: protected */
    public interface ModuleFunction {
        void execute(RBHybridCommand rBHybridCommand);
    }

    public RBHybridModule(String moduleID) {
        this.mModuleID = moduleID;
        registerFunction("supports", new SupportsFunction());
    }

    public String getModuleID() {
        return this.mModuleID;
    }

    protected void registerFunction(String name, ModuleFunction function) {
        this.mFunctions.put(name, function);
    }

    protected boolean hasFunction(String functionName) {
        return this.mFunctions.containsKey(functionName);
    }

    public void execute(RBHybridCommand command) {
        String functionName = command.getFunctionName();
        ModuleFunction function = this.mFunctions.get(functionName);
        if (function != null) {
            function.execute(command);
        } else {
            Log.e(TAG, "Cannot find function " + functionName + " in module " + this.mModuleID);
            command.executeCallback(false, null);
        }
    }

    protected void broadcastEvent(String eventName, JSONObject eventParams) {
    }

    private class SupportsFunction implements ModuleFunction {
        private SupportsFunction() {
        }

        @Override // com.native.hybrid.RBHybridModule.ModuleFunction
        public void execute(RBHybridCommand command) {
            String functionName = command.getParams().optString("functionName", "");
            boolean functionExists = RBHybridModule.this.hasFunction(functionName);
            command.executeCallback(functionExists, null);
        }
    }
}
