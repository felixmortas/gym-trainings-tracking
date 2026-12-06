package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: renamed from: androidx.appcompat.widget.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1076f extends Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1075e f11721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f11722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1084n f11723c;

    public C1076f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28865n);
    }

    private C1084n getEmojiTextViewHelper() {
        if (this.f11723c == null) {
            this.f11723c = new C1084n(this);
        }
        return this.f11723c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            c1075e.b();
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (r0.f11823b) {
            return super.getAutoSizeMaxTextSize();
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            return b10.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (r0.f11823b) {
            return super.getAutoSizeMinTextSize();
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            return b10.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (r0.f11823b) {
            return super.getAutoSizeStepGranularity();
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            return b10.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (r0.f11823b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        B b10 = this.f11722b;
        return b10 != null ? b10.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (r0.f11823b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            return b10.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            return c1075e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            return c1075e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f11722b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f11722b.k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        B b10 = this.f11722b;
        if (b10 == null || r0.f11823b || !b10.l()) {
            return;
        }
        this.f11722b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (r0.f11823b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (r0.f11823b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (r0.f11823b) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            c1075e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            c1075e.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z10) {
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.s(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            c1075e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1075e c1075e = this.f11721a;
        if (c1075e != null) {
            c1075e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f11722b.w(colorStateList);
        this.f11722b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f11722b.x(mode);
        this.f11722b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (r0.f11823b) {
            super.setTextSize(i10, f10);
            return;
        }
        B b10 = this.f11722b;
        if (b10 != null) {
            b10.A(i10, f10);
        }
    }

    public C1076f(Context context, AttributeSet attributeSet, int i10) {
        super(d0.b(context), attributeSet, i10);
        c0.a(this, getContext());
        C1075e c1075e = new C1075e(this);
        this.f11721a = c1075e;
        c1075e.e(attributeSet, i10);
        B b10 = new B(this);
        this.f11722b = b10;
        b10.m(attributeSet, i10);
        b10.b();
        getEmojiTextViewHelper().c(attributeSet, i10);
    }
}
