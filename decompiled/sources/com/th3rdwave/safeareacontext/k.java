package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.G;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f27125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f27126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f27127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f27128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StateWrapper f27129e;

    public k(Context context) {
        super(context);
        this.f27125a = o.PADDING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View d() {
        for (ViewParent parent = getParent(); parent != 0; parent = parent.getParent()) {
            if (parent instanceof f) {
                return (View) parent;
            }
        }
        return this;
    }

    private final boolean e() {
        a aVarE;
        View view = this.f27128d;
        if (view == null || (aVarE = h.e(view)) == null || kotlin.jvm.internal.q.b(this.f27126b, aVarE)) {
            return false;
        }
        this.f27126b = aVarE;
        f();
        return true;
    }

    private final void f() {
        a aVar = this.f27126b;
        if (aVar != null) {
            m mVar = this.f27127c;
            if (mVar == null) {
                l lVar = l.ADDITIVE;
                mVar = new m(lVar, lVar, lVar, lVar);
            }
            StateWrapper stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", q.b(aVar));
                stateWrapper.updateState(writableMapCreateMap);
                return;
            }
            n nVar = new n(aVar, this.f27125a, mVar);
            ReactContext reactContextA = r.a(this);
            final UIManagerModule uIManagerModule = (UIManagerModule) reactContextA.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), nVar);
                reactContextA.runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.g(uIManagerModule);
                    }
                });
                h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(UIManagerModule uIManagerModule) {
        uIManagerModule.getUIImplementation().dispatchViewUpdates(-1);
    }

    private final void h() {
        final G g10 = new G();
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        long jNanoTime = System.nanoTime();
        r.a(this).runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.j
            @Override // java.lang.Runnable
            public final void run() {
                k.i(reentrantLock, g10, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        long jNanoTime2 = 0;
        while (!g10.f30991a && jNanoTime2 < 500000000) {
            try {
                try {
                    conditionNewCondition.awaitNanos(500000000L);
                } catch (InterruptedException unused) {
                    g10.f30991a = true;
                }
                jNanoTime2 += System.nanoTime() - jNanoTime;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        H h10 = H.f36859a;
        reentrantLock.unlock();
        if (jNanoTime2 >= 500000000) {
            Log.w("SafeAreaView", "Timed out waiting for layout.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ReentrantLock reentrantLock, G g10, Condition condition) {
        reentrantLock.lock();
        try {
            if (!g10.f30991a) {
                g10.f30991a = true;
                condition.signal();
            }
            H h10 = H.f36859a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final StateWrapper getStateWrapper() {
        return this.f27129e;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View viewD = d();
        this.f27128d = viewD;
        if (viewD != null && (viewTreeObserver = viewD.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f27128d;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f27128d = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zE = e();
        if (zE) {
            requestLayout();
        }
        return !zE;
    }

    public final void setEdges(m edges) {
        kotlin.jvm.internal.q.g(edges, "edges");
        this.f27127c = edges;
        f();
    }

    public final void setMode(o mode) {
        kotlin.jvm.internal.q.g(mode, "mode");
        this.f27125a = mode;
        f();
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f27129e = stateWrapper;
    }
}
