package com.gigya.socialize;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GSObject implements Serializable {
    private static final String NO_KEY_EX = "GSObject does not contain a value for key ";
    private TreeMap<String, Object> map = new TreeMap<>();

    public GSObject() {
    }

    public GSObject(String json) throws Exception {
        JSONObject jo = new JSONObject(json);
        processJsonObject(jo, this);
    }

    protected GSObject(JSONObject jo) throws Exception {
        processJsonObject(jo, this);
    }

    public void put(String key, String value) {
        if (key != null && value != null) {
            this.map.put(key, value);
        }
    }

    public void put(String key, int value) {
        if (key != null) {
            this.map.put(key, Integer.valueOf(value));
        }
    }

    public void put(String key, long value) {
        if (key != null) {
            this.map.put(key, Long.valueOf(value));
        }
    }

    public void put(String key, double value) {
        if (key != null) {
            this.map.put(key, Double.valueOf(value));
        }
    }

    public void put(String key, boolean value) {
        if (key != null) {
            this.map.put(key, Boolean.valueOf(value));
        }
    }

    public void put(String key, GSObject value) {
        if (key != null) {
            this.map.put(key, value);
        }
    }

    public void put(String key, GSArray value) {
        this.map.put(key, value);
    }

    public void put(String key, Object value) {
        this.map.put(key, value);
    }

    public boolean getBool(String key, boolean defaultValue) {
        try {
            boolean defaultValue2 = getBool(key);
            return defaultValue2;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public boolean getBool(String key) throws InvalidClassException, GSKeyNotFoundException, NullPointerException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            throw new NullPointerException(NO_KEY_EX + key);
        }
        if (obj.getClass().isAssignableFrom(Boolean.class)) {
            return ((Boolean) obj).booleanValue();
        }
        return obj.toString().toLowerCase().equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE) || obj.toString().equals(AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    public int getInt(String key, int defaultValue) {
        try {
            int defaultValue2 = getInt(key);
            return defaultValue2;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public int getInt(String key) throws InvalidClassException, GSKeyNotFoundException, NullPointerException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            throw new NullPointerException(NO_KEY_EX + key);
        }
        return obj.getClass().isAssignableFrom(Integer.TYPE) ? ((Integer) obj).intValue() : Integer.parseInt(getString(key));
    }

    public long getLong(String key, long defaultValue) {
        try {
            long defaultValue2 = getLong(key);
            return defaultValue2;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public long getLong(String key) throws InvalidClassException, GSKeyNotFoundException, NullPointerException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            throw new NullPointerException(NO_KEY_EX + key);
        }
        return obj.getClass().isAssignableFrom(Long.TYPE) ? ((Long) obj).longValue() : Long.parseLong(getString(key));
    }

    public double getDouble(String key, double defaultValue) {
        try {
            double defaultValue2 = getLong(key);
            return defaultValue2;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public double getDouble(String key) throws InvalidClassException, GSKeyNotFoundException, NullPointerException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            throw new NullPointerException(NO_KEY_EX + key);
        }
        return obj.getClass().isAssignableFrom(Double.TYPE) ? ((Double) obj).doubleValue() : Double.parseDouble(getString(key));
    }

    public String getString(String key, String defaultValue) {
        try {
            String s = getString(key);
            return s != null ? s : defaultValue;
        } catch (GSKeyNotFoundException e) {
            return defaultValue;
        }
    }

    public String getString(String key) throws GSKeyNotFoundException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public GSObject getObject(String key, GSObject defaultValue) {
        try {
            GSObject d = getObject(key);
            return d != null ? d : defaultValue;
        } catch (GSKeyNotFoundException e) {
            return defaultValue;
        }
    }

    public GSObject getObject(String key) throws GSKeyNotFoundException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            return null;
        }
        return (GSObject) obj;
    }

    public GSArray getArray(String key, GSArray defaultValue) {
        try {
            GSArray a2 = getArray(key);
            return a2 != null ? a2 : defaultValue;
        } catch (GSKeyNotFoundException e) {
            return defaultValue;
        }
    }

    public GSArray getArray(String key) throws GSKeyNotFoundException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            return null;
        }
        return (GSArray) obj;
    }

    public Object get(String key, Object defaultValue) {
        try {
            Object a2 = get(key);
            return a2 != null ? a2 : defaultValue;
        } catch (GSKeyNotFoundException e) {
            return defaultValue;
        }
    }

    public Object get(String key) throws GSKeyNotFoundException {
        if (!this.map.containsKey(key)) {
            throw new GSKeyNotFoundException(NO_KEY_EX + key);
        }
        Object obj = this.map.get(key);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public void parseURL(String url) {
        try {
            URL u = new URL(url);
            parseQueryString(u.getQuery());
            parseQueryString(u.getRef());
        } catch (MalformedURLException e) {
        }
    }

    public void parseQueryString(String qs) {
        if (qs != null) {
            String[] array = qs.split("&");
            for (String parameter : array) {
                String[] v = parameter.split("=");
                try {
                    String value = "";
                    if (v.length > 1) {
                        value = URLDecoder.decode(v[1], "UTF8");
                    }
                    put(v[0], value);
                } catch (Exception e) {
                }
            }
        }
    }

    public boolean containsKey(String key) {
        return this.map.containsKey(key);
    }

    public void remove(String key) {
        this.map.remove(key);
    }

    public void clear() {
        this.map.clear();
    }

    public String[] getKeys() {
        return (String[]) this.map.keySet().toArray(new String[this.map.keySet().size()]);
    }

    public String toString() {
        return toJsonString();
    }

    public String toJsonString() {
        try {
            JSONObject obj = toJsonObject();
            return obj.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public GSObject m5clone() {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream out = new ObjectOutputStream(bos);
            out.writeObject(this);
            out.flush();
            out.close();
            ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()));
            return (GSObject) in.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    protected TreeMap<String, Object> getMap() {
        return this.map;
    }

    protected JSONObject toJsonObject() throws JSONException {
        JSONObject json = new JSONObject();
        String[] keys = getKeys();
        for (String key : keys) {
            Object val = this.map.get(key);
            if (val != null && val.getClass() == GSObject.class) {
                json.put(key, ((GSObject) val).toJsonObject());
            } else if (val != null && val.getClass() == GSArray.class) {
                try {
                    GSArray array = getArray(key);
                    json.put(key, array.toJsonArray());
                } catch (Exception e) {
                }
            } else {
                json.put(key, val);
            }
        }
        return json;
    }

    private static void processJsonObject(JSONObject jo, GSObject parentObj) throws Exception {
        Iterator<?> keys = jo.keys();
        while (keys.hasNext()) {
            String key = keys.next().toString();
            Object value = jo.get(key);
            if (value == null) {
                parentObj.put(key, (String) null);
            }
            if (value.getClass().equals(String.class)) {
                parentObj.put(key, (String) value);
            }
            if (value.getClass().equals(Boolean.class)) {
                parentObj.put(key, (Boolean) value);
            }
            if (value.getClass().equals(Double.class)) {
                parentObj.put(key, (Double) value);
            }
            if (value.getClass().equals(Integer.class)) {
                parentObj.put(key, (Integer) value);
            }
            if (value.getClass().equals(Long.class)) {
                parentObj.put(key, (Long) value);
            }
            if (value.getClass().equals(JSONObject.class)) {
                JSONObject subJo = (JSONObject) value;
                GSObject childObj = new GSObject();
                processJsonObject(subJo, childObj);
                parentObj.put(key, childObj);
            }
            if (value.getClass().equals(JSONArray.class)) {
                JSONArray jsonArray = (JSONArray) value;
                parentObj.put(key, new GSArray(jsonArray));
            }
        }
    }
}
