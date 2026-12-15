package com.gigya.socialize;

import com.facebook.internal.NativeProtocol;
import com.gigya.socialize.android.GSAPI;
import com.immersion.hapticmediasdk.HapticContentSDK;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class GSRequest {
    private static final String DEFAULT_API_DOMAIN = "us1.gigya.com";
    private String accessToken;
    protected String apiDomain;
    private String apiKey;
    protected String apiMethod;
    protected String format;
    private String host;
    protected String hostOverride;
    private boolean isLoggedIn;
    private boolean isRetry;
    private GSLogger logger;
    private GSObject params;
    private String path;
    private Proxy proxy;
    private String secretKey;
    private GSObject urlEncodedParams;
    private boolean useHTTPS;
    private String userKey;
    protected static long timestampOffsetSec = 0;
    private static String unreservedCharsString = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_.~";
    private static Random randomGenerator = new Random();
    private static char[] unreservedChars = unreservedCharsString.toCharArray();

    static {
        Arrays.sort(unreservedChars);
    }

    public GSRequest(String accessToken, String apiMethod) {
        this(null, null, accessToken, apiMethod, null, true, null);
    }

    public GSRequest(String accessToken, String apiMethod, GSObject clientParams) {
        this(null, null, accessToken, apiMethod, clientParams, true, null);
    }

    public GSRequest(String apiKey, String secretKey, String apiMethod, GSObject clientParams) {
        this(apiKey, secretKey, null, apiMethod, clientParams, false, null);
    }

    public GSRequest(String apiKey, String secretKey, String apiMethod, boolean useHTTPS) {
        this(apiKey, secretKey, null, apiMethod, null, useHTTPS, null);
    }

    public GSRequest(String apiKey, String secretKey, String apiMethod) {
        this(apiKey, secretKey, null, apiMethod, null, false, null);
    }

    public GSRequest(String apiKey, String secretKey, String apiMethod, GSObject clientParams, boolean useHTTPS) {
        this(apiKey, secretKey, null, apiMethod, clientParams, useHTTPS, null);
    }

    public GSRequest(String apiKey, String secretKey, String accessToken, String apiMethod, GSObject clientParams, boolean useHTTPS) {
        this(apiKey, secretKey, accessToken, apiMethod, clientParams, useHTTPS, null);
    }

    public GSRequest(String apiKey, String secretKey, String apiMethod, GSObject clientParams, boolean useHTTPS, String userKey) {
        this(apiKey, secretKey, null, apiMethod, clientParams, useHTTPS, userKey);
    }

    public GSRequest(String apiKey, String secretKey, String accessToken, String apiMethod, GSObject clientParams, boolean useHTTPS, String userKey) {
        this.isRetry = false;
        this.apiDomain = DEFAULT_API_DOMAIN;
        this.hostOverride = null;
        this.logger = new GSLogger();
        this.proxy = null;
        if (apiMethod != null && apiMethod.length() != 0) {
            if (clientParams == null) {
                this.params = new GSObject();
            } else {
                this.params = clientParams.m5clone();
            }
            this.apiMethod = apiMethod;
            this.apiKey = apiKey;
            this.secretKey = secretKey;
            this.accessToken = accessToken;
            this.useHTTPS = useHTTPS;
            this.userKey = userKey;
        }
    }

    public void setLogger(GSLogger logger) {
        if (logger != null) {
            this.logger.write(logger.toString());
        }
    }

    public GSLogger getLogger() {
        return this.logger;
    }

    public void setMethod(String apiMethod) {
        this.apiMethod = apiMethod;
    }

    public String getMethod() {
        return this.apiMethod;
    }

    public void clearParams() {
        this.params = new GSObject();
    }

    public void setParam(String key, String value) {
        this.params.put(key, value);
    }

    public void setParam(String key, int value) {
        this.params.put(key, value);
    }

    public void setParam(String key, long value) {
        this.params.put(key, value);
    }

    public void setParam(String key, boolean value) {
        this.params.put(key, value);
    }

    public void setParam(String key, GSObject value) {
        this.params.put(key, value);
    }

    public void setParam(String key, GSArray value) {
        this.params.put(key, value);
    }

    public GSObject getParams() {
        return this.params;
    }

    public void setProxy(Proxy p) {
        this.proxy = p;
    }

    public void setUseHTTPS(boolean useHTTPS) {
        this.useHTTPS = useHTTPS;
    }

    public void setParams(GSObject clientParams) {
        if (clientParams == null) {
            this.params = new GSObject();
        } else {
            this.params = clientParams.m5clone();
        }
    }

    public void setAPIDomain(String apiDomain) {
        if (apiDomain != null) {
            this.apiDomain = apiDomain;
        } else {
            this.apiDomain = DEFAULT_API_DOMAIN;
        }
    }

    public void setHostOverride(String host) {
        this.hostOverride = host;
    }

    public GSResponse send() {
        return send(-1);
    }

    public GSResponse send(int timeoutMS) {
        if (this.apiMethod.startsWith("/")) {
            this.apiMethod = this.apiMethod.replaceFirst("/", "");
        }
        if (this.apiMethod.indexOf(".") == -1) {
            this.host = "socialize." + this.apiDomain;
            this.path = "/socialize." + this.apiMethod;
        } else {
            String[] tokens = this.apiMethod.split("\\.");
            this.host = tokens[0] + "." + this.apiDomain;
            this.path = "/" + this.apiMethod;
        }
        this.host = this.params.getString("_host", this.host);
        this.params.remove("_host");
        this.format = this.params.getString("format", "json");
        setParam("format", this.format);
        this.logger.write("apiKey", this.apiKey);
        this.logger.write("userKey", this.userKey);
        this.logger.write("apiMethod", this.apiMethod);
        this.logger.write(NativeProtocol.WEB_DIALOG_PARAMS, this.params);
        this.logger.write("useHTTPS", Boolean.valueOf(this.useHTTPS));
        if (this.accessToken == null && (this.apiKey == null || ((this.apiKey == null && this.userKey == null) || (this.secretKey == null && this.userKey != null)))) {
            return new GSResponse(this.apiMethod, this.params, 400002, this.logger);
        }
        try {
            GSResponse res = sendRequest("POST", this.host, this.path, this.params, this.apiKey, this.secretKey, this.useHTTPS, this.isLoggedIn, timeoutMS);
            if (res.getErrorCode() != 403002 || this.isRetry) {
                return res;
            }
            this.isRetry = true;
            this.params.remove("sig");
            return send();
        } catch (UnsupportedEncodingException exEncoding) {
            return new GSResponse(this.apiMethod, this.params, 400006, "Invalid parameter value: " + exEncoding.getMessage(), this.logger);
        } catch (IllegalArgumentException exArg) {
            return new GSResponse(this.apiMethod, this.params, 400006, "Invalid parameter value: " + exArg.getMessage(), this.logger);
        } catch (ConnectException exConnectTimeout) {
            return new GSResponse(this.apiMethod, this.params, 504002, exConnectTimeout.toString(), this.logger);
        } catch (SocketTimeoutException exSocketTimeout) {
            return new GSResponse(this.apiMethod, this.params, 504002, exSocketTimeout.toString(), this.logger);
        } catch (InvalidKeyException exKey) {
            return new GSResponse(this.apiMethod, this.params, 400006, "Invalid parameter value:" + exKey.getMessage(), this.logger);
        } catch (Exception ex) {
            return new GSResponse(this.apiMethod, this.params, 500000, ex.toString(), this.logger);
        }
    }

    public void send(GSResponseListener listener) {
        send(listener, null);
    }

    public void send(final GSResponseListener listener, final Object context) {
        Runnable r = new Runnable() { // from class: com.gigya.socialize.GSRequest.1
            @Override // java.lang.Runnable
            public void run() {
                GSResponse res = GSRequest.this.send();
                if (listener != null) {
                    listener.onGSResponse(GSRequest.this.apiMethod, res, context);
                }
            }
        };
        Thread t = new Thread(r);
        t.start();
    }

    public static String buildQS(GSObject params) {
        StringBuilder req = new StringBuilder();
        for (String key : params.getKeys()) {
            String val = params.getString(key, null);
            if (val != null) {
                req.append(key);
                req.append('=');
                req.append(UrlEncode(params.getString(key, null)));
            }
            req.append('&');
        }
        return req.toString();
    }

    private String buildQS() {
        StringBuilder req = new StringBuilder();
        for (String key : this.params.getKeys()) {
            String val = urlEncodedParam(key);
            if (val != null) {
                req.append(key);
                req.append('=');
                req.append(val);
            }
            req.append('&');
        }
        return req.toString();
    }

    protected GSResponse sendRequest(String httpMethod, String domain, String path, GSObject params, String token, String secret, boolean useHTTPS, boolean isLoggedIn, int timeoutMS) throws Exception {
        InputStream input;
        long start = new Date().getTime();
        OutputStreamWriter wr = null;
        BufferedReader rd = null;
        StringBuilder res = new StringBuilder();
        URLConnection conn = null;
        try {
            try {
                if (this.hostOverride != null) {
                    domain = this.hostOverride;
                }
                String protocol = (useHTTPS || this.accessToken != null) ? "https" : "http";
                String resourceURI = protocol + "://" + domain + path;
                setParam("httpStatusCodes", "false");
                if (!params.containsKey("sdk")) {
                    setParam("sdk", GSAPI.VERSION);
                }
                this.logger.write("sdk", params.getString("sdk"));
                if (this.accessToken != null) {
                    params.put("oauth_token", this.accessToken);
                } else {
                    if (!params.containsKey("oauth_token")) {
                        params.put("apiKey", token);
                    }
                    if (this.userKey != null) {
                        params.put("userKey", this.userKey);
                    }
                    if (secret != null) {
                        String timestamp = Long.toString((System.currentTimeMillis() / 1000) + timestampOffsetSec);
                        String nonce = Long.toString(System.currentTimeMillis()) + "_" + randomGenerator.nextInt();
                        params.put("timestamp", timestamp);
                        params.put("nonce", nonce);
                        String baseString = SigUtils.calcOAuth1BaseString(httpMethod, resourceURI, this);
                        this.logger.write("baseString", baseString);
                        String signature = SigUtils.getOAuth1Signature(baseString, secret);
                        params.put("sig", signature);
                        this.logger.write("signature", signature);
                    }
                }
                String data = buildQS();
                this.logger.write("post_data", data);
                URL url = new URL(resourceURI);
                this.logger.write("url", url);
                conn = this.proxy == null ? url.openConnection() : url.openConnection(this.proxy);
                if (timeoutMS != -1) {
                    conn.setConnectTimeout(HapticContentSDK.f15b04440444044404440444);
                    conn.setReadTimeout(timeoutMS);
                }
                conn.setRequestProperty("Accept-Encoding", "gzip");
                conn.setRequestProperty("connection", "close");
                conn.setDoOutput(true);
                ((HttpURLConnection) conn).setRequestMethod(httpMethod);
                OutputStreamWriter wr2 = new OutputStreamWriter(conn.getOutputStream());
                try {
                    wr2.write(data);
                    wr2.flush();
                    int responseStatusCode = ((HttpURLConnection) conn).getResponseCode();
                    boolean badRequest = responseStatusCode >= 400;
                    if (badRequest) {
                        InputStream input2 = ((HttpURLConnection) conn).getErrorStream();
                        input = input2;
                    } else {
                        InputStream input3 = conn.getInputStream();
                        input = input3;
                    }
                    BufferedReader rd2 = new BufferedReader(new InputStreamReader("gzip".equals(conn.getContentEncoding()) ? new GZIPInputStream(input) : input, "UTF-8"));
                    while (true) {
                        try {
                            try {
                                String line = rd2.readLine();
                                if (line == null) {
                                    break;
                                }
                                res.append(line);
                            } catch (Exception e) {
                                ex = e;
                                rd = rd2;
                                wr = wr2;
                                this.logger.write(ex);
                                throw ex;
                            }
                        } catch (Throwable th) {
                            th = th;
                            rd = rd2;
                            wr = wr2;
                            if (wr != null) {
                                try {
                                    wr.close();
                                } catch (IOException e2) {
                                }
                            }
                            if (rd != null) {
                                try {
                                    rd.close();
                                } catch (IOException e3) {
                                }
                            }
                            if (conn == null) {
                                throw th;
                            }
                            ((HttpURLConnection) conn).disconnect();
                            throw th;
                        }
                    }
                    this.logger.write("server", conn.getHeaderField("x-server"));
                    this.logger.write("raw_response", res.toString());
                    String dateHeader = conn.getHeaderField("Date");
                    if (dateHeader != null) {
                        try {
                            SimpleDateFormat format = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.ENGLISH);
                            Date serverDate = format.parse(dateHeader);
                            timestampOffsetSec = (serverDate.getTime() - System.currentTimeMillis()) / 1000;
                        } catch (Exception e4) {
                        }
                    }
                    long end = new Date().getTime();
                    this.logger.write("request_duration", Long.valueOf(end - start));
                    if (badRequest) {
                        throw new Exception(res.toString());
                    }
                    GSResponse gsr = new GSResponse(this.apiMethod, res.toString(), this.logger);
                    gsr.headers = conn.getHeaderFields();
                    wr2.close();
                    rd2.close();
                    if (wr2 != null) {
                        try {
                            wr2.close();
                        } catch (IOException e5) {
                        }
                    }
                    if (rd2 != null) {
                        try {
                            rd2.close();
                        } catch (IOException e6) {
                        }
                    }
                    if (conn != null) {
                        ((HttpURLConnection) conn).disconnect();
                    }
                    return gsr;
                } catch (Exception e7) {
                    ex = e7;
                    wr = wr2;
                } catch (Throwable th2) {
                    th = th2;
                    wr = wr2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e8) {
            ex = e8;
        }
    }

    public String urlEncodedParam(String key) {
        if (this.urlEncodedParams == null) {
            this.urlEncodedParams = new GSObject();
        }
        String encoded = this.urlEncodedParams.getString(key, null);
        if (encoded == null) {
            String encoded2 = UrlEncode(this.params.getString(key, null));
            this.urlEncodedParams.put(key, encoded2);
            return encoded2;
        }
        return encoded;
    }

    public static String UrlEncode(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8").replace("+", "%20").replace("%7E", "~");
        } catch (Exception e) {
            return null;
        }
    }
}
