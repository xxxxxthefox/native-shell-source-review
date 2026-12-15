package com.native.client.components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import com.native.client.R;
import com.native.client.managers.NotificationManager;

/* JADX INFO: loaded from: classes.dex */
public class RbxLinearLayout extends LinearLayout {
    private Integer curColor;
    private float cx;
    private float cy;
    private float mRadius;
    private RbxRipple mRipple;
    private boolean mWipeActive;

    public RbxLinearLayout(Context context) {
        super(context);
        this.mRipple = null;
        this.mRadius = 20.0f;
        this.mWipeActive = false;
        this.curColor = 0;
        this.mRipple = new RbxRipple(this, null);
    }

    public RbxLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mRipple = null;
        this.mRadius = 20.0f;
        this.mWipeActive = false;
        this.curColor = 0;
        this.mRipple = new RbxRipple(this, attrs);
        this.mRipple.setStartColor(getResources().getColor(R.color.RbxGreen2));
    }

    public RbxLinearLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mRipple = null;
        this.mRadius = 20.0f;
        this.mWipeActive = false;
        this.curColor = 0;
        this.mRipple = new RbxRipple(this, attrs);
        this.mRipple.setStartColor(getResources().getColor(R.color.RbxGreen2));
    }

    public float getXFraction() {
        return getX() / getWidth();
    }

    public void setXFraction(float xFraction) {
        int width = getWidth();
        setX(width > 0 ? width * xFraction : -9999.0f);
    }

    public float getYFraction() {
        return getY() / getHeight();
    }

    public void setYFraction(float yFraction) {
        int height = getHeight();
        setY(height > 0 ? height * yFraction : -9999.0f);
    }

    public void startWipe(float x, float y) {
        this.curColor = Integer.valueOf(getResources().getColor(R.color.RbxGreen2));
        this.mWipeActive = true;
        this.cx = x;
        this.cy = y;
        ValueAnimator mRadiusAnimation = ValueAnimator.ofFloat(this.mRadius, 2000.0f);
        mRadiusAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.components.RbxLinearLayout.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                RbxLinearLayout.this.mRadius = ((Float) animation.getAnimatedValue()).floatValue();
                RbxLinearLayout.this.invalidate();
            }
        });
        mRadiusAnimation.addListener(new Animator.AnimatorListener() { // from class: com.native.client.components.RbxLinearLayout.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ValueAnimator colorAnim = ValueAnimator.ofObject(new ArgbEvaluator(), RbxLinearLayout.this.curColor, Integer.valueOf(RbxLinearLayout.this.getResources().getColor(R.color.RbxRed1)));
                colorAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.components.RbxLinearLayout.2.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator animation2) {
                        RbxLinearLayout.this.curColor = (Integer) animation2.getAnimatedValue();
                        RbxLinearLayout.this.invalidate();
                    }
                });
                colorAnim.addListener(new AnimatorListenerAdapter() { // from class: com.native.client.components.RbxLinearLayout.2.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation2) {
                        super.onAnimationEnd(animation2);
                        NotificationManager.getInstance().postNotification(NotificationManager.EVENT_TEST);
                    }
                });
                colorAnim.setDuration(300L);
                colorAnim.setInterpolator(new AccelerateInterpolator());
                colorAnim.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        mRadiusAnimation.setDuration(1000L);
        mRadiusAnimation.setInterpolator(new AccelerateInterpolator());
        mRadiusAnimation.start();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mWipeActive) {
            Paint paint = new Paint(1);
            paint.setColor(this.curColor.intValue());
            canvas.drawCircle(this.cx, this.cy, this.mRadius, paint);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}
