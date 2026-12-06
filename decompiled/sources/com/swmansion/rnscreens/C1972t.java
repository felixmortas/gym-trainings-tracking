package com.swmansion.rnscreens;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import com.facebook.react.ReactRootView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.ChoreographerCompat;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: com.swmansion.rnscreens.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1972t extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ArrayList f27044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected androidx.fragment.app.I f27045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f27047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ChoreographerCompat.FrameCallback f27049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC1978z f27050g;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$a */
    public static final class a extends ChoreographerCompat.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            C1972t.this.f27048e = false;
            C1972t c1972t = C1972t.this;
            c1972t.measure(View.MeasureSpec.makeMeasureSpec(c1972t.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(C1972t.this.getHeight(), 1073741824));
            C1972t c1972t2 = C1972t.this;
            c1972t2.layout(c1972t2.getLeft(), C1972t.this.getTop(), C1972t.this.getRight(), C1972t.this.getBottom());
        }
    }

    public C1972t(Context context) {
        super(context);
        this.f27044a = new ArrayList();
        this.f27049f = new a();
    }

    private final void f(androidx.fragment.app.Q q10, Fragment fragment) {
        q10.b(getId(), fragment);
    }

    private final void i(androidx.fragment.app.Q q10, Fragment fragment) {
        q10.m(fragment);
    }

    private final androidx.fragment.app.I j(ReactRootView reactRootView) {
        boolean z10;
        Context context = reactRootView.getContext();
        while (true) {
            z10 = context instanceof AbstractActivityC1191u;
            if (z10 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z10) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity");
        }
        AbstractActivityC1191u abstractActivityC1191u = (AbstractActivityC1191u) context;
        if (!abstractActivityC1191u.getSupportFragmentManager().z0().isEmpty()) {
            try {
                return androidx.fragment.app.I.l0(reactRootView).getChildFragmentManager();
            } catch (IllegalStateException unused) {
                return abstractActivityC1191u.getSupportFragmentManager();
            }
        }
        androidx.fragment.app.I supportFragmentManager = abstractActivityC1191u.getSupportFragmentManager();
        kotlin.jvm.internal.q.d(supportFragmentManager);
        return supportFragmentManager;
    }

    private final r.a k(InterfaceC1978z interfaceC1978z) {
        return interfaceC1978z.getScreen().getActivityState();
    }

    private final void r() {
        this.f27047d = true;
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((ThemedReactContext) context).getReactApplicationContext().runOnUiQueueThread(new Runnable() { // from class: com.swmansion.rnscreens.s
            @Override // java.lang.Runnable
            public final void run() {
                C1972t.s(this.f27043a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(C1972t c1972t) {
        c1972t.u();
    }

    private final void setFragmentManager(androidx.fragment.app.I i10) {
        this.f27045b = i10;
        v();
    }

    private final void x(androidx.fragment.app.I i10) {
        androidx.fragment.app.Q qR = i10.r();
        kotlin.jvm.internal.q.f(qR, "beginTransaction(...)");
        boolean z10 = false;
        for (Fragment fragment : i10.z0()) {
            if ((fragment instanceof C1977y) && ((C1977y) fragment).getScreen().getContainer() == this) {
                qR.m(fragment);
                z10 = true;
            }
        }
        if (z10) {
            qR.j();
        }
    }

    private final void z() {
        boolean z10;
        p293vb.H h10;
        ViewParent parent = this;
        while (true) {
            z10 = parent instanceof ReactRootView;
            if (z10 || (parent instanceof r) || parent.getParent() == null) {
                break;
            } else {
                parent = parent.getParent();
            }
        }
        if (!(parent instanceof r)) {
            if (!z10) {
                throw new IllegalStateException("ScreenContainer is not attached under ReactRootView");
            }
            setFragmentManager(j((ReactRootView) parent));
            return;
        }
        InterfaceC1978z fragmentWrapper = ((r) parent).getFragmentWrapper();
        if (fragmentWrapper != null) {
            this.f27050g = fragmentWrapper;
            fragmentWrapper.h(this);
            androidx.fragment.app.I childFragmentManager = fragmentWrapper.c().getChildFragmentManager();
            kotlin.jvm.internal.q.f(childFragmentManager, "getChildFragmentManager(...)");
            setFragmentManager(childFragmentManager);
            h10 = p293vb.H.f36859a;
        } else {
            h10 = null;
        }
        if (h10 == null) {
            throw new IllegalStateException("Parent Screen does not have its Fragment attached");
        }
    }

    protected InterfaceC1978z c(r screen) {
        kotlin.jvm.internal.q.g(screen, "screen");
        return new C1977y(screen);
    }

    public final void d(r screen, int i10) {
        kotlin.jvm.internal.q.g(screen, "screen");
        InterfaceC1978z interfaceC1978zC = c(screen);
        screen.setFragmentWrapper(interfaceC1978zC);
        this.f27044a.add(i10, interfaceC1978zC);
        screen.setContainer(this);
        r();
    }

    public final void e() {
        if (this.f27044a.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.Q qG = g();
        r topScreen = getTopScreen();
        kotlin.jvm.internal.q.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        Fragment fragment = topScreen.getFragment();
        kotlin.jvm.internal.q.e(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        i(qG, fragment);
        ArrayList arrayList = this.f27044a;
        f(qG, ((InterfaceC1978z) arrayList.get(arrayList.size() - 2)).c());
        Fragment fragment2 = topScreen.getFragment();
        kotlin.jvm.internal.q.e(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        f(qG, fragment2);
        qG.j();
    }

    protected final androidx.fragment.app.Q g() {
        androidx.fragment.app.I i10 = this.f27045b;
        if (i10 == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction");
        }
        androidx.fragment.app.Q qT = i10.r().t(true);
        kotlin.jvm.internal.q.f(qT, "setReorderingAllowed(...)");
        return qT;
    }

    public final int getScreenCount() {
        return this.f27044a.size();
    }

    public r getTopScreen() {
        Object next;
        Iterator it = this.f27044a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (k((InterfaceC1978z) next) != r.a.ON_TOP);
        InterfaceC1978z interfaceC1978z = (InterfaceC1978z) next;
        if (interfaceC1978z != null) {
            return interfaceC1978z.getScreen();
        }
        return null;
    }

    public final void h() {
        if (this.f27044a.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.Q qG = g();
        ArrayList arrayList = this.f27044a;
        i(qG, ((InterfaceC1978z) arrayList.get(arrayList.size() - 2)).c());
        qG.j();
    }

    public final r l(int i10) {
        return ((InterfaceC1978z) this.f27044a.get(i10)).getScreen();
    }

    public final InterfaceC1978z m(int i10) {
        Object obj = this.f27044a.get(i10);
        kotlin.jvm.internal.q.f(obj, "get(...)");
        return (InterfaceC1978z) obj;
    }

    public boolean n(InterfaceC1978z interfaceC1978z) {
        return AbstractC2399p.V(this.f27044a, interfaceC1978z);
    }

    public final void o() {
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f27046c = true;
        z();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.fragment.app.I i10 = this.f27045b;
        if (i10 != null && !i10.M0()) {
            x(i10);
            i10.i0();
        }
        InterfaceC1978z interfaceC1978z = this.f27050g;
        if (interfaceC1978z != null) {
            interfaceC1978z.j(this);
        }
        this.f27050g = null;
        super.onDetachedFromWindow();
        this.f27046c = false;
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(childCount);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).measure(i10, i11);
        }
    }

    protected void p() {
        InterfaceC1978z fragmentWrapper;
        r topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.i();
    }

    public final void q() {
        r topScreen = getTopScreen();
        kotlin.jvm.internal.q.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        if (getContext() instanceof ReactContext) {
            int surfaceId = UIManagerHelper.getSurfaceId(getContext());
            Context context = getContext();
            kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, topScreen.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new I9.h(surfaceId, topScreen.getId()));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.q.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.f27048e || this.f27049f == null) {
            return;
        }
        this.f27048e = true;
        ReactChoreographer.Companion.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.f27049f);
    }

    public void t() {
        androidx.fragment.app.Q qG = g();
        androidx.fragment.app.I i10 = this.f27045b;
        if (i10 == null) {
            throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer");
        }
        HashSet hashSet = new HashSet(i10.z0());
        Iterator it = this.f27044a.iterator();
        kotlin.jvm.internal.q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.q.f(next, "next(...)");
            InterfaceC1978z interfaceC1978z = (InterfaceC1978z) next;
            if (k(interfaceC1978z) == r.a.INACTIVE && interfaceC1978z.c().isAdded()) {
                i(qG, interfaceC1978z.c());
            }
            hashSet.remove(interfaceC1978z.c());
        }
        boolean z10 = false;
        if (!hashSet.isEmpty()) {
            for (Fragment fragment : (Fragment[]) hashSet.toArray(new Fragment[0])) {
                if ((fragment instanceof C1977y) && ((C1977y) fragment).getScreen().getContainer() == null) {
                    i(qG, fragment);
                }
            }
        }
        boolean z11 = getTopScreen() == null;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f27044a.iterator();
        kotlin.jvm.internal.q.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            kotlin.jvm.internal.q.f(next2, "next(...)");
            InterfaceC1978z interfaceC1978z2 = (InterfaceC1978z) next2;
            r.a aVarK = k(interfaceC1978z2);
            r.a aVar = r.a.INACTIVE;
            if (aVarK != aVar && !interfaceC1978z2.c().isAdded()) {
                f(qG, interfaceC1978z2.c());
                z10 = true;
            } else if (aVarK != aVar && z10) {
                i(qG, interfaceC1978z2.c());
                arrayList.add(interfaceC1978z2);
            }
            interfaceC1978z2.getScreen().setTransitioning(z11);
        }
        Iterator it3 = arrayList.iterator();
        kotlin.jvm.internal.q.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next3 = it3.next();
            kotlin.jvm.internal.q.f(next3, "next(...)");
            f(qG, ((InterfaceC1978z) next3).c());
        }
        qG.j();
    }

    public final void u() {
        androidx.fragment.app.I i10;
        if (this.f27047d && this.f27046c && (i10 = this.f27045b) != null) {
            if (i10 == null || !i10.M0()) {
                this.f27047d = false;
                t();
                p();
            }
        }
    }

    protected final void v() {
        this.f27047d = true;
        u();
    }

    public void w() {
        Iterator it = this.f27044a.iterator();
        kotlin.jvm.internal.q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.q.f(next, "next(...)");
            ((InterfaceC1978z) next).getScreen().setContainer(null);
        }
        this.f27044a.clear();
        r();
    }

    public void y(int i10) {
        ((InterfaceC1978z) this.f27044a.get(i10)).getScreen().setContainer(null);
        this.f27044a.remove(i10);
        r();
    }
}
