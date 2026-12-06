package p275u6;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1077g;
import androidx.appcompat.widget.g0;
import androidx.vectordrawable.graphics.drawable.c;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.material.drawable.d;
import com.google.android.material.internal.k;
import com.google.android.material.internal.n;
import io.sentry.ProfileChunk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p210p6.e;
import p210p6.h;
import p210p6.i;
import p210p6.j;
import p286v4.S;
import p286v4.T;

/* JADX INFO: loaded from: classes2.dex */
public class b extends C1077g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f36174A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[][] f36175B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int f36176C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f36177y = i.f34110k;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f36178z = {p210p6.a.f33880S};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f36179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LinkedHashSet f36180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f36181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f36183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f36184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f36185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f36186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f36187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f36188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ColorStateList f36189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ColorStateList f36190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f36191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f36192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f36193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f36194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f36195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f36196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f36197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f36198x;

    class a extends androidx.vectordrawable.graphics.drawable.b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = b.this.f36189o;
            if (colorStateList != null) {
                D.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            b bVar = b.this;
            ColorStateList colorStateList = bVar.f36189o;
            if (colorStateList != null) {
                D.a.n(drawable, colorStateList.getColorForState(bVar.f36193s, b.this.f36189o.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: u6.b$b, reason: collision with other inner class name */
    static class C0635b extends View.BaseSavedState {
        public static final Parcelable.Creator<C0635b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36200a;

        /* JADX INFO: renamed from: u6.b$b$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0635b createFromParcel(Parcel parcel) {
                return new C0635b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0635b[] newArray(int i10) {
                return new C0635b[i10];
            }
        }

        /* synthetic */ C0635b(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String d() {
            int i10 = this.f36200a;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + d() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f36200a));
        }

        C0635b(Parcelable parcelable) {
            super(parcelable);
        }

        private C0635b(Parcel parcel) {
            super(parcel);
            this.f36200a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = p210p6.a.f33879R;
        f36174A = new int[]{i10};
        f36175B = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f36176C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", ProfileChunk.PLATFORM_ANDROID);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33890d);
    }

    private boolean c(g0 g0Var) {
        return g0Var.n(j.f34411j3, 0) == f36176C && g0Var.n(j.f34419k3, 0) == 0;
    }

    private void e() {
        this.f36186l = d.c(this.f36186l, this.f36189o, androidx.core.widget.c.c(this));
        this.f36187m = d.c(this.f36187m, this.f36190p, this.f36191q);
        g();
        h();
        super.setButtonDrawable(d.a(this.f36186l, this.f36187m));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.f36195u != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        c cVar;
        if (this.f36188n) {
            c cVar2 = this.f36197w;
            if (cVar2 != null) {
                cVar2.f(this.f36198x);
                this.f36197w.b(this.f36198x);
            }
            Drawable drawable = this.f36186l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.f36197w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(e.f34009b, e.f34008a0, cVar, false);
            ((AnimatedStateListDrawable) this.f36186l).addTransition(e.f34016i, e.f34008a0, this.f36197w, false);
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.f36192r;
        if (i10 == 1) {
            return getResources().getString(h.f34090q);
        }
        return i10 == 0 ? getResources().getString(h.f34092s) : getResources().getString(h.f34091r);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f36181g == null) {
            int[][] iArr = f36175B;
            int[] iArr2 = new int[iArr.length];
            int iD = p301w6.a.d(this, p210p6.a.f33892f);
            int iD2 = p301w6.a.d(this, p210p6.a.f33894h);
            int iD3 = p301w6.a.d(this, p210p6.a.f33898l);
            int iD4 = p301w6.a.d(this, p210p6.a.f33895i);
            iArr2[0] = p301w6.a.j(iD3, iD2, 1.0f);
            iArr2[1] = p301w6.a.j(iD3, iD, 1.0f);
            iArr2[2] = p301w6.a.j(iD3, iD4, 0.54f);
            iArr2[3] = p301w6.a.j(iD3, iD4, 0.38f);
            iArr2[4] = p301w6.a.j(iD3, iD4, 0.38f);
            this.f36181g = new ColorStateList(iArr, iArr2);
        }
        return this.f36181g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f36189o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f36186l;
        if (drawable != null && (colorStateList2 = this.f36189o) != null) {
            D.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f36187m;
        if (drawable2 == null || (colorStateList = this.f36190p) == null) {
            return;
        }
        D.a.o(drawable2, colorStateList);
    }

    public boolean d() {
        return this.f36184j;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f36186l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f36187m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f36190p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f36191q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f36189o;
    }

    public int getCheckedState() {
        return this.f36192r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f36185k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f36192r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f36182h && this.f36189o == null && this.f36190p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f36178z);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f36174A);
        }
        this.f36193s = d.e(iArrOnCreateDrawableState);
        i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f36183i || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (n.h(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            D.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f36185k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0635b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0635b c0635b = (C0635b) parcelable;
        super.onRestoreInstanceState(c0635b.getSuperState());
        setCheckedState(c0635b.f36200a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C0635b c0635b = new C0635b(super.onSaveInstanceState());
        c0635b.f36200a = getCheckedState();
        return c0635b;
    }

    @Override // androidx.appcompat.widget.C1077g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p112i.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f36187m = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(p112i.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f36190p == colorStateList) {
            return;
        }
        this.f36190p = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f36191q == mode) {
            return;
        }
        this.f36191q = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f36189o == colorStateList) {
            return;
        }
        this.f36189o = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f36183i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManagerA;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f36192r != i10) {
            this.f36192r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            f();
            if (this.f36194t) {
                return;
            }
            this.f36194t = true;
            LinkedHashSet linkedHashSet = this.f36180f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            }
            if (this.f36192r != 2 && (onCheckedChangeListener = this.f36196v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerA = T.a(getContext().getSystemService(S.a()))) != null) {
                autofillManagerA.notifyValueChanged(this);
            }
            this.f36194t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f36185k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f36184j == z10) {
            return;
        }
        this.f36184j = z10;
        refreshDrawableState();
        Iterator it = this.f36179e.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f36196v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f36195u = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f36182h = z10;
        if (z10) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f36177y;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f36179e = new LinkedHashSet();
        this.f36180f = new LinkedHashSet();
        this.f36197w = c.a(getContext(), p210p6.d.f33975e);
        this.f36198x = new a();
        Context context2 = getContext();
        this.f36186l = androidx.core.widget.c.a(this);
        this.f36189o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        g0 g0VarJ = k.j(context2, attributeSet, j.f34402i3, i10, i11, new int[0]);
        this.f36187m = g0VarJ.g(j.f34427l3);
        if (this.f36186l != null && k.g(context2) && c(g0VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.f36186l = p112i.a.b(context2, p210p6.d.f33974d);
            this.f36188n = true;
            if (this.f36187m == null) {
                this.f36187m = p112i.a.b(context2, p210p6.d.f33976f);
            }
        }
        this.f36190p = D6.c.b(context2, g0VarJ, j.f34435m3);
        this.f36191q = n.i(g0VarJ.k(j.f34443n3, -1), PorterDuff.Mode.SRC_IN);
        this.f36182h = g0VarJ.a(j.f34483s3, false);
        this.f36183i = g0VarJ.a(j.f34451o3, true);
        this.f36184j = g0VarJ.a(j.f34475r3, false);
        this.f36185k = g0VarJ.p(j.f34467q3);
        if (g0VarJ.s(j.f34459p3)) {
            setCheckedState(g0VarJ.k(j.f34459p3, 0));
        }
        g0VarJ.w();
        e();
    }

    @Override // androidx.appcompat.widget.C1077g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f36186l = drawable;
        this.f36188n = false;
        e();
    }

    private void i() {
    }
}
