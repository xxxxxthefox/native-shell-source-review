package com.native.client.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.native.client.R;
import com.native.client.NativeSettings;

/* JADX INFO: loaded from: classes.dex */
public class RbxEditText extends LinearLayout {
    private AttributeSet mAttrs;
    private TextView mBottomLabel;
    private float mDefTextSize;
    private String mDefaultErrorStr;
    private String mDefaultHintStr;
    private String mDefaultLongStr;
    private String mDefaultSuccessStr;
    private OnRbxFocusChanged mFocusChangedListener;
    private EditText mTextBox;

    public RbxEditText(Context context) {
        super(context);
        this.mTextBox = null;
        this.mBottomLabel = null;
        this.mAttrs = null;
        this.mDefaultErrorStr = null;
        this.mDefaultSuccessStr = null;
        this.mDefaultHintStr = null;
        this.mDefaultLongStr = null;
        this.mFocusChangedListener = null;
        this.mDefTextSize = 22.0f;
        init();
    }

    public RbxEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTextBox = null;
        this.mBottomLabel = null;
        this.mAttrs = null;
        this.mDefaultErrorStr = null;
        this.mDefaultSuccessStr = null;
        this.mDefaultHintStr = null;
        this.mDefaultLongStr = null;
        this.mFocusChangedListener = null;
        this.mDefTextSize = 22.0f;
        this.mAttrs = attrs;
        init();
    }

    private void init() {
        inflate(getContext(), R.layout.rbx_edittext, this);
        this.mTextBox = (EditText) findViewById(R.id.rbxEditTextTextBox);
        this.mBottomLabel = (TextView) findViewById(R.id.rbxEditTextBottomLabel);
        TypedArray a2 = getContext().obtainStyledAttributes(this.mAttrs, R.styleable.RbxEditText);
        this.mDefaultHintStr = a2.getString(0);
        this.mDefaultErrorStr = a2.getString(1);
        this.mDefaultSuccessStr = a2.getString(3);
        String inputType = a2.getString(4);
        if (inputType != null) {
            setTextBoxInput(inputType);
        }
        String mDefaultLongStr = a2.getString(2);
        RbxFontHelper.setCustomFont(this.mBottomLabel, getContext(), this.mAttrs);
        RbxFontHelper.setCustomFont(this.mTextBox, getContext(), this.mAttrs);
        this.mTextBox.setHint(this.mDefaultHintStr);
        this.mTextBox.setHintTextColor(getResources().getColor(R.color.RbxGray3));
        this.mTextBox.setContentDescription(getContentDescription());
        if (mDefaultLongStr != null) {
            this.mBottomLabel.setText(mDefaultLongStr);
        } else {
            this.mBottomLabel.setText(this.mDefaultHintStr);
        }
        this.mBottomLabel.setVisibility(4);
        this.mBottomLabel.setTextColor(getResources().getColor(R.color.RbxGray2));
        this.mTextBox.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.native.client.components.RbxEditText.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View v, boolean hasFocus) {
                if (RbxEditText.this.mFocusChangedListener != null) {
                    RbxEditText.this.mFocusChangedListener.focusChanged(v, hasFocus);
                }
            }
        });
        a2.recycle();
    }

    private void setTextBoxInput(String inputType) {
        switch (inputType) {
            case "email":
                this.mTextBox.setInputType(33);
                break;
            case "number":
                this.mTextBox.setInputType(2);
                break;
            case "date":
                this.mTextBox.setInputType(20);
                break;
            case "uri":
                this.mTextBox.setInputType(17);
                break;
            case "password":
                this.mTextBox.setInputType(129);
                break;
        }
    }

    public void showErrorText(int resId) {
        showErrorText(getResources().getString(resId));
    }

    public void showErrorText(String error) {
        if (error != null) {
            if (!error.equals(this.mBottomLabel.getText())) {
                this.mBottomLabel.setText(error);
            } else {
                return;
            }
        } else {
            this.mBottomLabel.setText(this.mDefaultErrorStr);
        }
        showErrorText();
    }

    private void showErrorText() {
        if (this.mBottomLabel.getText().length() != 0) {
            this.mBottomLabel.setTextColor(getResources().getColor(R.color.RbxRed2));
            if (this.mBottomLabel.getVisibility() != 0) {
                animateLabelToVisible();
            }
            if (NativeSettings.mDeviceDensity == 120) {
                this.mTextBox.setTextSize(15.0f);
            }
        }
        this.mTextBox.setBackgroundResource(R.drawable.rbx_bg_flat_edittext_error);
    }

    public void showSuccessText(int resId) {
        showSuccessText(getResources().getString(resId));
    }

    public void showSuccessText(String msg) {
        if (msg != null) {
            if (!msg.equals(this.mBottomLabel.getText())) {
                this.mBottomLabel.setText(msg);
            } else {
                return;
            }
        } else {
            this.mBottomLabel.setText(this.mDefaultSuccessStr);
        }
        showSuccessText();
    }

    private void showSuccessText() {
        if (this.mBottomLabel.getText().length() != 0) {
            this.mDefTextSize = this.mTextBox.getTextSize();
            this.mBottomLabel.setTextColor(getResources().getColor(R.color.RbxGreen1));
            if (this.mBottomLabel.getVisibility() != 0) {
                animateLabelToVisible();
            }
            if (NativeSettings.mDeviceDensity == 120) {
                this.mTextBox.setTextSize(15.0f);
            }
        } else {
            this.mBottomLabel.setVisibility(4);
        }
        this.mTextBox.setBackgroundResource(R.drawable.rbx_bg_flat_edittext_success);
    }

    public void hideSuccessText() {
        hideErrorText();
    }

    public void setTextBoxText(String newText) {
        this.mTextBox.setText(newText);
    }

    public void hideErrorText() {
        AlphaAnimation alpha = new AlphaAnimation(1.0f, 0.0f);
        alpha.setDuration(250L);
        alpha.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxEditText.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                RbxEditText.this.mBottomLabel.setVisibility(4);
                RbxEditText.this.mTextBox.setBackgroundResource(R.drawable.rbx_bg_flat_edittext);
                if (NativeSettings.mDeviceDensity == 120) {
                    RbxEditText.this.mTextBox.setTextSize(RbxEditText.this.mDefTextSize);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        this.mBottomLabel.startAnimation(alpha);
    }

    public void setHintText(int resId) {
        setHintText(getResources().getString(resId));
    }

    public void setHintText(String newHint) {
        this.mTextBox.setHint(newHint);
        this.mBottomLabel.setText(newHint);
    }

    public void setLongHintText(int resId) {
        this.mBottomLabel.setText(resId);
    }

    public void setLongHintText(String newHint) {
        this.mBottomLabel.setText(newHint);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (gainFocus) {
            this.mTextBox.requestFocus();
        }
    }

    public EditText getTextBox() {
        return this.mTextBox;
    }

    public String getText() {
        return this.mTextBox.getText().toString();
    }

    public void setRbxFocusChangedListener(OnRbxFocusChanged l) {
        this.mFocusChangedListener = l;
    }

    public void lock() {
        AlphaAnimation alpha = RbxAnimHelper.lockAnimation(this);
        startAnimation(alpha);
        View.OnTouchListener consumeTouch = new View.OnTouchListener() { // from class: com.native.client.components.RbxEditText.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        };
        this.mTextBox.setOnTouchListener(consumeTouch);
    }

    public void unlock() {
        AlphaAnimation alpha = RbxAnimHelper.unlockAnimation(this);
        startAnimation(alpha);
        this.mTextBox.setOnTouchListener(null);
    }

    public void reset() {
        this.mTextBox.setBackgroundResource(R.drawable.rbx_bg_flat_edittext);
        this.mBottomLabel.setVisibility(4);
    }

    private void animateLabelToVisible() {
        animateLabel(0, 0.0f, 1.0f);
    }

    private void animateLabel(int invisible, float fromAlpha, float toAlpha) {
        AlphaAnimation alpha = new AlphaAnimation(fromAlpha, toAlpha);
        alpha.setDuration(200L);
        this.mBottomLabel.setAnimation(alpha);
        this.mBottomLabel.setVisibility(invisible);
    }
}
