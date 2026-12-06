package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1111h0;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC1960g implements C1973u.a {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final b f26972Q = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C1975w f26973A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f26974B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Boolean f26975C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Boolean f26976D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Integer f26977E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Integer f26978F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Boolean f26979G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Boolean f26980H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f26981I;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThemedReactContext f26982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference f26983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC1978z f26984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1972t f26985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f26986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f26988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f26989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f26990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Integer f26992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Boolean f26993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f26994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f26995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f26996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f26997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f26999u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27000v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27001w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f27002x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f27003y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f27004z;

    public enum a {
        INACTIVE,
        TRANSITIONING_OR_BELOW_TOP,
        ON_TOP;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27009e = Cb.a.a(a());
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public enum c {
        PUSH,
        POP;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27013d = Cb.a.a(a());
    }

    public enum d {
        DEFAULT,
        NONE,
        FADE,
        SLIDE_FROM_BOTTOM,
        SLIDE_FROM_RIGHT,
        SLIDE_FROM_LEFT,
        FADE_FROM_BOTTOM,
        IOS_FROM_RIGHT,
        IOS_FROM_LEFT;


        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27024k = Cb.a.a(a());
    }

    public enum e {
        PUSH,
        MODAL,
        TRANSPARENT_MODAL,
        FORM_SHEET;


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27030f = Cb.a.a(a());
    }

    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27031a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.TRANSPARENT_MODAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.FORM_SHEET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27031a = iArr;
        }
    }

    public enum g {
        ORIENTATION,
        COLOR,
        STYLE,
        TRANSLUCENT,
        HIDDEN,
        ANIMATED,
        NAVIGATION_BAR_COLOR,
        NAVIGATION_BAR_TRANSLUCENT,
        NAVIGATION_BAR_HIDDEN;


        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27042k = Cb.a.a(a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ThemedReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        this.f26982d = reactContext;
        this.f26983e = new WeakReference(null);
        this.f26988j = e.PUSH;
        this.f26989k = c.POP;
        this.f26990l = d.DEFAULT;
        this.f26991m = true;
        this.f26998t = true;
        this.f26999u = AbstractC2399p.p(Double.valueOf(1.0d));
        this.f27000v = -1;
        this.f27002x = true;
        this.f27003y = 24.0f;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.f26981I = true;
    }

    private final void f(ViewGroup viewGroup) {
        for (View view : AbstractC1111h0.a(viewGroup)) {
            viewGroup.endViewTransition(view);
            if (view instanceof M) {
                f(((M) view).getToolbar());
            }
            if (view instanceof ViewGroup) {
                f((ViewGroup) view);
            }
        }
    }

    private final boolean g(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && g((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    private final void o(int i10) {
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.d(surfaceId, getId(), i10));
        }
    }

    private final void u(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((viewGroup instanceof androidx.swiperefreshlayout.widget.c) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()), i10);
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof M) {
                    u(((M) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    u((ViewGroup) childAt);
                }
            }
        }
    }

    @Override // com.swmansion.rnscreens.C1973u.a
    public void a(boolean z10, int i10, int i11, int i12, int i13) {
        BottomSheetBehavior<r> sheetBehavior;
        int i14 = i13 - i11;
        if (!H9.i.a(this) || (sheetBehavior = getSheetBehavior()) == null || sheetBehavior.p0() == i14) {
            return;
        }
        sheetBehavior.M0(i14);
    }

    public final void d(int i10) {
        C1957d toolbar;
        setImportantForAccessibility(i10);
        M headerConfig = getHeaderConfig();
        if (headerConfig == null || (toolbar = headerConfig.getToolbar()) == null) {
            return;
        }
        toolbar.setImportantForAccessibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray container) {
        kotlin.jvm.internal.q.g(container, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray container) {
        kotlin.jvm.internal.q.g(container, "container");
    }

    public final void e() {
        if (this.f26994p) {
            this.f26994p = false;
            f(this);
        }
    }

    public final a getActivityState() {
        return this.f26986h;
    }

    public final C1972t getContainer() {
        return this.f26985g;
    }

    public final WeakReference<C1973u> getContentWrapper() {
        return this.f26983e;
    }

    public final C1975w getFooter() {
        return this.f26973A;
    }

    public final Fragment getFragment() {
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            return interfaceC1978z.c();
        }
        return null;
    }

    public final InterfaceC1978z getFragmentWrapper() {
        return this.f26984f;
    }

    public final M getHeaderConfig() {
        Object next;
        Iterator it = AbstractC1111h0.a(this).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((View) next) instanceof M));
        if (next instanceof M) {
            return (M) next;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.f26981I;
    }

    public final Integer getNavigationBarColor() {
        return this.f26978F;
    }

    public final ThemedReactContext getReactContext() {
        return this.f26982d;
    }

    public final EventDispatcher getReactEventDispatcher() {
        return UIManagerHelper.getEventDispatcherForReactTag(this.f26982d, getId());
    }

    public final c getReplaceAnimation() {
        return this.f26989k;
    }

    public final Integer getScreenOrientation() {
        return this.f26992n;
    }

    public final BottomSheetBehavior<r> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
        CoordinatorLayout.c cVarE = fVar != null ? fVar.e() : null;
        if (cVarE instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarE;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.f27002x;
    }

    public final float getSheetCornerRadius() {
        return this.f26997s;
    }

    public final List<Double> getSheetDetents() {
        return this.f26999u;
    }

    public final float getSheetElevation() {
        return this.f27003y;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.f26998t;
    }

    public final int getSheetInitialDetentIndex() {
        return this.f27001w;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.f27000v;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.f27004z;
    }

    public final d getStackAnimation() {
        return this.f26990l;
    }

    public final e getStackPresentation() {
        return this.f26988j;
    }

    public final Integer getStatusBarColor() {
        return this.f26977E;
    }

    public final String getStatusBarStyle() {
        return this.f26974B;
    }

    public final boolean h() {
        return this.f26994p;
    }

    public final Boolean i() {
        return this.f26980H;
    }

    public final Boolean j() {
        return this.f26979G;
    }

    public final Boolean k() {
        return this.f26993o;
    }

    public final Boolean l() {
        return this.f26975C;
    }

    public final Boolean m() {
        return this.f26976D;
    }

    public final boolean n() {
        int i10 = f.f27031a[this.f26988j.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        if ((this.f26985g instanceof B) && z10) {
            b(i12 - i10, i13 - i11, i11);
            C1975w c1975w = this.f26973A;
            if (c1975w != null) {
                C1972t c1972t = this.f26985g;
                kotlin.jvm.internal.q.d(c1972t);
                i14 = i11;
                c1975w.o(z10, i10, i14, i12, i13, c1972t.getHeight());
            } else {
                i14 = i11;
            }
            o(i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (H9.i.b(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(int i10, boolean z10) {
        int surfaceId = UIManagerHelper.getSurfaceId(this.f26982d);
        EventDispatcher reactEventDispatcher = getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.dispatchEvent(new I9.s(surfaceId, getId(), i10, z10));
        }
    }

    public final void q() {
        if (this.f26996r) {
            this.f26996r = false;
            r();
        }
    }

    public final void r() {
        if (this.f26988j != e.FORM_SHEET || getBackground() == null) {
            return;
        }
        Drawable background = getBackground();
        G6.g gVar = background instanceof G6.g ? (G6.g) background : null;
        if (gVar != null) {
            float dIPFromPixel = PixelUtil.toDIPFromPixel(this.f26997s);
            G6.k.b bVar = new G6.k.b();
            bVar.y(0, dIPFromPixel);
            bVar.D(0, dIPFromPixel);
            gVar.setShapeAppearanceModel(bVar.m());
        }
    }

    public final void s(C1973u wrapper) {
        kotlin.jvm.internal.q.g(wrapper, "wrapper");
        wrapper.setDelegate$react_native_screens_release(this);
        this.f26983e = new WeakReference(wrapper);
    }

    public final void setActivityState(a activityState) {
        kotlin.jvm.internal.q.g(activityState, "activityState");
        a aVar = this.f26986h;
        if (activityState == aVar) {
            return;
        }
        if ((this.f26985g instanceof B) && aVar != null) {
            kotlin.jvm.internal.q.d(aVar);
            if (activityState.compareTo(aVar) < 0) {
                throw new IllegalStateException("[RNScreens] activityState can only progress in NativeStack");
            }
        }
        this.f26986h = activityState;
        C1972t c1972t = this.f26985g;
        if (c1972t != null) {
            c1972t.o();
        }
    }

    public final void setBeingRemoved(boolean z10) {
        this.f26994p = z10;
    }

    public final void setContainer(C1972t c1972t) {
        this.f26985g = c1972t;
    }

    public final void setContentWrapper(WeakReference<C1973u> weakReference) {
        kotlin.jvm.internal.q.g(weakReference, "<set-?>");
        this.f26983e = weakReference;
    }

    public final void setFooter(C1975w c1975w) {
        BottomSheetBehavior<r> sheetBehavior;
        if (c1975w == null && this.f26973A != null) {
            BottomSheetBehavior<r> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                C1975w c1975w2 = this.f26973A;
                kotlin.jvm.internal.q.d(c1975w2);
                c1975w2.u(sheetBehavior2);
            }
        } else if (c1975w != null && (sheetBehavior = getSheetBehavior()) != null) {
            c1975w.p(sheetBehavior);
        }
        this.f26973A = c1975w;
    }

    public final void setFragmentWrapper(InterfaceC1978z interfaceC1978z) {
        this.f26984f = interfaceC1978z;
    }

    public final void setGestureEnabled(boolean z10) {
        this.f26991m = z10;
    }

    @Override // android.view.View
    public void setLayerType(int i10, Paint paint) {
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z10) {
        this.f26981I = z10;
    }

    public final void setNavigationBarColor(Integer num) {
        if (num != null) {
            U.f26851a.e();
        }
        this.f26978F = num;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.q(this, interfaceC1978z.b());
        }
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            U.f26851a.e();
        }
        this.f26980H = bool;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.r(this, interfaceC1978z.b());
        }
    }

    public final void setNavigationBarTranslucent(Boolean bool) {
        if (bool != null) {
            U.f26851a.e();
        }
        this.f26979G = bool;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.s(this, interfaceC1978z.b());
        }
    }

    public final void setReplaceAnimation(c cVar) {
        kotlin.jvm.internal.q.g(cVar, "<set-?>");
        this.f26989k = cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    public final void setScreenOrientation(String str) {
        int i10;
        if (str == null) {
            this.f26992n = null;
            return;
        }
        U u10 = U.f26851a;
        u10.f();
        switch (str) {
            case "portrait_down":
                i10 = 9;
                break;
            case "all":
                i10 = 10;
                break;
            case "portrait":
                i10 = 7;
                break;
            case "landscape":
                i10 = 6;
                break;
            case "portrait_up":
                i10 = 1;
                break;
            case "landscape_left":
                i10 = 8;
                break;
            case "landscape_right":
                i10 = 0;
                break;
            default:
                i10 = -1;
                break;
        }
        this.f26992n = Integer.valueOf(i10);
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            u10.t(this, interfaceC1978z.b());
        }
    }

    public final void setSheetClosesOnTouchOutside(boolean z10) {
        this.f27002x = z10;
    }

    public final void setSheetCornerRadius(float f10) {
        if (this.f26997s == f10) {
            return;
        }
        this.f26997s = f10;
        this.f26996r = true;
    }

    public final void setSheetDetents(List<Double> list) {
        kotlin.jvm.internal.q.g(list, "<set-?>");
        this.f26999u = list;
    }

    public final void setSheetElevation(float f10) {
        this.f27003y = f10;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z10) {
        this.f26998t = z10;
    }

    public final void setSheetGrabberVisible(boolean z10) {
        this.f26995q = z10;
    }

    public final void setSheetInitialDetentIndex(int i10) {
        this.f27001w = i10;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i10) {
        this.f27000v = i10;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z10) {
        this.f27004z = z10;
    }

    public final void setStackAnimation(d dVar) {
        kotlin.jvm.internal.q.g(dVar, "<set-?>");
        this.f26990l = dVar;
    }

    public final void setStackPresentation(e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<set-?>");
        this.f26988j = eVar;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.f26993o = bool;
    }

    public final void setStatusBarColor(Integer num) {
        if (num != null) {
            U.f26851a.g();
        }
        this.f26977E = num;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.m(this, interfaceC1978z.b(), interfaceC1978z.m());
        }
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            U.f26851a.g();
        }
        this.f26975C = bool;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.o(this, interfaceC1978z.b());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            U.f26851a.g();
        }
        this.f26974B = str;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.v(this, interfaceC1978z.b(), interfaceC1978z.m());
        }
    }

    public final void setStatusBarTranslucent(Boolean bool) {
        if (bool != null) {
            U.f26851a.g();
        }
        this.f26976D = bool;
        InterfaceC1978z interfaceC1978z = this.f26984f;
        if (interfaceC1978z != null) {
            U.f26851a.w(this, interfaceC1978z.b(), interfaceC1978z.m());
        }
    }

    public final void setTransitioning(boolean z10) {
        if (this.f26987i == z10) {
            return;
        }
        this.f26987i = z10;
        boolean zG = g(this);
        if (!zG || getLayerType() == 2) {
            super.setLayerType((!z10 || zG) ? 0 : 2, null);
        }
    }

    public final void t() {
        if (this.f26994p) {
            return;
        }
        this.f26994p = true;
        u(this);
    }
}
