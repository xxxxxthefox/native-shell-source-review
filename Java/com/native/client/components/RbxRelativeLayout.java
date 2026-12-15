package com.native.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public class RbxRelativeLayout extends RelativeLayout {
    public RbxRelativeLayout(Context context) {
        super(context);
    }

    public RbxRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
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
}
