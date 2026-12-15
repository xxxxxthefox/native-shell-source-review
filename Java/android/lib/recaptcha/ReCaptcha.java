package android.lib.recaptcha;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import com.facebook.internal.ServerProtocol;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ReCaptcha extends ImageView {
    private static final String CHALLENGE_URL = "http://www.google.com/recaptcha/api/challenge?k=%s";
    private static final String IMAGE_URL = "http://www.google.com/recaptcha/api/image?c=%s";
    private static final String RECAPTCHA_OBJECT_TOKEN_URL = "http://www.google.com/recaptcha/api/reload?c=%s&k=%s&type=%s";
    private static final String TAG = "ReCaptcha";
    private static final String VERIFICATION_URL = "http://www.google.com/recaptcha/api/verify";
    private String imageToken;
    private HashMap<String, String> publicKeyChallengeMap;

    public interface OnShowChallengeListener {
        void onChallengeShown(boolean z, String str);
    }

    public interface OnVerifyAnswerListener {
        void onAnswerVerified(boolean z);
    }

    public ReCaptcha(Context context) {
        super(context);
        this.publicKeyChallengeMap = new HashMap<>();
    }

    public ReCaptcha(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.publicKeyChallengeMap = new HashMap<>();
    }

    public ReCaptcha(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.publicKeyChallengeMap = new HashMap<>();
    }

    protected HttpClient createHttpClient() {
        return new DefaultHttpClient();
    }

    public final boolean showChallenge(String publicKey) throws ReCaptchaException, IOException {
        if (TextUtils.isEmpty(publicKey)) {
            throw new IllegalArgumentException("publicKey cannot be null or empty");
        }
        setImageDrawable(null);
        this.imageToken = null;
        Bitmap bitmap = downloadImage(publicKey);
        setImageBitmap(bitmap);
        return bitmap != null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.lib.recaptcha.ReCaptcha$2] */
    public final void showChallengeAsync(String publicKey, final OnShowChallengeListener listener) {
        if (TextUtils.isEmpty(publicKey)) {
            throw new IllegalArgumentException("publicKey cannot be null or empty");
        }
        setImageDrawable(null);
        this.imageToken = null;
        final Handler handler = new Handler() { // from class: android.lib.recaptcha.ReCaptcha.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Bitmap bitmap = (Bitmap) message.obj;
                Bitmap scaled = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() * 2, bitmap.getHeight() * 2, true);
                bitmap.recycle();
                ReCaptcha.this.setImageBitmap(scaled);
                if (listener != null) {
                    listener.onChallengeShown(message.obj != null, ReCaptcha.this.imageToken);
                }
            }
        };
        new AsyncTask<String, Void, Bitmap>() { // from class: android.lib.recaptcha.ReCaptcha.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Bitmap doInBackground(String... publicKeys) {
                try {
                    return ReCaptcha.this.downloadImage(publicKeys[0]);
                } catch (ReCaptchaException e) {
                    Log.e(ReCaptcha.TAG, "The downloaded CAPTCHA content is malformed", e);
                    return null;
                } catch (IOException e2) {
                    Log.e(ReCaptcha.TAG, "A protocol or network connection problem has occurred", e2);
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Bitmap bitmap) {
                handler.sendMessage(handler.obtainMessage(0, bitmap));
            }
        }.execute(publicKey);
    }

    public final boolean verifyAnswer(String privateKey, String answer) throws IOException {
        if (TextUtils.isEmpty(privateKey)) {
            throw new IllegalArgumentException("privateKey cannot be null or empty");
        }
        if (TextUtils.isEmpty(answer)) {
            throw new IllegalArgumentException("answer cannot be null or empty");
        }
        return submitAnswer(privateKey, answer);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.lib.recaptcha.ReCaptcha$4] */
    public final void verifyAnswerAsync(String privateKey, String answer, final OnVerifyAnswerListener listener) {
        if (TextUtils.isEmpty(privateKey)) {
            throw new IllegalArgumentException("privateKey cannot be null or empty");
        }
        if (TextUtils.isEmpty(answer)) {
            throw new IllegalArgumentException("answer cannot be null or empty");
        }
        final Handler handler = new Handler() { // from class: android.lib.recaptcha.ReCaptcha.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (listener != null) {
                    listener.onAnswerVerified(((Boolean) message.obj).booleanValue());
                }
            }
        };
        new AsyncTask<String, Void, Boolean>() { // from class: android.lib.recaptcha.ReCaptcha.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Boolean doInBackground(String... params) {
                try {
                    return Boolean.valueOf(ReCaptcha.this.submitAnswer(params[0], params[1]));
                } catch (IOException e) {
                    Log.e(ReCaptcha.TAG, "A protocol or network connection problem has occurred", e);
                    return Boolean.FALSE;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Boolean result) {
                handler.sendMessage(handler.obtainMessage(0, result));
            }
        }.execute(privateKey, answer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap downloadImage(String publicKey) throws ReCaptchaException, IOException {
        HttpClient httpClient = createHttpClient();
        try {
            try {
                String challenge = getChallenge(publicKey);
                Log.d(TAG, "challenge = " + challenge);
                if (challenge == null) {
                    throw new ReCaptchaException("ReCaptcha challenge not found");
                }
                String imageToken = getImageToken(challenge, publicKey);
                Log.d(TAG, "imageToken = " + imageToken);
                if (imageToken == null) {
                    throw new ReCaptchaException("Image token not found");
                }
                this.imageToken = imageToken;
                String imageUrl = String.format(IMAGE_URL, imageToken);
                HttpResponse response = httpClient.execute(new HttpGet(imageUrl));
                try {
                    Bitmap bitmap = BitmapFactory.decodeStream(response.getEntity().getContent());
                    if (bitmap == null) {
                        throw new ReCaptchaException("Invalid CAPTCHA image");
                    }
                    if (response.getEntity() != null) {
                        response.getEntity().consumeContent();
                    }
                    httpClient.getConnectionManager().shutdown();
                    return bitmap;
                } catch (Throwable th) {
                    if (response.getEntity() != null) {
                        response.getEntity().consumeContent();
                    }
                    throw th;
                }
            } catch (JSONException e) {
                throw new ReCaptchaException("Unable to parse challenge response", e);
            }
        } catch (Throwable th2) {
            httpClient.getConnectionManager().shutdown();
            throw th2;
        }
    }

    private String getImageToken(String challenge, String publicKey) throws IOException {
        HttpClient httpClient = createHttpClient();
        try {
            String imageTokenResponse = (String) httpClient.execute(new HttpGet(String.format(RECAPTCHA_OBJECT_TOKEN_URL, challenge, publicKey, "image")), new BasicResponseHandler());
            Log.d(TAG, "imageTokenResponse = " + imageTokenResponse);
            return substringBetween(imageTokenResponse, "('", "',");
        } finally {
            httpClient.getConnectionManager().shutdown();
        }
    }

    private String getChallenge(String publicKey) throws JSONException, IOException {
        if (this.publicKeyChallengeMap.containsKey(publicKey)) {
            return this.publicKeyChallengeMap.get(publicKey);
        }
        HttpClient httpClient = createHttpClient();
        try {
            String challengeResponse = (String) httpClient.execute(new HttpGet(String.format(CHALLENGE_URL, publicKey)), new BasicResponseHandler());
            Log.d(TAG, "challengeResponse = " + challengeResponse);
            String challenge = new JSONObject(substringBetween(challengeResponse, "RecaptchaState = ", "}") + "}").getString("challenge");
            this.publicKeyChallengeMap.put(publicKey, challenge);
            return challenge;
        } finally {
            httpClient.getConnectionManager().shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean submitAnswer(String privateKey, String answer) throws IOException {
        boolean zStartsWith;
        HttpClient httpClient = createHttpClient();
        HttpPost request = new HttpPost(VERIFICATION_URL);
        List<NameValuePair> params = new ArrayList<>();
        params.add(new BasicNameValuePair("privatekey", privateKey));
        params.add(new BasicNameValuePair("remoteip", "127.0.0.1"));
        params.add(new BasicNameValuePair("challenge", this.imageToken));
        params.add(new BasicNameValuePair("response", answer));
        try {
            try {
                request.setEntity(new UrlEncodedFormEntity(params, "UTF-8"));
                zStartsWith = ((String) httpClient.execute(request, new BasicResponseHandler())).startsWith(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                httpClient.getConnectionManager().shutdown();
            } catch (UnsupportedEncodingException e) {
                Log.e(TAG, "UTF-8 encoding is not supported on this platform", e);
                httpClient.getConnectionManager().shutdown();
                zStartsWith = false;
            }
            return zStartsWith;
        } catch (Throwable th) {
            httpClient.getConnectionManager().shutdown();
            throw th;
        }
    }

    private static String substringBetween(String str, String open, String close) {
        int start;
        int end;
        if (str == null || open == null || close == null || (start = str.indexOf(open)) == -1 || (end = str.indexOf(close, open.length() + start)) == -1) {
            return null;
        }
        return str.substring(open.length() + start, end);
    }
}
