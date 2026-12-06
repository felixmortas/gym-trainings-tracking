package com.swmansion.rnscreens.bottomsheet;

import C.d;
import android.app.Activity;
import android.view.View;
import androidx.core.view.I;
import androidx.core.view.L0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.AbstractC1966m;
import com.swmansion.rnscreens.C1963j;
import com.swmansion.rnscreens.C1964k;
import com.swmansion.rnscreens.C1965l;
import com.swmansion.rnscreens.C1967n;
import com.swmansion.rnscreens.J;
import com.swmansion.rnscreens.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class SheetDelegate implements InterfaceC1207k, I {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26871d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f26872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractC1966m f26874c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26875a;

        static {
            int[] iArr = new int[AbstractC1203g.a.values().length];
            try {
                iArr[AbstractC1203g.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1203g.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1203g.a.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26875a = iArr;
        }
    }

    public SheetDelegate(r screen) {
        q.g(screen, "screen");
        this.f26872a = screen;
        this.f26874c = C1965l.f26942a;
        boolean z10 = screen.getFragment() instanceof J;
        Fragment fragment = screen.getFragment();
        q.d(fragment);
        fragment.getLifecycle().a(this);
    }

    private final BottomSheetBehavior c() {
        return this.f26872a.getSheetBehavior();
    }

    private final J d() {
        Fragment fragment = this.f26872a.getFragment();
        q.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
        return (J) fragment;
    }

    private final void e() {
        C1963j.f26935a.g(this);
    }

    private final void f() {
        C1963j.f26935a.a(this);
    }

    private final void g() {
        C1963j.f26935a.e(h());
    }

    private final View h() {
        Activity currentActivity = this.f26872a.getReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Attempt to access activity on detached context");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        q.f(decorView, "getDecorView(...)");
        return decorView;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        q.g(source, "source");
        q.g(event, "event");
        int i10 = b.f26875a[event.ordinal()];
        if (i10 == 1) {
            g();
        } else if (i10 == 2) {
            f();
        } else {
            if (i10 != 3) {
                return;
            }
            e();
        }
    }

    @Override // androidx.core.view.I
    public L0 b(View v10, L0 insets) {
        q.g(v10, "v");
        q.g(insets, "insets");
        boolean zP = insets.p(L0.n.b());
        d dVarF = insets.f(L0.n.b());
        q.f(dVarF, "getInsets(...)");
        if (zP) {
            this.f26873b = true;
            this.f26874c = new C1967n(dVarF.f903d);
            BottomSheetBehavior bottomSheetBehaviorC = c();
            if (bottomSheetBehaviorC != null) {
                d().T(bottomSheetBehaviorC, this.f26874c);
            }
            d dVarF2 = insets.f(L0.n.e());
            q.f(dVarF2, "getInsets(...)");
            L0 l0A = new L0.a(insets).b(L0.n.e(), d.b(dVarF2.f900a, dVarF2.f901b, dVarF2.f902c, 0)).a();
            q.f(l0A, "build(...)");
            return l0A;
        }
        BottomSheetBehavior bottomSheetBehaviorC2 = c();
        if (bottomSheetBehaviorC2 != null) {
            if (this.f26873b) {
                d().T(bottomSheetBehaviorC2, C1964k.f26941a);
            } else {
                AbstractC1966m abstractC1966m = this.f26874c;
                C1965l c1965l = C1965l.f26942a;
                if (!q.b(abstractC1966m, c1965l)) {
                    d().T(bottomSheetBehaviorC2, c1965l);
                }
            }
        }
        this.f26874c = C1965l.f26942a;
        this.f26873b = false;
        d dVarF3 = insets.f(L0.n.e());
        q.f(dVarF3, "getInsets(...)");
        L0 l0A2 = new L0.a(insets).b(L0.n.e(), d.b(dVarF3.f900a, dVarF3.f901b, dVarF3.f902c, 0)).a();
        q.f(l0A2, "build(...)");
        return l0A2;
    }
}
