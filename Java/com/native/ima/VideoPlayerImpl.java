package com.native.ima;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.widget.MediaController;
import android.widget.VideoView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VideoPlayerImpl extends VideoView implements VideoPlayer {
    private MediaController mMediaController;
    private PlaybackState mPlaybackState;
    private final List<VideoPlayer.PlayerCallback> mVideoPlayerCallbacks;

    private enum PlaybackState {
        STOPPED,
        PAUSED,
        PLAYING
    }

    public VideoPlayerImpl(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mVideoPlayerCallbacks = new ArrayList(1);
        init();
    }

    public VideoPlayerImpl(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mVideoPlayerCallbacks = new ArrayList(1);
        init();
    }

    public VideoPlayerImpl(Context context) {
        super(context);
        this.mVideoPlayerCallbacks = new ArrayList(1);
        init();
    }

    private void init() {
        this.mPlaybackState = PlaybackState.STOPPED;
        this.mMediaController = new MediaController(getContext());
        this.mMediaController.setAnchorView(this);
        enablePlaybackControls();
        super.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.native.ima.VideoPlayerImpl.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                VideoPlayerImpl.this.disablePlaybackControls();
                mediaPlayer.reset();
                mediaPlayer.setDisplay(VideoPlayerImpl.this.getHolder());
                VideoPlayerImpl.this.enablePlaybackControls();
                VideoPlayerImpl.this.mPlaybackState = PlaybackState.STOPPED;
                for (VideoPlayer.PlayerCallback callback : VideoPlayerImpl.this.mVideoPlayerCallbacks) {
                    callback.onCompleted();
                }
            }
        });
        super.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.native.ima.VideoPlayerImpl.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int what, int extra) {
                VideoPlayerImpl.this.mPlaybackState = PlaybackState.STOPPED;
                for (VideoPlayer.PlayerCallback callback : VideoPlayerImpl.this.mVideoPlayerCallbacks) {
                    callback.onError();
                }
                return true;
            }
        });
    }

    @Override // android.widget.VideoView
    public void setOnCompletionListener(MediaPlayer.OnCompletionListener listener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.widget.VideoView
    public void setOnErrorListener(MediaPlayer.OnErrorListener listener) {
        throw new UnsupportedOperationException();
    }

    @Override // com.native.ima.VideoPlayer
    public void play() {
        start();
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void start() {
        super.start();
        PlaybackState oldPlaybackState = this.mPlaybackState;
        this.mPlaybackState = PlaybackState.PLAYING;
        switch (oldPlaybackState) {
            case STOPPED:
                for (VideoPlayer.PlayerCallback callback : this.mVideoPlayerCallbacks) {
                    callback.onPlay();
                }
                break;
            case PAUSED:
                for (VideoPlayer.PlayerCallback callback2 : this.mVideoPlayerCallbacks) {
                    callback2.onResume();
                }
                break;
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl, com.native.ima.VideoPlayer
    public void pause() {
        super.pause();
        this.mPlaybackState = PlaybackState.PAUSED;
        for (VideoPlayer.PlayerCallback callback : this.mVideoPlayerCallbacks) {
            callback.onPause();
        }
    }

    @Override // android.widget.VideoView, com.native.ima.VideoPlayer
    public void stopPlayback() {
        super.stopPlayback();
        this.mPlaybackState = PlaybackState.STOPPED;
    }

    @Override // com.native.ima.VideoPlayer
    public void disablePlaybackControls() {
        setMediaController(null);
    }

    @Override // com.native.ima.VideoPlayer
    public void enablePlaybackControls() {
        setMediaController(this.mMediaController);
    }

    @Override // com.native.ima.VideoPlayer
    public void addPlayerCallback(VideoPlayer.PlayerCallback callback) {
        this.mVideoPlayerCallbacks.add(callback);
    }

    @Override // com.native.ima.VideoPlayer
    public void removePlayerCallback(VideoPlayer.PlayerCallback callback) {
        this.mVideoPlayerCallbacks.remove(callback);
    }
}
