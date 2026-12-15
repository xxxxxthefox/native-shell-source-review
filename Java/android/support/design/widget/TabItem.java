package android.support.design.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.design.R;
import android.support.v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class TabItem extends View {
    final int mCustomLayout;
    final Drawable mIcon;
    final CharSequence mText;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        TintTypedArray a2 = TintTypedArray.obtainStyledAttributes(context, attrs, R.styleable.TabItem);
        this.mText = a2.getText(R.styleable.TabItem_android_text);
        this.mIcon = a2.getDrawable(R.styleable.TabItem_android_icon);
        this.mCustomLayout = a2.getResourceId(R.styleable.TabItem_android_layout, 0);
        a2.recycle();
    }
}
