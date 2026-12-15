package com.native.client;

import android.app.Fragment;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TabHost;

/* JADX INFO: loaded from: classes.dex */
public class ReclickableTabHost extends TabHost {
    private ActivityNativeMain mMainReference;

    public ReclickableTabHost(Context context) {
        super(context);
        this.mMainReference = null;
    }

    public ReclickableTabHost(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMainReference = null;
    }

    @Override // android.widget.TabHost
    public void setCurrentTab(int index) {
        if (index == getCurrentTab()) {
            Fragment currentFrag = this.mMainReference.getTabContents().get(index);
            if (currentFrag instanceof NativeWebFragment) {
                ((NativeWebFragment) currentFrag).loadDefaultUrl();
                return;
            }
        }
        super.setCurrentTab(index);
    }

    public void setActivityRef(ActivityNativeMain ref) {
        this.mMainReference = ref;
    }
}
