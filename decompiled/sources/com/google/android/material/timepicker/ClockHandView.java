package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeInterpolator f22921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ValueAnimator f22922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f22924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f22925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f22927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f22929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f22930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f22931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Paint f22932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f22933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f22934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22935p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f22937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double f22938s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22939t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22940u;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void a(float f10, boolean z10);
    }

    public interface c {
        void d(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33910x);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.r(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f10, float f11) {
        this.f22940u = A6.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) i(2)) + com.google.android.material.internal.n.c(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i10 = i(this.f22940u);
        float f10 = width;
        float f11 = i10;
        float fCos = (((float) Math.cos(this.f22938s)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f22938s))) + f12;
        this.f22932m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f22930k, this.f22932m);
        double dSin = Math.sin(this.f22938s);
        double dCos = Math.cos(this.f22938s);
        double d10 = i10 - this.f22930k;
        this.f22932m.setStrokeWidth(this.f22934o);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f22932m);
        canvas.drawCircle(f10, f12, this.f22931l, this.f22932m);
    }

    private int g(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int i(int i10) {
        return i10 == 2 ? Math.round(this.f22939t * 0.66f) : this.f22939t;
    }

    private Pair k(float f10) {
        float fH = h();
        if (Math.abs(fH - f10) > 180.0f) {
            if (fH > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fH < 180.0f && f10 > 180.0f) {
                fH += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fH), Float.valueOf(f10));
    }

    private boolean l(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fG = g(f10, f11);
        boolean z13 = false;
        boolean z14 = h() != fG;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f22923d) {
            z13 = true;
        }
        q(fG, z13);
        return true;
    }

    private void r(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f22935p = f11;
        this.f22938s = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fI = i(this.f22940u);
        float fCos = width + (((float) Math.cos(this.f22938s)) * fI);
        float fSin = height + (fI * ((float) Math.sin(this.f22938s)));
        RectF rectF = this.f22933n;
        int i10 = this.f22930k;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f22929j.iterator();
        while (it.hasNext()) {
            ((c) it.next()).d(f11, z10);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f22929j.add(cVar);
    }

    int e() {
        return this.f22940u;
    }

    public RectF f() {
        return this.f22933n;
    }

    public float h() {
        return this.f22935p;
    }

    public int j() {
        return this.f22930k;
    }

    public void m(boolean z10) {
        this.f22923d = z10;
    }

    public void n(int i10) {
        this.f22939t = i10;
        invalidate();
    }

    void o(int i10) {
        this.f22940u = i10;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f22922c.isRunning()) {
            return;
        }
        p(h());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f22924e = x10;
            this.f22925f = y10;
            this.f22926g = true;
            this.f22936q = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f22924e);
            int i11 = (int) (y10 - this.f22925f);
            this.f22926g = (i10 * i10) + (i11 * i11) > this.f22927h;
            z11 = this.f22936q;
            boolean z13 = actionMasked == 1;
            if (this.f22928i) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        boolean zL = this.f22936q | l(x10, y10, z11, z10, z12);
        this.f22936q = zL;
        if (zL && z12 && (bVar = this.f22937r) != null) {
            bVar.a(g(x10, y10), this.f22926g);
        }
        return true;
    }

    public void p(float f10) {
        q(f10, false);
    }

    public void q(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f22922c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            r(f10, false);
            return;
        }
        Pair pairK = k(f10);
        this.f22922c.setFloatValues(((Float) pairK.first).floatValue(), ((Float) pairK.second).floatValue());
        this.f22922c.setDuration(this.f22920a);
        this.f22922c.setInterpolator(this.f22921b);
        this.f22922c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(this.f22956a, valueAnimator2);
            }
        });
        this.f22922c.addListener(new a());
        this.f22922c.start();
    }

    void s(boolean z10) {
        if (this.f22928i && !z10) {
            this.f22940u = 1;
        }
        this.f22928i = z10;
        invalidate();
    }

    public void t(b bVar) {
        this.f22937r = bVar;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22922c = new ValueAnimator();
        this.f22929j = new ArrayList();
        Paint paint = new Paint();
        this.f22932m = paint;
        this.f22933n = new RectF();
        this.f22940u = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p210p6.j.f34391h1, i10, p210p6.i.f34116q);
        this.f22920a = B6.d.f(context, p210p6.a.f33863B, 200);
        this.f22921b = B6.d.g(context, p210p6.a.f33870I, p223q6.a.f34719b);
        this.f22939t = typedArrayObtainStyledAttributes.getDimensionPixelSize(p210p6.j.f34409j1, 0);
        this.f22930k = typedArrayObtainStyledAttributes.getDimensionPixelSize(p210p6.j.f34417k1, 0);
        Resources resources = getResources();
        this.f22934o = resources.getDimensionPixelSize(p210p6.c.f33963s);
        this.f22931l = resources.getDimensionPixelSize(p210p6.c.f33961q);
        int color = typedArrayObtainStyledAttributes.getColor(p210p6.j.f34400i1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        p(0.0f);
        this.f22927h = ViewConfiguration.get(context).getScaledTouchSlop();
        AbstractC1099b0.w0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
