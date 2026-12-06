package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1119l0;
import androidx.core.view.InterfaceC1121m0;

/* JADX INFO: renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1071a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0221a f11632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f11633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f11634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected C1073c f11635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f11636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C1119l0 f11637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11639h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0221a implements InterfaceC1121m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11640a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11641b;

        protected C0221a() {
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void a(View view) {
            this.f11640a = true;
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            if (this.f11640a) {
                return;
            }
            AbstractC1071a abstractC1071a = AbstractC1071a.this;
            abstractC1071a.f11637f = null;
            AbstractC1071a.super.setVisibility(this.f11641b);
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void c(View view) {
            AbstractC1071a.super.setVisibility(0);
            this.f11640a = false;
        }

        public C0221a d(C1119l0 c1119l0, int i10) {
            AbstractC1071a.this.f11637f = c1119l0;
            this.f11641b = i10;
            return this;
        }
    }

    AbstractC1071a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11632a = new C0221a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(p098h.a.f28852a, typedValue, true) || typedValue.resourceId == 0) {
            this.f11633b = context;
        } else {
            this.f11633b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, androidx.customview.widget.a.INVALID_ID), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public C1119l0 f(int i10, long j10) {
        C1119l0 c1119l0 = this.f11637f;
        if (c1119l0 != null) {
            c1119l0.c();
        }
        if (i10 != 0) {
            C1119l0 c1119l0B = AbstractC1099b0.e(this).b(0.0f);
            c1119l0B.e(j10);
            c1119l0B.g(this.f11632a.d(c1119l0B, i10));
            return c1119l0B;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1119l0 c1119l0B2 = AbstractC1099b0.e(this).b(1.0f);
        c1119l0B2.e(j10);
        c1119l0B2.g(this.f11632a.d(c1119l0B2, i10));
        return c1119l0B2;
    }

    public int getAnimatedVisibility() {
        return this.f11637f != null ? this.f11632a.f11641b : getVisibility();
    }

    public int getContentHeight() {
        return this.f11636e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p098h.j.f29148a, p098h.a.f28854c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(p098h.j.f29193j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C1073c c1073c = this.f11635d;
        if (c1073c != null) {
            c1073c.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f11639h = false;
        }
        if (!this.f11639h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f11639h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f11639h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f11638g = false;
        }
        if (!this.f11638g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f11638g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f11638g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C1119l0 c1119l0 = this.f11637f;
            if (c1119l0 != null) {
                c1119l0.c();
            }
            super.setVisibility(i10);
        }
    }
}
