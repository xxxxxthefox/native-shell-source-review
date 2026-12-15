package com.gigya.socialize.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.GSPluginFragment;
import com.gigya.socialize.android.event.GSDialogListener;
import com.gigya.socialize.android.event.GSPluginListener;

/* JADX INFO: loaded from: classes.dex */
public class PluginPresentor {
    public void show(final String plugin, final GSObject params, final GSPluginListener pluginListener, final GSDialogListener dialogListener) {
        HostActivity.create(GSAPI.getInstance().getContext(), new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.ui.PluginPresentor.1
            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCreate(final FragmentActivity activity, Bundle savedInstanceState) {
                GSPluginFragment pluginFragment = (GSPluginFragment) activity.getSupportFragmentManager().findFragmentByTag("PluginDialog");
                if (pluginFragment == null) {
                    pluginFragment = GSPluginFragment.newInstance(plugin, params, true);
                    pluginFragment.show(activity.getSupportFragmentManager(), "PluginDialog");
                }
                pluginFragment.setRetainInstance(true);
                pluginFragment.setPluginListener(pluginListener);
                pluginFragment.setOnDismissListener(new GSDialogListener() { // from class: com.gigya.socialize.android.ui.PluginPresentor.1.1
                    @Override // com.gigya.socialize.android.event.GSDialogListener
                    public void onDismiss(boolean wasCanceled, GSObject event) {
                        activity.finish();
                        if (dialogListener != null) {
                            dialogListener.onDismiss(wasCanceled, event);
                        }
                    }
                });
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
                Log.d("", "");
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCancel(FragmentActivity activity) {
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onStart(FragmentActivity activity) {
            }
        });
    }
}
