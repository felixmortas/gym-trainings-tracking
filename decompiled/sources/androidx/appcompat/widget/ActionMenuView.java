package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends S implements androidx.appcompat.view.menu.g.b, androidx.appcompat.view.menu.n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    e f11303A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f11304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f11305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C1073c f11308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f11309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f11310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f11312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11313y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11314z;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements androidx.appcompat.view.menu.m.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean b(androidx.appcompat.view.menu.g gVar) {
            return false;
        }
    }

    public static class c extends S.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11320f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f11315a = cVar.f11315a;
        }

        public c(int i10, int i11) {
            super(i10, i11);
            this.f11315a = false;
        }
    }

    private class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.f11303A;
            return eVar != null && eVar.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.g.a aVar = ActionMenuView.this.f11310v;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    static int L(View view, int i10, int i11, int i12, int i13) {
        int i14;
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = false;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.f();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, androidx.customview.widget.a.INVALID_ID), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        if (!cVar.f11315a && z11) {
            z10 = true;
        }
        cVar.f11318d = z10;
        cVar.f11316b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), iMakeMeasureSpec);
        return i14;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void M(int i10, int i11) {
        long j10;
        int i12;
        boolean z10;
        ?? r10;
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i14 = size - paddingLeft;
        int i15 = this.f11313y;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = i15 + (i17 / i16);
        int childCount = getChildCount();
        int iMax = 0;
        int i19 = 0;
        boolean z11 = false;
        int i20 = 0;
        int iMax2 = 0;
        int i21 = 0;
        long j11 = 0;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            int i22 = size2;
            if (childAt.getVisibility() == 8) {
                i13 = i18;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                i20++;
                if (z12) {
                    int i23 = this.f11314z;
                    r10 = 0;
                    childAt.setPadding(i23, 0, i23, 0);
                } else {
                    r10 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f11320f = r10;
                cVar.f11317c = r10;
                cVar.f11316b = r10;
                cVar.f11318d = r10;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r10;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r10;
                cVar.f11319e = z12 && ((ActionMenuItemView) childAt).f();
                int iL = L(childAt, i18, cVar.f11315a ? 1 : i16, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iL);
                i13 = i18;
                if (cVar.f11318d) {
                    i21++;
                }
                if (cVar.f11315a) {
                    z11 = true;
                }
                i16 -= iL;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iL == 1) {
                    j11 |= (long) (1 << i19);
                }
            }
            i19++;
            size2 = i22;
            i18 = i13;
        }
        int i24 = size2;
        int i25 = i18;
        char c10 = 2;
        boolean z13 = z11 && i20 == 2;
        boolean z14 = false;
        while (true) {
            if (i21 <= 0 || i16 <= 0) {
                j10 = 1;
                break;
            }
            int i26 = ViewDefaults.NUMBER_OF_LINES;
            long j12 = 0;
            char c11 = c10;
            int i27 = 0;
            int i28 = 0;
            j10 = 1;
            while (i28 < childCount) {
                c cVar2 = (c) getChildAt(i28).getLayoutParams();
                boolean z15 = z13;
                if (cVar2.f11318d) {
                    int i29 = cVar2.f11316b;
                    if (i29 < i26) {
                        j12 = 1 << i28;
                        i26 = i29;
                        i27 = 1;
                    } else if (i29 == i26) {
                        j12 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z13 = z15;
            }
            boolean z16 = z13;
            j11 |= j12;
            if (i27 > i16) {
                break;
            }
            int i30 = i26 + 1;
            int i31 = 0;
            while (i31 < childCount) {
                View childAt2 = getChildAt(i31);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j13 = 1 << i31;
                if ((j12 & j13) == 0) {
                    if (cVar3.f11316b == i30) {
                        j11 |= j13;
                    }
                    i31 = i31;
                } else {
                    if (!z16 || !cVar3.f11319e) {
                        z10 = true;
                    } else if (i16 == 1) {
                        int i32 = this.f11314z;
                        z10 = true;
                        childAt2.setPadding(i32 + i25, 0, i32, 0);
                    } else {
                        z10 = true;
                    }
                    cVar3.f11316b++;
                    cVar3.f11320f = z10;
                    i16--;
                }
                i31++;
            }
            c10 = c11;
            z13 = z16;
            z14 = true;
        }
        boolean z17 = !z11 && i20 == 1;
        if (i16 <= 0 || j11 == 0 || (i16 >= i20 - 1 && !z17 && iMax2 <= 1)) {
            i12 = 0;
        } else {
            float fBitCount = Long.bitCount(j11);
            if (z17) {
                i12 = 0;
            } else {
                if ((j11 & j10) != 0) {
                    i12 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f11319e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i12 = 0;
                }
                int i33 = childCount - 1;
                if ((j11 & ((long) (1 << i33))) != 0 && !((c) getChildAt(i33).getLayoutParams()).f11319e) {
                    fBitCount -= 0.5f;
                }
            }
            int i34 = fBitCount > 0.0f ? (int) ((i16 * i25) / fBitCount) : i12;
            boolean z18 = z14;
            for (int i35 = i12; i35 < childCount; i35++) {
                if ((j11 & ((long) (1 << i35))) != 0) {
                    View childAt3 = getChildAt(i35);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f11317c = i34;
                        cVar4.f11320f = true;
                        if (i35 == 0 && !cVar4.f11319e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i34) / 2;
                        }
                        z18 = true;
                    } else if (cVar4.f11315a) {
                        cVar4.f11317c = i34;
                        cVar4.f11320f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i34) / 2;
                        z18 = true;
                    } else {
                        if (i35 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i34 / 2;
                        }
                    }
                }
            }
            z14 = z18;
        }
        if (z14) {
            for (int i36 = i12; i36 < childCount; i36++) {
                View childAt4 = getChildAt(i36);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f11320f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f11316b * i25) + cVar5.f11317c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i14, mode != 1073741824 ? iMax : i24);
    }

    public void B() {
        C1073c c1073c = this.f11308t;
        if (c1073c != null) {
            c1073c.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.S
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.S
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.S
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public c F() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f11315a = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean G(int i10) {
        boolean zA = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    public boolean H() {
        C1073c c1073c = this.f11308t;
        return c1073c != null && c1073c.B();
    }

    public boolean I() {
        C1073c c1073c = this.f11308t;
        return c1073c != null && c1073c.D();
    }

    public boolean J() {
        C1073c c1073c = this.f11308t;
        return c1073c != null && c1073c.E();
    }

    public boolean K() {
        return this.f11307s;
    }

    public androidx.appcompat.view.menu.g N() {
        return this.f11304p;
    }

    public void O(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f11309u = aVar;
        this.f11310v = aVar2;
    }

    public boolean P() {
        C1073c c1073c = this.f11308t;
        return c1073c != null && c1073c.K();
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(androidx.appcompat.view.menu.g gVar) {
        this.f11304p = gVar;
    }

    @Override // androidx.appcompat.widget.S, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean d(androidx.appcompat.view.menu.i iVar) {
        return this.f11304p.L(iVar, 0);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f11304p == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            this.f11304p = gVar;
            gVar.R(new d());
            C1073c c1073c = new C1073c(context);
            this.f11308t = c1073c;
            c1073c.J(true);
            C1073c c1073c2 = this.f11308t;
            androidx.appcompat.view.menu.m.a bVar = this.f11309u;
            if (bVar == null) {
                bVar = new b();
            }
            c1073c2.c(bVar);
            this.f11304p.c(this.f11308t, this.f11305q);
            this.f11308t.H(this);
        }
        return this.f11304p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f11308t.A();
    }

    public int getPopupTheme() {
        return this.f11306r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1073c c1073c = this.f11308t;
        if (c1073c != null) {
            c1073c.e(false);
            if (this.f11308t.E()) {
                this.f11308t.B();
                this.f11308t.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // androidx.appcompat.widget.S, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f11311w) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zB = r0.b(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f11315a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (G(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    G(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f11315a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f11315a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = i27 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.S, android.view.View
    protected void onMeasure(int i10, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean z10 = this.f11311w;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f11311w = z11;
        if (z10 != z11) {
            this.f11312x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f11311w && (gVar = this.f11304p) != null && size != this.f11312x) {
            this.f11312x = size;
            gVar.K(true);
        }
        int childCount = getChildCount();
        if (this.f11311w && childCount > 0) {
            M(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            c cVar = (c) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f11308t.G(z10);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f11303A = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f11308t.I(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f11307s = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f11306r != i10) {
            this.f11306r = i10;
            if (i10 == 0) {
                this.f11305q = getContext();
            } else {
                this.f11305q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(C1073c c1073c) {
        this.f11308t = c1073c;
        c1073c.H(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f11313y = (int) (56.0f * f10);
        this.f11314z = (int) (f10 * 4.0f);
        this.f11305q = context;
        this.f11306r = 0;
    }
}
