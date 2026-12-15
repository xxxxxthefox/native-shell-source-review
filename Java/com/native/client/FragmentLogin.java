package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.native.client.components.OnRbxClicked;
import com.native.client.components.RbxButton;
import com.native.client.components.RbxEditText;
import com.native.client.components.RbxProgressButton;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.SessionManager;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLogin extends DialogFragment implements NotificationManager.Observer {
    public static final String FRAGMENT_TAG = "login_window";
    private static String ctx = "login";
    private RbxButton mCancelButton;
    private EditText mUsernameEditText;
    private RbxEditText mUsernameField;
    private EditText mPasswordEditText = null;
    private RbxEditText mPasswordField = null;
    private RbxButton mSignupButton = null;
    private RbxProgressButton mLoginButton = null;
    private View mViewRef = null;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!NativeSettings.isPhone()) {
            setStyle(1, getTheme());
        } else {
            setStyle(0, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_login_card_phone : R.layout.fragment_login_card_tablet;
        View view = inflater.inflate(R.layout.fragment_login_new, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_login_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_login_card_inner_container);
        inflater.inflate(R.layout.fragment_login_card_common, innerContainer);
        LinearLayout bg = (LinearLayout) view.findViewById(R.id.fragment_login_background);
        bg.setOnClickListener(null);
        SessionManager sessionManager = SessionManager.getInstance();
        this.mUsernameField = (RbxEditText) view.findViewById(R.id.fragment_login_username);
        this.mUsernameEditText = this.mUsernameField.getTextBox();
        this.mUsernameEditText.setImeOptions(5);
        this.mUsernameEditText.setText(sessionManager.getUsername());
        this.mUsernameEditText.requestFocus();
        this.mViewRef = view;
        Utils.showKeyboard(this.mViewRef, this.mUsernameEditText);
        this.mPasswordField = (RbxEditText) view.findViewById(R.id.fragment_login_password);
        this.mPasswordEditText = this.mPasswordField.getTextBox();
        this.mPasswordEditText.setImeOptions(6);
        this.mPasswordEditText.setText(sessionManager.getPassword());
        this.mPasswordEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentLogin.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 2 && actionId != 6) {
                    return false;
                }
                FragmentLogin.this.onLoginButtonClick();
                return true;
            }
        });
        this.mCancelButton = (RbxButton) view.findViewById(R.id.fragment_login_btn_cancel);
        this.mCancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentLogin.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentLogin.this.closeDialog();
            }
        });
        this.mLoginButton = (RbxProgressButton) view.findViewById(R.id.fragment_login_btn_login);
        this.mLoginButton.setOnRbxClickedListener(new OnRbxClicked() { // from class: com.native.client.FragmentLogin.3
            @Override // com.native.client.components.OnRbxClicked
            public void onClick(View v) {
                FragmentLogin.this.onLoginButtonClick();
            }
        });
        this.mSignupButton = (RbxButton) view.findViewById(R.id.fragment_login_btn_signup);
        this.mSignupButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentLogin.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentLogin.this.switchToSignup();
            }
        });
        return view;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        NotificationManager.getInstance().addObserver(this);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
        NotificationManager.getInstance().removerObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginButtonClick() {
        this.mUsernameEditText.clearFocus();
        this.mPasswordEditText.clearFocus();
        this.mLoginButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.SignupValidating);
        Utils.hideKeyboard(this.mViewRef);
        lockFields();
        Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentLogin.5
            @Override // java.lang.Runnable
            public void run() {
                RbxAnalytics.fireButtonClick(FragmentLogin.ctx, "submit");
                String username = FragmentLogin.this.mUsernameEditText.getText().toString();
                if (username.isEmpty()) {
                    FragmentLogin.this.unlockFields();
                    FragmentLogin.this.mUsernameField.showErrorText(R.string.SignupNoUsername);
                    return;
                }
                FragmentLogin.this.mUsernameField.reset();
                String password = FragmentLogin.this.mPasswordEditText.getText().toString();
                if (password.isEmpty()) {
                    FragmentLogin.this.unlockFields();
                    FragmentLogin.this.mPasswordField.showErrorText(R.string.SignupNoPassword);
                    FragmentLogin.this.mPasswordEditText.requestFocus();
                    Utils.showKeyboard(FragmentLogin.this.mViewRef, FragmentLogin.this.mPasswordEditText);
                    return;
                }
                FragmentLogin.this.mPasswordField.reset();
                SessionManager.getInstance().doLoginFromStart(username, password, (NativeActivity) FragmentLogin.this.getActivity());
            }
        }, 500L);
    }

    public void closeDialog() {
        if (!SessionManager.getInstance().getIsLoggedIn()) {
            RbxAnalytics.fireButtonClick(ctx, "close");
        }
        Utils.hideKeyboard(this.mViewRef);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        ft.remove(this);
        ft.commit();
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParams) {
        switch (notificationId) {
            case 1:
                if (SessionManager.getInstance().getIsLoggedIn()) {
                    closeDialog();
                }
                break;
            case 5:
                stopLoginActivity();
                break;
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (!SessionManager.getInstance().getIsLoggedIn()) {
            RbxAnalytics.fireButtonClick(ctx, "close");
        }
    }

    public void showLoginActivity() {
        this.mLoginButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.LoggingIn);
    }

    public void stopLoginActivity() {
        this.mLoginButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        unlockFields();
    }

    public void lockFields() {
        this.mUsernameField.lock();
        this.mPasswordField.lock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockFields() {
        this.mLoginButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        this.mUsernameField.unlock();
        this.mPasswordField.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchToSignup() {
        RbxAnalytics.fireButtonClick(ctx, "signup");
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_right, R.animator.slide_out_to_left);
        FragmentSignUp fragment = new FragmentSignUp();
        ft.hide(this);
        ft.replace(Utils.getCurrentActivityId(getActivity()), fragment, FragmentSignUp.FRAGMENT_TAG);
        ft.commit();
    }
}
