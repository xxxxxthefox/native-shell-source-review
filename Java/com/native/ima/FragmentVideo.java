package com.native.ima;

import android.app.DialogFragment;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.native.client.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentVideo extends DialogFragment {
    private LinearLayout mVideoExampleLayout;
    private AdPlayerController mVideoPlayerController;
    private String mGoogleAdUrl = null;
    private final String TAG = "RbxIMA_FragmentVideo";

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_video, container, false);
        initUi(rootView);
        Bundle args = getArguments();
        if (args != null) {
            this.mGoogleAdUrl = args.getString("GoogleUrl");
        }
        return rootView;
    }

    public void loadVideo() {
        String url = (this.mGoogleAdUrl == null || this.mGoogleAdUrl.equals("")) ? getResources().getString(R.string.GoogleAdTagUrl) : this.mGoogleAdUrl;
        Log.i("RbxIMA_FragmentVideo", "mGoogleAdUrl: " + this.mGoogleAdUrl + " | url: " + url);
        this.mVideoPlayerController.setAdTagUrl(url);
        this.mVideoPlayerController.requestAndPlayAds();
    }

    private void initUi(View rootView) {
        AdPlayer mVideoPlayerWithAdPlayback = (AdPlayer) rootView.findViewById(R.id.videoPlayerWithAdPlayback);
        this.mVideoPlayerController = new AdPlayerController(getActivity(), mVideoPlayerWithAdPlayback, "en");
    }

    public void makeFullscreen(boolean isFullscreen) {
        for (int i = 0; i < this.mVideoExampleLayout.getChildCount(); i++) {
            View view = this.mVideoExampleLayout.getChildAt(i);
            if (view.getId() != R.id.videoContainer) {
                if (isFullscreen) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(0);
                }
            }
        }
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        loadVideo();
    }
}
