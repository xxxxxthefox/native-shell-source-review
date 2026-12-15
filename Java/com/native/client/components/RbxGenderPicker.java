package com.native.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.native.client.R;

/* JADX INFO: loaded from: classes.dex */
public class RbxGenderPicker extends LinearLayout {
    private RbxButton mBtnFemale;
    private ImageView mBtnFemaleBg;
    private RbxButton mBtnMale;
    private ImageView mBtnMaleBg;
    private LinearLayout mContainer;
    private int mValue;

    public RbxGenderPicker(Context context) {
        super(context);
        this.mBtnFemale = null;
        this.mBtnFemaleBg = null;
        this.mContainer = null;
        this.mValue = 0;
        init(context);
    }

    public RbxGenderPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mBtnFemale = null;
        this.mBtnFemaleBg = null;
        this.mContainer = null;
        this.mValue = 0;
        init(context);
        RbxFontHelper.setCustomFont((TextView) findViewById(R.id.rbxGenderText), context, attrs);
    }

    private void init(Context c) {
        LayoutInflater.from(c).inflate(R.layout.rbx_gender_picker, (ViewGroup) getRootView());
        this.mBtnMale = (RbxButton) findViewById(R.id.rbxGenderBtnMale);
        this.mBtnFemale = (RbxButton) findViewById(R.id.rbxGenderBtnFemale);
        this.mBtnMaleBg = (ImageView) findViewById(R.id.rbxGenderBtnMaleBg);
        this.mBtnFemaleBg = (ImageView) findViewById(R.id.rbxGenderBtnFemaleBg);
        this.mContainer = (LinearLayout) findViewById(R.id.rbxGenderContainer);
        setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxGenderPicker.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                RbxGenderPicker.this.resetGender();
            }
        });
        this.mBtnMale.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxGenderPicker.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (RbxGenderPicker.this.mValue != 1) {
                    RbxGenderPicker.this.mBtnMaleBg.setImageResource(R.drawable.icon_male_on);
                    RbxGenderPicker.this.mBtnFemaleBg.setImageResource(R.drawable.icon_female);
                    RbxGenderPicker.this.mValue = 1;
                    RbxGenderPicker.this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full_success);
                    return;
                }
                RbxGenderPicker.this.resetGender();
            }
        });
        this.mBtnFemale.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxGenderPicker.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (RbxGenderPicker.this.mValue != 2) {
                    RbxGenderPicker.this.mBtnMaleBg.setImageResource(R.drawable.icon_male);
                    RbxGenderPicker.this.mBtnFemaleBg.setImageResource(R.drawable.icon_female_on);
                    RbxGenderPicker.this.mValue = 2;
                    RbxGenderPicker.this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full_success);
                    return;
                }
                RbxGenderPicker.this.resetGender();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetGender() {
        this.mValue = 0;
        this.mBtnFemaleBg.setImageResource(R.drawable.icon_female);
        this.mBtnMaleBg.setImageResource(R.drawable.icon_male);
        this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full);
    }

    public void setError() {
        this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full_error);
    }

    public int getValue() {
        return this.mValue;
    }

    public void lock() {
        AlphaAnimation alpha = RbxAnimHelper.lockAnimation(this);
        startAnimation(alpha);
        View.OnTouchListener consumeTouch = new View.OnTouchListener() { // from class: com.native.client.components.RbxGenderPicker.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        };
        this.mBtnFemale.setOnTouchListener(consumeTouch);
        this.mBtnMale.setOnTouchListener(consumeTouch);
    }

    public void unlock() {
        AlphaAnimation alpha = RbxAnimHelper.unlockAnimation(this);
        startAnimation(alpha);
        this.mBtnFemale.setOnTouchListener(null);
        this.mBtnMale.setOnTouchListener(null);
    }
}
