package com.facebook;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.support.v4.app.Fragment;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.facebook.appevents.AppEventsLogger;

/* JADX INFO: loaded from: classes.dex */
public abstract class FacebookButtonBase extends Button {
    private String analyticsButtonCreatedEventName;
    private View.OnClickListener externalOnClickListener;
    private View.OnClickListener internalOnClickListener;
    private boolean overrideCompoundPadding;
    private int overrideCompoundPaddingLeft;
    private int overrideCompoundPaddingRight;
    private Fragment parentFragment;

    protected abstract int getDefaultRequestCode();

    protected FacebookButtonBase(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes, String analyticsButtonCreatedEventName) {
        super(context, attrs, 0);
        defStyleRes = defStyleRes == 0 ? getDefaultStyleResource() : defStyleRes;
        configureButton(context, attrs, defStyleAttr, defStyleRes == 0 ? R.style.com_facebook_button : defStyleRes);
        this.analyticsButtonCreatedEventName = analyticsButtonCreatedEventName;
    }

    public void setFragment(Fragment fragment) {
        this.parentFragment = fragment;
    }

    public Fragment getFragment() {
        return this.parentFragment;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        this.externalOnClickListener = l;
    }

    public int getRequestCode() {
        return getDefaultRequestCode();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            logButtonCreated(getContext());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        boolean centered = (getGravity() & 1) != 0;
        if (centered) {
            int compoundPaddingLeft = getCompoundPaddingLeft();
            int compoundPaddingRight = getCompoundPaddingRight();
            int compoundDrawablePadding = getCompoundDrawablePadding();
            int textX = compoundPaddingLeft + compoundDrawablePadding;
            int textContentWidth = (getWidth() - textX) - compoundPaddingRight;
            int textWidth = measureTextWidth(getText().toString());
            int textPaddingWidth = (textContentWidth - textWidth) / 2;
            int imagePaddingWidth = (compoundPaddingLeft - getPaddingLeft()) / 2;
            int inset = Math.min(textPaddingWidth, imagePaddingWidth);
            this.overrideCompoundPaddingLeft = compoundPaddingLeft - inset;
            this.overrideCompoundPaddingRight = compoundPaddingRight + inset;
            this.overrideCompoundPadding = true;
        }
        super.onDraw(canvas);
        this.overrideCompoundPadding = false;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        return this.overrideCompoundPadding ? this.overrideCompoundPaddingLeft : super.getCompoundPaddingLeft();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        return this.overrideCompoundPadding ? this.overrideCompoundPaddingRight : super.getCompoundPaddingRight();
    }

    protected Activity getActivity() {
        Context context = getContext();
        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        throw new FacebookException("Unable to get Activity.");
    }

    protected int getDefaultStyleResource() {
        return 0;
    }

    protected int measureTextWidth(String text) {
        return (int) Math.ceil(getPaint().measureText(text));
    }

    protected void configureButton(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        parseBackgroundAttributes(context, attrs, defStyleAttr, defStyleRes);
        parseCompoundDrawableAttributes(context, attrs, defStyleAttr, defStyleRes);
        parseContentAttributes(context, attrs, defStyleAttr, defStyleRes);
        parseTextAttributes(context, attrs, defStyleAttr, defStyleRes);
        setupOnClickListener();
    }

    protected void callExternalOnClickListener(View v) {
        if (this.externalOnClickListener != null) {
            this.externalOnClickListener.onClick(v);
        }
    }

    protected void setInternalOnClickListener(View.OnClickListener l) {
        this.internalOnClickListener = l;
    }

    private void logButtonCreated(Context context) {
        AppEventsLogger logger = AppEventsLogger.newLogger(context);
        logger.logSdkEvent(this.analyticsButtonCreatedEventName, null, null);
    }

    private void parseBackgroundAttributes(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (!isInEditMode()) {
            int[] attrsResources = {android.R.attr.background};
            TypedArray a2 = context.getTheme().obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes);
            try {
                if (a2.hasValue(0)) {
                    int backgroundResource = a2.getResourceId(0, 0);
                    if (backgroundResource != 0) {
                        setBackgroundResource(backgroundResource);
                    } else {
                        setBackgroundColor(a2.getColor(0, 0));
                    }
                } else {
                    setBackgroundColor(a2.getColor(0, R.color.com_facebook_blue));
                }
            } finally {
                a2.recycle();
            }
        }
    }

    private void parseCompoundDrawableAttributes(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        int[] attrsResources = {android.R.attr.drawableLeft, android.R.attr.drawableTop, android.R.attr.drawableRight, android.R.attr.drawableBottom, android.R.attr.drawablePadding};
        TypedArray a2 = context.getTheme().obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes);
        try {
            setCompoundDrawablesWithIntrinsicBounds(a2.getResourceId(0, 0), a2.getResourceId(1, 0), a2.getResourceId(2, 0), a2.getResourceId(3, 0));
            setCompoundDrawablePadding(a2.getDimensionPixelSize(4, 0));
        } finally {
            a2.recycle();
        }
    }

    private void parseContentAttributes(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        int[] attrsResources = {android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom};
        TypedArray a2 = context.getTheme().obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes);
        try {
            setPadding(a2.getDimensionPixelSize(0, 0), a2.getDimensionPixelSize(1, 0), a2.getDimensionPixelSize(2, 0), a2.getDimensionPixelSize(3, 0));
        } finally {
            a2.recycle();
        }
    }

    private void parseTextAttributes(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        int[] colorResources = {android.R.attr.textColor};
        TypedArray colorAttrs = context.getTheme().obtainStyledAttributes(attrs, colorResources, defStyleAttr, defStyleRes);
        try {
            setTextColor(colorAttrs.getColor(0, -1));
            colorAttrs.recycle();
            int[] gravityResources = {android.R.attr.gravity};
            TypedArray gravityAttrs = context.getTheme().obtainStyledAttributes(attrs, gravityResources, defStyleAttr, defStyleRes);
            try {
                setGravity(gravityAttrs.getInt(0, 17));
                gravityAttrs.recycle();
                int[] attrsResources = {android.R.attr.textSize, android.R.attr.textStyle, android.R.attr.text};
                TypedArray a2 = context.getTheme().obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes);
                try {
                    setTextSize(0, a2.getDimensionPixelSize(0, 0));
                    setTypeface(Typeface.defaultFromStyle(a2.getInt(1, 1)));
                    setText(a2.getString(2));
                } finally {
                    a2.recycle();
                }
            } catch (Throwable th) {
                gravityAttrs.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            colorAttrs.recycle();
            throw th2;
        }
    }

    private void setupOnClickListener() {
        super.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.FacebookButtonBase.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (FacebookButtonBase.this.internalOnClickListener != null) {
                    FacebookButtonBase.this.internalOnClickListener.onClick(v);
                } else if (FacebookButtonBase.this.externalOnClickListener != null) {
                    FacebookButtonBase.this.externalOnClickListener.onClick(v);
                }
            }
        });
    }
}
