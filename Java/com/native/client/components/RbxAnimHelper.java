package com.native.client.components;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class RbxAnimHelper {
    private static final int lockUnlockDuration = 200;
    private static final float lockUnlockStartAlpha = 1.0f;
    private static final float lockUnlockToAlpha = 0.35f;

    private static AlphaAnimation standardFieldLockUnlock(final View field, final float startingAlpha, final float endAlpha, int time) {
        AlphaAnimation alpha = new AlphaAnimation(startingAlpha, endAlpha);
        alpha.setDuration(time);
        alpha.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxAnimHelper.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                field.setAlpha(startingAlpha);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                field.setAlpha(endAlpha);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        return alpha;
    }

    public static AlphaAnimation lockAnimation(View field) {
        return standardFieldLockUnlock(field, 1.0f, lockUnlockToAlpha, 200);
    }

    public static AlphaAnimation unlockAnimation(View field) {
        return standardFieldLockUnlock(field, lockUnlockToAlpha, 1.0f, 200);
    }

    public static AlphaAnimation fadeOut(View field, int duration) {
        return standardFieldLockUnlock(field, 1.0f, 0.0f, duration);
    }

    public static AlphaAnimation fadeIn(View field, int duration) {
        return standardFieldLockUnlock(field, 0.0f, 1.0f, duration);
    }
}
