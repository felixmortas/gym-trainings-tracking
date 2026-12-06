package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26708g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f26709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F9.i f26710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0771d f26711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f26712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26714f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewGroup b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = viewGroup;
            while (parent != null && !(parent instanceof RootView)) {
                parent = parent.getParent();
            }
            if (parent != null) {
                return (ViewGroup) parent;
            }
            throw new IllegalStateException(("View " + viewGroup + " has not been mounted under ReactRootView").toString());
        }

        private a() {
        }
    }

    public final class b extends AbstractC0771d {
        public b() {
        }

        private final void S0(MotionEvent motionEvent) {
            F9.i iVarN;
            if (Q() == 0 && (!i.this.f26713e || (iVarN = N()) == null || !iVarN.v())) {
                n();
                i.this.f26713e = false;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
                z();
            }
        }

        @Override // F9.AbstractC0771d
        protected void g0() {
            i.this.f26713e = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setAction(3);
            if (i.this.f() instanceof RootView) {
                ((RootView) i.this.f()).onChildStartedNativeGesture(i.this.f(), motionEventObtain);
            }
            motionEventObtain.recycle();
        }

        @Override // F9.AbstractC0771d
        protected void h0(MotionEvent event, MotionEvent sourceEvent) {
            q.g(event, "event");
            q.g(sourceEvent, "sourceEvent");
            S0(event);
        }

        @Override // F9.AbstractC0771d
        protected void i0(MotionEvent event, MotionEvent sourceEvent) {
            q.g(event, "event");
            q.g(sourceEvent, "sourceEvent");
            S0(event);
        }
    }

    public i(ReactContext context, ViewGroup wrappedView) {
        q.g(context, "context");
        q.g(wrappedView, "wrappedView");
        this.f26709a = context;
        UiThreadUtil.assertOnUiThread();
        int id = wrappedView.getId();
        if (id < 1) {
            throw new IllegalStateException(("Expect view tag to be set for " + wrappedView).toString());
        }
        q.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((ThemedReactContext) context).getReactApplicationContext().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        q.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        g registry = rNGestureHandlerModule.getRegistry();
        ViewGroup viewGroupB = f26708g.b(wrappedView);
        this.f26712d = viewGroupB;
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroupB);
        F9.i iVar = new F9.i(wrappedView, registry, new m());
        iVar.F(0.1f);
        this.f26710b = iVar;
        b bVar = new b();
        bVar.G0(-id);
        this.f26711c = bVar;
        registry.j(bVar);
        registry.c(bVar.R(), id, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(i iVar) {
        iVar.k();
    }

    private final void k() {
        AbstractC0771d abstractC0771d = this.f26711c;
        if (abstractC0771d == null || abstractC0771d.Q() != 2) {
            return;
        }
        abstractC0771d.i();
        abstractC0771d.z();
    }

    public final void d(View view) {
        q.g(view, "view");
        F9.i iVar = this.f26710b;
        if (iVar != null) {
            iVar.f(view);
        }
    }

    public final boolean e(MotionEvent ev) {
        q.g(ev, "ev");
        this.f26714f = true;
        F9.i iVar = this.f26710b;
        q.d(iVar);
        iVar.B(ev);
        this.f26714f = false;
        return this.f26713e;
    }

    public final ViewGroup f() {
        return this.f26712d;
    }

    public final void g(int i10, boolean z10) {
        if (z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.h(this.f26707a);
                }
            });
        }
    }

    public final void i() {
        if (this.f26710b == null || this.f26714f) {
            return;
        }
        k();
    }

    public final void j() {
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.f26712d);
        ReactContext reactContext = this.f26709a;
        q.e(reactContext, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((ThemedReactContext) reactContext).getReactApplicationContext().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        q.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        g registry = rNGestureHandlerModule.getRegistry();
        AbstractC0771d abstractC0771d = this.f26711c;
        q.d(abstractC0771d);
        registry.g(abstractC0771d.R());
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
