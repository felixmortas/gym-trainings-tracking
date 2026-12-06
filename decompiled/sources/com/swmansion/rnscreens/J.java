package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.L0;
import androidx.fragment.app.Fragment;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends C1977y implements K {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AppBarLayout f26786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Toolbar f26787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f26788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f26790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1956c f26791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Function1 f26792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f26793p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Lazy f26794q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SheetDelegate f26795r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c f26796s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f26797t;

    private static final class a extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1977y f26798a;

        public a(C1977y mFragment) {
            kotlin.jvm.internal.q.g(mFragment, "mFragment");
            this.f26798a = mFragment;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f10, Transformation t10) {
            kotlin.jvm.internal.q.g(t10, "t");
            super.applyTransformation(f10, t10);
            C1977y c1977y = this.f26798a;
            c1977y.D(f10, !c1977y.isResumed());
        }
    }

    public static final class c extends BottomSheetBehavior.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26803a;

        c() {
            this.f26803a = H9.h.f3495a.c(J.this.getScreen().getSheetInitialDetentIndex(), J.this.getScreen().getSheetDetents().size());
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float f10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int i10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
            H9.h hVar = H9.h.f3495a;
            if (hVar.b(i10)) {
                this.f26803a = i10;
                J.this.getScreen().p(hVar.a(this.f26803a, J.this.getScreen().getSheetDetents().size()), true);
            } else if (i10 == 1) {
                J.this.getScreen().p(hVar.a(this.f26803a, J.this.getScreen().getSheetDetents().size()), false);
            }
            if (i10 == 5) {
                J.this.Z();
            }
        }
    }

    public static final class d extends BottomSheetBehavior.f {
        d() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float f10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int i10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
            if (i10 == 4 && L0.x(bottomSheet.getRootWindowInsets()).p(L0.n.b())) {
                bottomSheet.requestFocus();
                ((InputMethodManager) J.this.requireContext().getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(bottomSheet.getWindowToken(), 0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(r screenView) {
        super(screenView);
        kotlin.jvm.internal.q.g(screenView, "screenView");
        this.f26794q = p293vb.k.b(p293vb.n.NONE, new Function0() { // from class: com.swmansion.rnscreens.C
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return J.X(this.f26780a);
            }
        });
        this.f26796s = new c();
        this.f26797t = new d();
    }

    private final void R(r rVar) {
        float pixelFromDIP = PixelUtil.toPixelFromDIP(rVar.getSheetCornerRadius());
        G6.k.b bVar = new G6.k.b();
        bVar.y(0, pixelFromDIP);
        bVar.D(0, pixelFromDIP);
        G6.k kVarM = bVar.m();
        kotlin.jvm.internal.q.f(kVarM, "build(...)");
        G6.g gVar = new G6.g(kVarM);
        Integer numL0 = l0(rVar);
        gVar.setTint(numL0 != null ? numL0.intValue() : 0);
        rVar.setBackground(gVar);
    }

    public static /* synthetic */ BottomSheetBehavior U(J j10, BottomSheetBehavior bottomSheetBehavior, AbstractC1966m abstractC1966m, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            abstractC1966m = C1965l.f26942a;
        }
        return j10.T(bottomSheetBehavior, abstractC1966m);
    }

    private final BottomSheetBehavior V() {
        return U(this, W(), null, 2, null);
    }

    private final BottomSheetBehavior W() {
        return new BottomSheetBehavior();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H9.e X(J j10) {
        return new H9.e(j10.getScreen().getReactContext(), j10.getScreen());
    }

    private final View a0() {
        View screen = getScreen();
        while (screen != null) {
            if (screen.isFocused()) {
                return screen;
            }
            screen = screen instanceof ViewGroup ? ((ViewGroup) screen).getFocusedChild() : null;
        }
        return null;
    }

    private final B b0() {
        C1972t container = getScreen().getContainer();
        if (container instanceof B) {
            return (B) container;
        }
        throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
    }

    private final void d0() {
        View view = getView();
        ViewParent parent = view != null ? view.getParent() : null;
        if (parent instanceof B) {
            ((B) parent).I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(H9.e eVar, ValueAnimator anim) {
        kotlin.jvm.internal.q.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.d().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f0(J j10, Number number) {
        return j10.getScreen().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float g0(Number number) {
        return Float.valueOf(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(J j10, ValueAnimator anim) {
        kotlin.jvm.internal.q.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            j10.getScreen().setTranslationY(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(H9.e eVar, ValueAnimator anim) {
        kotlin.jvm.internal.q.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.d().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(J j10, ValueAnimator anim) {
        kotlin.jvm.internal.q.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            j10.getScreen().setTranslationY(f10.floatValue());
        }
    }

    private final Integer l0(r rVar) {
        Integer numValueOf;
        ColorStateList colorStateListD;
        Drawable background = rVar.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            numValueOf = Integer.valueOf(colorDrawable.getColor());
        } else {
            Drawable background2 = rVar.getBackground();
            G6.g gVar = background2 instanceof G6.g ? (G6.g) background2 : null;
            numValueOf = (gVar == null || (colorStateListD = gVar.D()) == null) ? null : Integer.valueOf(colorStateListD.getDefaultColor());
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        C1973u c1973u = rVar.getContentWrapper().get();
        if (c1973u == null) {
            return null;
        }
        return L9.e.a(c1973u);
    }

    private final boolean q0() {
        M headerConfig = getScreen().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig != null && configSubviewsCount > 0) {
            for (int i10 = 0; i10 < configSubviewsCount; i10++) {
                if (headerConfig.g(i10).getType() == O.a.SEARCH_BAR) {
                    return true;
                }
            }
        }
        return false;
    }

    private final Integer r0() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        Resources resources;
        DisplayMetrics displayMetrics;
        if (getScreen().getContainer() != null) {
            return Integer.valueOf(b0().getHeight());
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return Integer.valueOf(displayMetrics.heightPixels);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Context context2 = getContext();
            Object systemService = context2 != null ? context2.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                return Integer.valueOf(bounds.height());
            }
        }
        return null;
    }

    private final void s0(Menu menu) {
        menu.clear();
        if (q0()) {
            Context context = getContext();
            if (this.f26791n == null && context != null) {
                C1956c c1956c = new C1956c(context, this);
                this.f26791n = c1956c;
                Function1 function1 = this.f26792o;
                if (function1 != null) {
                    function1.invoke(c1956c);
                }
            }
            MenuItem menuItemAdd = menu.add("");
            menuItemAdd.setShowAsAction(2);
            menuItemAdd.setActionView(this.f26791n);
        }
    }

    @Override // com.swmansion.rnscreens.C1977y
    public void G() {
        super.G();
        d0();
        getScreen().e();
    }

    public boolean S() {
        C1972t container = getScreen().getContainer();
        if (!(container instanceof B)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        if (!kotlin.jvm.internal.q.b(((B) container).getRootScreen(), getScreen())) {
            return true;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof J) {
            return ((J) parentFragment).S();
        }
        return false;
    }

    public final BottomSheetBehavior T(BottomSheetBehavior behavior, AbstractC1966m keyboardState) {
        Integer numValueOf;
        kotlin.jvm.internal.q.g(behavior, "behavior");
        kotlin.jvm.internal.q.g(keyboardState, "keyboardState");
        Integer numR0 = r0();
        if (numR0 == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        behavior.L0(true);
        behavior.G0(true);
        behavior.Y(this.f26796s);
        C1975w footer = getScreen().getFooter();
        if (footer != null) {
            footer.p(behavior);
        }
        if (keyboardState instanceof C1965l) {
            int size = getScreen().getSheetDetents().size();
            if (size != 1) {
                if (size == 2) {
                    return H9.a.e(behavior, Integer.valueOf(H9.h.f3495a.c(getScreen().getSheetInitialDetentIndex(), getScreen().getSheetDetents().size())), Integer.valueOf((int) (getScreen().getSheetDetents().get(0).doubleValue() * ((double) numR0.intValue()))), Integer.valueOf((int) (getScreen().getSheetDetents().get(1).doubleValue() * ((double) numR0.intValue()))));
                }
                if (size == 3) {
                    return H9.a.c(behavior, Integer.valueOf(H9.h.f3495a.c(getScreen().getSheetInitialDetentIndex(), getScreen().getSheetDetents().size())), Integer.valueOf((int) (getScreen().getSheetDetents().get(0).doubleValue() * ((double) numR0.intValue()))), Float.valueOf((float) (getScreen().getSheetDetents().get(1).doubleValue() / getScreen().getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - getScreen().getSheetDetents().get(2).doubleValue()) * ((double) numR0.intValue()))));
                }
                throw new IllegalStateException("[RNScreens] Invalid detent count " + getScreen().getSheetDetents().size() + ". Expected at most 3.");
            }
            if (H9.i.a(getScreen())) {
                C1973u c1973u = getScreen().getContentWrapper().get();
                numValueOf = c1973u != null ? Integer.valueOf(c1973u.getHeight()) : null;
                C1973u c1973u2 = getScreen().getContentWrapper().get();
                if (c1973u2 == null || !c1973u2.isLaidOut()) {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf((int) (((Number) AbstractC2399p.c0(getScreen().getSheetDetents())).doubleValue() * ((double) numR0.intValue())));
            }
            H9.a.b(behavior, numValueOf, false, 2, null);
            return behavior;
        }
        if (!(keyboardState instanceof C1967n)) {
            if (!(keyboardState instanceof C1964k)) {
                throw new p293vb.o();
            }
            behavior.B0(this.f26797t);
            int size2 = getScreen().getSheetDetents().size();
            if (size2 == 1) {
                return H9.a.a(behavior, Integer.valueOf((int) (((Number) AbstractC2399p.c0(getScreen().getSheetDetents())).doubleValue() * ((double) numR0.intValue()))), false);
            }
            if (size2 == 2) {
                return H9.a.f(behavior, null, Integer.valueOf((int) (getScreen().getSheetDetents().get(0).doubleValue() * ((double) numR0.intValue()))), Integer.valueOf((int) (getScreen().getSheetDetents().get(1).doubleValue() * ((double) numR0.intValue()))), 1, null);
            }
            if (size2 == 3) {
                return H9.a.d(behavior, null, Integer.valueOf((int) (getScreen().getSheetDetents().get(0).doubleValue() * ((double) numR0.intValue()))), Float.valueOf((float) (getScreen().getSheetDetents().get(1).doubleValue() / getScreen().getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - getScreen().getSheetDetents().get(2).doubleValue()) * ((double) numR0.intValue()))), 1, null);
            }
            throw new IllegalStateException("[RNScreens] Invalid detent count " + getScreen().getSheetDetents().size() + ". Expected at most 3.");
        }
        C1967n c1967n = (C1967n) keyboardState;
        int iP0 = behavior.p0() - c1967n.a() > 1 ? behavior.p0() - c1967n.a() : behavior.p0();
        int size3 = getScreen().getSheetDetents().size();
        if (size3 == 1) {
            H9.a.b(behavior, Integer.valueOf(iP0), false, 2, null);
            behavior.Y(this.f26797t);
            return behavior;
        }
        if (size3 == 2) {
            H9.a.f(behavior, 3, null, Integer.valueOf(iP0), 2, null);
            behavior.Y(this.f26797t);
            return behavior;
        }
        if (size3 == 3) {
            H9.a.d(behavior, 3, null, null, null, 14, null);
            behavior.M0(iP0);
            behavior.Y(this.f26797t);
            return behavior;
        }
        throw new IllegalStateException("[RNScreens] Invalid detent count " + getScreen().getSheetDetents().size() + ". Expected at most 3.");
    }

    public void Y() {
        b0().D(this);
    }

    public final void Z() {
        if (isRemoving() && isDetached()) {
            return;
        }
        ThemedReactContext reactContext = getScreen().getReactContext();
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getScreen().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.h(surfaceId, getScreen().getId()));
        }
    }

    public final C1956c c0() {
        return this.f26791n;
    }

    @Override // com.swmansion.rnscreens.C1977y, com.swmansion.rnscreens.InterfaceC1978z
    public void i() {
        super.i();
        M headerConfig = getScreen().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.j();
        }
    }

    public void k0() {
        Toolbar toolbar;
        AppBarLayout appBarLayout = this.f26786i;
        if (appBarLayout != null && (toolbar = this.f26787j) != null && toolbar.getParent() == appBarLayout) {
            appBarLayout.removeView(toolbar);
        }
        this.f26787j = null;
    }

    public final void m0(Function1 function1) {
        this.f26792o = function1;
    }

    public void n0(Toolbar toolbar) {
        kotlin.jvm.internal.q.g(toolbar, "toolbar");
        AppBarLayout appBarLayout = this.f26786i;
        if (appBarLayout != null) {
            appBarLayout.addView(toolbar);
        }
        AppBarLayout.d dVar = new AppBarLayout.d(-1, -2);
        dVar.g(0);
        toolbar.setLayoutParams(dVar);
        this.f26787j = toolbar;
    }

    public void o0(boolean z10) {
        if (this.f26788k != z10) {
            AppBarLayout appBarLayout = this.f26786i;
            if (appBarLayout != null) {
                appBarLayout.setElevation(z10 ? 0.0f : PixelUtil.toPixelFromDIP(4.0f));
            }
            AppBarLayout appBarLayout2 = this.f26786i;
            if (appBarLayout2 != null) {
                appBarLayout2.setStateListAnimator(null);
            }
            this.f26788k = z10;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        b bVar = null;
        if (!H9.i.b(getScreen())) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        final H9.e eVar = (H9.e) this.f26794q.getValue();
        if (z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, eVar.e());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.D
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    J.e0(eVar, valueAnimator);
                }
            });
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new K9.a(new Function1() { // from class: com.swmansion.rnscreens.E
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(J.f0(this.f26782a, (Number) obj));
                }
            }, new Function1() { // from class: com.swmansion.rnscreens.F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return J.g0((Number) obj);
                }
            }), Float.valueOf(getScreen().getHeight()), Float.valueOf(0.0f));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.G
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    J.h0(this.f26783a, valueAnimator);
                }
            });
            AnimatorSet.Builder builderPlay = eVar.i(getScreen(), getScreen().getSheetInitialDetentIndex()) ? animatorSet.play(valueAnimatorOfObject) : null;
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfFloat);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(eVar.d().getAlpha(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.H
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    J.i0(eVar, valueAnimator);
                }
            });
            b bVar2 = this.f26793p;
            if (bVar2 == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
            } else {
                bVar = bVar2;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, bVar.getBottom() - getScreen().getTop());
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.I
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    J.j0(this.f26785a, valueAnimator);
                }
            });
            animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
        }
        animatorSet.addListener(new I9.e(this, new I9.i(getScreen()), z10 ? I9.e.a.ENTER : I9.e.a.EXIT));
        return animatorSet;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.q.g(menu, "menu");
        kotlin.jvm.internal.q.g(inflater, "inflater");
        s0(menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // com.swmansion.rnscreens.C1977y, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        CoordinatorLayout.c scrollingViewBehavior;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        AppBarLayout appBarLayout3;
        kotlin.jvm.internal.q.g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.q.f(contextRequireContext, "requireContext(...)");
        this.f26793p = new b(contextRequireContext, this);
        r screen = getScreen();
        CoordinatorLayout.f fVar = new CoordinatorLayout.f(-1, -1);
        if (H9.i.b(getScreen())) {
            scrollingViewBehavior = V();
        } else {
            scrollingViewBehavior = this.f26789l ? null : new AppBarLayout.ScrollingViewBehavior();
        }
        fVar.n(scrollingViewBehavior);
        screen.setLayoutParams(fVar);
        if (H9.i.b(getScreen())) {
            getScreen().setClipToOutline(true);
            R(getScreen());
            getScreen().setElevation(getScreen().getSheetElevation());
        }
        b bVar = this.f26793p;
        if (bVar == null) {
            kotlin.jvm.internal.q.v("coordinatorLayout");
            bVar = null;
        }
        bVar.addView(J9.b.b(getScreen()));
        if (!H9.i.b(getScreen())) {
            Context context = getContext();
            if (context != null) {
                appBarLayout = new AppBarLayout(context);
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setLayoutParams(new AppBarLayout.d(-1, -2));
            } else {
                appBarLayout = null;
            }
            this.f26786i = appBarLayout;
            b bVar2 = this.f26793p;
            if (bVar2 == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
                bVar2 = null;
            }
            bVar2.addView(this.f26786i);
            if (this.f26788k && (appBarLayout3 = this.f26786i) != null) {
                appBarLayout3.setTargetElevation(0.0f);
            }
            Toolbar toolbar = this.f26787j;
            if (toolbar != null && (appBarLayout2 = this.f26786i) != null) {
                appBarLayout2.addView(J9.b.b(toolbar));
            }
            setHasOptionsMenu(true);
        }
        b bVar3 = this.f26793p;
        if (bVar3 != null) {
            return bVar3;
        }
        kotlin.jvm.internal.q.v("coordinatorLayout");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        M headerConfig;
        kotlin.jvm.internal.q.g(menu, "menu");
        if (!getScreen().n() || ((headerConfig = getScreen().getHeaderConfig()) != null && !headerConfig.h())) {
            s0(menu);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        View view = this.f26790m;
        if (view != null) {
            view.requestFocus();
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        if (L9.a.f4550a.a(getContext())) {
            this.f26790m = a0();
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.q.g(view, "view");
        super.onViewCreated(view, bundle);
        if (H9.i.b(getScreen())) {
            this.f26795r = new SheetDelegate(getScreen());
            b bVar = this.f26793p;
            b bVar2 = null;
            if (bVar == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
                bVar = null;
            }
            kotlin.jvm.internal.q.b(view, bVar);
            H9.e eVar = (H9.e) this.f26794q.getValue();
            r screen = getScreen();
            b bVar3 = this.f26793p;
            if (bVar3 == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
                bVar3 = null;
            }
            eVar.g(screen, bVar3);
            H9.e eVar2 = (H9.e) this.f26794q.getValue();
            r screen2 = getScreen();
            BottomSheetBehavior<r> sheetBehavior = getScreen().getSheetBehavior();
            kotlin.jvm.internal.q.d(sheetBehavior);
            eVar2.f(screen2, sheetBehavior);
            C1972t container = getScreen().getContainer();
            kotlin.jvm.internal.q.d(container);
            b bVar4 = this.f26793p;
            if (bVar4 == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
                bVar4 = null;
            }
            bVar4.measure(View.MeasureSpec.makeMeasureSpec(container.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container.getHeight(), 1073741824));
            b bVar5 = this.f26793p;
            if (bVar5 == null) {
                kotlin.jvm.internal.q.v("coordinatorLayout");
            } else {
                bVar2 = bVar5;
            }
            bVar2.layout(0, 0, container.getWidth(), container.getHeight());
        }
    }

    public void p0(boolean z10) {
        if (this.f26789l != z10) {
            ViewGroup.LayoutParams layoutParams = getScreen().getLayoutParams();
            kotlin.jvm.internal.q.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.f) layoutParams).n(z10 ? null : new AppBarLayout.ScrollingViewBehavior());
            this.f26789l = z10;
        }
    }

    private static final class b extends CoordinatorLayout implements ReactPointerEventsView {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final Animation.AnimationListener f26799A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final J f26800y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final ReactPointerEventsView f26801z;

        public static final class a implements Animation.AnimationListener {
            a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
                b.this.f26800y.G();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
                b.this.f26800y.H();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, J fragment, ReactPointerEventsView pointerEventsImpl) {
            super(context);
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(fragment, "fragment");
            kotlin.jvm.internal.q.g(pointerEventsImpl, "pointerEventsImpl");
            this.f26800y = fragment;
            this.f26801z = pointerEventsImpl;
            this.f26799A = new a();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }

        @Override // com.facebook.react.uimanager.ReactPointerEventsView
        public PointerEvents getPointerEvents() {
            return this.f26801z.getPointerEvents();
        }

        @Override // android.view.View
        public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
            WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
            kotlin.jvm.internal.q.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
            return windowInsetsOnApplyWindowInsets;
        }

        @Override // android.view.View
        public void startAnimation(Animation animation) {
            kotlin.jvm.internal.q.g(animation, "animation");
            a aVar = new a(this.f26800y);
            aVar.setDuration(animation.getDuration());
            if ((animation instanceof AnimationSet) && !this.f26800y.isRemoving()) {
                AnimationSet animationSet = (AnimationSet) animation;
                animationSet.addAnimation(aVar);
                animationSet.setAnimationListener(this.f26799A);
                super.startAnimation(animationSet);
                return;
            }
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.addAnimation(animation);
            animationSet2.addAnimation(aVar);
            animationSet2.setAnimationListener(this.f26799A);
            super.startAnimation(animationSet2);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(Context context, J fragment) {
            this(context, fragment, new W());
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(fragment, "fragment");
        }
    }

    public J() {
        this.f26794q = p293vb.k.b(p293vb.n.NONE, new Function0() { // from class: com.swmansion.rnscreens.C
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return J.X(this.f26780a);
            }
        });
        this.f26796s = new c();
        this.f26797t = new d();
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }
}
