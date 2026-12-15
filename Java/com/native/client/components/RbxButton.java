package com.native.client.components;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public class RbxButton extends Button {
    RbxButton refThis;
    RbxRipple ripple;

    public RbxButton(Context context) {
        super(context);
        this.refThis = null;
        this.ripple = null;
        this.refThis = this;
    }

    public RbxButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.refThis = null;
        this.ripple = null;
        RbxFontHelper.setCustomFont(this, context, attrs);
        init(attrs);
    }

    public RbxButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.refThis = null;
        this.ripple = null;
        RbxFontHelper.setCustomFont(this, context, attrs);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        this.refThis = this;
        this.ripple = new RbxRipple(this, attrs);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.ripple.onTouch(event);
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.ripple.draw(canvas);
    }
}
