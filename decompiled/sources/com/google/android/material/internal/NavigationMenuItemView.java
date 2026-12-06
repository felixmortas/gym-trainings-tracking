package com.google.android.material.internal;

import M.A;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.S;
import androidx.appcompat.widget.l0;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends d implements androidx.appcompat.view.menu.n.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int[] f22479G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private FrameLayout f22480A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private androidx.appcompat.view.menu.i f22481B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ColorStateList f22482C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f22483D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Drawable f22484E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C1096a f22485F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22486v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22487w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f22488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f22489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final CheckedTextView f22490z;

    class a extends C1096a {
        a() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.p0(NavigationMenuItemView.this.f22488x);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void B() {
        if (D()) {
            this.f22490z.setVisibility(8);
            FrameLayout frameLayout = this.f22480A;
            if (frameLayout != null) {
                S.a aVar = (S.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f22480A.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f22490z.setVisibility(0);
        FrameLayout frameLayout2 = this.f22480A;
        if (frameLayout2 != null) {
            S.a aVar2 = (S.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f22480A.setLayoutParams(aVar2);
        }
    }

    private StateListDrawable C() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(p098h.a.f28871t, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f22479G, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean D() {
        return this.f22481B.getTitle() == null && this.f22481B.getIcon() == null && this.f22481B.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f22480A == null) {
                this.f22480A = (FrameLayout) ((ViewStub) findViewById(p210p6.e.f34012e)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f22480A.removeAllViews();
            this.f22480A.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(androidx.appcompat.view.menu.i iVar, int i10) {
        this.f22481B = iVar;
        if (iVar.getItemId() > 0) {
            setId(iVar.getItemId());
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            AbstractC1099b0.r0(this, C());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        l0.a(this, iVar.getTooltipText());
        B();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public androidx.appcompat.view.menu.i getItemData() {
        return this.f22481B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.i iVar = this.f22481B;
        if (iVar != null && iVar.isCheckable() && this.f22481B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22479G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f22488x != z10) {
            this.f22488x = z10;
            this.f22485F.sendAccessibilityEvent(this.f22490z, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f22490z.setChecked(z10);
        CheckedTextView checkedTextView = this.f22490z;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f22489y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f22483D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = D.a.r(drawable).mutate();
                D.a.o(drawable, this.f22482C);
            }
            int i10 = this.f22486v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f22487w) {
            if (this.f22484E == null) {
                Drawable drawableF = B.h.f(getResources(), p210p6.d.f33980j, getContext().getTheme());
                this.f22484E = drawableF;
                if (drawableF != null) {
                    int i11 = this.f22486v;
                    drawableF.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f22484E;
        }
        androidx.core.widget.i.i(this.f22490z, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f22490z.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f22486v = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f22482C = colorStateList;
        this.f22483D = colorStateList != null;
        androidx.appcompat.view.menu.i iVar = this.f22481B;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f22490z.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f22487w = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.i.n(this.f22490z, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f22490z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f22490z.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22489y = true;
        a aVar = new a();
        this.f22485F = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(p210p6.g.f34036a, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(p210p6.c.f33947c));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(p210p6.e.f34013f);
        this.f22490z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC1099b0.n0(checkedTextView, aVar);
    }
}
