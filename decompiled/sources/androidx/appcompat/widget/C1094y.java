package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1094y extends C1089t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f11835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f11836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f11837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f11838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11840i;

    C1094y(SeekBar seekBar) {
        super(seekBar);
        this.f11837f = null;
        this.f11838g = null;
        this.f11839h = false;
        this.f11840i = false;
        this.f11835d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f11836e;
        if (drawable != null) {
            if (this.f11839h || this.f11840i) {
                Drawable drawableR = D.a.r(drawable.mutate());
                this.f11836e = drawableR;
                if (this.f11839h) {
                    D.a.o(drawableR, this.f11837f);
                }
                if (this.f11840i) {
                    D.a.p(this.f11836e, this.f11838g);
                }
                if (this.f11836e.isStateful()) {
                    this.f11836e.setState(this.f11835d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C1089t
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        g0 g0VarV = g0.v(this.f11835d.getContext(), attributeSet, p098h.j.f29120T, i10, 0);
        SeekBar seekBar = this.f11835d;
        AbstractC1099b0.l0(seekBar, seekBar.getContext(), p098h.j.f29120T, attributeSet, g0VarV.r(), i10, 0);
        Drawable drawableH = g0VarV.h(p098h.j.f29124U);
        if (drawableH != null) {
            this.f11835d.setThumb(drawableH);
        }
        j(g0VarV.g(p098h.j.f29128V));
        if (g0VarV.s(p098h.j.f29136X)) {
            this.f11838g = N.e(g0VarV.k(p098h.j.f29136X, -1), this.f11838g);
            this.f11840i = true;
        }
        if (g0VarV.s(p098h.j.f29132W)) {
            this.f11837f = g0VarV.c(p098h.j.f29132W);
            this.f11839h = true;
        }
        g0VarV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f11836e != null) {
            int max = this.f11835d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f11836e.getIntrinsicWidth();
                int intrinsicHeight = this.f11836e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f11836e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f11835d.getWidth() - this.f11835d.getPaddingLeft()) - this.f11835d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f11835d.getPaddingLeft(), this.f11835d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f11836e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f11836e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f11835d.getDrawableState())) {
            this.f11835d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f11836e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f11836e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f11836e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f11835d);
            D.a.m(drawable, AbstractC1099b0.z(this.f11835d));
            if (drawable.isStateful()) {
                drawable.setState(this.f11835d.getDrawableState());
            }
            f();
        }
        this.f11835d.invalidate();
    }
}
