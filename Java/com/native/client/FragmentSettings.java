package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.native.client.components.RbxButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSettings extends DialogFragment {
    public static final String FRAGMENT_TAG = "settings_window";
    private ProgressDialog mProgressSpinner;
    private String TAG = "FragmentSettings";
    private String ctx = "settings";
    private RbxButton connectFacebookBtn = null;
    private View mViewRef = null;
    private RbxButton mChangeEmailBtn = null;
    private RbxButton mChangePasswordBtn = null;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, getTheme());
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        RbxAnalytics.fireScreenLoaded(this.ctx);
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_settings_card_phone : R.layout.fragment_settings_card_tablet;
        View view = inflater.inflate(R.layout.fragment_settings_new2, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_settings_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_settings_card_inner_container);
        inflater.inflate(R.layout.fragment_settings_card_common, innerContainer);
        view.findViewById(R.id.fragment_settings_background).setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSettings.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.connectFacebookBtn = (RbxButton) view.findViewById(R.id.fragment_settings_facebook_btn);
        this.mChangeEmailBtn = (RbxButton) view.findViewById(R.id.fragment_settings_email_btn);
        this.mChangePasswordBtn = (RbxButton) view.findViewById(R.id.fragment_settings_password_btn);
        RbxButton cancelBtn = (RbxButton) view.findViewById(R.id.fragment_settings_cancel_btn);
        this.mChangeEmailBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSettings.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FragmentTransaction ft = FragmentSettings.this.getFragmentManager().beginTransaction();
                ft.setCustomAnimations(R.animator.slide_in_from_right, R.animator.slide_out_to_left);
                FragmentChangeEmail fragment = new FragmentChangeEmail();
                ft.replace(Utils.getCurrentActivityId(FragmentSettings.this.getActivity()), fragment, FragmentChangeEmail.FRAGMENT_TAG);
                ft.commit();
            }
        });
        this.mChangePasswordBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSettings.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FragmentTransaction ft = FragmentSettings.this.getFragmentManager().beginTransaction();
                ft.setCustomAnimations(R.animator.slide_in_from_right, R.animator.slide_out_to_left);
                FragmentChangePassword fragment = new FragmentChangePassword();
                ft.replace(Utils.getCurrentActivityId(FragmentSettings.this.getActivity()), fragment, FragmentChangePassword.FRAGMENT_TAG);
                ft.commit();
            }
        });
        if (AndroidAppSettings.EnableFacebookAuth()) {
            view.findViewById(R.id.fragment_settings_facebook_container).setVisibility(0);
            updateFacebookButton();
            this.connectFacebookBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSettings.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SocialManager.getInstance().facebookConnectOrDisconnectStart(FragmentSettings.this.ctx);
                }
            });
        } else {
            view.findViewById(R.id.fragment_settings_facebook_container).setVisibility(8);
        }
        this.mViewRef = view;
        cancelBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSettings.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FragmentSettings.this.closeDialog();
            }
        });
        try {
            this.mProgressSpinner = new ProgressDialog(getActivity());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return view;
    }

    public void updateFacebookButton() {
        if (SocialManager.isConnectedFacebook) {
            this.connectFacebookBtn.setText("Disconnect");
        } else {
            this.connectFacebookBtn.setText("Connect");
        }
    }

    public void closeDialog() {
        RbxAnalytics.fireButtonClick(this.ctx, "close");
        getActivity().getFragmentManager().beginTransaction().setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom).remove(this).commit();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        checkNotifications();
    }

    public void checkNotifications() {
        if (NativeSettings.isEmailNotificationEnabled() && NativeSettings.getUserEmail().isEmpty()) {
            this.mViewRef.findViewById(R.id.fragment_settings_email_alert).setVisibility(0);
            this.mChangeEmailBtn.setTextColor(getResources().getColor(R.color.RbxRed1));
            this.mChangeEmailBtn.setBackgroundResource(R.drawable.rbx_bg_flat_button_red);
        } else {
            this.mViewRef.findViewById(R.id.fragment_settings_email_alert).setVisibility(4);
            this.mChangeEmailBtn.setTextColor(getResources().getColor(R.color.black));
            this.mChangeEmailBtn.setBackgroundResource(R.drawable.rbx_drawable_flat_button_white);
        }
        if (NativeSettings.isPasswordNotificationEnabled() && !NativeSettings.userHasPassword) {
            this.mViewRef.findViewById(R.id.fragment_settings_password_alert).setVisibility(0);
            this.mChangePasswordBtn.setTextColor(getResources().getColor(R.color.RbxRed1));
            this.mChangePasswordBtn.setBackgroundResource(R.drawable.rbx_bg_flat_button_red);
        } else {
            this.mViewRef.findViewById(R.id.fragment_settings_password_alert).setVisibility(4);
            this.mChangePasswordBtn.setTextColor(getResources().getColor(R.color.black));
            this.mChangePasswordBtn.setBackgroundResource(R.drawable.rbx_drawable_flat_button_white);
        }
    }

    public void showSpinner(String message) {
        if (this.mProgressSpinner != null) {
            this.mProgressSpinner.setMessage(message);
            this.mProgressSpinner.show();
        }
    }

    public void closeSpinner() {
        if (this.mProgressSpinner != null) {
            this.mProgressSpinner.hide();
        }
    }
}
