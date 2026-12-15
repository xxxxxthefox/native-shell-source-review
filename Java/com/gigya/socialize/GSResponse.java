package com.gigya.socialize;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class GSResponse {
    private static final String LOG_HEADER = "*********** GSResponse Log ***********\n";
    private static TreeMap<Integer, String> errorMsgDic = new TreeMap<>();
    private GSObject data;
    private int errorCode;
    private String errorDetails;
    private String errorMessage;
    protected Map<String, List<String>> headers;
    private GSLogger logger;
    private String responseText;

    static {
        errorMsgDic.put(500026, "No Internet Connection");
        errorMsgDic.put(400002, "Required parameter is missing");
        errorMsgDic.put(403000, "Invalid or missing session");
    }

    public GSResponse(String method, GSObject params, int errorCode, GSLogger traceSoFar) {
        this(method, params, errorCode, getErrorMessage(errorCode), traceSoFar);
    }

    public GSResponse(String method, GSObject params, int errorCode, String errorMessage, GSLogger traceSoFar) {
        this(method, params, errorCode, errorMessage, null, traceSoFar);
    }

    public GSResponse(String method, GSObject params, int errorCode, String errorMessage, String errorDetails, GSLogger traceSoFar) {
        this.errorCode = 0;
        this.errorMessage = null;
        this.errorDetails = null;
        this.responseText = "";
        this.data = null;
        this.headers = null;
        this.logger = new GSLogger();
        this.logger.write(traceSoFar);
        errorMessage = (errorMessage == null || errorMessage.length() == 0) ? getErrorMessage(errorCode) : errorMessage;
        String format = params != null ? params.getString("format", "json").toLowerCase() : "json";
        if (format.equals("xml")) {
            this.responseText = getErrorResponseXML(method, params, errorCode, errorMessage);
        }
        this.data = params;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.errorDetails = errorDetails;
    }

    protected GSResponse(String method, String responseText, GSLogger traceSoFar) {
        this.errorCode = 0;
        this.errorMessage = null;
        this.errorDetails = null;
        this.responseText = "";
        this.data = null;
        this.headers = null;
        this.logger = new GSLogger();
        this.logger.write(traceSoFar);
        this.responseText = responseText.trim();
        if (responseText != null && responseText.length() != 0) {
            if (responseText.startsWith("{")) {
                try {
                    this.data = new GSObject(responseText);
                    this.errorCode = this.data.getInt("errorCode", 0);
                    this.errorMessage = this.data.getString("errorMessage", null);
                    this.errorDetails = this.data.getString("errorDetails", null);
                } catch (Exception ex) {
                    this.errorCode = 500;
                    this.errorMessage = ex.getMessage();
                }
            } else {
                String errCodeStr = getStringBetween(responseText, "<errorCode>", "</errorCode>");
                if (errCodeStr != null) {
                    this.errorCode = Integer.parseInt(errCodeStr);
                    this.errorMessage = getStringBetween(responseText, "<errorMessage>", "</errorMessage>");
                }
            }
            this.logger.write("errorCode", Integer.valueOf(this.errorCode));
            this.logger.write("errorMessage", this.errorMessage);
            this.logger.write("errorDetails", this.errorDetails);
        }
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorDetails() {
        return this.errorDetails;
    }

    public String getResponseText() {
        return this.responseText;
    }

    public GSObject getData() {
        return this.data;
    }

    public boolean hasData() {
        return this.data != null;
    }

    public String getLog() {
        return LOG_HEADER + this.logger.toString();
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public boolean getBool(String key, boolean defaultValue) {
        return this.data == null ? defaultValue : this.data.getBool(key, defaultValue);
    }

    public int getInt(String key, int defaultValue) {
        return this.data == null ? defaultValue : this.data.getInt(key, defaultValue);
    }

    public long getLong(String key, long defaultValue) {
        return this.data == null ? defaultValue : this.data.getLong(key, defaultValue);
    }

    public double getDouble(String key, double defaultValue) {
        return this.data == null ? defaultValue : this.data.getDouble(key, defaultValue);
    }

    public String getString(String key, String defaultValue) {
        return this.data == null ? defaultValue : this.data.getString(key, defaultValue);
    }

    public GSObject getObject(String key, GSObject defaultValue) {
        return this.data == null ? defaultValue : this.data.getObject(key, defaultValue);
    }

    public GSArray getArray(String key, GSArray defaultValue) {
        return this.data == null ? defaultValue : this.data.getArray(key, defaultValue);
    }

    public String toString() {
        return "\terrorCode:" + this.errorCode + "\n\terrorMessage:" + this.errorMessage + "\n\terrorDetails:" + this.errorDetails + "\n\tdata:" + this.data;
    }

    private String getStringBetween(String source, String prefix, String suffix) {
        if (source == null || source.length() == 0) {
            return null;
        }
        int prefixStart = source.indexOf(prefix);
        int suffixStart = source.indexOf(suffix);
        if (prefixStart == -1 || suffixStart == -1) {
            return null;
        }
        return source.subSequence(prefix.length() + prefixStart, suffixStart).toString();
    }

    public static String getErrorMessage(int errorCode) {
        String errorMsg;
        return (!errorMsgDic.containsKey(Integer.valueOf(errorCode)) || (errorMsg = errorMsgDic.get(Integer.valueOf(errorCode))) == null) ? "" : errorMsg;
    }

    private static String getErrorResponseXML(String method, GSObject params, int errorCode, String errorMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
        sb.append("<" + method + "Response xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"urn:com:gigya:api http://socialize-api.gigya.com/schema\" xmlns=\"urn:com:gigya:api\">");
        sb.append("<errorCode>" + errorCode + "</errorCode>");
        sb.append("<errorMessage>" + errorMessage + "</errorMessager>");
        sb.append("</" + method + "Response>");
        return sb.toString();
    }
}
