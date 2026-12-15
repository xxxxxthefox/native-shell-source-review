package com.google.ads.interactivemedia.v3.b.b;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f537a;
    private TextView b;
    private TextView c;
    private List<InterfaceC0017a> d;

    /* JADX INFO: renamed from: com.google.ads.interactivemedia.v3.b.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IMASDK */
    public interface InterfaceC0017a {
        void c();
    }

    public a(Context context, d dVar) {
        super(context);
        this.d = new ArrayList();
        this.f537a = dVar;
        this.b = new TextView(context);
        this.b.setTextColor(dVar.i);
        this.b.setIncludeFontPadding(false);
        this.b.setGravity(16);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setSingleLine();
        int iA = c.a(dVar.l, getResources().getDisplayMetrics().density);
        this.b.setPadding(iA, iA, iA, iA);
        addView(this.b, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        if (dVar.m) {
            this.c = new TextView(context);
            this.c.setTextColor(dVar.p);
            this.c.setTextSize(dVar.q);
            this.c.setText(dVar.o);
            this.c.setIncludeFontPadding(false);
            this.c.setPadding(10, 10, 10, 10);
            this.c.setGravity(16);
            this.c.setEllipsize(TextUtils.TruncateAt.END);
            this.c.setSingleLine();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape() { // from class: com.google.ads.interactivemedia.v3.b.b.a.1
                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight(), paint);
                }
            });
            shapeDrawable.getPaint().setColor(dVar.f);
            shapeDrawable.getPaint().setStrokeWidth(dVar.g);
            shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
            this.c.setBackgroundDrawable(shapeDrawable);
            this.c.setOnClickListener(new View.OnClickListener() { // from class: com.google.ads.interactivemedia.v3.b.b.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.a();
                }
            });
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.c.setLayoutParams(layoutParams);
            addView(this.c, layoutParams);
        }
    }

    public void a(String str) {
        this.b.setText(str);
    }

    public void b(String str) {
        this.c.setText(str);
    }

    public void a(InterfaceC0017a interfaceC0017a) {
        this.d.add(interfaceC0017a);
    }

    protected void a() {
        Iterator<InterfaceC0017a> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f537a.c);
        gradientDrawable.setBounds(0, 0, w, h);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape() { // from class: com.google.ads.interactivemedia.v3.b.b.a.3
            @Override // android.graphics.drawable.shapes.Shape
            public void draw(Canvas canvas, Paint paint) {
                canvas.drawLine(0.0f, getHeight(), getWidth(), getHeight(), paint);
            }
        });
        shapeDrawable.getPaint().setColor(this.f537a.d);
        shapeDrawable.getPaint().setStrokeWidth(this.f537a.e);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.setBounds(0, 0, w, h);
        setBackgroundDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, shapeDrawable}));
    }
}
