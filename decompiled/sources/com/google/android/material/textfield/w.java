package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C1074d;
import androidx.appcompat.widget.T;
import androidx.core.view.AbstractC1099b0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class w extends C1074d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T f22881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AccessibilityManager f22882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f22883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f22884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f22885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f22886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f22888l;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            w wVar = w.this;
            w.this.l(i10 < 0 ? wVar.f22881e.t() : wVar.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = w.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = w.this.f22881e.w();
                    i10 = w.this.f22881e.v();
                    j10 = w.this.f22881e.u();
                }
                onItemClickListener.onItemClick(w.this.f22881e.m(), view, i10, j10);
            }
            w.this.f22881e.dismiss();
        }
    }

    private class b extends ArrayAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ColorStateList f22890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ColorStateList f22891b;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = w.this.f22888l.getColorForState(iArr2, 0);
            int colorForState2 = w.this.f22888l.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{p301w6.a.i(w.this.f22887k, colorForState), p301w6.a.i(w.this.f22887k, colorForState2), w.this.f22887k});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(w.this.f22887k);
            if (this.f22891b == null) {
                return colorDrawable;
            }
            D.a.o(colorDrawable, this.f22890a);
            return new RippleDrawable(this.f22891b, colorDrawable, null);
        }

        private boolean c() {
            return w.this.f22887k != 0;
        }

        private boolean d() {
            return w.this.f22888l != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{w.this.f22888l.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f22891b = e();
            this.f22890a = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                AbstractC1099b0.r0(textView, w.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33888b);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f22882f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f22882f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f22882f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i10 = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f22881e.v()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableE = this.f22881e.e();
        if (drawableE != null) {
            drawableE.getPadding(this.f22883g);
            Rect rect = this.f22883g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.p0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f22881e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f22886j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.R()) ? super.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.f22885i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f22887k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f22888l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.R() && super.getHint() == null && com.google.android.material.internal.e.d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22881e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f22881e.k(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        T t10 = this.f22881e;
        if (t10 != null) {
            t10.n(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f22886j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof G6.g) {
            ((G6.g) dropDownBackground).V(this.f22886j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f22881e.K(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f22887k = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f22888l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f22881e.show();
        } else {
            super.showDropDown();
        }
    }

    public w(Context context, AttributeSet attributeSet, int i10) {
        super(J6.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f22883g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.k.i(context2, attributeSet, p210p6.j.f34365e2, i10, p210p6.i.f34101b, new int[0]);
        if (typedArrayI.hasValue(p210p6.j.f34374f2) && typedArrayI.getInt(p210p6.j.f34374f2, 0) == 0) {
            setKeyListener(null);
        }
        this.f22884h = typedArrayI.getResourceId(p210p6.j.f34401i2, p210p6.g.f34046k);
        this.f22885i = typedArrayI.getDimensionPixelOffset(p210p6.j.f34383g2, p210p6.c.f33936R);
        if (typedArrayI.hasValue(p210p6.j.f34392h2)) {
            this.f22886j = ColorStateList.valueOf(typedArrayI.getColor(p210p6.j.f34392h2, 0));
        }
        this.f22887k = typedArrayI.getColor(p210p6.j.f34410j2, 0);
        this.f22888l = D6.c.a(context2, typedArrayI, p210p6.j.f34418k2);
        this.f22882f = (AccessibilityManager) context2.getSystemService("accessibility");
        T t10 = new T(context2);
        this.f22881e = t10;
        t10.H(true);
        t10.B(this);
        t10.G(2);
        t10.k(getAdapter());
        t10.J(new a());
        if (typedArrayI.hasValue(p210p6.j.f34426l2)) {
            setSimpleItems(typedArrayI.getResourceId(p210p6.j.f34426l2, 0));
        }
        typedArrayI.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f22884h, strArr));
    }
}
