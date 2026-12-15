package com.native.client;

import android.app.DialogFragment;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.native.client.components.RbxLinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class FragmentValuePage extends DialogFragment {
    private PAGE mPage;

    public enum PAGE {
        HOME,
        FRIENDS,
        MESSAGES,
        MORE,
        CATALOG,
        NONE
    }

    @Override // android.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int cardResource;
        View gameHubButton;
        Bundle args = getArguments();
        if (args != null) {
            this.mPage = (PAGE) args.get("page");
        } else {
            this.mPage = PAGE.NONE;
        }
        View view = inflater.inflate(R.layout.fragment_value_container, (ViewGroup) null);
        switch (this.mPage) {
            case HOME:
                cardResource = R.layout.fragment_value_home;
                break;
            case FRIENDS:
                cardResource = R.layout.fragment_value_friends;
                break;
            case MESSAGES:
                cardResource = R.layout.fragment_value_messages;
                break;
            case MORE:
                cardResource = R.layout.fragment_value_more;
                break;
            case CATALOG:
                cardResource = R.layout.fragment_value_catalog;
                break;
            default:
                cardResource = R.layout.fragment_value_error;
                break;
        }
        inflater.inflate(cardResource, (RbxLinearLayout) view.findViewById(R.id.fragment_value_card_container));
        if (this.mPage == PAGE.MORE && (gameHubButton = view.findViewById(R.id.fragment_value_btn_gamehub)) != null) {
            gameHubButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentValuePage.1
                @Override // android.view.View.OnClickListener
                public void onClick(View buttonView) {
                    ActivityGameHub.launch(FragmentValuePage.this.getActivity());
                }
            });
        }
        return view;
    }
}
