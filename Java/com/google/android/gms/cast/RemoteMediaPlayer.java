package com.google.android.gms.cast;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzjr;
import com.google.android.gms.internal.zzju;
import com.google.android.gms.internal.zzkd;
import com.google.android.gms.internal.zzke;
import com.google.android.gms.internal.zzkf;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RemoteMediaPlayer implements Cast.MessageReceivedCallback {
    public static final int RESUME_STATE_PAUSE = 2;
    public static final int RESUME_STATE_PLAY = 1;
    public static final int RESUME_STATE_UNCHANGED = 0;
    public static final int STATUS_CANCELED = 2101;
    public static final int STATUS_FAILED = 2100;
    public static final int STATUS_REPLACED = 2103;
    public static final int STATUS_SUCCEEDED = 0;
    public static final int STATUS_TIMED_OUT = 2102;
    private OnMetadataUpdatedListener zzJu;
    private OnStatusUpdatedListener zzJv;
    private final Object zznh = new Object();
    private final zza zzJt = new zza();
    private final zzkd zzJs = new zzkd(null) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.1
        @Override // com.google.android.gms.internal.zzkd
        protected void onMetadataUpdated() {
            RemoteMediaPlayer.this.onMetadataUpdated();
        }

        @Override // com.google.android.gms.internal.zzkd
        protected void onStatusUpdated() {
            RemoteMediaPlayer.this.onStatusUpdated();
        }
    };

    public interface MediaChannelResult extends Result {
        JSONObject getCustomData();
    }

    public interface OnMetadataUpdatedListener {
        void onMetadataUpdated();
    }

    public interface OnStatusUpdatedListener {
        void onStatusUpdated();
    }

    private class zza implements zzke {
        private GoogleApiClient zzJJ;
        private long zzJK = 0;

        /* JADX INFO: renamed from: com.google.android.gms.cast.RemoteMediaPlayer$zza$zza, reason: collision with other inner class name */
        private final class C0021zza implements ResultCallback<Status> {
            private final long zzJL;

            C0021zza(long j) {
                this.zzJL = j;
            }

            @Override // com.google.android.gms.common.api.ResultCallback
            /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
            public void onResult(Status status) {
                if (status.isSuccess()) {
                    return;
                }
                RemoteMediaPlayer.this.zzJs.zzb(this.zzJL, status.getStatusCode());
            }
        }

        public zza() {
        }

        @Override // com.google.android.gms.internal.zzke
        public void zza(String str, String str2, long j, String str3) throws IOException {
            if (this.zzJJ == null) {
                throw new IOException("No GoogleApiClient available");
            }
            Cast.CastApi.sendMessage(this.zzJJ, str, str2).setResultCallback(new C0021zza(j));
        }

        public void zzb(GoogleApiClient googleApiClient) {
            this.zzJJ = googleApiClient;
        }

        @Override // com.google.android.gms.internal.zzke
        public long zzhk() {
            long j = this.zzJK + 1;
            this.zzJK = j;
            return j;
        }
    }

    private static abstract class zzb extends zzjr<MediaChannelResult> {
        zzkf zzJN;

        zzb(GoogleApiClient googleApiClient) {
            super(googleApiClient);
            this.zzJN = new zzkf() { // from class: com.google.android.gms.cast.RemoteMediaPlayer.zzb.1
                @Override // com.google.android.gms.internal.zzkf
                public void zza(long j, int i, Object obj) {
                    zzb.this.setResult(new zzc(new Status(i), obj instanceof JSONObject ? (JSONObject) obj : null));
                }

                @Override // com.google.android.gms.internal.zzkf
                public void zzn(long j) {
                    zzb.this.setResult(zzb.this.createFailedResult(new Status(2103)));
                }
            };
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
        public MediaChannelResult createFailedResult(final Status status) {
            return new MediaChannelResult() { // from class: com.google.android.gms.cast.RemoteMediaPlayer.zzb.2
                @Override // com.google.android.gms.cast.RemoteMediaPlayer.MediaChannelResult
                public JSONObject getCustomData() {
                    return null;
                }

                @Override // com.google.android.gms.common.api.Result
                public Status getStatus() {
                    return status;
                }
            };
        }
    }

    private static final class zzc implements MediaChannelResult {
        private final Status zzHb;
        private final JSONObject zzIX;

        zzc(Status status, JSONObject jSONObject) {
            this.zzHb = status;
            this.zzIX = jSONObject;
        }

        @Override // com.google.android.gms.cast.RemoteMediaPlayer.MediaChannelResult
        public JSONObject getCustomData() {
            return this.zzIX;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    public RemoteMediaPlayer() {
        this.zzJs.zza(this.zzJt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMetadataUpdated() {
        if (this.zzJu != null) {
            this.zzJu.onMetadataUpdated();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStatusUpdated() {
        if (this.zzJv != null) {
            this.zzJv.onStatusUpdated();
        }
    }

    public long getApproximateStreamPosition() {
        long approximateStreamPosition;
        synchronized (this.zznh) {
            approximateStreamPosition = this.zzJs.getApproximateStreamPosition();
        }
        return approximateStreamPosition;
    }

    public MediaInfo getMediaInfo() {
        MediaInfo mediaInfo;
        synchronized (this.zznh) {
            mediaInfo = this.zzJs.getMediaInfo();
        }
        return mediaInfo;
    }

    public MediaStatus getMediaStatus() {
        MediaStatus mediaStatus;
        synchronized (this.zznh) {
            mediaStatus = this.zzJs.getMediaStatus();
        }
        return mediaStatus;
    }

    public String getNamespace() {
        return this.zzJs.getNamespace();
    }

    public long getStreamDuration() {
        long streamDuration;
        synchronized (this.zznh) {
            streamDuration = this.zzJs.getStreamDuration();
        }
        return streamDuration;
    }

    public PendingResult<MediaChannelResult> load(GoogleApiClient apiClient, MediaInfo mediaInfo) {
        return load(apiClient, mediaInfo, true, 0L, null, null);
    }

    public PendingResult<MediaChannelResult> load(GoogleApiClient apiClient, MediaInfo mediaInfo, boolean autoplay) {
        return load(apiClient, mediaInfo, autoplay, 0L, null, null);
    }

    public PendingResult<MediaChannelResult> load(GoogleApiClient apiClient, MediaInfo mediaInfo, boolean autoplay, long playPosition) {
        return load(apiClient, mediaInfo, autoplay, playPosition, null, null);
    }

    public PendingResult<MediaChannelResult> load(GoogleApiClient apiClient, MediaInfo mediaInfo, boolean autoplay, long playPosition, JSONObject customData) {
        return load(apiClient, mediaInfo, autoplay, playPosition, null, customData);
    }

    public PendingResult<MediaChannelResult> load(final GoogleApiClient apiClient, final MediaInfo mediaInfo, final boolean autoplay, final long playPosition, final long[] activeTrackIds, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        RemoteMediaPlayer.this.zzJs.zza(this.zzJN, mediaInfo, autoplay, playPosition, activeTrackIds, customData);
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                    } finally {
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    @Override // com.google.android.gms.cast.Cast.MessageReceivedCallback
    public void onMessageReceived(CastDevice castDevice, String namespace, String message) {
        this.zzJs.zzaI(message);
    }

    public PendingResult<MediaChannelResult> pause(GoogleApiClient apiClient) {
        return pause(apiClient, null);
    }

    public PendingResult<MediaChannelResult> pause(final GoogleApiClient apiClient, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zza(this.zzJN, customData);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (Throwable th) {
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                            throw th;
                        }
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> play(GoogleApiClient apiClient) {
        return play(apiClient, null);
    }

    public PendingResult<MediaChannelResult> play(final GoogleApiClient apiClient, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.7
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zzc(this.zzJN, customData);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (Throwable th) {
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                            throw th;
                        }
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> requestStatus(final GoogleApiClient apiClient) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.11
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zza(this.zzJN);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (IOException e) {
                            setResult(createFailedResult(new Status(2100)));
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        }
                    } catch (Throwable th) {
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                        throw th;
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> seek(GoogleApiClient apiClient, long position) {
        return seek(apiClient, position, 0, null);
    }

    public PendingResult<MediaChannelResult> seek(GoogleApiClient apiClient, long position, int resumeState) {
        return seek(apiClient, position, resumeState, null);
    }

    public PendingResult<MediaChannelResult> seek(final GoogleApiClient apiClient, final long position, final int resumeState, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.8
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zza(this.zzJN, position, resumeState, customData);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (IOException e) {
                            setResult(createFailedResult(new Status(2100)));
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        }
                    } catch (Throwable th) {
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                        throw th;
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> setActiveMediaTracks(final GoogleApiClient apiClient, final long[] trackIds) {
        if (trackIds == null) {
            throw new IllegalArgumentException("trackIds cannot be null");
        }
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zza(this.zzJN, trackIds);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (Throwable th) {
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                            throw th;
                        }
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public void setOnMetadataUpdatedListener(OnMetadataUpdatedListener listener) {
        this.zzJu = listener;
    }

    public void setOnStatusUpdatedListener(OnStatusUpdatedListener listener) {
        this.zzJv = listener;
    }

    public PendingResult<MediaChannelResult> setStreamMute(GoogleApiClient apiClient, boolean muteState) {
        return setStreamMute(apiClient, muteState, null);
    }

    public PendingResult<MediaChannelResult> setStreamMute(final GoogleApiClient apiClient, final boolean muteState, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.10
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        RemoteMediaPlayer.this.zzJs.zza(this.zzJN, muteState, customData);
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                    } catch (IllegalStateException e2) {
                        setResult(createFailedResult(new Status(2100)));
                    } finally {
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> setStreamVolume(GoogleApiClient apiClient, double volume) throws IllegalArgumentException {
        return setStreamVolume(apiClient, volume, null);
    }

    public PendingResult<MediaChannelResult> setStreamVolume(final GoogleApiClient apiClient, final double volume, final JSONObject customData) throws IllegalArgumentException {
        if (Double.isInfinite(volume) || Double.isNaN(volume)) {
            throw new IllegalArgumentException("Volume cannot be " + volume);
        }
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.9
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            try {
                                RemoteMediaPlayer.this.zzJs.zza(this.zzJN, volume, customData);
                                RemoteMediaPlayer.this.zzJt.zzb(null);
                            } catch (Throwable th) {
                                RemoteMediaPlayer.this.zzJt.zzb(null);
                                throw th;
                            }
                        } catch (IllegalStateException e) {
                            setResult(createFailedResult(new Status(2100)));
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        }
                    } catch (IOException e2) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    } catch (IllegalArgumentException e3) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> setTextTrackStyle(final GoogleApiClient apiClient, final TextTrackStyle trackStyle) {
        if (trackStyle == null) {
            throw new IllegalArgumentException("trackStyle cannot be null");
        }
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zza(this.zzJN, trackStyle);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (Throwable th) {
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                            throw th;
                        }
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }

    public PendingResult<MediaChannelResult> stop(GoogleApiClient apiClient) {
        return stop(apiClient, null);
    }

    public PendingResult<MediaChannelResult> stop(final GoogleApiClient apiClient, final JSONObject customData) {
        return apiClient.zzb(new zzb(apiClient) { // from class: com.google.android.gms.cast.RemoteMediaPlayer.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzju zzjuVar) {
                synchronized (RemoteMediaPlayer.this.zznh) {
                    RemoteMediaPlayer.this.zzJt.zzb(apiClient);
                    try {
                        try {
                            RemoteMediaPlayer.this.zzJs.zzb(this.zzJN, customData);
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                        } catch (Throwable th) {
                            RemoteMediaPlayer.this.zzJt.zzb(null);
                            throw th;
                        }
                    } catch (IOException e) {
                        setResult(createFailedResult(new Status(2100)));
                        RemoteMediaPlayer.this.zzJt.zzb(null);
                    }
                }
            }
        });
    }
}
