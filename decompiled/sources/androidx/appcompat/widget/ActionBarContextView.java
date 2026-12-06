package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1119l0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC1071a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f11254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f11255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f11256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f11257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f11258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f11259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f11260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f11261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11265t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f11266a;

        a(androidx.appcompat.view.b bVar) {
            this.f11266a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11266a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f11259n == null) {
            LayoutInflater.from(getContext()).inflate(p098h.g.f28988a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f11259n = linearLayout;
            this.f11260o = (TextView) linearLayout.findViewById(p098h.f.f28967f);
            this.f11261p = (TextView) this.f11259n.findViewById(p098h.f.f28966e);
            if (this.f11262q != 0) {
                this.f11260o.setTextAppearance(getContext(), this.f11262q);
            }
            if (this.f11263r != 0) {
                this.f11261p.setTextAppearance(getContext(), this.f11263r);
            }
        }
        this.f11260o.setText(this.f11254i);
        this.f11261p.setText(this.f11255j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f11254i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f11255j);
        this.f11261p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f11259n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f11259n.getParent() == null) {
            addView(this.f11259n);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1071a
    public /* bridge */ /* synthetic */ C1119l0 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f11256k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC1071a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC1071a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f11255j;
    }

    public CharSequence getTitle() {
        return this.f11254i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f11256k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f11265t, (ViewGroup) this, false);
            this.f11256k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f11256k);
        }
        View viewFindViewById = this.f11256k.findViewById(p098h.f.f28971j);
        this.f11257l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.e();
        C1073c c1073c = this.f11635d;
        if (c1073c != null) {
            c1073c.y();
        }
        C1073c c1073c2 = new C1073c(getContext());
        this.f11635d = c1073c2;
        c1073c2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.c(this.f11635d, this.f11633b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f11635d.o(this);
        this.f11634c = actionMenuView;
        AbstractC1099b0.r0(actionMenuView, null);
        addView(this.f11634c, layoutParams);
    }

    public boolean j() {
        return this.f11264s;
    }

    public void k() {
        removeAllViews();
        this.f11258m = null;
        this.f11634c = null;
        this.f11635d = null;
        View view = this.f11257l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C1073c c1073c = this.f11635d;
        if (c1073c != null) {
            return c1073c.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1073c c1073c = this.f11635d;
        if (c1073c != null) {
            c1073c.B();
            this.f11635d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1071a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zB = r0.b(this);
        int paddingRight = zB ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f11256k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11256k.getLayoutParams();
            int i14 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC1071a.d(paddingRight, i14, zB);
            paddingRight = AbstractC1071a.d(iD + e(this.f11256k, iD, paddingTop, paddingTop2, zB), i15, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f11259n;
        if (linearLayout != null && this.f11258m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f11259n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f11258m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f11634c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f11636e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, androidx.customview.widget.a.INVALID_ID);
        View view = this.f11256k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11256k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f11634c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f11634c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f11259n;
        if (linearLayout != null && this.f11258m == null) {
            if (this.f11264s) {
                this.f11259n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f11259n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f11259n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f11258m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f11258m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f11636e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC1071a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC1071a
    public void setContentHeight(int i10) {
        this.f11636e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f11258m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f11258m = view;
        if (view != null && (linearLayout = this.f11259n) != null) {
            removeView(linearLayout);
            this.f11259n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f11255j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f11254i = charSequence;
        i();
        AbstractC1099b0.q0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f11264s) {
            requestLayout();
        }
        this.f11264s = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC1071a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28858g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        g0 g0VarV = g0.v(context, attributeSet, p098h.j.f29268y, i10, 0);
        AbstractC1099b0.r0(this, g0VarV.g(p098h.j.f29273z));
        this.f11262q = g0VarV.n(p098h.j.f29041D, 0);
        this.f11263r = g0VarV.n(p098h.j.f29036C, 0);
        this.f11636e = g0VarV.m(p098h.j.f29031B, 0);
        this.f11265t = g0VarV.n(p098h.j.f29026A, p098h.g.f28991d);
        g0VarV.w();
    }
}
