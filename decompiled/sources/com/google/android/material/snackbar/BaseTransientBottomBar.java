package com.google.android.material.snackbar;

import G6.g;
import G6.k;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1099b0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.n;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeInterpolator f22645a = p223q6.a.f34719b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TimeInterpolator f22646b = p223q6.a.f34718a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f22647c = p223q6.a.f34721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f22649e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f22650f = {p210p6.a.f33876O};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f22651g = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Handler f22648d = new Handler(Looper.getMainLooper(), new a());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final b f22652k = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f22652k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f22652k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            }
            if (i10 != 1) {
                return false;
            }
            android.support.v4.media.session.b.a(message.obj);
            throw null;
        }
    }

    public static class b {
        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.w(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    protected static class c extends FrameLayout {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final View.OnTouchListener f22653k = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f22654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f22656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f22657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f22658e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f22659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ColorStateList f22660g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private PorterDuff.Mode f22661h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Rect f22662i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f22663j;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(J6.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j.f34259R4);
            if (typedArrayObtainStyledAttributes.hasValue(j.f34315Y4)) {
                AbstractC1099b0.v0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34315Y4, 0));
            }
            this.f22655b = typedArrayObtainStyledAttributes.getInt(j.f34283U4, 0);
            if (typedArrayObtainStyledAttributes.hasValue(j.f34332a5) || typedArrayObtainStyledAttributes.hasValue(j.f34341b5)) {
                this.f22654a = k.e(context2, attributeSet, 0, 0).m();
            }
            this.f22656c = typedArrayObtainStyledAttributes.getFloat(j.f34291V4, 1.0f);
            setBackgroundTintList(D6.c.a(context2, typedArrayObtainStyledAttributes, j.f34299W4));
            setBackgroundTintMode(n.i(typedArrayObtainStyledAttributes.getInt(j.f34307X4, -1), PorterDuff.Mode.SRC_IN));
            this.f22657d = typedArrayObtainStyledAttributes.getFloat(j.f34275T4, 1.0f);
            this.f22658e = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34267S4, -1);
            this.f22659f = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34323Z4, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f22653k);
            setFocusable(true);
            if (getBackground() == null) {
                AbstractC1099b0.r0(this, a());
            }
        }

        private Drawable a() {
            int iK = p301w6.a.k(this, p210p6.a.f33898l, p210p6.a.f33895i, getBackgroundOverlayColorAlpha());
            k kVar = this.f22654a;
            Drawable drawableD = kVar != null ? BaseTransientBottomBar.d(iK, kVar) : BaseTransientBottomBar.c(iK, getResources());
            if (this.f22660g == null) {
                return D.a.r(drawableD);
            }
            Drawable drawableR = D.a.r(drawableD);
            D.a.o(drawableR, this.f22660g);
            return drawableR;
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f22662i = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }

        float getActionTextColorAlpha() {
            return this.f22657d;
        }

        int getAnimationMode() {
            return this.f22655b;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f22656c;
        }

        int getMaxInlineActionWidth() {
            return this.f22659f;
        }

        int getMaxWidth() {
            return this.f22658e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC1099b0.k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f22658e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f22658e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f22655b = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f22660g != null) {
                drawable = D.a.r(drawable.mutate());
                D.a.o(drawable, this.f22660g);
                D.a.p(drawable, this.f22661h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f22660g = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = D.a.r(getBackground().mutate());
                D.a.o(drawableR, colorStateList);
                D.a.p(drawableR, this.f22661h);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f22661h = mode;
            if (getBackground() != null) {
                Drawable drawableR = D.a.r(getBackground().mutate());
                D.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f22663j || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f22653k);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i10, Resources resources) {
        float dimension = resources.getDimension(p210p6.c.f33940V);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g d(int i10, k kVar) {
        g gVar = new g(kVar);
        gVar.V(ColorStateList.valueOf(i10));
        return gVar;
    }
}
