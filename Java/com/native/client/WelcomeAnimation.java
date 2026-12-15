package com.native.client;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.native.client.components.RbxTextView;

/* JADX INFO: loaded from: classes.dex */
public class WelcomeAnimation {
    private static float startingTop;
    private static WelcomeAnimationListener mListener = null;
    private static float startingBottom = 0.0f;
    private static View mViewRoot = null;
    private static RbxTextView topLine = null;
    private static ImageView bottomLine = null;

    public static void fadeInBackground(Activity activity, final WelcomeAnimationListener listener) {
        if (!AndroidAppSettings.EnableWelcomeAnimation()) {
            if (listener != null) {
                listener.onAnimationFinished();
                return;
            }
            return;
        }
        final ViewGroup vg = (ViewGroup) activity.getWindow().getDecorView().getRootView();
        LayoutInflater inflater = LayoutInflater.from(activity);
        inflater.inflate(R.layout.welcome_animation, vg);
        ValueAnimator anim = ValueAnimator.ofFloat(0.0f, 1.0f);
        anim.setDuration(600L);
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.WelcomeAnimation.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                vg.setAlpha(((Float) animation.getAnimatedValue()).floatValue());
            }
        });
        anim.addListener(new Animator.AnimatorListener() { // from class: com.native.client.WelcomeAnimation.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (listener != null) {
                    listener.onAnimationFinished();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        anim.setInterpolator(new AccelerateInterpolator());
        anim.start();
    }

    public static void start(Activity activity, WelcomeAnimationListener listener) {
        if (!AndroidAppSettings.EnableWelcomeAnimation()) {
            if (listener != null) {
                listener.onAnimationFinished();
                return;
            }
            return;
        }
        mListener = listener;
        ViewGroup vg = (ViewGroup) activity.getWindow().getDecorView().getRootView();
        LayoutInflater inflater = LayoutInflater.from(activity);
        inflater.inflate(R.layout.welcome_animation, vg);
        mViewRoot = vg;
        topLine = (RbxTextView) mViewRoot.findViewById(R.id.fragment_create_username_overlay_first);
        bottomLine = (ImageView) mViewRoot.findViewById(R.id.fragment_create_username_overlay_second);
        Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.post(new Runnable() { // from class: com.native.client.WelcomeAnimation.3
            @Override // java.lang.Runnable
            public void run() {
                float unused = WelcomeAnimation.startingTop = WelcomeAnimation.topLine.getX() + WelcomeAnimation.mViewRoot.getWidth();
                float unused2 = WelcomeAnimation.startingBottom = WelcomeAnimation.bottomLine.getX() - WelcomeAnimation.mViewRoot.getWidth();
                WelcomeAnimation.topLine.setX(WelcomeAnimation.startingTop);
                WelcomeAnimation.bottomLine.setX(WelcomeAnimation.startingBottom);
                ValueAnimator anim = ValueAnimator.ofFloat(0.0f, WelcomeAnimation.mViewRoot.getWidth());
                anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.WelcomeAnimation.3.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator animation) {
                        float newX = WelcomeAnimation.startingTop + (-((Float) animation.getAnimatedValue()).floatValue());
                        float newX2 = WelcomeAnimation.startingBottom + ((Float) animation.getAnimatedValue()).floatValue();
                        WelcomeAnimation.topLine.setX(newX);
                        WelcomeAnimation.bottomLine.setX(newX2);
                    }
                });
                anim.addListener(new Animator.AnimatorListener() { // from class: com.native.client.WelcomeAnimation.3.2
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        WelcomeAnimation.animateSlowSpread();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                    }
                });
                anim.setDuration(900L);
                anim.setInterpolator(new AccelerateDecelerateInterpolator());
                anim.start();
                WelcomeAnimation.topLine.setVisibility(0);
                WelcomeAnimation.bottomLine.setVisibility(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void animateSlowSpread() {
        ValueAnimator animWaiting = ValueAnimator.ofFloat(0.0f, mViewRoot.getWidth() / 8);
        final float newStartingTop = topLine.getX();
        final float newStartingBottom = bottomLine.getX();
        animWaiting.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.WelcomeAnimation.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float newX = newStartingTop - ((Float) animation.getAnimatedValue()).floatValue();
                float newX2 = newStartingBottom + ((Float) animation.getAnimatedValue()).floatValue();
                WelcomeAnimation.topLine.setX(newX);
                WelcomeAnimation.bottomLine.setX(newX2);
            }
        });
        animWaiting.addListener(new Animator.AnimatorListener() { // from class: com.native.client.WelcomeAnimation.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                WelcomeAnimation.animateSlideOutOfView();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        animWaiting.setDuration(3500L);
        animWaiting.setInterpolator(new LinearInterpolator());
        animWaiting.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void animateSlideOutOfView() {
        ValueAnimator animOffScreen = ValueAnimator.ofFloat(0.0f, mViewRoot.getWidth());
        final float newStartingTop = topLine.getX();
        final float newStartingBottom = bottomLine.getX();
        animOffScreen.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.WelcomeAnimation.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float newX = newStartingTop - ((Float) animation.getAnimatedValue()).floatValue();
                float newX2 = newStartingBottom + ((Float) animation.getAnimatedValue()).floatValue();
                WelcomeAnimation.topLine.setX(newX);
                WelcomeAnimation.bottomLine.setX(newX2);
            }
        });
        animOffScreen.addListener(new Animator.AnimatorListener() { // from class: com.native.client.WelcomeAnimation.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                WelcomeAnimation.fadeOut();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        animOffScreen.setDuration(500L);
        animOffScreen.setInterpolator(new LinearInterpolator());
        animOffScreen.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fadeOut() {
        ValueAnimator anim = ValueAnimator.ofFloat(1.0f, 0.0f);
        final View internalView = mViewRoot.findViewById(R.id.fragment_create_username_overlay_text_container);
        if (internalView == null) {
            internalView.setVisibility(8);
            return;
        }
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.WelcomeAnimation.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                internalView.setAlpha(((Float) animation.getAnimatedValue()).floatValue());
            }
        });
        anim.addListener(new Animator.AnimatorListener() { // from class: com.native.client.WelcomeAnimation.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                internalView.setVisibility(8);
                if (WelcomeAnimation.mListener != null) {
                    WelcomeAnimation.mListener.onAnimationFinished();
                    WelcomeAnimation.cleanup();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        anim.setDuration(400L);
        anim.setInterpolator(new AccelerateInterpolator());
        anim.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanup() {
        mListener = null;
        mViewRoot = null;
        topLine = null;
        bottomLine = null;
    }
}
