package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1099b0;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int f21892j0 = i.f34117r;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f21893k0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Integer f21894e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f21895f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f21896g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView.ScaleType f21897h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Boolean f21898i0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33886Y);
    }

    private Pair S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void T(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.d.f(background);
        if (colorStateListValueOf != null) {
            G6.g gVar = new G6.g();
            gVar.V(colorStateListValueOf);
            gVar.L(context);
            gVar.U(AbstractC1099b0.u(this));
            AbstractC1099b0.r0(this, gVar);
        }
    }

    private void U(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void V() {
        if (this.f21895f0 || this.f21896g0) {
            TextView textViewE = l.e(this);
            TextView textViewC = l.c(this);
            if (textViewE == null && textViewC == null) {
                return;
            }
            Pair pairS = S(textViewE, textViewC);
            if (this.f21895f0 && textViewE != null) {
                U(textViewE, pairS);
            }
            if (!this.f21896g0 || textViewC == null) {
                return;
            }
            U(textViewC, pairS);
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable == null || this.f21894e0 == null) {
            return drawable;
        }
        Drawable drawableR = D.a.r(drawable.mutate());
        D.a.n(drawableR, this.f21894e0.intValue());
        return drawableR;
    }

    private void X() {
        ImageView imageViewB = l.b(this);
        if (imageViewB != null) {
            Boolean bool = this.f21898i0;
            if (bool != null) {
                imageViewB.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f21897h0;
            if (scaleType != null) {
                imageViewB.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f21897h0;
    }

    public Integer getNavigationIconTint() {
        return this.f21894e0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        G6.h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        V();
        X();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        G6.h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f21898i0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f21898i0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f21897h0 != scaleType) {
            this.f21897h0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f21894e0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f21896g0 != z10) {
            this.f21896g0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f21895f0 != z10) {
            this.f21895f0 = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void x(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.g;
        if (z10) {
            ((androidx.appcompat.view.menu.g) menu).d0();
        }
        super.x(i10);
        if (z10) {
            ((androidx.appcompat.view.menu.g) menu).c0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f21892j0;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = k.i(context2, attributeSet, j.f34234O3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(j.f34258R3)) {
            setNavigationIconTint(typedArrayI.getColor(j.f34258R3, -1));
        }
        this.f21895f0 = typedArrayI.getBoolean(j.f34274T3, false);
        this.f21896g0 = typedArrayI.getBoolean(j.f34266S3, false);
        int i12 = typedArrayI.getInt(j.f34250Q3, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f21893k0;
            if (i12 < scaleTypeArr.length) {
                this.f21897h0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayI.hasValue(j.f34242P3)) {
            this.f21898i0 = Boolean.valueOf(typedArrayI.getBoolean(j.f34242P3, false));
        }
        typedArrayI.recycle();
        T(context2);
    }
}
