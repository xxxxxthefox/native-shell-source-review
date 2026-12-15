package com.native.ima;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.native.client.ActivityGlView;
import com.native.client.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AdPlayer extends RelativeLayout {
    private String TAG;
    private final List<VideoAdPlayer.VideoAdPlayerCallback> mAdCallbacks;
    private AdPlayer mAdPlayer;
    private ViewGroup mAdUiContainer;
    private ContentProgressProvider mContentProgressProvider;
    private boolean mIsAdDisplayed;
    private OnContentCompleteListener mOnContentCompleteListener;
    private VideoAdPlayer mVideoAdPlayer;
    private VideoPlayer mVideoPlayer;

    public interface OnContentCompleteListener {
        void onContentComplete();
    }

    public AdPlayer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.TAG = "RbxIMA_AdPlayer";
        this.mAdCallbacks = new ArrayList(1);
    }

    public AdPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.TAG = "RbxIMA_AdPlayer";
        this.mAdCallbacks = new ArrayList(1);
    }

    public AdPlayer(Context context) {
        super(context);
        this.TAG = "RbxIMA_AdPlayer";
        this.mAdCallbacks = new ArrayList(1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void init() {
        this.mIsAdDisplayed = false;
        this.mVideoPlayer = (VideoPlayer) getRootView().findViewById(R.id.videoPlayer);
        this.mAdUiContainer = (ViewGroup) getRootView().findViewById(R.id.adUiContainer);
        this.mVideoAdPlayer = new VideoAdPlayer() { // from class: com.native.ima.AdPlayer.1
            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void playAd() {
                AdPlayer.this.mIsAdDisplayed = true;
                AdPlayer.this.mVideoPlayer.play();
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void loadAd(String url) {
                AdPlayer.this.mIsAdDisplayed = true;
                AdPlayer.this.mVideoPlayer.setVideoPath(url);
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void stopAd() {
                AdPlayer.this.mVideoPlayer.stopPlayback();
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void pauseAd() {
                AdPlayer.this.mVideoPlayer.pause();
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void resumeAd() {
                playAd();
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
                AdPlayer.this.mAdCallbacks.add(videoAdPlayerCallback);
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
            public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
                AdPlayer.this.mAdCallbacks.remove(videoAdPlayerCallback);
            }

            @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
            public VideoProgressUpdate getAdProgress() {
                if (AdPlayer.this.mIsAdDisplayed && AdPlayer.this.mVideoPlayer.getDuration() > 0) {
                    return new VideoProgressUpdate(AdPlayer.this.mVideoPlayer.getCurrentPosition(), AdPlayer.this.mVideoPlayer.getDuration());
                }
                return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
            }
        };
        this.mContentProgressProvider = new ContentProgressProvider() { // from class: com.native.ima.AdPlayer.2
            @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
            public VideoProgressUpdate getContentProgress() {
                if (!AdPlayer.this.mIsAdDisplayed && AdPlayer.this.mVideoPlayer.getDuration() > 0) {
                    return new VideoProgressUpdate(AdPlayer.this.mVideoPlayer.getCurrentPosition(), AdPlayer.this.mVideoPlayer.getDuration());
                }
                return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
            }
        };
        this.mVideoPlayer.addPlayerCallback(new VideoPlayer.PlayerCallback() { // from class: com.native.ima.AdPlayer.3
            @Override // com.native.ima.VideoPlayer.PlayerCallback
            public void onPlay() {
                if (AdPlayer.this.mIsAdDisplayed) {
                    for (VideoAdPlayer.VideoAdPlayerCallback callback : AdPlayer.this.mAdCallbacks) {
                        callback.onPlay();
                    }
                }
            }

            @Override // com.native.ima.VideoPlayer.PlayerCallback
            public void onPause() {
                if (AdPlayer.this.mIsAdDisplayed) {
                    for (VideoAdPlayer.VideoAdPlayerCallback callback : AdPlayer.this.mAdCallbacks) {
                        callback.onPause();
                    }
                }
            }

            @Override // com.native.ima.VideoPlayer.PlayerCallback
            public void onResume() {
                if (AdPlayer.this.mIsAdDisplayed) {
                    for (VideoAdPlayer.VideoAdPlayerCallback callback : AdPlayer.this.mAdCallbacks) {
                        callback.onResume();
                    }
                }
            }

            @Override // com.native.ima.VideoPlayer.PlayerCallback
            public void onError() {
                if (AdPlayer.this.mIsAdDisplayed) {
                    for (VideoAdPlayer.VideoAdPlayerCallback callback : AdPlayer.this.mAdCallbacks) {
                        callback.onError();
                    }
                }
            }

            @Override // com.native.ima.VideoPlayer.PlayerCallback
            public void onCompleted() {
                if (AdPlayer.this.mIsAdDisplayed) {
                    for (VideoAdPlayer.VideoAdPlayerCallback callback : AdPlayer.this.mAdCallbacks) {
                        callback.onEnded();
                    }
                    return;
                }
                if (AdPlayer.this.mOnContentCompleteListener != null) {
                    AdPlayer.this.mOnContentCompleteListener.onContentComplete();
                }
            }
        });
    }

    public void pauseContentForAdPlayback() {
        this.mVideoPlayer.disablePlaybackControls();
        this.mVideoPlayer.stopPlayback();
    }

    public void resumeContentAfterAdPlayback() {
        this.mIsAdDisplayed = false;
        ActivityGlView.removeGoogleAd();
    }

    public ViewGroup getAdUiContainer() {
        return this.mAdUiContainer;
    }

    public VideoAdPlayer getVideoAdPlayer() {
        return this.mVideoAdPlayer;
    }

    public ContentProgressProvider getContentProgressProvider() {
        return this.mContentProgressProvider;
    }
}
