package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements H, androidx.core.view.F, androidx.core.view.G {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final int[] f11268F = {p098h.a.f28853b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ViewPropertyAnimator f11269A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final AnimatorListenerAdapter f11270B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Runnable f11271C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Runnable f11272D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final androidx.core.view.H f11273E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f11276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f11277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I f11278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f11279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f11284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f11287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f11288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f11289p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f11290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f11291r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f11292s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f11293t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private L0 f11294u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private L0 f11295v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private L0 f11296w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private L0 f11297x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f11298y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f11299z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11269A = null;
            actionBarOverlayLayout.f11284k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11269A = null;
            actionBarOverlayLayout.f11284k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11269A = actionBarOverlayLayout.f11277d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f11270B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11269A = actionBarOverlayLayout.f11277d.animate().translationY(-ActionBarOverlayLayout.this.f11277d.getHeight()).setListener(ActionBarOverlayLayout.this.f11270B);
        }
    }

    public interface d {
        void a();

        void b(int i10);

        void c();

        void d(boolean z10);

        void e();

        void f();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11275b = 0;
        this.f11287n = new Rect();
        this.f11288o = new Rect();
        this.f11289p = new Rect();
        this.f11290q = new Rect();
        this.f11291r = new Rect();
        this.f11292s = new Rect();
        this.f11293t = new Rect();
        L0 l10 = L0.f12903b;
        this.f11294u = l10;
        this.f11295v = l10;
        this.f11296w = l10;
        this.f11297x = l10;
        this.f11270B = new a();
        this.f11271C = new b();
        this.f11272D = new c();
        p(context);
        this.f11273E = new androidx.core.view.H(this);
    }

    private void j() {
        o();
        this.f11272D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean k(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private I n(View view) {
        if (view instanceof I) {
            return (I) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void p(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f11268F);
        this.f11274a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f11279f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f11280g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f11299z = new OverScroller(context);
    }

    private void r() {
        o();
        postDelayed(this.f11272D, 600L);
    }

    private void s() {
        o();
        postDelayed(this.f11271C, 600L);
    }

    private void u() {
        o();
        this.f11271C.run();
    }

    private boolean v(float f10) {
        this.f11299z.fling(0, 0, 0, (int) f10, 0, 0, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES);
        return this.f11299z.getFinalY() > this.f11277d.getHeight();
    }

    @Override // androidx.appcompat.widget.H
    public boolean a() {
        t();
        return this.f11278e.a();
    }

    @Override // androidx.appcompat.widget.H
    public boolean b() {
        t();
        return this.f11278e.b();
    }

    @Override // androidx.appcompat.widget.H
    public boolean c() {
        t();
        return this.f11278e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.H
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        t();
        this.f11278e.d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f11279f == null || this.f11280g) {
            return;
        }
        int bottom = this.f11277d.getVisibility() == 0 ? (int) (this.f11277d.getBottom() + this.f11277d.getTranslationY() + 0.5f) : 0;
        this.f11279f.setBounds(0, bottom, getWidth(), this.f11279f.getIntrinsicHeight() + bottom);
        this.f11279f.draw(canvas);
    }

    @Override // androidx.appcompat.widget.H
    public boolean e() {
        t();
        return this.f11278e.e();
    }

    @Override // androidx.appcompat.widget.H
    public void f() {
        t();
        this.f11278e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.H
    public boolean g() {
        t();
        return this.f11278e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f11277d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f11273E.a();
    }

    public CharSequence getTitle() {
        t();
        return this.f11278e.getTitle();
    }

    @Override // androidx.appcompat.widget.H
    public void h(int i10) {
        t();
        if (i10 == 2) {
            this.f11278e.o();
        } else if (i10 == 5) {
            this.f11278e.w();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.H
    public void i() {
        t();
        this.f11278e.q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void o() {
        removeCallbacks(this.f11271C);
        removeCallbacks(this.f11272D);
        ViewPropertyAnimator viewPropertyAnimator = this.f11269A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        t();
        L0 l0Y = L0.y(windowInsets, this);
        boolean zK = k(this.f11277d, new Rect(l0Y.j(), l0Y.l(), l0Y.k(), l0Y.i()), true, true, false, true);
        AbstractC1099b0.f(this, l0Y, this.f11287n);
        Rect rect = this.f11287n;
        L0 l0M = l0Y.m(rect.left, rect.top, rect.right, rect.bottom);
        this.f11294u = l0M;
        boolean z10 = true;
        if (!this.f11295v.equals(l0M)) {
            this.f11295v = this.f11294u;
            zK = true;
        }
        if (this.f11288o.equals(this.f11287n)) {
            z10 = zK;
        } else {
            this.f11288o.set(this.f11287n);
        }
        if (z10) {
            requestLayout();
        }
        return l0Y.a().c().b().w();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p(getContext());
        AbstractC1099b0.k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        t();
        measureChildWithMargins(this.f11277d, i10, 0, i11, 0);
        e eVar = (e) this.f11277d.getLayoutParams();
        int iMax = Math.max(0, this.f11277d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f11277d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f11277d.getMeasuredState());
        boolean z10 = (AbstractC1099b0.L(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f11274a;
            if (this.f11282i && this.f11277d.getTabContainer() != null) {
                measuredHeight += this.f11274a;
            }
        } else {
            measuredHeight = this.f11277d.getVisibility() != 8 ? this.f11277d.getMeasuredHeight() : 0;
        }
        this.f11289p.set(this.f11287n);
        L0 l10 = this.f11294u;
        this.f11296w = l10;
        if (this.f11281h || z10) {
            this.f11296w = new L0.a(this.f11296w).d(C.d.b(l10.j(), this.f11296w.l() + measuredHeight, this.f11296w.k(), this.f11296w.i())).a();
        } else {
            Rect rect = this.f11289p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f11296w = l10.m(0, measuredHeight, 0, 0);
        }
        k(this.f11276c, this.f11289p, true, true, true, true);
        if (!this.f11297x.equals(this.f11296w)) {
            L0 l11 = this.f11296w;
            this.f11297x = l11;
            AbstractC1099b0.g(this.f11276c, l11);
        }
        measureChildWithMargins(this.f11276c, i10, 0, i11, 0);
        e eVar2 = (e) this.f11276c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f11276c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f11276c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f11276c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f11283j || !z10) {
            return false;
        }
        if (v(f11)) {
            j();
        } else {
            u();
        }
        this.f11284k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // androidx.core.view.G
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.F
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.F
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // androidx.core.view.F
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        t();
        int i11 = this.f11286m ^ i10;
        this.f11286m = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f11298y;
        if (dVar != null) {
            dVar.d(!z11);
            if (z10 || !z11) {
                this.f11298y.a();
            } else {
                this.f11298y.e();
            }
        }
        if ((i11 & 256) == 0 || this.f11298y == null) {
            return;
        }
        AbstractC1099b0.k0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f11275b = i10;
        d dVar = this.f11298y;
        if (dVar != null) {
            dVar.b(i10);
        }
    }

    public boolean q() {
        return this.f11281h;
    }

    public void setActionBarHideOffset(int i10) {
        o();
        this.f11277d.setTranslationY(-Math.max(0, Math.min(i10, this.f11277d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f11298y = dVar;
        if (getWindowToken() != null) {
            this.f11298y.b(this.f11275b);
            int i10 = this.f11286m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                AbstractC1099b0.k0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f11282i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f11283j) {
            this.f11283j = z10;
            if (z10) {
                return;
            }
            o();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        t();
        this.f11278e.setIcon(i10);
    }

    public void setLogo(int i10) {
        t();
        this.f11278e.s(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f11281h = z10;
        this.f11280g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.H
    public void setWindowCallback(Window.Callback callback) {
        t();
        this.f11278e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.H
    public void setWindowTitle(CharSequence charSequence) {
        t();
        this.f11278e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void t() {
        if (this.f11276c == null) {
            this.f11276c = (ContentFrameLayout) findViewById(p098h.f.f28963b);
            this.f11277d = (ActionBarContainer) findViewById(p098h.f.f28964c);
            this.f11278e = n(findViewById(p098h.f.f28962a));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // androidx.core.view.F
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.F
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f11273E.b(view, view2, i10);
        this.f11285l = getActionBarHideOffset();
        o();
        d dVar = this.f11298y;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f11277d.getVisibility() != 0) {
            return false;
        }
        return this.f11283j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f11283j && !this.f11284k) {
            if (this.f11285l <= this.f11277d.getHeight()) {
                s();
            } else {
                r();
            }
        }
        d dVar = this.f11298y;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f11285l + i11;
        this.f11285l = i14;
        setActionBarHideOffset(i14);
    }

    public void setIcon(Drawable drawable) {
        t();
        this.f11278e.setIcon(drawable);
    }
}
