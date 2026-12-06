package com.swmansion.rnscreens;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1127p0;
import androidx.core.view.L0;
import androidx.core.view.m1;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f26852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f26853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f26854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Integer f26855e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f26851a = new U();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f26856f = new d();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26857a;

        static {
            int[] iArr = new int[r.g.values().length];
            try {
                iArr[r.g.ORIENTATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.g.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.g.STYLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r.g.TRANSLUCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[r.g.HIDDEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[r.g.ANIMATED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[r.g.NAVIGATION_BAR_COLOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[r.g.NAVIGATION_BAR_TRANSLUCENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[r.g.NAVIGATION_BAR_HIDDEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f26857a = iArr;
        }
    }

    public static final class b extends GuardedRunnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f26859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f26860c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Integer num, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f26858a = activity;
            this.f26859b = num;
            this.f26860c = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Window window, ValueAnimator animator) {
            kotlin.jvm.internal.q.g(animator, "animator");
            Object animatedValue = animator.getAnimatedValue();
            kotlin.jvm.internal.q.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            final Window window = this.f26858a.getWindow();
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), this.f26859b);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.V
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    U.b.b(window, valueAnimator);
                }
            });
            if (this.f26860c) {
                valueAnimatorOfObject.setDuration(300L).setStartDelay(0L);
            } else {
                valueAnimatorOfObject.setDuration(0L).setStartDelay(300L);
            }
            valueAnimatorOfObject.start();
        }
    }

    public static final class c extends GuardedRunnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f26862b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Activity activity, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f26861a = activity;
            this.f26862b = z10;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            View decorView = this.f26861a.getWindow().getDecorView();
            kotlin.jvm.internal.q.f(decorView, "getDecorView(...)");
            if (this.f26862b) {
                C1963j c1963j = C1963j.f26935a;
                c1963j.e(decorView);
                c1963j.a(U.f26856f);
            } else {
                C1963j.f26935a.g(U.f26856f);
            }
            AbstractC1099b0.k0(decorView);
        }
    }

    public static final class d implements androidx.core.view.I {
        d() {
        }

        @Override // androidx.core.view.I
        public L0 b(View v10, L0 insets) {
            kotlin.jvm.internal.q.g(v10, "v");
            kotlin.jvm.internal.q.g(insets, "insets");
            L0 l0Z = AbstractC1099b0.Z(v10, insets);
            kotlin.jvm.internal.q.f(l0Z, "onApplyWindowInsets(...)");
            if (Build.VERSION.SDK_INT < 30) {
                L0 l0Q = l0Z.q(l0Z.j(), 0, l0Z.k(), l0Z.i());
                kotlin.jvm.internal.q.f(l0Q, "replaceSystemWindowInsets(...)");
                return l0Q;
            }
            C.d dVarF = l0Z.f(L0.n.f());
            kotlin.jvm.internal.q.f(dVarF, "getInsets(...)");
            L0 l0A = new L0.a().b(L0.n.f(), C.d.b(dVarF.f900a, 0, dVarF.f902c, dVarF.f903d)).a();
            kotlin.jvm.internal.q.f(l0A, "build(...)");
            return l0A;
        }
    }

    private U() {
    }

    private final boolean h(r rVar, r.g gVar) {
        switch (a.f26857a[gVar.ordinal()]) {
            case 1:
                return rVar.getScreenOrientation() != null;
            case 2:
                return rVar.getStatusBarColor() != null;
            case 3:
                return rVar.getStatusBarStyle() != null;
            case 4:
                return rVar.m() != null;
            case 5:
                return rVar.l() != null;
            case 6:
                return rVar.k() != null;
            case 7:
                return rVar.getNavigationBarColor() != null;
            case 8:
                return rVar.j() != null;
            case Spacing.BLOCK /* 9 */:
                return rVar.i() != null;
            default:
                throw new p293vb.o();
        }
    }

    private final r i(r rVar, r.g gVar) {
        InterfaceC1978z fragmentWrapper;
        if (rVar == null || (fragmentWrapper = rVar.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = fragmentWrapper.g().iterator();
        while (it.hasNext()) {
            r topScreen = ((C1972t) it.next()).getTopScreen();
            U u10 = f26851a;
            r rVarI = u10.i(topScreen, gVar);
            if (rVarI != null) {
                return rVarI;
            }
            if (topScreen != null && u10.h(topScreen, gVar)) {
                return topScreen;
            }
        }
        return null;
    }

    private final r j(r rVar, r.g gVar) {
        for (ViewParent container = rVar.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof r) {
                r rVar2 = (r) container;
                if (h(rVar2, gVar)) {
                    return rVar2;
                }
            }
        }
        return null;
    }

    private final r k(r rVar, r.g gVar) {
        r rVarI = i(rVar, gVar);
        if (rVarI != null) {
            return rVarI;
        }
        return h(rVar, gVar) ? rVar : j(rVar, gVar);
    }

    private final boolean l(int i10) {
        return ((double) 1) - ((((((double) Color.red(i10)) * 0.299d) + (((double) Color.green(i10)) * 0.587d)) + (((double) Color.blue(i10)) * 0.114d)) / ((double) SetSpanOperation.SPAN_MAX_PRIORITY)) < 0.5d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(boolean z10, m1 m1Var) {
        if (z10) {
            m1Var.c(L0.n.f());
        } else {
            m1Var.g(L0.n.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Window window, int i10) {
        new m1(window, window.getDecorView()).d(f26851a.l(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(Activity activity, String str) {
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.q.f(decorView, "getDecorView(...)");
        new m1(activity.getWindow(), decorView).e(kotlin.jvm.internal.q.b(str, "dark"));
    }

    public final void e() {
        f26854d = true;
    }

    public final void f() {
        f26852b = true;
    }

    public final void g() {
        f26853c = true;
    }

    public final void m(r screen, Activity activity, ReactContext reactContext) {
        Integer statusBarColor;
        Boolean boolK;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        if (f26855e == null) {
            f26855e = Integer.valueOf(activity.getWindow().getStatusBarColor());
        }
        r rVarK = k(screen, r.g.COLOR);
        r rVarK2 = k(screen, r.g.ANIMATED);
        if (rVarK == null || (statusBarColor = rVarK.getStatusBarColor()) == null) {
            statusBarColor = f26855e;
        }
        UiThreadUtil.runOnUiThread(new b(activity, statusBarColor, (rVarK2 == null || (boolK = rVarK2.k()) == null) ? false : boolK.booleanValue(), reactContext.getExceptionHandler()));
    }

    public final void o(r screen, Activity activity) {
        Boolean boolL;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null) {
            return;
        }
        r rVarK = k(screen, r.g.HIDDEN);
        final boolean zBooleanValue = (rVarK == null || (boolL = rVarK.l()) == null) ? false : boolL.booleanValue();
        Window window = activity.getWindow();
        final m1 m1Var = new m1(window, window.getDecorView());
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.Q
            @Override // java.lang.Runnable
            public final void run() {
                U.n(zBooleanValue, m1Var);
            }
        });
    }

    public final void q(r screen, Activity activity) {
        Integer navigationBarColor;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null) {
            return;
        }
        final Window window = activity.getWindow();
        r rVarK = k(screen, r.g.NAVIGATION_BAR_COLOR);
        final int navigationBarColor2 = (rVarK == null || (navigationBarColor = rVarK.getNavigationBarColor()) == null) ? window.getNavigationBarColor() : navigationBarColor.intValue();
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.T
            @Override // java.lang.Runnable
            public final void run() {
                U.p(window, navigationBarColor2);
            }
        });
        window.setNavigationBarColor(navigationBarColor2);
    }

    public final void r(r screen, Activity activity) {
        Boolean boolI;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        r rVarK = k(screen, r.g.NAVIGATION_BAR_HIDDEN);
        if (!((rVarK == null || (boolI = rVarK.i()) == null) ? false : boolI.booleanValue())) {
            new m1(window, window.getDecorView()).g(L0.n.e());
            return;
        }
        m1 m1Var = new m1(window, window.getDecorView());
        m1Var.c(L0.n.e());
        m1Var.f(2);
    }

    public final void s(r screen, Activity activity) {
        Boolean boolJ;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        r rVarK = k(screen, r.g.NAVIGATION_BAR_TRANSLUCENT);
        if (rVarK == null || (boolJ = rVarK.j()) == null) {
            return;
        }
        AbstractC1127p0.b(window, !boolJ.booleanValue());
    }

    public final void t(r screen, Activity activity) {
        Integer screenOrientation;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null) {
            return;
        }
        r rVarK = k(screen, r.g.ORIENTATION);
        activity.setRequestedOrientation((rVarK == null || (screenOrientation = rVarK.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
    }

    public final void v(r screen, final Activity activity, ReactContext reactContext) {
        final String statusBarStyle;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        r rVarK = k(screen, r.g.STYLE);
        if (rVarK == null || (statusBarStyle = rVarK.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.S
            @Override // java.lang.Runnable
            public final void run() {
                U.u(activity, statusBarStyle);
            }
        });
    }

    public final void w(r screen, Activity activity, ReactContext reactContext) {
        Boolean boolM;
        kotlin.jvm.internal.q.g(screen, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        r rVarK = k(screen, r.g.TRANSLUCENT);
        UiThreadUtil.runOnUiThread(new c(activity, (rVarK == null || (boolM = rVarK.m()) == null) ? false : boolM.booleanValue(), reactContext.getExceptionHandler()));
    }

    public final void x(r screen, Activity activity, ReactContext reactContext) {
        kotlin.jvm.internal.q.g(screen, "screen");
        if (f26852b) {
            t(screen, activity);
        }
        if (f26853c) {
            m(screen, activity, reactContext);
            v(screen, activity, reactContext);
            w(screen, activity, reactContext);
            o(screen, activity);
        }
        if (f26854d) {
            q(screen, activity);
            s(screen, activity);
            r(screen, activity);
        }
    }
}
