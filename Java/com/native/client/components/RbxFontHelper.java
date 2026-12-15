package com.native.client.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.native.client.R;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class RbxFontHelper {
    private static final String DEFAULT_FONT = "SourceSansPro-Light.ttf";

    public static void setCustomFont(TextView view, Context context, AttributeSet attr) {
        TypedArray a2 = context.obtainStyledAttributes(attr, R.styleable.RbxFont);
        String font = a2.getString(0);
        if (font == null) {
            font = DEFAULT_FONT;
        }
        setCustomFont(view, context, font);
        a2.recycle();
    }

    public static void setCustomFont(TextView view, Context context, String font) {
        Typeface tf;
        if (font != null && (tf = RbxFontCache.get(font, context)) != null) {
            view.setTypeface(tf);
        }
    }

    static class RbxFontCache {
        private static String TAG = "RbxFontCache";
        private static Hashtable<String, Typeface> fontCache = new Hashtable<>();

        RbxFontCache() {
        }

        public static Typeface get(String name, Context context) {
            Typeface tf = fontCache.get(name);
            if (tf == null) {
                try {
                    tf = Typeface.createFromAsset(context.getAssets(), "fonts/" + name);
                    fontCache.put(name, tf);
                } catch (Exception e) {
                    return null;
                }
            }
            return tf;
        }
    }
}
