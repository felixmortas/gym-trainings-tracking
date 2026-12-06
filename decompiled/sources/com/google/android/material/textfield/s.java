package com.google.android.material.textfield;

import M.AbstractC0811c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.g0;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1137v;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
class s extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f22813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f22814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckableImageButton f22815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f22816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuff.Mode f22817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnLongClickListener f22818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CheckableImageButton f22819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f22820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashSet f22822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f22823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f22824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView.ScaleType f22826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnLongClickListener f22827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f22828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextView f22829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22830r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private EditText f22831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AccessibilityManager f22832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AbstractC0811c.a f22833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TextWatcher f22834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TextInputLayout.f f22835w;

    class a extends com.google.android.material.internal.j {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            s.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.j, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            s.this.m().b(charSequence, i10, i11, i12);
        }
    }

    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            if (s.this.f22831s == textInputLayout.getEditText()) {
                return;
            }
            if (s.this.f22831s != null) {
                s.this.f22831s.removeTextChangedListener(s.this.f22834v);
                if (s.this.f22831s.getOnFocusChangeListener() == s.this.m().e()) {
                    s.this.f22831s.setOnFocusChangeListener(null);
                }
            }
            s.this.f22831s = textInputLayout.getEditText();
            if (s.this.f22831s != null) {
                s.this.f22831s.addTextChangedListener(s.this.f22834v);
            }
            s.this.m().n(s.this.f22831s);
            s sVar = s.this;
            sVar.h0(sVar.m());
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            s.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            s.this.M();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f22839a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f22840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22842d;

        d(s sVar, g0 g0Var) {
            this.f22840b = sVar;
            this.f22841c = g0Var.n(p210p6.j.f34369e6, 0);
            this.f22842d = g0Var.n(p210p6.j.f34141C6, 0);
        }

        private t b(int i10) {
            if (i10 == -1) {
                return new C1743g(this.f22840b);
            }
            if (i10 == 0) {
                return new x(this.f22840b);
            }
            if (i10 == 1) {
                return new z(this.f22840b, this.f22842d);
            }
            if (i10 == 2) {
                return new C1742f(this.f22840b);
            }
            if (i10 == 3) {
                return new q(this.f22840b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        t c(int i10) {
            t tVar = (t) this.f22839a.get(i10);
            if (tVar != null) {
                return tVar;
            }
            t tVarB = b(i10);
            this.f22839a.append(i10, tVarB);
            return tVarB;
        }
    }

    s(TextInputLayout textInputLayout, g0 g0Var) {
        super(textInputLayout.getContext());
        this.f22821i = 0;
        this.f22822j = new LinkedHashSet();
        this.f22834v = new a();
        b bVar = new b();
        this.f22835w = bVar;
        this.f22832t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f22813a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f22814b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, p210p6.e.f34000T);
        this.f22815c = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, p210p6.e.f33999S);
        this.f22819g = checkableImageButtonI2;
        this.f22820h = new d(this, g0Var);
        androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(getContext());
        this.f22829q = c10;
        C(g0Var);
        B(g0Var);
        D(g0Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(c10);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(g0 g0Var) {
        if (!g0Var.s(p210p6.j.f34149D6)) {
            if (g0Var.s(p210p6.j.f34405i6)) {
                this.f22823k = D6.c.b(getContext(), g0Var, p210p6.j.f34405i6);
            }
            if (g0Var.s(p210p6.j.f34414j6)) {
                this.f22824l = com.google.android.material.internal.n.i(g0Var.k(p210p6.j.f34414j6, -1), null);
            }
        }
        if (g0Var.s(p210p6.j.f34387g6)) {
            U(g0Var.k(p210p6.j.f34387g6, 0));
            if (g0Var.s(p210p6.j.f34360d6)) {
                Q(g0Var.p(p210p6.j.f34360d6));
            }
            O(g0Var.a(p210p6.j.f34351c6, true));
        } else if (g0Var.s(p210p6.j.f34149D6)) {
            if (g0Var.s(p210p6.j.f34157E6)) {
                this.f22823k = D6.c.b(getContext(), g0Var, p210p6.j.f34157E6);
            }
            if (g0Var.s(p210p6.j.f34165F6)) {
                this.f22824l = com.google.android.material.internal.n.i(g0Var.k(p210p6.j.f34165F6, -1), null);
            }
            U(g0Var.a(p210p6.j.f34149D6, false) ? 1 : 0);
            Q(g0Var.p(p210p6.j.f34133B6));
        }
        T(g0Var.f(p210p6.j.f34378f6, getResources().getDimensionPixelSize(p210p6.c.f33938T)));
        if (g0Var.s(p210p6.j.f34396h6)) {
            X(u.b(g0Var.k(p210p6.j.f34396h6, -1)));
        }
    }

    private void C(g0 g0Var) {
        if (g0Var.s(p210p6.j.f34454o6)) {
            this.f22816d = D6.c.b(getContext(), g0Var, p210p6.j.f34454o6);
        }
        if (g0Var.s(p210p6.j.f34462p6)) {
            this.f22817e = com.google.android.material.internal.n.i(g0Var.k(p210p6.j.f34462p6, -1), null);
        }
        if (g0Var.s(p210p6.j.f34446n6)) {
            c0(g0Var.g(p210p6.j.f34446n6));
        }
        this.f22815c.setContentDescription(getResources().getText(p210p6.h.f34079f));
        AbstractC1099b0.w0(this.f22815c, 2);
        this.f22815c.setClickable(false);
        this.f22815c.setPressable(false);
        this.f22815c.setFocusable(false);
    }

    private void D(g0 g0Var) {
        this.f22829q.setVisibility(8);
        this.f22829q.setId(p210p6.e.f34006Z);
        this.f22829q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        AbstractC1099b0.p0(this.f22829q, 1);
        q0(g0Var.n(p210p6.j.f34285U6, 0));
        if (g0Var.s(p210p6.j.f34293V6)) {
            r0(g0Var.c(p210p6.j.f34293V6));
        }
        p0(g0Var.p(p210p6.j.f34277T6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AbstractC0811c.a aVar = this.f22833u;
        if (aVar == null || (accessibilityManager = this.f22832t) == null) {
            return;
        }
        AbstractC0811c.b(accessibilityManager, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f22833u == null || this.f22832t == null || !AbstractC1099b0.R(this)) {
            return;
        }
        AbstractC0811c.a(this.f22832t, this.f22833u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(t tVar) {
        if (this.f22831s == null) {
            return;
        }
        if (tVar.e() != null) {
            this.f22831s.setOnFocusChangeListener(tVar.e());
        }
        if (tVar.g() != null) {
            this.f22819g.setOnFocusChangeListener(tVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(p210p6.g.f34037b, viewGroup, false);
        checkableImageButton.setId(i10);
        u.e(checkableImageButton);
        if (D6.c.g(getContext())) {
            AbstractC1137v.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator it = this.f22822j.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void s0(t tVar) {
        tVar.s();
        this.f22833u = tVar.h();
        g();
    }

    private int t(t tVar) {
        int i10 = this.f22820h.f22841c;
        return i10 == 0 ? tVar.d() : i10;
    }

    private void t0(t tVar) {
        M();
        this.f22833u = null;
        tVar.u();
    }

    private void u0(boolean z10) {
        if (!z10 || n() == null) {
            u.a(this.f22813a, this.f22819g, this.f22823k, this.f22824l);
            return;
        }
        Drawable drawableMutate = D.a.r(n()).mutate();
        D.a.n(drawableMutate, this.f22813a.getErrorCurrentTextColors());
        this.f22819g.setImageDrawable(drawableMutate);
    }

    private void v0() {
        this.f22814b.setVisibility((this.f22819g.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f22828p == null || this.f22830r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f22815c.setVisibility(s() != null && this.f22813a.N() && this.f22813a.b0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f22813a.m0();
    }

    private void y0() {
        int visibility = this.f22829q.getVisibility();
        int i10 = (this.f22828p == null || this.f22830r) ? 8 : 0;
        if (visibility != i10) {
            m().q(i10 == 0);
        }
        v0();
        this.f22829q.setVisibility(i10);
        this.f22813a.m0();
    }

    boolean A() {
        return this.f22821i != 0;
    }

    boolean E() {
        return A() && this.f22819g.isChecked();
    }

    boolean F() {
        return this.f22814b.getVisibility() == 0 && this.f22819g.getVisibility() == 0;
    }

    boolean G() {
        return this.f22815c.getVisibility() == 0;
    }

    void H(boolean z10) {
        this.f22830r = z10;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f22813a.b0());
        }
    }

    void J() {
        u.d(this.f22813a, this.f22819g, this.f22823k);
    }

    void K() {
        u.d(this.f22813a, this.f22815c, this.f22816d);
    }

    void L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        t tVarM = m();
        boolean z12 = true;
        if (!tVarM.l() || (zIsChecked = this.f22819g.isChecked()) == tVarM.m()) {
            z11 = false;
        } else {
            this.f22819g.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!tVarM.j() || (zIsActivated = this.f22819g.isActivated()) == tVarM.k()) {
            z12 = z11;
        } else {
            N(!zIsActivated);
        }
        if (z10 || z12) {
            J();
        }
    }

    void N(boolean z10) {
        this.f22819g.setActivated(z10);
    }

    void O(boolean z10) {
        this.f22819g.setCheckable(z10);
    }

    void P(int i10) {
        Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f22819g.setContentDescription(charSequence);
        }
    }

    void R(int i10) {
        S(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    void S(Drawable drawable) {
        this.f22819g.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f22813a, this.f22819g, this.f22823k, this.f22824l);
            J();
        }
    }

    void T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f22825m) {
            this.f22825m = i10;
            u.g(this.f22819g, i10);
            u.g(this.f22815c, i10);
        }
    }

    void U(int i10) {
        if (this.f22821i == i10) {
            return;
        }
        t0(m());
        int i11 = this.f22821i;
        this.f22821i = i10;
        j(i11);
        a0(i10 != 0);
        t tVarM = m();
        R(t(tVarM));
        P(tVarM.c());
        O(tVarM.l());
        if (!tVarM.i(this.f22813a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f22813a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        s0(tVarM);
        V(tVarM.f());
        EditText editText = this.f22831s;
        if (editText != null) {
            tVarM.n(editText);
            h0(tVarM);
        }
        u.a(this.f22813a, this.f22819g, this.f22823k, this.f22824l);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        u.h(this.f22819g, onClickListener, this.f22827o);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.f22827o = onLongClickListener;
        u.i(this.f22819g, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.f22826n = scaleType;
        u.j(this.f22819g, scaleType);
        u.j(this.f22815c, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.f22823k != colorStateList) {
            this.f22823k = colorStateList;
            u.a(this.f22813a, this.f22819g, colorStateList, this.f22824l);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.f22824l != mode) {
            this.f22824l = mode;
            u.a(this.f22813a, this.f22819g, this.f22823k, mode);
        }
    }

    void a0(boolean z10) {
        if (F() != z10) {
            this.f22819g.setVisibility(z10 ? 0 : 8);
            v0();
            x0();
            this.f22813a.m0();
        }
    }

    void b0(int i10) {
        c0(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.f22815c.setImageDrawable(drawable);
        w0();
        u.a(this.f22813a, this.f22815c, this.f22816d, this.f22817e);
    }

    void d0(View.OnClickListener onClickListener) {
        u.h(this.f22815c, onClickListener, this.f22818f);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f22818f = onLongClickListener;
        u.i(this.f22815c, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.f22816d != colorStateList) {
            this.f22816d = colorStateList;
            u.a(this.f22813a, this.f22815c, colorStateList, this.f22817e);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.f22817e != mode) {
            this.f22817e = mode;
            u.a(this.f22813a, this.f22815c, this.f22816d, mode);
        }
    }

    void h() {
        this.f22819g.performClick();
        this.f22819g.jumpDrawablesToCurrentState();
    }

    void i0(int i10) {
        j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    void j0(CharSequence charSequence) {
        this.f22819g.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.f22815c;
        }
        if (A() && F()) {
            return this.f22819g;
        }
        return null;
    }

    void k0(int i10) {
        l0(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    CharSequence l() {
        return this.f22819g.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.f22819g.setImageDrawable(drawable);
    }

    t m() {
        return this.f22820h.c(this.f22821i);
    }

    void m0(boolean z10) {
        if (z10 && this.f22821i != 1) {
            U(1);
        } else {
            if (z10) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.f22819g.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.f22823k = colorStateList;
        u.a(this.f22813a, this.f22819g, colorStateList, this.f22824l);
    }

    int o() {
        return this.f22825m;
    }

    void o0(PorterDuff.Mode mode) {
        this.f22824l = mode;
        u.a(this.f22813a, this.f22819g, this.f22823k, mode);
    }

    int p() {
        return this.f22821i;
    }

    void p0(CharSequence charSequence) {
        this.f22828p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f22829q.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.f22826n;
    }

    void q0(int i10) {
        androidx.core.widget.i.n(this.f22829q, i10);
    }

    CheckableImageButton r() {
        return this.f22819g;
    }

    void r0(ColorStateList colorStateList) {
        this.f22829q.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.f22815c.getDrawable();
    }

    CharSequence u() {
        return this.f22819g.getContentDescription();
    }

    Drawable v() {
        return this.f22819g.getDrawable();
    }

    CharSequence w() {
        return this.f22828p;
    }

    ColorStateList x() {
        return this.f22829q.getTextColors();
    }

    void x0() {
        if (this.f22813a.f22718d == null) {
            return;
        }
        AbstractC1099b0.C0(this.f22829q, getContext().getResources().getDimensionPixelSize(p210p6.c.f33922D), this.f22813a.f22718d.getPaddingTop(), (F() || G()) ? 0 : AbstractC1099b0.D(this.f22813a.f22718d), this.f22813a.f22718d.getPaddingBottom());
    }

    int y() {
        return AbstractC1099b0.D(this) + AbstractC1099b0.D(this.f22829q) + ((F() || G()) ? this.f22819g.getMeasuredWidth() + AbstractC1137v.b((ViewGroup.MarginLayoutParams) this.f22819g.getLayoutParams()) : 0);
    }

    TextView z() {
        return this.f22829q;
    }
}
