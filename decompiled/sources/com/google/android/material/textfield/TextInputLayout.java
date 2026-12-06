package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C1081k;
import androidx.appcompat.widget.N;
import androidx.appcompat.widget.g0;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1137v;
import androidx.core.view.C1096a;
import androidx.transition.C1255c;
import com.google.android.material.internal.CheckableImageButton;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private static final int f22685J0 = p210p6.i.f34105f;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private static final int[][] f22686K0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f22687A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    int f22688A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ColorStateList f22689B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f22690B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f22691C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    final com.google.android.material.internal.a f22692C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private CharSequence f22693D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f22694D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f22695E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f22696E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private G6.g f22697F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private ValueAnimator f22698F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private G6.g f22699G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f22700G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private StateListDrawable f22701H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f22702H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f22703I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f22704I0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private G6.g f22705Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private G6.g f22706R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private G6.k f22707S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f22708T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final int f22709U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f22710V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f22711W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f22712a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f22713a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f22714b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f22715b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f22716c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f22717c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    EditText f22718d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f22719d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f22720e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f22721e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22722f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Rect f22723f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22724g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Rect f22725g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22726h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final RectF f22727h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22728i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Typeface f22729i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f22730j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Drawable f22731j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f22732k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f22733k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22734l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final LinkedHashSet f22735l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f22736m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Drawable f22737m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f22738n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f22739n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f22740o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Drawable f22741o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22742p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ColorStateList f22743p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22744q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ColorStateList f22745q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f22746r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f22747r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22748s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f22749s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f22750t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f22751t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f22752u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ColorStateList f22753u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22754v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f22755v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1255c f22756w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f22757w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C1255c f22758x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f22759x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f22760y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f22761y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f22762z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f22763z0;

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f22765b;

        a(EditText editText) {
            this.f22765b = editText;
            this.f22764a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.s0(!textInputLayout.f22702H0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f22732k) {
                textInputLayout2.i0(editable);
            }
            if (TextInputLayout.this.f22748s) {
                TextInputLayout.this.w0(editable);
            }
            int lineCount = this.f22765b.getLineCount();
            int i10 = this.f22764a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iA = AbstractC1099b0.A(this.f22765b);
                    int i11 = TextInputLayout.this.f22688A0;
                    if (iA != i11) {
                        this.f22765b.setMinimumHeight(i11);
                    }
                }
                this.f22764a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f22716c.h();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f22692C0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class d extends C1096a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextInputLayout f22769a;

        public d(TextInputLayout textInputLayout) {
            this.f22769a = textInputLayout;
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, M.A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            EditText editText = this.f22769a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f22769a.getHint();
            CharSequence error = this.f22769a.getError();
            CharSequence placeholderText = this.f22769a.getPlaceholderText();
            int counterMaxLength = this.f22769a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f22769a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zP = this.f22769a.P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f22769a.f22714b.A(a10);
            if (!zIsEmpty) {
                a10.S0(text);
            } else if (!TextUtils.isEmpty(string)) {
                a10.S0(string);
                if (!zP && placeholderText != null) {
                    a10.S0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                a10.S0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    a10.B0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    a10.S0(string);
                }
                a10.O0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            a10.E0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                a10.x0(error);
            }
            View viewT = this.f22769a.f22730j.t();
            if (viewT != null) {
                a10.C0(viewT);
            }
            this.f22769a.f22716c.m().o(view, a10);
        }

        @Override // androidx.core.view.C1096a
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f22769a.f22716c.m().p(view, accessibilityEvent);
        }
    }

    public interface e {
        int a(Editable editable);
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    static class g extends R.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f22770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f22771d;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f22770c) + "}";
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f22770c, parcel, i10);
            parcel.writeInt(this.f22771d ? 1 : 0);
        }

        g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22770c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f22771d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33884W);
    }

    private C1255c A() {
        C1255c c1255c = new C1255c();
        c1255c.k0(B6.d.f(getContext(), p210p6.a.f33866E, 87));
        c1255c.m0(B6.d.g(getContext(), p210p6.a.f33871J, p223q6.a.f34718a));
        return c1255c;
    }

    private boolean B() {
        return this.f22691C && !TextUtils.isEmpty(this.f22693D) && (this.f22697F instanceof AbstractC1744h);
    }

    private void C() {
        Iterator it = this.f22735l0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void D(Canvas canvas) {
        G6.g gVar;
        if (this.f22706R == null || (gVar = this.f22705Q) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f22718d.isFocused()) {
            Rect bounds = this.f22706R.getBounds();
            Rect bounds2 = this.f22705Q.getBounds();
            float fX = this.f22692C0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = p223q6.a.c(iCenterX, bounds2.left, fX);
            bounds.right = p223q6.a.c(iCenterX, bounds2.right, fX);
            this.f22706R.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.f22691C) {
            this.f22692C0.l(canvas);
        }
    }

    private void F(boolean z10) {
        ValueAnimator valueAnimator = this.f22698F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22698F0.cancel();
        }
        if (z10 && this.f22696E0) {
            l(0.0f);
        } else {
            this.f22692C0.c0(0.0f);
        }
        if (B() && ((AbstractC1744h) this.f22697F).j0()) {
            y();
        }
        this.f22690B0 = true;
        L();
        this.f22714b.l(true);
        this.f22716c.H(true);
    }

    private G6.g G(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(p210p6.c.f33939U);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f22718d;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(p210p6.c.f33960p);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(p210p6.c.f33937S);
        G6.k kVarM = G6.k.a().B(f10).G(f10).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        EditText editText2 = this.f22718d;
        G6.g gVarM = G6.g.m(getContext(), popupElevation, editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.X(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return gVarM;
    }

    private static Drawable H(G6.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{p301w6.a.j(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int I(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f22718d.getCompoundPaddingLeft() : this.f22716c.y();
        } else {
            compoundPaddingLeft = this.f22714b.c();
        }
        return i10 + compoundPaddingLeft;
    }

    private int J(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f22718d.getCompoundPaddingRight() : this.f22714b.c();
        } else {
            compoundPaddingRight = this.f22716c.y();
        }
        return i10 - compoundPaddingRight;
    }

    private static Drawable K(Context context, G6.g gVar, int i10, int[][] iArr) {
        int iC = p301w6.a.c(context, p210p6.a.f33898l, "TextInputLayout");
        G6.g gVar2 = new G6.g(gVar.B());
        int iJ = p301w6.a.j(i10, iC, 0.1f);
        gVar2.V(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        G6.g gVar3 = new G6.g(gVar.B());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void L() {
        TextView textView = this.f22750t;
        if (textView == null || !this.f22748s) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.t.a(this.f22712a, this.f22758x);
        this.f22750t.setVisibility(4);
    }

    private boolean Q() {
        if (b0()) {
            return true;
        }
        return this.f22740o != null && this.f22736m;
    }

    private boolean S() {
        return this.f22710V == 1 && this.f22718d.getMinLines() <= 1;
    }

    private void T() {
        p();
        p0();
        y0();
        f0();
        k();
        if (this.f22710V != 0) {
            r0();
        }
        Z();
    }

    private void U() {
        if (B()) {
            RectF rectF = this.f22727h0;
            this.f22692C0.o(rectF, this.f22718d.getWidth(), this.f22718d.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f22713a0);
            ((AbstractC1744h) this.f22697F).m0(rectF);
        }
    }

    private void V() {
        if (!B() || this.f22690B0) {
            return;
        }
        y();
        U();
    }

    private static void W(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                W((ViewGroup) childAt, z10);
            }
        }
    }

    private void Y() {
        TextView textView = this.f22750t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        EditText editText = this.f22718d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f22710V;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean c0() {
        return (this.f22716c.G() || ((this.f22716c.A() && M()) || this.f22716c.w() != null)) && this.f22716c.getMeasuredWidth() > 0;
    }

    private boolean d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f22714b.getMeasuredWidth() > 0;
    }

    private void e0() {
        if (this.f22750t == null || !this.f22748s || TextUtils.isEmpty(this.f22746r)) {
            return;
        }
        this.f22750t.setText(this.f22746r);
        androidx.transition.t.a(this.f22712a, this.f22756w);
        this.f22750t.setVisibility(0);
        this.f22750t.bringToFront();
        announceForAccessibility(this.f22746r);
    }

    private void f0() {
        if (this.f22710V == 1) {
            if (D6.c.h(getContext())) {
                this.f22711W = getResources().getDimensionPixelSize(p210p6.c.f33970z);
            } else if (D6.c.g(getContext())) {
                this.f22711W = getResources().getDimensionPixelSize(p210p6.c.f33969y);
            }
        }
    }

    private void g0(Rect rect) {
        G6.g gVar = this.f22705Q;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.f22715b0, rect.right, i10);
        }
        G6.g gVar2 = this.f22706R;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.f22717c0, rect.right, i11);
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f22718d;
        if (!(editText instanceof AutoCompleteTextView) || r.a(editText)) {
            return this.f22697F;
        }
        int iD = p301w6.a.d(this.f22718d, p210p6.a.f33893g);
        int i10 = this.f22710V;
        if (i10 == 2) {
            return K(getContext(), this.f22697F, iD, f22686K0);
        }
        if (i10 == 1) {
            return H(this.f22697F, this.f22721e0, iD, f22686K0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f22701H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f22701H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f22701H.addState(new int[0], G(false));
        }
        return this.f22701H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f22699G == null) {
            this.f22699G = G(true);
        }
        return this.f22699G;
    }

    private void h0() {
        if (this.f22740o != null) {
            EditText editText = this.f22718d;
            i0(editText == null ? null : editText.getText());
        }
    }

    private void j() {
        TextView textView = this.f22750t;
        if (textView != null) {
            this.f22712a.addView(textView);
            this.f22750t.setVisibility(0);
        }
    }

    private static void j0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? p210p6.h.f34076c : p210p6.h.f34075b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void k() {
        if (this.f22718d == null || this.f22710V != 1) {
            return;
        }
        if (D6.c.h(getContext())) {
            EditText editText = this.f22718d;
            AbstractC1099b0.C0(editText, AbstractC1099b0.E(editText), getResources().getDimensionPixelSize(p210p6.c.f33968x), AbstractC1099b0.D(this.f22718d), getResources().getDimensionPixelSize(p210p6.c.f33967w));
        } else if (D6.c.g(getContext())) {
            EditText editText2 = this.f22718d;
            AbstractC1099b0.C0(editText2, AbstractC1099b0.E(editText2), getResources().getDimensionPixelSize(p210p6.c.f33966v), AbstractC1099b0.D(this.f22718d), getResources().getDimensionPixelSize(p210p6.c.f33965u));
        }
    }

    private void k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f22740o;
        if (textView != null) {
            a0(textView, this.f22736m ? this.f22742p : this.f22744q);
            if (!this.f22736m && (colorStateList2 = this.f22760y) != null) {
                this.f22740o.setTextColor(colorStateList2);
            }
            if (!this.f22736m || (colorStateList = this.f22762z) == null) {
                return;
            }
            this.f22740o.setTextColor(colorStateList);
        }
    }

    private void l0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListG = this.f22687A;
        if (colorStateListG == null) {
            colorStateListG = p301w6.a.g(getContext(), p210p6.a.f33892f);
        }
        EditText editText = this.f22718d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = D.a.r(this.f22718d.getTextCursorDrawable()).mutate();
        if (Q() && (colorStateList = this.f22689B) != null) {
            colorStateListG = colorStateList;
        }
        D.a.o(drawableMutate, colorStateListG);
    }

    private void m() {
        G6.g gVar = this.f22697F;
        if (gVar == null) {
            return;
        }
        G6.k kVarB = gVar.B();
        G6.k kVar = this.f22707S;
        if (kVarB != kVar) {
            this.f22697F.setShapeAppearanceModel(kVar);
        }
        if (w()) {
            this.f22697F.Z(this.f22713a0, this.f22719d0);
        }
        int iQ = q();
        this.f22721e0 = iQ;
        this.f22697F.V(ColorStateList.valueOf(iQ));
        n();
        p0();
    }

    private void n() {
        if (this.f22705Q == null || this.f22706R == null) {
            return;
        }
        if (x()) {
            this.f22705Q.V(this.f22718d.isFocused() ? ColorStateList.valueOf(this.f22747r0) : ColorStateList.valueOf(this.f22719d0));
            this.f22706R.V(ColorStateList.valueOf(this.f22719d0));
        }
        invalidate();
    }

    private void o(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f22709U;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private void o0() {
        AbstractC1099b0.r0(this.f22718d, getEditTextBoxBackground());
    }

    private void p() {
        int i10 = this.f22710V;
        if (i10 == 0) {
            this.f22697F = null;
            this.f22705Q = null;
            this.f22706R = null;
            return;
        }
        if (i10 == 1) {
            this.f22697F = new G6.g(this.f22707S);
            this.f22705Q = new G6.g();
            this.f22706R = new G6.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f22710V + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f22691C || (this.f22697F instanceof AbstractC1744h)) {
                this.f22697F = new G6.g(this.f22707S);
            } else {
                this.f22697F = AbstractC1744h.h0(this.f22707S);
            }
            this.f22705Q = null;
            this.f22706R = null;
        }
    }

    private int q() {
        return this.f22710V == 1 ? p301w6.a.i(p301w6.a.e(this, p210p6.a.f33898l, 0), this.f22721e0) : this.f22721e0;
    }

    private boolean q0() {
        int iMax;
        if (this.f22718d == null || this.f22718d.getMeasuredHeight() >= (iMax = Math.max(this.f22716c.getMeasuredHeight(), this.f22714b.getMeasuredHeight()))) {
            return false;
        }
        this.f22718d.setMinimumHeight(iMax);
        return true;
    }

    private Rect r(Rect rect) {
        if (this.f22718d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f22725g0;
        boolean zH = com.google.android.material.internal.n.h(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f22710V;
        if (i10 == 1) {
            rect2.left = I(rect.left, zH);
            rect2.top = rect.top + this.f22711W;
            rect2.right = J(rect.right, zH);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = I(rect.left, zH);
            rect2.top = getPaddingTop();
            rect2.right = J(rect.right, zH);
            return rect2;
        }
        rect2.left = rect.left + this.f22718d.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.f22718d.getPaddingRight();
        return rect2;
    }

    private void r0() {
        if (this.f22710V != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f22712a.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f22712a.requestLayout();
            }
        }
    }

    private int s(Rect rect, Rect rect2, float f10) {
        return S() ? (int) (rect2.top + f10) : rect.bottom - this.f22718d.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.f22718d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f22718d = editText;
        int i10 = this.f22722f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f22726h);
        }
        int i11 = this.f22724g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f22728i);
        }
        this.f22703I = false;
        T();
        setTextInputAccessibilityDelegate(new d(this));
        this.f22692C0.i0(this.f22718d.getTypeface());
        this.f22692C0.a0(this.f22718d.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.f22692C0.X(this.f22718d.getLetterSpacing());
        int gravity = this.f22718d.getGravity();
        this.f22692C0.S((gravity & (-113)) | 48);
        this.f22692C0.Z(gravity);
        this.f22688A0 = AbstractC1099b0.A(editText);
        this.f22718d.addTextChangedListener(new a(editText));
        if (this.f22743p0 == null) {
            this.f22743p0 = this.f22718d.getHintTextColors();
        }
        if (this.f22691C) {
            if (TextUtils.isEmpty(this.f22693D)) {
                CharSequence hint = this.f22718d.getHint();
                this.f22720e = hint;
                setHint(hint);
                this.f22718d.setHint((CharSequence) null);
            }
            this.f22695E = true;
        }
        if (i12 >= 29) {
            l0();
        }
        if (this.f22740o != null) {
            i0(this.f22718d.getText());
        }
        n0();
        this.f22730j.f();
        this.f22714b.bringToFront();
        this.f22716c.bringToFront();
        C();
        this.f22716c.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f22693D)) {
            return;
        }
        this.f22693D = charSequence;
        this.f22692C0.g0(charSequence);
        if (this.f22690B0) {
            return;
        }
        U();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f22748s == z10) {
            return;
        }
        if (z10) {
            j();
        } else {
            Y();
            this.f22750t = null;
        }
        this.f22748s = z10;
    }

    private int t(Rect rect, float f10) {
        return S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f22718d.getCompoundPaddingTop();
    }

    private void t0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f22718d;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f22718d;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f22743p0;
        if (colorStateList2 != null) {
            this.f22692C0.M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f22743p0;
            this.f22692C0.M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f22763z0) : this.f22763z0));
        } else if (b0()) {
            this.f22692C0.M(this.f22730j.r());
        } else if (this.f22736m && (textView = this.f22740o) != null) {
            this.f22692C0.M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f22745q0) != null) {
            this.f22692C0.R(colorStateList);
        }
        if (z13 || !this.f22694D0 || (isEnabled() && z12)) {
            if (z11 || this.f22690B0) {
                z(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f22690B0) {
            F(z10);
        }
    }

    private Rect u(Rect rect) {
        if (this.f22718d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f22725g0;
        float fW = this.f22692C0.w();
        rect2.left = rect.left + this.f22718d.getCompoundPaddingLeft();
        rect2.top = t(rect, fW);
        rect2.right = rect.right - this.f22718d.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fW);
        return rect2;
    }

    private void u0() {
        EditText editText;
        if (this.f22750t == null || (editText = this.f22718d) == null) {
            return;
        }
        this.f22750t.setGravity(editText.getGravity());
        this.f22750t.setPadding(this.f22718d.getCompoundPaddingLeft(), this.f22718d.getCompoundPaddingTop(), this.f22718d.getCompoundPaddingRight(), this.f22718d.getCompoundPaddingBottom());
    }

    private int v() {
        float fQ;
        if (!this.f22691C) {
            return 0;
        }
        int i10 = this.f22710V;
        if (i10 == 0) {
            fQ = this.f22692C0.q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fQ = this.f22692C0.q() / 2.0f;
        }
        return (int) fQ;
    }

    private void v0() {
        EditText editText = this.f22718d;
        w0(editText == null ? null : editText.getText());
    }

    private boolean w() {
        return this.f22710V == 2 && x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(Editable editable) {
        if (this.f22738n.a(editable) != 0 || this.f22690B0) {
            L();
        } else {
            e0();
        }
    }

    private boolean x() {
        return this.f22713a0 > -1 && this.f22719d0 != 0;
    }

    private void x0(boolean z10, boolean z11) {
        int defaultColor = this.f22753u0.getDefaultColor();
        int colorForState = this.f22753u0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f22753u0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f22719d0 = colorForState2;
        } else if (z11) {
            this.f22719d0 = colorForState;
        } else {
            this.f22719d0 = defaultColor;
        }
    }

    private void y() {
        if (B()) {
            ((AbstractC1744h) this.f22697F).k0();
        }
    }

    private void z(boolean z10) {
        ValueAnimator valueAnimator = this.f22698F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22698F0.cancel();
        }
        if (z10 && this.f22696E0) {
            l(1.0f);
        } else {
            this.f22692C0.c0(1.0f);
        }
        this.f22690B0 = false;
        if (B()) {
            U();
        }
        v0();
        this.f22714b.l(false);
        this.f22716c.H(false);
    }

    public boolean M() {
        return this.f22716c.F();
    }

    public boolean N() {
        return this.f22730j.A();
    }

    public boolean O() {
        return this.f22730j.B();
    }

    final boolean P() {
        return this.f22690B0;
    }

    public boolean R() {
        return this.f22695E;
    }

    public void X() {
        this.f22714b.m();
    }

    void a0(TextView textView, int i10) {
        try {
            androidx.core.widget.i.n(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.i.n(textView, p210p6.i.f34100a);
        textView.setTextColor(androidx.core.content.c.c(getContext(), p210p6.b.f33913a));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f22712a.addView(view, layoutParams2);
        this.f22712a.setLayoutParams(layoutParams);
        r0();
        setEditText((EditText) view);
    }

    boolean b0() {
        return this.f22730j.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f22718d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f22720e != null) {
            boolean z10 = this.f22695E;
            this.f22695E = false;
            CharSequence hint = editText.getHint();
            this.f22718d.setHint(this.f22720e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f22718d.setHint(hint);
                this.f22695E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f22712a.getChildCount());
        for (int i11 = 0; i11 < this.f22712a.getChildCount(); i11++) {
            View childAt = this.f22712a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f22718d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f22702H0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f22702H0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f22700G0) {
            return;
        }
        this.f22700G0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f22692C0;
        boolean zF0 = aVar != null ? aVar.f0(drawableState) : false;
        if (this.f22718d != null) {
            s0(AbstractC1099b0.S(this) && isEnabled());
        }
        n0();
        y0();
        if (zF0) {
            invalidate();
        }
        this.f22700G0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f22718d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    G6.g getBoxBackground() {
        int i10 = this.f22710V;
        if (i10 == 1 || i10 == 2) {
            return this.f22697F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f22721e0;
    }

    public int getBoxBackgroundMode() {
        return this.f22710V;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f22711W;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.n.h(this) ? this.f22707S.j().a(this.f22727h0) : this.f22707S.l().a(this.f22727h0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.n.h(this) ? this.f22707S.l().a(this.f22727h0) : this.f22707S.j().a(this.f22727h0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.n.h(this) ? this.f22707S.r().a(this.f22727h0) : this.f22707S.t().a(this.f22727h0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.n.h(this) ? this.f22707S.t().a(this.f22727h0) : this.f22707S.r().a(this.f22727h0);
    }

    public int getBoxStrokeColor() {
        return this.f22751t0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f22753u0;
    }

    public int getBoxStrokeWidth() {
        return this.f22715b0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f22717c0;
    }

    public int getCounterMaxLength() {
        return this.f22734l;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f22732k && this.f22736m && (textView = this.f22740o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f22762z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f22760y;
    }

    public ColorStateList getCursorColor() {
        return this.f22687A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f22689B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f22743p0;
    }

    public EditText getEditText() {
        return this.f22718d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f22716c.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f22716c.n();
    }

    public int getEndIconMinSize() {
        return this.f22716c.o();
    }

    public int getEndIconMode() {
        return this.f22716c.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f22716c.q();
    }

    CheckableImageButton getEndIconView() {
        return this.f22716c.r();
    }

    public CharSequence getError() {
        if (this.f22730j.A()) {
            return this.f22730j.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f22730j.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f22730j.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f22730j.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f22716c.s();
    }

    public CharSequence getHelperText() {
        if (this.f22730j.B()) {
            return this.f22730j.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f22730j.u();
    }

    public CharSequence getHint() {
        if (this.f22691C) {
            return this.f22693D;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f22692C0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f22692C0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f22745q0;
    }

    public e getLengthCounter() {
        return this.f22738n;
    }

    public int getMaxEms() {
        return this.f22724g;
    }

    public int getMaxWidth() {
        return this.f22728i;
    }

    public int getMinEms() {
        return this.f22722f;
    }

    public int getMinWidth() {
        return this.f22726h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f22716c.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f22716c.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f22748s) {
            return this.f22746r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f22754v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f22752u;
    }

    public CharSequence getPrefixText() {
        return this.f22714b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f22714b.b();
    }

    public TextView getPrefixTextView() {
        return this.f22714b.d();
    }

    public G6.k getShapeAppearanceModel() {
        return this.f22707S;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f22714b.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f22714b.f();
    }

    public int getStartIconMinSize() {
        return this.f22714b.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f22714b.h();
    }

    public CharSequence getSuffixText() {
        return this.f22716c.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f22716c.x();
    }

    public TextView getSuffixTextView() {
        return this.f22716c.z();
    }

    public Typeface getTypeface() {
        return this.f22729i0;
    }

    public void i(f fVar) {
        this.f22735l0.add(fVar);
        if (this.f22718d != null) {
            fVar.a(this);
        }
    }

    void i0(Editable editable) {
        int iA = this.f22738n.a(editable);
        boolean z10 = this.f22736m;
        int i10 = this.f22734l;
        if (i10 == -1) {
            this.f22740o.setText(String.valueOf(iA));
            this.f22740o.setContentDescription(null);
            this.f22736m = false;
        } else {
            this.f22736m = iA > i10;
            j0(getContext(), this.f22740o, iA, this.f22734l, this.f22736m);
            if (z10 != this.f22736m) {
                k0();
            }
            this.f22740o.setText(K.a.c().j(getContext().getString(p210p6.h.f34077d, Integer.valueOf(iA), Integer.valueOf(this.f22734l))));
        }
        if (this.f22718d == null || z10 == this.f22736m) {
            return;
        }
        s0(false);
        y0();
        n0();
    }

    void l(float f10) {
        if (this.f22692C0.x() == f10) {
            return;
        }
        if (this.f22698F0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f22698F0 = valueAnimator;
            valueAnimator.setInterpolator(B6.d.g(getContext(), p210p6.a.f33870I, p223q6.a.f34719b));
            this.f22698F0.setDuration(B6.d.f(getContext(), p210p6.a.f33865D, 167));
            this.f22698F0.addUpdateListener(new c());
        }
        this.f22698F0.setFloatValues(this.f22692C0.x(), f10);
        this.f22698F0.start();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean m0() {
        boolean z10;
        if (this.f22718d == null) {
            return false;
        }
        boolean z11 = true;
        if (d0()) {
            int measuredWidth = this.f22714b.getMeasuredWidth() - this.f22718d.getPaddingLeft();
            if (this.f22731j0 == null || this.f22733k0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f22731j0 = colorDrawable;
                this.f22733k0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.f22718d);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.f22731j0;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f22718d, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f22731j0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.f22718d);
            androidx.core.widget.i.i(this.f22718d, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.f22731j0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (c0()) {
            int measuredWidth2 = this.f22716c.z().getMeasuredWidth() - this.f22718d.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.f22716c.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + AbstractC1137v.b((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.f22718d);
            Drawable drawable3 = this.f22737m0;
            if (drawable3 != null && this.f22739n0 != measuredWidth2) {
                this.f22739n0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f22718d, drawableArrA3[0], drawableArrA3[1], this.f22737m0, drawableArrA3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f22737m0 = colorDrawable2;
                this.f22739n0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrA3[2];
            Drawable drawable5 = this.f22737m0;
            if (drawable4 != drawable5) {
                this.f22741o0 = drawable4;
                androidx.core.widget.i.i(this.f22718d, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                return true;
            }
        } else if (this.f22737m0 != null) {
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.f22718d);
            if (drawableArrA4[2] == this.f22737m0) {
                androidx.core.widget.i.i(this.f22718d, drawableArrA4[0], drawableArrA4[1], this.f22741o0, drawableArrA4[3]);
            } else {
                z11 = z10;
            }
            this.f22737m0 = null;
            return z11;
        }
        return z10;
    }

    void n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f22718d;
        if (editText == null || this.f22710V != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (N.a(background)) {
            background = background.mutate();
        }
        if (b0()) {
            background.setColorFilter(C1081k.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f22736m && (textView = this.f22740o) != null) {
            background.setColorFilter(C1081k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            D.a.c(background);
            this.f22718d.refreshDrawableState();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f22692C0.H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f22716c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f22704I0 = false;
        boolean zQ0 = q0();
        boolean zM0 = m0();
        if (zQ0 || zM0) {
            this.f22718d.post(new Runnable() { // from class: com.google.android.material.textfield.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22682a.f22718d.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f22718d;
        if (editText != null) {
            Rect rect = this.f22723f0;
            com.google.android.material.internal.b.a(this, editText, rect);
            g0(rect);
            if (this.f22691C) {
                this.f22692C0.a0(this.f22718d.getTextSize());
                int gravity = this.f22718d.getGravity();
                this.f22692C0.S((gravity & (-113)) | 48);
                this.f22692C0.Z(gravity);
                this.f22692C0.O(r(rect));
                this.f22692C0.W(u(rect));
                this.f22692C0.J();
                if (!B() || this.f22690B0) {
                    return;
                }
                U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f22704I0) {
            this.f22716c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f22704I0 = true;
        }
        u0();
        this.f22716c.x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.d());
        setError(gVar.f22770c);
        if (gVar.f22771d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f22708T) {
            float fA = this.f22707S.r().a(this.f22727h0);
            float fA2 = this.f22707S.t().a(this.f22727h0);
            G6.k kVarM = G6.k.a().A(this.f22707S.s()).F(this.f22707S.q()).r(this.f22707S.k()).v(this.f22707S.i()).B(fA2).G(fA).s(this.f22707S.l().a(this.f22727h0)).w(this.f22707S.j().a(this.f22727h0)).m();
            this.f22708T = z10;
            setShapeAppearanceModel(kVarM);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        if (b0()) {
            gVar.f22770c = getError();
        }
        gVar.f22771d = this.f22716c.E();
        return gVar;
    }

    void p0() {
        EditText editText = this.f22718d;
        if (editText == null || this.f22697F == null) {
            return;
        }
        if ((this.f22703I || editText.getBackground() == null) && this.f22710V != 0) {
            o0();
            this.f22703I = true;
        }
    }

    void s0(boolean z10) {
        t0(z10, false);
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f22721e0 != i10) {
            this.f22721e0 = i10;
            this.f22755v0 = i10;
            this.f22759x0 = i10;
            this.f22761y0 = i10;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.c.c(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f22755v0 = defaultColor;
        this.f22721e0 = defaultColor;
        this.f22757w0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f22759x0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f22761y0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f22710V) {
            return;
        }
        this.f22710V = i10;
        if (this.f22718d != null) {
            T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f22711W = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f22707S = this.f22707S.v().z(i10, this.f22707S.r()).E(i10, this.f22707S.t()).q(i10, this.f22707S.j()).u(i10, this.f22707S.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f22751t0 != i10) {
            this.f22751t0 = i10;
            y0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f22747r0 = colorStateList.getDefaultColor();
            this.f22763z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f22749s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f22751t0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f22751t0 != colorStateList.getDefaultColor()) {
            this.f22751t0 = colorStateList.getDefaultColor();
        }
        y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f22753u0 != colorStateList) {
            this.f22753u0 = colorStateList;
            y0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f22715b0 = i10;
        y0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f22717c0 = i10;
        y0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f22732k != z10) {
            if (z10) {
                androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(getContext());
                this.f22740o = c10;
                c10.setId(p210p6.e.f34001U);
                Typeface typeface = this.f22729i0;
                if (typeface != null) {
                    this.f22740o.setTypeface(typeface);
                }
                this.f22740o.setMaxLines(1);
                this.f22730j.e(this.f22740o, 2);
                AbstractC1137v.d((ViewGroup.MarginLayoutParams) this.f22740o.getLayoutParams(), getResources().getDimensionPixelOffset(p210p6.c.f33944Z));
                k0();
                h0();
            } else {
                this.f22730j.C(this.f22740o, 2);
                this.f22740o = null;
            }
            this.f22732k = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f22734l != i10) {
            if (i10 > 0) {
                this.f22734l = i10;
            } else {
                this.f22734l = -1;
            }
            if (this.f22732k) {
                h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f22742p != i10) {
            this.f22742p = i10;
            k0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f22762z != colorStateList) {
            this.f22762z = colorStateList;
            k0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f22744q != i10) {
            this.f22744q = i10;
            k0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f22760y != colorStateList) {
            this.f22760y = colorStateList;
            k0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f22687A != colorStateList) {
            this.f22687A = colorStateList;
            l0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f22689B != colorStateList) {
            this.f22689B = colorStateList;
            if (Q()) {
                l0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f22743p0 = colorStateList;
        this.f22745q0 = colorStateList;
        if (this.f22718d != null) {
            s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        W(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f22716c.N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f22716c.O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f22716c.P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f22716c.R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f22716c.T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f22716c.U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f22716c.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f22716c.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f22716c.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f22716c.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f22716c.Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f22716c.a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f22730j.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f22730j.w();
        } else {
            this.f22730j.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f22730j.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f22730j.F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f22730j.G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f22716c.b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f22716c.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f22716c.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f22716c.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f22716c.g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f22730j.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f22730j.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f22694D0 != z10) {
            this.f22694D0 = z10;
            s0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!O()) {
                setHelperTextEnabled(true);
            }
            this.f22730j.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f22730j.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f22730j.K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f22730j.J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f22691C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f22696E0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f22691C) {
            this.f22691C = z10;
            if (z10) {
                CharSequence hint = this.f22718d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f22693D)) {
                        setHint(hint);
                    }
                    this.f22718d.setHint((CharSequence) null);
                }
                this.f22695E = true;
            } else {
                this.f22695E = false;
                if (!TextUtils.isEmpty(this.f22693D) && TextUtils.isEmpty(this.f22718d.getHint())) {
                    this.f22718d.setHint(this.f22693D);
                }
                setHintInternal(null);
            }
            if (this.f22718d != null) {
                r0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f22692C0.P(i10);
        this.f22745q0 = this.f22692C0.p();
        if (this.f22718d != null) {
            s0(false);
            r0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f22745q0 != colorStateList) {
            if (this.f22743p0 == null) {
                this.f22692C0.R(colorStateList);
            }
            this.f22745q0 = colorStateList;
            if (this.f22718d != null) {
                s0(false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.f22738n = eVar;
    }

    public void setMaxEms(int i10) {
        this.f22724g = i10;
        EditText editText = this.f22718d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f22728i = i10;
        EditText editText = this.f22718d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f22722f = i10;
        EditText editText = this.f22718d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f22726h = i10;
        EditText editText = this.f22718d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f22716c.i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f22716c.k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f22716c.m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f22716c.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f22716c.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f22750t == null) {
            androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(getContext());
            this.f22750t = c10;
            c10.setId(p210p6.e.f34004X);
            AbstractC1099b0.w0(this.f22750t, 2);
            C1255c c1255cA = A();
            this.f22756w = c1255cA;
            c1255cA.p0(67L);
            this.f22758x = A();
            setPlaceholderTextAppearance(this.f22754v);
            setPlaceholderTextColor(this.f22752u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f22748s) {
                setPlaceholderTextEnabled(true);
            }
            this.f22746r = charSequence;
        }
        v0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f22754v = i10;
        TextView textView = this.f22750t;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f22752u != colorStateList) {
            this.f22752u = colorStateList;
            TextView textView = this.f22750t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f22714b.n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f22714b.o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f22714b.p(colorStateList);
    }

    public void setShapeAppearanceModel(G6.k kVar) {
        G6.g gVar = this.f22697F;
        if (gVar == null || gVar.B() == kVar) {
            return;
        }
        this.f22707S = kVar;
        m();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f22714b.q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f22714b.t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f22714b.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f22714b.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f22714b.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f22714b.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f22714b.y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f22714b.z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f22716c.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f22716c.q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f22716c.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f22718d;
        if (editText != null) {
            AbstractC1099b0.n0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f22729i0) {
            this.f22729i0 = typeface;
            this.f22692C0.i0(typeface);
            this.f22730j.N(typeface);
            TextView textView = this.f22740o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f22697F == null || this.f22710V == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f22718d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f22718d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f22719d0 = this.f22763z0;
        } else if (b0()) {
            if (this.f22753u0 != null) {
                x0(z11, z10);
            } else {
                this.f22719d0 = getErrorCurrentTextColors();
            }
        } else if (!this.f22736m || (textView = this.f22740o) == null) {
            if (z11) {
                this.f22719d0 = this.f22751t0;
            } else if (z10) {
                this.f22719d0 = this.f22749s0;
            } else {
                this.f22719d0 = this.f22747r0;
            }
        } else if (this.f22753u0 != null) {
            x0(z11, z10);
        } else {
            this.f22719d0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            l0();
        }
        this.f22716c.I();
        X();
        if (this.f22710V == 2) {
            int i10 = this.f22713a0;
            if (z11 && isEnabled()) {
                this.f22713a0 = this.f22717c0;
            } else {
                this.f22713a0 = this.f22715b0;
            }
            if (this.f22713a0 != i10) {
                V();
            }
        }
        if (this.f22710V == 1) {
            if (!isEnabled()) {
                this.f22721e0 = this.f22757w0;
            } else if (z10 && !z11) {
                this.f22721e0 = this.f22761y0;
            } else if (z11) {
                this.f22721e0 = this.f22759x0;
            } else {
                this.f22721e0 = this.f22755v0;
            }
        }
        m();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f22685J0;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f22722f = -1;
        this.f22724g = -1;
        this.f22726h = -1;
        this.f22728i = -1;
        this.f22730j = new v(this);
        this.f22738n = new e() { // from class: com.google.android.material.textfield.I
            @Override // com.google.android.material.textfield.TextInputLayout.e
            public final int a(Editable editable) {
                return TextInputLayout.b(editable);
            }
        };
        this.f22723f0 = new Rect();
        this.f22725g0 = new Rect();
        this.f22727h0 = new RectF();
        this.f22735l0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f22692C0 = aVar;
        this.f22704I0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f22712a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = p223q6.a.f34718a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        g0 g0VarJ = com.google.android.material.internal.k.j(context2, attributeSet, p210p6.j.f34132B5, i10, i11, p210p6.j.f34316Y5, p210p6.j.f34300W5, p210p6.j.f34470q6, p210p6.j.f34510v6, p210p6.j.f34542z6);
        A a10 = new A(this, g0VarJ);
        this.f22714b = a10;
        this.f22691C = g0VarJ.a(p210p6.j.f34534y6, true);
        setHint(g0VarJ.p(p210p6.j.f34172G5));
        this.f22696E0 = g0VarJ.a(p210p6.j.f34526x6, true);
        this.f22694D0 = g0VarJ.a(p210p6.j.f34486s6, true);
        if (g0VarJ.s(p210p6.j.f34188I5)) {
            setMinEms(g0VarJ.k(p210p6.j.f34188I5, -1));
        } else if (g0VarJ.s(p210p6.j.f34164F5)) {
            setMinWidth(g0VarJ.f(p210p6.j.f34164F5, -1));
        }
        if (g0VarJ.s(p210p6.j.f34180H5)) {
            setMaxEms(g0VarJ.k(p210p6.j.f34180H5, -1));
        } else if (g0VarJ.s(p210p6.j.f34156E5)) {
            setMaxWidth(g0VarJ.f(p210p6.j.f34156E5, -1));
        }
        this.f22707S = G6.k.e(context2, attributeSet, i10, i11).m();
        this.f22709U = context2.getResources().getDimensionPixelOffset(p210p6.c.f33941W);
        this.f22711W = g0VarJ.e(p210p6.j.f34212L5, 0);
        this.f22715b0 = g0VarJ.f(p210p6.j.f34268S5, context2.getResources().getDimensionPixelSize(p210p6.c.f33942X));
        this.f22717c0 = g0VarJ.f(p210p6.j.f34276T5, context2.getResources().getDimensionPixelSize(p210p6.c.f33943Y));
        this.f22713a0 = this.f22715b0;
        float fD = g0VarJ.d(p210p6.j.f34244P5, -1.0f);
        float fD2 = g0VarJ.d(p210p6.j.f34236O5, -1.0f);
        float fD3 = g0VarJ.d(p210p6.j.f34220M5, -1.0f);
        float fD4 = g0VarJ.d(p210p6.j.f34228N5, -1.0f);
        G6.k.b bVarV = this.f22707S.v();
        if (fD >= 0.0f) {
            bVarV.B(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.G(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.f22707S = bVarV.m();
        ColorStateList colorStateListB = D6.c.b(context2, g0VarJ, p210p6.j.f34196J5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f22755v0 = defaultColor;
            this.f22721e0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f22757w0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f22759x0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f22761y0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f22759x0 = this.f22755v0;
                ColorStateList colorStateListA = p112i.a.a(context2, p210p6.b.f33915c);
                this.f22757w0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.f22761y0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f22721e0 = 0;
            this.f22755v0 = 0;
            this.f22757w0 = 0;
            this.f22759x0 = 0;
            this.f22761y0 = 0;
        }
        if (g0VarJ.s(p210p6.j.f34148D5)) {
            ColorStateList colorStateListC = g0VarJ.c(p210p6.j.f34148D5);
            this.f22745q0 = colorStateListC;
            this.f22743p0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = D6.c.b(context2, g0VarJ, p210p6.j.f34252Q5);
        this.f22751t0 = g0VarJ.b(p210p6.j.f34252Q5, 0);
        this.f22747r0 = androidx.core.content.c.c(context2, p210p6.b.f33916d);
        this.f22763z0 = androidx.core.content.c.c(context2, p210p6.b.f33917e);
        this.f22749s0 = androidx.core.content.c.c(context2, p210p6.b.f33918f);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (g0VarJ.s(p210p6.j.f34260R5)) {
            setBoxStrokeErrorColor(D6.c.b(context2, g0VarJ, p210p6.j.f34260R5));
        }
        if (g0VarJ.n(p210p6.j.f34542z6, -1) != -1) {
            setHintTextAppearance(g0VarJ.n(p210p6.j.f34542z6, 0));
        }
        this.f22687A = g0VarJ.c(p210p6.j.f34333a6);
        this.f22689B = g0VarJ.c(p210p6.j.f34342b6);
        int iN = g0VarJ.n(p210p6.j.f34470q6, 0);
        CharSequence charSequenceP = g0VarJ.p(p210p6.j.f34430l6);
        int iK = g0VarJ.k(p210p6.j.f34422k6, 1);
        boolean zA = g0VarJ.a(p210p6.j.f34438m6, false);
        int iN2 = g0VarJ.n(p210p6.j.f34510v6, 0);
        boolean zA2 = g0VarJ.a(p210p6.j.f34502u6, false);
        CharSequence charSequenceP2 = g0VarJ.p(p210p6.j.f34494t6);
        int iN3 = g0VarJ.n(p210p6.j.f34181H6, 0);
        CharSequence charSequenceP3 = g0VarJ.p(p210p6.j.f34173G6);
        boolean zA3 = g0VarJ.a(p210p6.j.f34284U5, false);
        setCounterMaxLength(g0VarJ.k(p210p6.j.f34292V5, -1));
        this.f22744q = g0VarJ.n(p210p6.j.f34316Y5, 0);
        this.f22742p = g0VarJ.n(p210p6.j.f34300W5, 0);
        setBoxBackgroundMode(g0VarJ.k(p210p6.j.f34204K5, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.f22742p);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.f22744q);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        if (g0VarJ.s(p210p6.j.f34478r6)) {
            setErrorTextColor(g0VarJ.c(p210p6.j.f34478r6));
        }
        if (g0VarJ.s(p210p6.j.f34518w6)) {
            setHelperTextColor(g0VarJ.c(p210p6.j.f34518w6));
        }
        if (g0VarJ.s(p210p6.j.f34125A6)) {
            setHintTextColor(g0VarJ.c(p210p6.j.f34125A6));
        }
        if (g0VarJ.s(p210p6.j.f34324Z5)) {
            setCounterTextColor(g0VarJ.c(p210p6.j.f34324Z5));
        }
        if (g0VarJ.s(p210p6.j.f34308X5)) {
            setCounterOverflowTextColor(g0VarJ.c(p210p6.j.f34308X5));
        }
        if (g0VarJ.s(p210p6.j.f34189I6)) {
            setPlaceholderTextColor(g0VarJ.c(p210p6.j.f34189I6));
        }
        s sVar = new s(this, g0VarJ);
        this.f22716c = sVar;
        boolean zA4 = g0VarJ.a(p210p6.j.f34140C5, true);
        g0VarJ.w();
        AbstractC1099b0.w0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1099b0.y0(this, 1);
        }
        frameLayout.addView(a10);
        frameLayout.addView(sVar);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f22716c.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f22716c.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f22716c.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f22716c.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f22716c.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f22714b.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f22714b.s(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }
}
