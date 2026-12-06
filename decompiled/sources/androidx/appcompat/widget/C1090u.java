package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1090u extends RadioButton implements androidx.core.widget.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1080j f11829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1075e f11830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f11831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1084n f11832d;

    public C1090u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28843D);
    }

    private C1084n getEmojiTextViewHelper() {
        if (this.f11832d == null) {
            this.f11832d = new C1084n(this);
        }
        return this.f11832d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            c1075e.b();
        }
        B b10 = this.f11831c;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C1080j c1080j = this.f11829a;
        return c1080j != null ? c1080j.b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            return c1075e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            return c1075e.d();
        }
        return null;
    }

    @Override // androidx.core.widget.k
    public ColorStateList getSupportButtonTintList() {
        C1080j c1080j = this.f11829a;
        if (c1080j != null) {
            return c1080j.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1080j c1080j = this.f11829a;
        if (c1080j != null) {
            return c1080j.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f11831c.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f11831c.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            c1075e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            c1075e.g(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1080j c1080j = this.f11829a;
        if (c1080j != null) {
            c1080j.f();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f11831c;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f11831c;
        if (b10 != null) {
            b10.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            c1075e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1075e c1075e = this.f11830b;
        if (c1075e != null) {
            c1075e.j(mode);
        }
    }

    @Override // androidx.core.widget.k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1080j c1080j = this.f11829a;
        if (c1080j != null) {
            c1080j.g(colorStateList);
        }
    }

    @Override // androidx.core.widget.k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1080j c1080j = this.f11829a;
        if (c1080j != null) {
            c1080j.h(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f11831c.w(colorStateList);
        this.f11831c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f11831c.x(mode);
        this.f11831c.b();
    }

    public C1090u(Context context, AttributeSet attributeSet, int i10) {
        super(d0.b(context), attributeSet, i10);
        c0.a(this, getContext());
        C1080j c1080j = new C1080j(this);
        this.f11829a = c1080j;
        c1080j.e(attributeSet, i10);
        C1075e c1075e = new C1075e(this);
        this.f11830b = c1075e;
        c1075e.e(attributeSet, i10);
        B b10 = new B(this);
        this.f11831c = b10;
        b10.m(attributeSet, i10);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p112i.a.b(getContext(), i10));
    }
}
