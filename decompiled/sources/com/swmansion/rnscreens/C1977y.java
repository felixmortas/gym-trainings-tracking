package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1977y extends Fragment implements InterfaceC1978z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f27084h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f27085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27091g;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final short a(float f10) {
            int i10;
            if (f10 == 0.0f) {
                i10 = 1;
            } else {
                i10 = f10 == 1.0f ? 2 : 3;
            }
            return (short) i10;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$b */
    public enum b {
        DID_APPEAR,
        WILL_APPEAR,
        DID_DISAPPEAR,
        WILL_DISAPPEAR;


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f27097f = Cb.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$c */
    private static final class c extends FrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(context);
            kotlin.jvm.internal.q.g(context, "context");
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$d */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27098a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.WILL_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.DID_APPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.WILL_DISAPPEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.DID_DISAPPEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f27098a = iArr;
        }
    }

    public C1977y() {
        this.f27086b = new ArrayList();
        this.f27088d = -1.0f;
        this.f27089e = true;
        this.f27090f = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    private final void A() {
        y(b.DID_DISAPPEAR, this);
        D(1.0f, true);
    }

    private final void B() {
        y(b.WILL_APPEAR, this);
        D(0.0f, false);
    }

    private final void C() {
        y(b.WILL_DISAPPEAR, this);
        D(0.0f, true);
    }

    private final void E(final boolean z10) {
        this.f27091g = !z10;
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || ((parentFragment instanceof C1977y) && !((C1977y) parentFragment).f27091g)) {
            if (isResumed()) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1977y.F(z10, this);
                    }
                });
            } else if (z10) {
                A();
            } else {
                C();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(boolean z10, C1977y c1977y) {
        if (z10) {
            c1977y.z();
        } else {
            c1977y.B();
        }
    }

    private final void J() {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            this.f27087c = true;
        } else {
            U.f26851a.x(getScreen(), activity, m());
        }
    }

    private final void z() {
        y(b.DID_APPEAR, this);
        D(1.0f, false);
    }

    public void D(float f10, boolean z10) {
        if (!(this instanceof J) || this.f27088d == f10) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, f10));
        this.f27088d = fMax;
        short sA = f27084h.a(fMax);
        J j10 = (J) this;
        C1972t container = j10.getScreen().getContainer();
        boolean goingForward = container instanceof B ? ((B) container).getGoingForward() : false;
        Context context = j10.getScreen().getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, j10.getScreen().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.j(UIManagerHelper.getSurfaceId(reactContext), j10.getScreen().getId(), this.f27088d, z10, goingForward, sA));
        }
    }

    public void G() {
        E(true);
    }

    public void H() {
        E(false);
    }

    public void I(r rVar) {
        kotlin.jvm.internal.q.g(rVar, "<set-?>");
        this.f27085a = rVar;
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public Activity b() {
        Fragment fragment;
        AbstractActivityC1191u activity;
        AbstractActivityC1191u activity2 = getActivity();
        if (activity2 != null) {
            return activity2;
        }
        Context context = getScreen().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = getScreen().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof r) && (fragment = ((r) container).getFragment()) != null && (activity = fragment.getActivity()) != null) {
                return activity;
            }
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.InterfaceC1962i
    public Fragment c() {
        return this;
    }

    @Override // com.swmansion.rnscreens.InterfaceC1974v
    public void f(b event) {
        InterfaceC1978z fragmentWrapper;
        kotlin.jvm.internal.q.g(event, "event");
        List listG = g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((C1972t) obj).getScreenCount() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            r topScreen = ((C1972t) it.next()).getTopScreen();
            if (topScreen != null && (fragmentWrapper = topScreen.getFragmentWrapper()) != null) {
                y(event, fragmentWrapper);
            }
        }
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public List g() {
        return this.f27086b;
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public r getScreen() {
        r rVar = this.f27085a;
        if (rVar != null) {
            return rVar;
        }
        kotlin.jvm.internal.q.v("screen");
        return null;
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public void h(C1972t container) {
        kotlin.jvm.internal.q.g(container, "container");
        g().add(container);
    }

    public void i() {
        J();
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public void j(C1972t container) {
        kotlin.jvm.internal.q.g(container, "container");
        g().remove(container);
    }

    @Override // com.swmansion.rnscreens.InterfaceC1974v
    public void k(b event) {
        kotlin.jvm.internal.q.g(event, "event");
        int i10 = d.f27098a[event.ordinal()];
        if (i10 == 1) {
            this.f27089e = false;
            return;
        }
        if (i10 == 2) {
            this.f27090f = false;
        } else if (i10 == 3) {
            this.f27089e = true;
        } else {
            if (i10 != 4) {
                throw new p293vb.o();
            }
            this.f27090f = true;
        }
    }

    @Override // com.swmansion.rnscreens.InterfaceC1978z
    public ReactContext m() {
        if (getContext() instanceof ReactContext) {
            Context context = getContext();
            kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context;
        }
        if (getScreen().getContext() instanceof ReactContext) {
            Context context2 = getScreen().getContext();
            kotlin.jvm.internal.q.e(context2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context2;
        }
        for (ViewParent container = getScreen().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof r) {
                r rVar = (r) container;
                if (rVar.getContext() instanceof ReactContext) {
                    Context context3 = rVar.getContext();
                    kotlin.jvm.internal.q.e(context3, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    return (ReactContext) context3;
                }
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.q.g(inflater, "inflater");
        getScreen().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context context = getContext();
        if (context == null) {
            return null;
        }
        c cVar = new c(context);
        cVar.addView(J9.b.b(getScreen()));
        return cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1972t container = getScreen().getContainer();
        if (container == null || !container.n(getScreen().getFragmentWrapper())) {
            Context context = getScreen().getContext();
            if (context instanceof ReactContext) {
                int surfaceId = UIManagerHelper.getSurfaceId(context);
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getScreen().getId());
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(new I9.h(surfaceId, getScreen().getId()));
                }
            }
        }
        g().clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f27087c) {
            this.f27087c = false;
            U.f26851a.x(getScreen(), b(), m());
        }
    }

    public boolean w(b event) {
        kotlin.jvm.internal.q.g(event, "event");
        int i10 = d.f27098a[event.ordinal()];
        if (i10 == 1) {
            return this.f27089e;
        }
        if (i10 == 2) {
            return this.f27090f;
        }
        if (i10 == 3) {
            return !this.f27089e;
        }
        if (i10 == 4) {
            return !this.f27090f;
        }
        throw new p293vb.o();
    }

    public void x() {
        Context context = getScreen().getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getScreen().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.b(surfaceId, getScreen().getId()));
        }
    }

    public void y(b event, InterfaceC1978z fragmentWrapper) {
        Event kVar;
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(fragmentWrapper, "fragmentWrapper");
        Fragment fragmentC = fragmentWrapper.c();
        if (fragmentC instanceof J) {
            J j10 = (J) fragmentC;
            if (j10.w(event)) {
                r screen = j10.getScreen();
                fragmentWrapper.k(event);
                int surfaceId = UIManagerHelper.getSurfaceId(screen);
                int i10 = d.f27098a[event.ordinal()];
                if (i10 == 1) {
                    kVar = new I9.k(surfaceId, screen.getId());
                } else if (i10 == 2) {
                    kVar = new I9.f(surfaceId, screen.getId());
                } else if (i10 == 3) {
                    kVar = new I9.l(surfaceId, screen.getId());
                } else {
                    if (i10 != 4) {
                        throw new p293vb.o();
                    }
                    kVar = new I9.g(surfaceId, screen.getId());
                }
                Context context = getScreen().getContext();
                kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getScreen().getId());
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(kVar);
                }
                fragmentWrapper.f(event);
            }
        }
    }

    public C1977y(r screenView) {
        kotlin.jvm.internal.q.g(screenView, "screenView");
        this.f27086b = new ArrayList();
        this.f27088d = -1.0f;
        this.f27089e = true;
        this.f27090f = true;
        I(screenView);
    }
}
