package com.google.android.material.button;

import D6.c;
import G6.h;
import G6.k;
import G6.n;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1076f;
import androidx.core.view.AbstractC1099b0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends C1076f implements Checkable, n {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f22054r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f22055s = {R.attr.state_checked};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f22056t = i.f34108i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.button.a f22057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f22058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f22059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f22060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f22061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f22062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f22063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22070q;

    interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    static class b extends R.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f22071c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private void j(Parcel parcel) {
            this.f22071c = parcel.readInt() == 1;
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22071c ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            j(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33905s);
    }

    private boolean b() {
        int i10 = this.f22070q;
        return i10 == 3 || i10 == 4;
    }

    private boolean c() {
        int i10 = this.f22070q;
        return i10 == 1 || i10 == 2;
    }

    private boolean d() {
        int i10 = this.f22070q;
        return i10 == 16 || i10 == 32;
    }

    private boolean e() {
        return AbstractC1099b0.z(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f22057d;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            androidx.core.widget.i.i(this, this.f22062i, null, null, null);
        } else if (b()) {
            androidx.core.widget.i.i(this, null, null, this.f22062i, null);
        } else if (d()) {
            androidx.core.widget.i.i(this, null, this.f22062i, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    private void h(boolean z10) {
        Drawable drawable = this.f22062i;
        if (drawable != null) {
            Drawable drawableMutate = D.a.r(drawable).mutate();
            this.f22062i = drawableMutate;
            D.a.o(drawableMutate, this.f22061h);
            PorterDuff.Mode mode = this.f22060g;
            if (mode != null) {
                D.a.p(this.f22062i, mode);
            }
            int intrinsicWidth = this.f22064k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f22062i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f22064k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f22062i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f22062i;
            int i10 = this.f22065l;
            int i11 = this.f22066m;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f22062i.setVisible(true, z10);
        }
        if (z10) {
            g();
            return;
        }
        Drawable[] drawableArrA = androidx.core.widget.i.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((!c() || drawable3 == this.f22062i) && ((!b() || drawable5 == this.f22062i) && (!d() || drawable4 == this.f22062i))) {
            return;
        }
        g();
    }

    private void i(int i10, int i11) {
        if (this.f22062i == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f22065l = 0;
                if (this.f22070q == 16) {
                    this.f22066m = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.f22064k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f22062i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f22067n) - getPaddingBottom()) / 2);
                if (this.f22066m != iMax) {
                    this.f22066m = iMax;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f22066m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f22070q;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f22065l = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.f22064k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f22062i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - AbstractC1099b0.D(this)) - intrinsicWidth) - this.f22067n) - AbstractC1099b0.E(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.f22070q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f22065l != textLayoutWidth) {
            this.f22065l = textLayoutWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f22057d;
        return aVar != null && aVar.p();
    }

    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f22063j)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f22063j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f22057d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f22062i;
    }

    public int getIconGravity() {
        return this.f22070q;
    }

    public int getIconPadding() {
        return this.f22067n;
    }

    public int getIconSize() {
        return this.f22064k;
    }

    public ColorStateList getIconTint() {
        return this.f22061h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f22060g;
    }

    public int getInsetBottom() {
        return this.f22057d.c();
    }

    public int getInsetTop() {
        return this.f22057d.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f22057d.h();
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (f()) {
            return this.f22057d.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f22057d.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f22057d.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C1076f
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f22057d.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C1076f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f22057d.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f22068o;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f22057d.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22054r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22055s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C1076f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C1076f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C1076f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.d());
        setChecked(bVar.f22071c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f22071c = this.f22068o;
        return bVar;
    }

    @Override // androidx.appcompat.widget.C1076f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f22057d.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f22062i != null) {
            if (this.f22062i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    void setA11yClassName(String str) {
        this.f22063j = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (f()) {
            this.f22057d.s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.C1076f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f22057d.t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C1076f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (f()) {
            this.f22057d.u(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f22068o != z10) {
            this.f22068o = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).n(this, this.f22068o);
            }
            if (this.f22069p) {
                return;
            }
            this.f22069p = true;
            Iterator it = this.f22058e.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            this.f22069p = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (f()) {
            this.f22057d.v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (f()) {
            this.f22057d.f().U(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f22062i != drawable) {
            this.f22062i = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f22070q != i10) {
            this.f22070q = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f22067n != i10) {
            this.f22067n = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f22064k != i10) {
            this.f22064k = i10;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f22061h != colorStateList) {
            this.f22061h = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f22060g != mode) {
            this.f22060g = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p112i.a.a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f22057d.w(i10);
    }

    public void setInsetTop(int i10) {
        this.f22057d.x(i10);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(a aVar) {
        this.f22059f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        a aVar = this.f22059f;
        if (aVar != null) {
            aVar.a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f22057d.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (f()) {
            setRippleColor(p112i.a.a(getContext(), i10));
        }
    }

    @Override // G6.n
    public void setShapeAppearanceModel(k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f22057d.z(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (f()) {
            this.f22057d.A(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f22057d.B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (f()) {
            setStrokeColor(p112i.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (f()) {
            this.f22057d.C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.C1076f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f22057d.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C1076f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f22057d.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f22057d.F(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f22068o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f22056t;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f22058e = new LinkedHashSet();
        this.f22068o = false;
        this.f22069p = false;
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.k.i(context2, attributeSet, j.f34434m2, i10, i11, new int[0]);
        this.f22067n = typedArrayI.getDimensionPixelSize(j.f34538z2, 0);
        this.f22060g = com.google.android.material.internal.n.i(typedArrayI.getInt(j.f34137C2, -1), PorterDuff.Mode.SRC_IN);
        this.f22061h = c.a(getContext(), typedArrayI, j.f34129B2);
        this.f22062i = c.d(getContext(), typedArrayI, j.f34522x2);
        this.f22070q = typedArrayI.getInteger(j.f34530y2, 1);
        this.f22064k = typedArrayI.getDimensionPixelSize(j.f34121A2, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, k.e(context2, attributeSet, i10, i11).m());
        this.f22057d = aVar;
        aVar.r(typedArrayI);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.f22067n);
        h(this.f22062i != null);
    }
}
