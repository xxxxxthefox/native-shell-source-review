package com.native.ima;

/* JADX INFO: loaded from: classes.dex */
public interface VideoPlayer {

    public interface PlayerCallback {
        void onCompleted();

        void onError();

        void onPause();

        void onPlay();

        void onResume();
    }

    void addPlayerCallback(PlayerCallback playerCallback);

    void disablePlaybackControls();

    void enablePlaybackControls();

    int getCurrentPosition();

    int getDuration();

    void pause();

    void play();

    void removePlayerCallback(PlayerCallback playerCallback);

    void seekTo(int i);

    void setVideoPath(String str);

    void stopPlayback();
}
