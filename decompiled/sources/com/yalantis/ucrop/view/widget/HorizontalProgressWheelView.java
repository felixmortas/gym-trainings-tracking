package com.yalantis.ucrop.view.widget;

import M9.b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.c;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f27305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f27306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f27307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f27308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f27309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f27314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f27315k;

    public interface a {
        void a();

        void b();

        void c(float f10, float f11);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        this.f27315k = c.c(getContext(), M9.a.f4799l);
        this.f27310f = getContext().getResources().getDimensionPixelSize(b.f4809j);
        this.f27311g = getContext().getResources().getDimensionPixelSize(b.f4805f);
        this.f27312h = getContext().getResources().getDimensionPixelSize(b.f4807h);
        Paint paint = new Paint(1);
        this.f27308d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f27308d.setStrokeWidth(this.f27310f);
        this.f27308d.setColor(getResources().getColor(M9.a.f4794g));
        Paint paint2 = new Paint(this.f27308d);
        this.f27309e = paint2;
        paint2.setColor(this.f27315k);
        this.f27309e.setStrokeCap(Paint.Cap.ROUND);
        this.f27309e.setStrokeWidth(getContext().getResources().getDimensionPixelSize(b.f4810k));
    }

    private void b(MotionEvent motionEvent, float f10) {
        this.f27314j -= f10;
        postInvalidate();
        this.f27307c = motionEvent.getX();
        a aVar = this.f27306b;
        if (aVar != null) {
            aVar.c(-f10, this.f27314j);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f27305a);
        int iWidth = this.f27305a.width();
        int i10 = this.f27310f;
        int i11 = this.f27312h;
        int i12 = iWidth / (i10 + i11);
        float f10 = this.f27314j % (i11 + i10);
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i12 / 4;
            if (i13 < i14) {
                this.f27308d.setAlpha((int) ((i13 / i14) * 255.0f));
            } else if (i13 > (i12 * 3) / 4) {
                this.f27308d.setAlpha((int) (((i12 - i13) / i14) * 255.0f));
            } else {
                this.f27308d.setAlpha(SetSpanOperation.SPAN_MAX_PRIORITY);
            }
            float f11 = -f10;
            Rect rect = this.f27305a;
            float f12 = rect.left + f11 + ((this.f27310f + this.f27312h) * i13);
            float fCenterY = rect.centerY() - (this.f27311g / 4.0f);
            Rect rect2 = this.f27305a;
            canvas.drawLine(f12, fCenterY, f11 + rect2.left + ((this.f27310f + this.f27312h) * i13), rect2.centerY() + (this.f27311g / 4.0f), this.f27308d);
        }
        canvas.drawLine(this.f27305a.centerX(), this.f27305a.centerY() - (this.f27311g / 2.0f), this.f27305a.centerX(), (this.f27311g / 2.0f) + this.f27305a.centerY(), this.f27309e);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f27307c = motionEvent.getX();
        } else if (action == 1) {
            a aVar = this.f27306b;
            if (aVar != null) {
                this.f27313i = false;
                aVar.a();
            }
        } else if (action == 2) {
            float x10 = motionEvent.getX() - this.f27307c;
            if (x10 != 0.0f) {
                if (!this.f27313i) {
                    this.f27313i = true;
                    a aVar2 = this.f27306b;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                }
                b(motionEvent, x10);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i10) {
        this.f27315k = i10;
        this.f27309e.setColor(i10);
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.f27306b = aVar;
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27305a = new Rect();
        a();
    }
}
