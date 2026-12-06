package com.swmansion.rnscreens;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1129q0;
import androidx.core.view.L0;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1975w extends ReactViewGroup {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f27070j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f27071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f27074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f27078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f27079i;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.w$b */
    public static final class b extends BottomSheetBehavior.f {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float f10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
            C1975w.this.f27075e = Math.max(f10, 0.0f);
            if (C1975w.this.f27074d) {
                return;
            }
            C1975w c1975w = C1975w.this;
            int i10 = c1975w.f27072b;
            int reactHeight = C1975w.this.getReactHeight();
            C1975w c1975w2 = C1975w.this;
            c1975w.m(i10, reactHeight, c1975w2.t(c1975w2.f27075e), C1975w.this.f27076f);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int i10) {
            kotlin.jvm.internal.q.g(bottomSheet, "bottomSheet");
            if (H9.h.f3495a.b(i10)) {
                if (i10 == 3 || i10 == 4 || i10 == 6) {
                    C1975w c1975w = C1975w.this;
                    c1975w.m(c1975w.f27072b, C1975w.this.getReactHeight(), C1975w.this.s(i10), C1975w.this.f27076f);
                }
                C1975w.this.f27073c = i10;
            }
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.w$c */
    public static final class c extends C1129q0.b {
        c() {
            super(0);
        }

        @Override // androidx.core.view.C1129q0.b
        public void onEnd(C1129q0 animation) {
            kotlin.jvm.internal.q.g(animation, "animation");
            C1975w.this.f27074d = false;
        }

        @Override // androidx.core.view.C1129q0.b
        public L0 onProgress(L0 insets, List runningAnimations) {
            kotlin.jvm.internal.q.g(insets, "insets");
            kotlin.jvm.internal.q.g(runningAnimations, "runningAnimations");
            C1975w.this.f27076f = insets.f(L0.n.b()).f903d - insets.f(L0.n.e()).f903d;
            C1975w c1975w = C1975w.this;
            int i10 = c1975w.f27072b;
            int reactHeight = C1975w.this.getReactHeight();
            C1975w c1975w2 = C1975w.this;
            c1975w.m(i10, reactHeight, c1975w2.t(c1975w2.f27075e), C1975w.this.f27076f);
            return insets;
        }

        @Override // androidx.core.view.C1129q0.b
        public C1129q0.a onStart(C1129q0 animation, C1129q0.a bounds) {
            kotlin.jvm.internal.q.g(animation, "animation");
            kotlin.jvm.internal.q.g(bounds, "bounds");
            C1975w.this.f27074d = true;
            C1129q0.a aVarOnStart = super.onStart(animation, bounds);
            kotlin.jvm.internal.q.f(aVarOnStart, "onStart(...)");
            return aVarOnStart;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1975w(ReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        this.f27071a = reactContext;
        this.f27073c = 5;
        c cVar = new c();
        this.f27078h = cVar;
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Context detached from activity while creating ScreenFooter");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.q.f(decorView, "getDecorView(...)");
        AbstractC1099b0.I0(decorView, cVar);
        this.f27079i = new b();
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.f27072b > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final r getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof r) {
            return (r) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<r> getSheetBehavior() {
        return q().getSheetBehavior();
    }

    public static /* synthetic */ void n(C1975w c1975w, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        c1975w.m(i10, i11, i12, i13);
    }

    private final r q() {
        r screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final BottomSheetBehavior r() {
        BottomSheetBehavior<r> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            return sheetBehavior;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s(int i10) {
        BottomSheetBehavior bottomSheetBehaviorR = r();
        if (i10 == 3) {
            return bottomSheetBehaviorR.n0();
        }
        if (i10 == 4) {
            return this.f27072b - bottomSheetBehaviorR.q0();
        }
        if (i10 == 5) {
            return this.f27072b;
        }
        if (i10 == 6) {
            return (int) (this.f27072b * (1 - bottomSheetBehaviorR.o0()));
        }
        throw new IllegalArgumentException("[RNScreens] use of stable-state method for unstable state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int t(float f10) {
        r screenParent = getScreenParent();
        return screenParent != null ? screenParent.getTop() : (int) A6.a.b(s(4), s(3), f10);
    }

    public final ReactContext getReactContext() {
        return this.f27071a;
    }

    public final void m(int i10, int i11, int i12, int i13) {
        int iMax = ((i10 - i11) - i12) - Math.max(i13, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(iMax, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void o(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this.f27072b = i14;
        n(this, i14, getReactHeight(), s(r().r0()), 0, 8, null);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<r> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            p(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<r> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            u(sheetBehavior);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getHasReceivedInitialLayoutFromParent()) {
            m(this.f27072b, i13 - i11, s(r().r0()), this.f27076f);
        }
    }

    public final void p(BottomSheetBehavior behavior) {
        kotlin.jvm.internal.q.g(behavior, "behavior");
        if (this.f27077g) {
            return;
        }
        behavior.Y(this.f27079i);
        this.f27077g = true;
    }

    public final void u(BottomSheetBehavior behavior) {
        kotlin.jvm.internal.q.g(behavior, "behavior");
        if (this.f27077g) {
            behavior.B0(this.f27079i);
            this.f27077g = false;
        }
    }
}
