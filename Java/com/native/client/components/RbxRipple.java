package com.native.client.components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v4.view.animation.FastOutLinearInInterpolator;
import android.support.v4.view.animation.LinearOutSlowInInterpolator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.native.client.R;

/* JADX INFO: loaded from: classes.dex */
public class RbxRipple {
    private float cx;
    private float cy;
    private int mAlpha;
    private int mColor;
    private int mEndAlpha;
    private int mEndColor;
    private int mExpandDuration;
    private int mFadeDuration;
    private View mParentView;
    private int mStartAlpha;
    private int mStartColor;
    private float radius;
    private float startRadius;
    private boolean rippleActive = false;
    private ValueAnimator mRadiusAnimation = null;
    private ValueAnimator mAlphaAnimation = null;
    private ValueAnimator mColorAnimation = null;
    private Rect hitbox = null;
    private final int DEFAULT_START_ALPHA = 60;
    private final int DEFAULT_END_ALPHA = 10;
    private final int DEFAULT_COLOR = 12105912;
    private final int DEFAULT_EXPAND_DURATION = 3500;
    private final int DEFAULT_FADE_DURATION = 300;
    private final float DEFAULT_STARTING_RADIUS = 50.0f;

    public RbxRipple(View parent, AttributeSet attrs) {
        this.mParentView = null;
        if (parent != null) {
            this.mParentView = parent;
            if (attrs != null) {
                TypedArray a2 = this.mParentView.getContext().obtainStyledAttributes(attrs, R.styleable.RbxRipple);
                this.radius = a2.getFloat(6, 50.0f);
                this.startRadius = this.radius;
                this.mExpandDuration = a2.getInt(0, 3500);
                this.mFadeDuration = a2.getInt(1, 300);
                this.mStartAlpha = a2.getInt(2, 60);
                this.mEndAlpha = a2.getInt(3, 10);
                this.mStartColor = a2.getColor(5, 12105912);
                this.mEndColor = a2.getColor(4, 12105912);
                a2.recycle();
                return;
            }
            this.radius = 50.0f;
            this.startRadius = this.radius;
            this.mExpandDuration = 3500;
            this.mFadeDuration = 300;
            this.mStartAlpha = 60;
            this.mEndAlpha = 10;
            this.mStartColor = 12105912;
            this.mEndColor = 12105912;
        }
    }

    public void onTouch(MotionEvent event) {
        if (this.hitbox == null) {
            this.hitbox = new Rect();
            this.mParentView.getDrawingRect(this.hitbox);
        }
        switch (event.getAction()) {
            case 0:
                this.rippleActive = true;
                this.cx = event.getX();
                this.cy = event.getY();
                startRipple();
                break;
            case 1:
                endRipple();
                break;
            case 2:
                if (!isViewContains((int) event.getRawX(), (int) event.getRawY())) {
                    endRipple();
                }
                break;
            case 3:
                endRipple();
                break;
        }
    }

    private boolean isViewContains(int rx, int ry) {
        int[] l = new int[2];
        this.mParentView.getLocationInWindow(l);
        int x = l[0];
        int y = l[1];
        int w = this.mParentView.getWidth();
        int h = this.mParentView.getHeight();
        return rx >= x && rx <= x + w && ry >= y && ry <= y + h;
    }

    public void draw(Canvas canvas) {
        if (this.rippleActive) {
            Paint paint = new Paint(1);
            paint.setColor(this.mColor);
            paint.setAlpha(this.mAlpha);
            canvas.drawCircle(this.cx, this.cy, this.radius, paint);
        }
    }

    private void startRipple() {
        if (anyAnimationRunning()) {
            cancelAllAnimations();
        }
        this.radius = this.startRadius;
        this.mAlpha = this.mStartAlpha;
        this.mColor = this.mStartColor;
        this.mRadiusAnimation = ValueAnimator.ofFloat(this.radius, calcEndRadius((int) this.cx, (int) this.cy));
        this.mRadiusAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.components.RbxRipple.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                RbxRipple.this.radius = ((Float) animation.getAnimatedValue()).floatValue();
                RbxRipple.this.mParentView.invalidate();
            }
        });
        this.mRadiusAnimation.setDuration(this.mExpandDuration);
        this.mRadiusAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        this.mRadiusAnimation.start();
        this.mAlphaAnimation = ValueAnimator.ofInt(this.mAlpha, this.mEndAlpha);
        this.mAlphaAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.components.RbxRipple.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                RbxRipple.this.mAlpha = ((Integer) animation.getAnimatedValue()).intValue();
            }
        });
        this.mAlphaAnimation.setDuration(this.mExpandDuration);
        this.mAlphaAnimation.setInterpolator(new FastOutLinearInInterpolator());
        this.mAlphaAnimation.start();
    }

    private void endRipple() {
        if (anyAnimationRunning()) {
            cancelAllAnimations();
        }
        this.mAlphaAnimation = ValueAnimator.ofInt(this.mAlpha, 0);
        this.mAlphaAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.components.RbxRipple.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                RbxRipple.this.mAlpha = ((Integer) animation.getAnimatedValue()).intValue();
                RbxRipple.this.mParentView.invalidate();
            }
        });
        this.mAlphaAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.native.client.components.RbxRipple.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                RbxRipple.this.rippleActive = false;
                RbxRipple.this.cancelAllAnimations();
            }
        });
        this.mAlphaAnimation.setDuration(this.mFadeDuration);
        this.mAlphaAnimation.setInterpolator(new DecelerateInterpolator());
        this.mAlphaAnimation.start();
    }

    private float calcEndRadius(int touchXPos, int touchYPos) {
        int xDif = 0;
        int yDif = 0;
        if (this.hitbox != null) {
            if (touchXPos - this.hitbox.left > this.hitbox.right - touchXPos) {
                xDif = touchXPos - this.hitbox.left;
            } else {
                xDif = this.hitbox.right - touchXPos;
            }
            if (touchYPos - this.hitbox.top > this.hitbox.bottom - touchYPos) {
                yDif = touchYPos - this.hitbox.top;
            } else {
                yDif = this.hitbox.bottom - touchYPos;
            }
        }
        if (yDif <= xDif) {
            yDif = xDif;
        }
        return yDif + 300.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAllAnimations() {
        if (this.mRadiusAnimation != null) {
            this.mRadiusAnimation.cancel();
            this.mRadiusAnimation.removeAllListeners();
        }
        if (this.mAlphaAnimation != null) {
            this.mAlphaAnimation.cancel();
            this.mAlphaAnimation.removeAllListeners();
        }
        if (this.mColorAnimation != null) {
            this.mColorAnimation.cancel();
            this.mColorAnimation.removeAllListeners();
        }
    }

    private boolean anyAnimationRunning() {
        return this.mRadiusAnimation != null && this.mRadiusAnimation.isRunning() && this.mAlphaAnimation != null && this.mAlphaAnimation.isRunning() && this.mColorAnimation != null && this.mColorAnimation.isRunning();
    }

    public void setStartColor(int newStartColor) {
        this.mStartColor = newStartColor;
    }

    public void setEndColor(int newEndColor) {
        this.mEndColor = newEndColor;
    }

    public void manualStartRipple() {
        this.rippleActive = true;
        startRipple();
    }
}
