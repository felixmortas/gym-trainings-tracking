package F9;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractC0771d {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final a f2755Q = new a(null);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final com.swmansion.gesturehandler.react.m f2756R = new com.swmansion.gesturehandler.react.m();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Handler f2757N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Runnable f2758O = new Runnable() { // from class: F9.l
        @Override // java.lang.Runnable
        public final void run() {
            m.U0(this.f2754a);
        }
    };

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private z f2759P = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void T0() {
        int iQ = Q();
        if (iQ == 0) {
            o();
        } else if (iQ == 2) {
            B();
        } else {
            if (iQ != 4) {
                return;
            }
            z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(m mVar) {
        mVar.T0();
    }

    private final boolean W0(AbstractC0771d abstractC0771d) {
        View viewU = abstractC0771d.U();
        while (viewU != null) {
            if (kotlin.jvm.internal.q.b(viewU, U())) {
                return true;
            }
            Object parent = viewU.getParent();
            viewU = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    private final Boolean X0(View view, View view2, View view3) {
        if (kotlin.jvm.internal.q.b(view3, view2)) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.q.b(view3, view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Boolean boolX0 = X0(view, view2, f2756R.c(viewGroup, i10));
            if (boolX0 != null) {
                return boolX0;
            }
        }
        return null;
    }

    static /* synthetic */ Boolean Y0(m mVar, View view, View view2, View view3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            view3 = view.getRootView();
        }
        return mVar.X0(view, view2, view3);
    }

    @Override // F9.AbstractC0771d
    public boolean I0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        if (handler instanceof m) {
            m mVar = (m) handler;
            if (!mVar.W0(this)) {
                View viewU = mVar.U();
                kotlin.jvm.internal.q.d(viewU);
                View viewU2 = U();
                kotlin.jvm.internal.q.d(viewU2);
                Boolean boolY0 = Y0(this, viewU, viewU2, null, 4, null);
                kotlin.jvm.internal.q.d(boolY0);
                return boolY0.booleanValue();
            }
        }
        return super.I0(handler);
    }

    @Override // F9.AbstractC0771d
    public boolean J0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        if (((handler instanceof m) && (W0(handler) || ((m) handler).W0(this))) || (handler instanceof com.swmansion.gesturehandler.react.i.b)) {
            return true;
        }
        return super.J0(handler);
    }

    @Override // F9.AbstractC0771d
    public boolean K0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        if ((handler instanceof m) && !W0(handler)) {
            m mVar = (m) handler;
            if (!mVar.W0(this)) {
                View viewU = U();
                kotlin.jvm.internal.q.d(viewU);
                View viewU2 = mVar.U();
                kotlin.jvm.internal.q.d(viewU2);
                Boolean boolY0 = Y0(this, viewU, viewU2, null, 4, null);
                if (boolY0 != null) {
                    return boolY0.booleanValue();
                }
            }
        }
        return super.K0(handler);
    }

    public final z V0() {
        return this.f2759P;
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (event.getAction() == 0) {
            Handler handler = this.f2757N;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f2757N = null;
            return;
        }
        if (event.getAction() != 1 || c0()) {
            return;
        }
        T0();
    }

    @Override // F9.AbstractC0771d
    protected void i0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (event.getAction() == 10) {
            if (this.f2757N == null) {
                this.f2757N = new Handler(Looper.getMainLooper());
            }
            Handler handler = this.f2757N;
            kotlin.jvm.internal.q.d(handler);
            handler.postDelayed(this.f2758O, 4L);
            return;
        }
        if (!c0()) {
            T0();
            return;
        }
        if (Q() == 4 && event.getToolType(0) == 2) {
            this.f2759P = z.f2873f.a(event);
            return;
        }
        if (Q() == 0) {
            if (event.getAction() == 7 || event.getAction() == 9) {
                n();
                i();
            }
        }
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        super.k0();
        this.f2759P = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
    }
}
