package com.native.client.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.native.client.R;

/* JADX INFO: loaded from: classes.dex */
public class RbxProgressButton extends RelativeLayout {
    private String DEFAULT_BUTTON_TEXT;
    private final int DEFAULT_BUTTON_TEXT_COLOR;
    private final int DEFAULT_BUTTON_TEXT_SIZE;
    private final int DEFAULT_HIDE_DURATION;
    private String DEFAULT_PROGRESS_TEXT;
    private final int DEFAULT_PROGRESS_TEXT_COLOR;
    private final int DEFAULT_PROGRESS_TEXT_SIZE;
    private final int DEFAULT_REVEAL_DURATION;
    private RbxButton mButton;
    private LinearLayout mContainer;
    private String mNewProgressText;
    private OnRbxClicked mOnRbxClickedListener;
    private ProgressBar mProgressSpinner;
    private TextView mProgressText;
    private STATE_COMMAND mQueuedCommand;
    private STATE mViewState;
    RbxRipple ripple;

    public enum STATE {
        BUTTON,
        ANIMATING,
        PROGRESS
    }

    public enum STATE_COMMAND {
        SHOW_BUTTON,
        SHOW_PROGRESS
    }

    public RbxProgressButton(Context context) {
        super(context);
        this.mButton = null;
        this.mProgressText = null;
        this.mProgressSpinner = null;
        this.mContainer = null;
        this.mOnRbxClickedListener = null;
        this.mViewState = STATE.BUTTON;
        this.mQueuedCommand = null;
        this.mNewProgressText = null;
        this.DEFAULT_PROGRESS_TEXT = null;
        this.DEFAULT_HIDE_DURATION = 150;
        this.DEFAULT_REVEAL_DURATION = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.DEFAULT_PROGRESS_TEXT_SIZE = 25;
        this.DEFAULT_PROGRESS_TEXT_COLOR = 16711680;
        this.DEFAULT_BUTTON_TEXT_SIZE = 25;
        this.DEFAULT_BUTTON_TEXT_COLOR = 16711680;
        this.ripple = null;
    }

    public RbxProgressButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mButton = null;
        this.mProgressText = null;
        this.mProgressSpinner = null;
        this.mContainer = null;
        this.mOnRbxClickedListener = null;
        this.mViewState = STATE.BUTTON;
        this.mQueuedCommand = null;
        this.mNewProgressText = null;
        this.DEFAULT_PROGRESS_TEXT = null;
        this.DEFAULT_HIDE_DURATION = 150;
        this.DEFAULT_REVEAL_DURATION = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.DEFAULT_PROGRESS_TEXT_SIZE = 25;
        this.DEFAULT_PROGRESS_TEXT_COLOR = 16711680;
        this.DEFAULT_BUTTON_TEXT_SIZE = 25;
        this.DEFAULT_BUTTON_TEXT_COLOR = 16711680;
        this.ripple = null;
        init(attrs);
    }

    public RbxProgressButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mButton = null;
        this.mProgressText = null;
        this.mProgressSpinner = null;
        this.mContainer = null;
        this.mOnRbxClickedListener = null;
        this.mViewState = STATE.BUTTON;
        this.mQueuedCommand = null;
        this.mNewProgressText = null;
        this.DEFAULT_PROGRESS_TEXT = null;
        this.DEFAULT_HIDE_DURATION = 150;
        this.DEFAULT_REVEAL_DURATION = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.DEFAULT_PROGRESS_TEXT_SIZE = 25;
        this.DEFAULT_PROGRESS_TEXT_COLOR = 16711680;
        this.DEFAULT_BUTTON_TEXT_SIZE = 25;
        this.DEFAULT_BUTTON_TEXT_COLOR = 16711680;
        this.ripple = null;
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        inflate(getContext(), R.layout.rbx_button_progress, this);
        TypedArray a2 = getContext().obtainStyledAttributes(attrs, R.styleable.RbxProgressButton);
        this.DEFAULT_BUTTON_TEXT = a2.getString(0);
        this.DEFAULT_PROGRESS_TEXT = a2.getString(1);
        if (this.DEFAULT_BUTTON_TEXT == null) {
            this.DEFAULT_BUTTON_TEXT = "NO BUTTON TEXT";
        }
        if (this.DEFAULT_PROGRESS_TEXT == null) {
            this.DEFAULT_PROGRESS_TEXT = "Working";
        }
        this.mButton = (RbxButton) findViewById(R.id.rbxProgressBtnRbxBtn);
        this.mProgressText = (TextView) findViewById(R.id.rbxProgressBtnProgressText);
        this.mProgressSpinner = (ProgressBar) findViewById(R.id.rbxProgressBtnProgressBar);
        this.mContainer = (LinearLayout) findViewById(R.id.rbxProgressBtnProgressContainer);
        this.mButton.setText(this.DEFAULT_BUTTON_TEXT);
        this.mProgressText.setText(this.DEFAULT_PROGRESS_TEXT);
        RbxFontHelper.setCustomFont(this.mProgressText, getContext(), attrs);
        this.mProgressText.setTextSize(0, a2.getDimension(3, 25.0f));
        this.mProgressText.setTextColor(a2.getColor(2, 16711680));
        RbxFontHelper.setCustomFont(this.mButton, getContext(), attrs);
        this.mButton.setTextSize(0, a2.getDimension(5, 25.0f));
        this.mButton.setTextColor(a2.getColor(4, 16711680));
        this.mButton.setContentDescription(getContentDescription());
        this.mContainer.setVisibility(4);
        this.ripple = new RbxRipple(this, attrs);
        this.ripple.setStartColor(a2.getColor(7, getResources().getColor(R.color.RbxGray4)));
        this.mButton.setBackgroundResource(a2.getResourceId(6, R.drawable.rbx_drawable_flat_button_progress_blue));
        setBackgroundResource(a2.getResourceId(6, R.drawable.rbx_drawable_flat_button_progress_blue));
        setButtonClickListener();
        a2.recycle();
    }

    public STATE getCurrentState() {
        return this.mViewState;
    }

    public void toggleState(STATE_COMMAND newState) {
        switch (newState) {
            case SHOW_BUTTON:
                animateToDefaultButton();
                break;
            case SHOW_PROGRESS:
                animateToDefaultProgress();
                break;
        }
    }

    public void toggleState(STATE_COMMAND newState, int newStringId) {
        switch (newState) {
            case SHOW_BUTTON:
                animateToCustomButton(newStringId);
                break;
            case SHOW_PROGRESS:
                animateToCustomProgress(newStringId);
                break;
        }
    }

    public void toggleState(STATE_COMMAND newState, String newString) {
        switch (newState) {
            case SHOW_BUTTON:
                animateToCustomButton(newString);
                break;
            case SHOW_PROGRESS:
                animateToCustomProgress(newString);
                break;
        }
    }

    private void animateToCustomButton(String newString) {
        this.mButton.setText(newString);
        animateToButton();
    }

    private void animateToCustomButton(int newStringId) {
        this.mButton.setText(newStringId);
        animateToButton();
    }

    private void animateToDefaultButton() {
        this.mButton.setText(this.DEFAULT_BUTTON_TEXT);
        animateToButton();
    }

    private void animateToButton() {
        if (this.mViewState == STATE.PROGRESS) {
            this.mViewState = STATE.ANIMATING;
            final AlphaAnimation buttonReveal = new AlphaAnimation(0.0f, 1.0f);
            buttonReveal.setDuration(200L);
            buttonReveal.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mViewState = STATE.BUTTON;
                    RbxProgressButton.this.setButtonClickListener();
                    RbxProgressButton.this.processQueuedCommand();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            AlphaAnimation progressHide = new AlphaAnimation(1.0f, 0.0f);
            progressHide.setDuration(150L);
            this.mContainer.startAnimation(progressHide);
            progressHide.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mContainer.setVisibility(4);
                    RbxProgressButton.this.mButton.setVisibility(0);
                    RbxProgressButton.this.mButton.startAnimation(buttonReveal);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            return;
        }
        if (this.mViewState == STATE.ANIMATING) {
            queueStateChange(STATE_COMMAND.SHOW_BUTTON);
        }
    }

    private void queueStateChange(STATE_COMMAND newCommand) {
        this.mQueuedCommand = newCommand;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processQueuedCommand() {
        if (this.mQueuedCommand != null) {
            switch (this.mQueuedCommand) {
                case SHOW_BUTTON:
                    animateToButton();
                    break;
                case SHOW_PROGRESS:
                    animateToProgress();
                    break;
            }
            this.mQueuedCommand = null;
        }
    }

    private void animateToCustomProgress(int newStringId) {
        if (this.mViewState == STATE.PROGRESS) {
            this.mNewProgressText = getResources().getString(newStringId);
        } else {
            this.mProgressText.setText(newStringId);
        }
        if (this.mNewProgressText == null) {
            this.mNewProgressText = getResources().getString(R.string.Working);
        }
        animateToProgress();
    }

    private void animateToCustomProgress(String newString) {
        if (this.mViewState == STATE.PROGRESS) {
            this.mNewProgressText = newString;
        } else {
            this.mProgressText.setText(newString);
        }
        animateToProgress();
    }

    private void animateToDefaultProgress() {
        if (this.mViewState == STATE.PROGRESS) {
            this.mNewProgressText = this.DEFAULT_PROGRESS_TEXT;
        } else {
            this.mProgressText.setText(this.DEFAULT_PROGRESS_TEXT);
        }
        animateToProgress();
    }

    private void animateToProgress() {
        if (this.mViewState == STATE.BUTTON) {
            this.mViewState = STATE.ANIMATING;
            final AlphaAnimation progressReveal = new AlphaAnimation(0.0f, 1.0f);
            progressReveal.setDuration(200L);
            progressReveal.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mViewState = STATE.PROGRESS;
                    RbxProgressButton.this.setContainerClickListener();
                    RbxProgressButton.this.processQueuedCommand();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            AlphaAnimation buttonHide = new AlphaAnimation(1.0f, 0.0f);
            buttonHide.setDuration(150L);
            this.mButton.startAnimation(buttonHide);
            buttonHide.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mButton.setVisibility(4);
                    RbxProgressButton.this.mContainer.setVisibility(0);
                    RbxProgressButton.this.mContainer.startAnimation(progressReveal);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            return;
        }
        if (this.mViewState == STATE.PROGRESS) {
            this.mViewState = STATE.ANIMATING;
            final AlphaAnimation textReveal = new AlphaAnimation(0.0f, 1.0f);
            textReveal.setDuration(200L);
            textReveal.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mViewState = STATE.PROGRESS;
                    RbxProgressButton.this.setContainerClickListener();
                    RbxProgressButton.this.processQueuedCommand();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            AlphaAnimation textHide = new AlphaAnimation(1.0f, 0.0f);
            textHide.setDuration(150L);
            this.mProgressText.startAnimation(textHide);
            textHide.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.components.RbxProgressButton.6
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RbxProgressButton.this.mProgressText.setText(RbxProgressButton.this.mNewProgressText != null ? RbxProgressButton.this.mNewProgressText : RbxProgressButton.this.DEFAULT_PROGRESS_TEXT);
                    RbxProgressButton.this.mNewProgressText = null;
                    RbxProgressButton.this.mProgressText.startAnimation(textReveal);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            return;
        }
        if (this.mViewState == STATE.ANIMATING && this.mProgressText != null && this.mNewProgressText != null && !this.mNewProgressText.equals(this.mProgressText)) {
            queueStateChange(STATE_COMMAND.SHOW_PROGRESS);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.ripple.onTouch(event);
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.ripple.draw(canvas);
    }

    public void setOnRbxClickedListener(OnRbxClicked l) {
        this.mOnRbxClickedListener = l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonClickListener() {
        this.mContainer.setOnClickListener(null);
        this.mProgressText.setOnClickListener(null);
        this.mButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxProgressButton.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (RbxProgressButton.this.mOnRbxClickedListener != null) {
                    RbxProgressButton.this.mOnRbxClickedListener.onClick(v);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContainerClickListener() {
        this.mButton.setOnClickListener(null);
        this.mContainer.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxProgressButton.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (RbxProgressButton.this.mOnRbxClickedListener != null) {
                    RbxProgressButton.this.mOnRbxClickedListener.onClick(v);
                }
            }
        });
        this.mProgressText.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.components.RbxProgressButton.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (RbxProgressButton.this.mOnRbxClickedListener != null) {
                    RbxProgressButton.this.mOnRbxClickedListener.onClick(v);
                }
            }
        });
    }
}
