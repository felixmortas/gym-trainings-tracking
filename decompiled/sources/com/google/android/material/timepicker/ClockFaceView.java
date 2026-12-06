package com.google.android.material.timepicker;

import M.A;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends g implements ClockHandView.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ClockHandView f22903A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Rect f22904B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RectF f22905C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Rect f22906D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final SparseArray f22907E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C1096a f22908F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int[] f22909G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final float[] f22910H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final int f22911I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final int f22912Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final int f22913R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final int f22914S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private String[] f22915T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f22916U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final ColorStateList f22917V;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.x(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f22903A.j()) - ClockFaceView.this.f22911I);
            return true;
        }
    }

    class b extends C1096a {
        b() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            int iIntValue = ((Integer) view.getTag(p210p6.e.f34033z)).intValue();
            if (iIntValue > 0) {
                a10.U0((View) ClockFaceView.this.f22907E.get(iIntValue - 1));
            }
            a10.u0(A.f.b(0, 1, iIntValue, 1, false, view.isSelected()));
            a10.s0(true);
            a10.b(A.a.f4622i);
        }

        @Override // androidx.core.view.C1096a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f22904B);
            float fCenterX = ClockFaceView.this.f22904B.centerX();
            float fCenterY = ClockFaceView.this.f22904B.centerY();
            ClockFaceView.this.f22903A.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f22903A.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33910x);
    }

    private void F() {
        RectF rectFF = this.f22903A.f();
        TextView textViewI = I(rectFF);
        for (int i10 = 0; i10 < this.f22907E.size(); i10++) {
            TextView textView = (TextView) this.f22907E.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewI);
                textView.getPaint().setShader(H(rectFF, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient H(RectF rectF, TextView textView) {
        textView.getHitRect(this.f22904B);
        this.f22905C.set(this.f22904B);
        textView.getLineBounds(0, this.f22906D);
        RectF rectF2 = this.f22905C;
        Rect rect = this.f22906D;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f22905C)) {
            return new RadialGradient(rectF.centerX() - this.f22905C.left, rectF.centerY() - this.f22905C.top, rectF.width() * 0.5f, this.f22909G, this.f22910H, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView I(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f22907E.size(); i10++) {
            TextView textView2 = (TextView) this.f22907E.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f22904B);
                this.f22905C.set(this.f22904B);
                this.f22905C.union(rectF);
                float fWidth = this.f22905C.width() * this.f22905C.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float J(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void M(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f22907E.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f22915T.length, size); i11++) {
            TextView textView = (TextView) this.f22907E.get(i11);
            if (i11 >= this.f22915T.length) {
                removeView(textView);
                this.f22907E.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(p210p6.g.f34039d, (ViewGroup) this, false);
                    this.f22907E.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f22915T[i11]);
                textView.setTag(p210p6.e.f34033z, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(p210p6.e.f34019l, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                AbstractC1099b0.n0(textView, this.f22908F);
                textView.setTextColor(this.f22917V);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f22915T[i11]));
                }
            }
        }
        this.f22903A.s(z10);
    }

    int G() {
        return this.f22903A.e();
    }

    void K(int i10) {
        this.f22903A.o(i10);
    }

    public void L(String[] strArr, int i10) {
        this.f22915T = strArr;
        M(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void d(float f10, boolean z10) {
        if (Math.abs(this.f22916U - f10) > 0.001f) {
            this.f22916U = f10;
            F();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        A.Y0(accessibilityNodeInfo).t0(A.e.b(1, this.f22915T.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iJ = (int) (this.f22914S / J(this.f22912Q / displayMetrics.heightPixels, this.f22913R / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iJ, 1073741824);
        setMeasuredDimension(iJ, iJ);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.g
    public void x(int i10) {
        if (i10 != w()) {
            super.x(i10);
            this.f22903A.n(w());
        }
    }

    @Override // com.google.android.material.timepicker.g
    protected void z() {
        super.z();
        for (int i10 = 0; i10 < this.f22907E.size(); i10++) {
            ((TextView) this.f22907E.get(i10)).setVisibility(0);
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22904B = new Rect();
        this.f22905C = new RectF();
        this.f22906D = new Rect();
        this.f22907E = new SparseArray();
        this.f22910H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p210p6.j.f34364e1, i10, p210p6.i.f34116q);
        Resources resources = getResources();
        ColorStateList colorStateListA = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34382g1);
        this.f22917V = colorStateListA;
        LayoutInflater.from(context).inflate(p210p6.g.f34040e, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(p210p6.e.f34018k);
        this.f22903A = clockHandView;
        this.f22911I = resources.getDimensionPixelSize(p210p6.c.f33962r);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f22909G = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = p112i.a.a(context, p210p6.b.f33914b).getDefaultColor();
        ColorStateList colorStateListA2 = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34373f1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f22908F = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        L(strArr, 0);
        this.f22912Q = resources.getDimensionPixelSize(p210p6.c.f33923E);
        this.f22913R = resources.getDimensionPixelSize(p210p6.c.f33924F);
        this.f22914S = resources.getDimensionPixelSize(p210p6.c.f33964t);
    }
}
