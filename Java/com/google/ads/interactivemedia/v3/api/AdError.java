package com.google.ads.interactivemedia.v3.api;

import android.support.v7.widget.helper.ItemTouchHelper;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.wallet.WalletConstants;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class AdError extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdErrorCode f531a;
    private final AdErrorType b;

    /* JADX INFO: compiled from: IMASDK */
    public enum AdErrorType {
        LOAD,
        PLAY
    }

    /* JADX INFO: compiled from: IMASDK */
    public enum AdErrorCode {
        INTERNAL_ERROR(-1),
        VAST_MALFORMED_RESPONSE(100),
        UNKNOWN_AD_RESPONSE(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION),
        VAST_LOAD_TIMEOUT(301),
        VAST_TOO_MANY_REDIRECTS(302),
        VAST_INVALID_URL(303),
        VIDEO_PLAY_ERROR(400),
        VAST_MEDIA_LOAD_TIMEOUT(WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE),
        VAST_LINEAR_ASSET_MISMATCH(403),
        OVERLAY_AD_PLAYING_FAILED(500),
        OVERLAY_AD_LOADING_FAILED(502),
        VAST_NONLINEAR_ASSET_MISMATCH(503),
        COMPANION_AD_LOADING_FAILED(603),
        UNKNOWN_ERROR(900),
        PLAYLIST_MALFORMED_RESPONSE(Place.TYPE_COLLOQUIAL_AREA),
        PLAYLIST_NO_CONTENT_TRACKING(Place.TYPE_LOCALITY),
        FAILED_TO_REQUEST_ADS(Place.TYPE_COUNTRY),
        REQUIRED_LISTENERS_NOT_ADDED(Place.TYPE_FLOOR),
        VAST_ASSET_NOT_FOUND(Place.TYPE_GEOCODE),
        ADS_REQUEST_NETWORK_ERROR(Place.TYPE_POLITICAL),
        INVALID_ARGUMENTS(1101),
        API_ERROR(1102);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f532a;

        AdErrorCode(int errorNumber) {
            this.f532a = errorNumber;
        }

        int a() {
            return this.f532a;
        }

        static AdErrorCode a(int i) {
            for (AdErrorCode adErrorCode : values()) {
                if (adErrorCode.a() == i) {
                    return adErrorCode;
                }
            }
            if (1204 == i) {
                return INTERNAL_ERROR;
            }
            return UNKNOWN_ERROR;
        }

        public boolean equals(int errorCode) {
            return this.f532a == errorCode;
        }
    }

    public AdError(AdErrorType errorType, int errorCode, String detailMessage) {
        this(errorType, AdErrorCode.a(errorCode), detailMessage);
    }

    public AdError(AdErrorType errorType, AdErrorCode errorCode, String detailMessage) {
        super(detailMessage);
        this.b = errorType;
        this.f531a = errorCode;
    }

    public AdErrorType getErrorType() {
        return this.b;
    }

    public AdErrorCode getErrorCode() {
        return this.f531a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }
}
