package com.native.hybrid.modules;

import android.graphics.Rect;
import android.support.v4.content.LocalBroadcastManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import com.native.hybrid.RBHybridEvent;
import com.native.hybrid.RBHybridModule;
import com.native.hybrid.RBHybridWebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModuleInput extends RBHybridModule {
    private static final String MODULE_ID = "Input";
    public static final int NOTIFICATION_MANAGER_REQUEST_HIDE_NAV_BAR = 109;
    public static final int NOTIFICATION_MANAGER_REQUEST_SHOW_NAV_BAR = 110;
    private static final String ON_KEYBOARD_HIDE_EVENT_ID = "onKeyboardHide";
    private static final String ON_KEYBOARD_SHOW_EVENT_ID = "onKeyboardShow";
    private static final String TAG = "HybridInput";
    private static boolean isKeyboardShowing = false;
    private LocalBroadcastManager localBroadcastManager;

    public RBHybridModuleInput(RBHybridWebView hybridView, LocalBroadcastManager localBroadcastManager) {
        super(MODULE_ID);
        this.localBroadcastManager = localBroadcastManager;
        initKeyboardListener(hybridView);
    }

    private void initKeyboardListener(RBHybridWebView hybridView) {
        final View rootView = hybridView.getRootView();
        hybridView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.native.hybrid.modules.RBHybridModuleInput.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect r = new Rect();
                rootView.getWindowVisibleDisplayFrame(r);
                DisplayMetrics dm = rootView.getResources().getDisplayMetrics();
                int heightDiff = rootView.getBottom() - r.bottom;
                boolean didKeyboardChange = ((float) heightDiff) > 128.0f * dm.density;
                RBHybridEvent event = new RBHybridEvent();
                event.setModuleName(RBHybridModuleInput.MODULE_ID);
                JSONObject j = new JSONObject();
                try {
                    j.put("keyboardHeight", heightDiff);
                    event.setParams(j);
                } catch (JSONException e) {
                }
                if (!didKeyboardChange && RBHybridModuleInput.isKeyboardShowing) {
                    boolean unused = RBHybridModuleInput.isKeyboardShowing = false;
                    event.setName(RBHybridModuleInput.ON_KEYBOARD_HIDE_EVENT_ID);
                    RBHybridWebView.broadcastEvent(event);
                } else if (didKeyboardChange && !RBHybridModuleInput.isKeyboardShowing) {
                    boolean unused2 = RBHybridModuleInput.isKeyboardShowing = true;
                    event.setName(RBHybridModuleInput.ON_KEYBOARD_SHOW_EVENT_ID);
                    RBHybridWebView.broadcastEvent(event);
                }
            }
        });
    }
}
