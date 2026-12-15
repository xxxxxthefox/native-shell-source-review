package com.gigya.socialize;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GSArray implements Serializable, Iterable<Object> {
    private static final String NO_INDEX_EX = "GSArray does not contain a value at index ";
    private ArrayList<Object> array;

    public GSArray() {
        this.array = new ArrayList<>();
    }

    public GSArray(String json) throws Exception {
        this(new JSONArray(json));
    }

    protected GSArray(JSONArray jsonArray) throws Exception {
        this.array = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            if (jsonArray.isNull(i)) {
                this.array.add(null);
            } else {
                Object value = jsonArray.get(i);
                if (value.getClass().equals(JSONObject.class)) {
                    GSObject o = new GSObject((JSONObject) value);
                    this.array.add(o);
                } else if (value.getClass().equals(JSONArray.class)) {
                    JSONArray a2 = (JSONArray) value;
                    this.array.add(new GSArray(a2));
                } else {
                    this.array.add(value);
                }
            }
        }
    }

    public int length() {
        return this.array.size();
    }

    public void add(String val) {
        this.array.add(val);
    }

    public void add(boolean val) {
        this.array.add(Boolean.valueOf(val));
    }

    public void add(int val) {
        this.array.add(Integer.valueOf(val));
    }

    public void add(long val) {
        this.array.add(Long.valueOf(val));
    }

    public void add(GSObject val) {
        this.array.add(val);
    }

    public void add(GSArray val) {
        this.array.add(val);
    }

    public void add(double val) {
        this.array.add(Double.valueOf(val));
    }

    public String getString(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public boolean getBool(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            throw new NullPointerException(NO_INDEX_EX + index);
        }
        if (obj.getClass().isAssignableFrom(Boolean.class)) {
            return ((Boolean) obj).booleanValue();
        }
        return obj.toString().toLowerCase().equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE) || obj.toString().equals(AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    public int getInt(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            throw new NullPointerException(NO_INDEX_EX + index);
        }
        return obj.getClass().isAssignableFrom(Integer.TYPE) ? ((Integer) obj).intValue() : Integer.parseInt(getString(index));
    }

    public long getLong(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            throw new NullPointerException(NO_INDEX_EX + index);
        }
        return obj.getClass().isAssignableFrom(Long.TYPE) ? ((Long) obj).longValue() : Long.parseLong(getString(index));
    }

    public double getDouble(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            throw new NullPointerException(NO_INDEX_EX + index);
        }
        return obj.getClass().isAssignableFrom(Double.TYPE) ? ((Double) obj).doubleValue() : Double.parseDouble(getString(index));
    }

    public GSObject getObject(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            return null;
        }
        return (GSObject) obj;
    }

    public GSArray getArray(int index) {
        Object obj = this.array.get(index);
        if (obj == null) {
            return null;
        }
        return (GSArray) obj;
    }

    public String toString() {
        return toJsonString();
    }

    public String toJsonString() {
        try {
            JSONArray a2 = toJsonArray();
            return a2.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.array.iterator();
    }

    protected JSONArray toJsonArray() throws JSONException {
        JSONArray jsonArray = new JSONArray();
        for (Object obj : this.array) {
            if (obj.getClass() == GSObject.class) {
                jsonArray.put(((GSObject) obj).toJsonObject());
            } else if (obj.getClass() == GSArray.class) {
                try {
                    GSArray arrayObj = (GSArray) obj;
                    jsonArray.put(arrayObj.toJsonArray());
                } catch (Exception e) {
                }
            } else {
                jsonArray.put(obj);
            }
        }
        return jsonArray;
    }

    protected ArrayList<Object> getUnderlingArray() {
        return this.array;
    }
}
