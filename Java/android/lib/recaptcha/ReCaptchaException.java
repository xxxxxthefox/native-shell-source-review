package android.lib.recaptcha;

/* JADX INFO: loaded from: classes.dex */
public class ReCaptchaException extends Exception {
    private static final long serialVersionUID = -198070144274436116L;

    public ReCaptchaException() {
    }

    public ReCaptchaException(String detailMessage) {
        super(detailMessage);
    }

    public ReCaptchaException(String detailMessage, Throwable throwable) {
        super(detailMessage, throwable);
    }

    public ReCaptchaException(Throwable throwable) {
        super(throwable);
    }
}
