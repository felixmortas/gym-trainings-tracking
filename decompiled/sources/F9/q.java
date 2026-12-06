package F9;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.swiperefresh.ReactSwipeRefreshLayout;
import com.facebook.react.views.text.ReactTextView;
import com.facebook.react.views.textinput.ReactEditText;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC0771d {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final b f2772Q = new b(null);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final a f2773R = new a();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f2774N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f2775O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private d f2776P = f2773R;

    public static final class a implements d {
        a() {
        }

        @Override // F9.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d abstractC0771d) {
            return d.a.g(this, abstractC0771d);
        }

        @Override // F9.q.d
        public void g(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // F9.q.d
        public void h(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(View view, MotionEvent motionEvent) {
            return (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
        }

        private b() {
        }
    }

    private static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f2777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactEditText f2778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f2779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f2780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2781e;

        public c(q handler, ReactEditText editText) {
            kotlin.jvm.internal.q.g(handler, "handler");
            kotlin.jvm.internal.q.g(editText, "editText");
            this.f2777a = handler;
            this.f2778b = editText;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(editText.getContext());
            this.f2781e = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
        }

        @Override // F9.q.d
        public boolean a() {
            return true;
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return true;
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d handler) {
            kotlin.jvm.internal.q.g(handler, "handler");
            return Boolean.valueOf(handler.R() > 0 && !(handler instanceof q));
        }

        @Override // F9.q.d
        public void g(MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            this.f2777a.i();
            this.f2778b.onTouchEvent(event);
            this.f2779c = event.getX();
            this.f2780d = event.getY();
        }

        @Override // F9.q.d
        public void h(MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            if (((event.getX() - this.f2779c) * (event.getX() - this.f2779c)) + ((event.getY() - this.f2780d) * (event.getY() - this.f2780d)) < this.f2781e) {
                this.f2778b.requestFocusFromJS();
            }
        }
    }

    public interface d {

        public static final class a {
            public static void a(d dVar, MotionEvent event) {
                kotlin.jvm.internal.q.g(event, "event");
            }

            public static boolean b(d dVar, View view) {
                kotlin.jvm.internal.q.g(view, "view");
                return view.isPressed();
            }

            public static boolean c(d dVar, MotionEvent event) {
                kotlin.jvm.internal.q.g(event, "event");
                return true;
            }

            public static void d(d dVar, MotionEvent event) {
                kotlin.jvm.internal.q.g(event, "event");
            }

            public static Boolean e(d dVar, View view, MotionEvent event) {
                kotlin.jvm.internal.q.g(event, "event");
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(event));
                }
                return null;
            }

            public static boolean f(d dVar) {
                return false;
            }

            public static Boolean g(d dVar, AbstractC0771d handler) {
                kotlin.jvm.internal.q.g(handler, "handler");
                return null;
            }

            public static boolean h(d dVar) {
                return false;
            }
        }

        boolean a();

        boolean b(MotionEvent motionEvent);

        boolean c();

        boolean d(View view);

        Boolean e(View view, MotionEvent motionEvent);

        Boolean f(AbstractC0771d abstractC0771d);

        void g(MotionEvent motionEvent);

        void h(MotionEvent motionEvent);
    }

    private static final class e implements d {
        @Override // F9.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            if (view != null) {
                return Boolean.valueOf(view.dispatchTouchEvent(event));
            }
            return null;
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d abstractC0771d) {
            return d.a.g(this, abstractC0771d);
        }

        @Override // F9.q.d
        public void g(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // F9.q.d
        public void h(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    private static final class f implements d {
        @Override // F9.q.d
        public boolean a() {
            return true;
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d abstractC0771d) {
            return d.a.g(this, abstractC0771d);
        }

        @Override // F9.q.d
        public void g(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // F9.q.d
        public void h(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    private static final class g implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f2782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactSwipeRefreshLayout f2783b;

        public g(q handler, ReactSwipeRefreshLayout swipeRefreshLayout) {
            kotlin.jvm.internal.q.g(handler, "handler");
            kotlin.jvm.internal.q.g(swipeRefreshLayout, "swipeRefreshLayout");
            this.f2782a = handler;
            this.f2783b = swipeRefreshLayout;
        }

        @Override // F9.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return true;
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d abstractC0771d) {
            return d.a.g(this, abstractC0771d);
        }

        @Override // F9.q.d
        public void g(MotionEvent event) {
            ArrayList arrayListS;
            kotlin.jvm.internal.q.g(event, "event");
            View childAt = this.f2783b.getChildAt(0);
            AbstractC0771d abstractC0771d = null;
            ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
            if (scrollView == null) {
                return;
            }
            i iVarN = this.f2782a.N();
            if (iVarN != null && (arrayListS = iVarN.s(scrollView)) != null) {
                Iterator it = arrayListS.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    abstractC0771d = (AbstractC0771d) it.next();
                } while (!(abstractC0771d instanceof q));
            }
            if (abstractC0771d == null || abstractC0771d.Q() != 4 || scrollView.getScrollY() <= 0) {
                return;
            }
            this.f2782a.B();
        }

        @Override // F9.q.d
        public void h(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    private static final class h implements d {
        @Override // F9.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // F9.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // F9.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // F9.q.d
        public boolean d(View view) {
            kotlin.jvm.internal.q.g(view, "view");
            return view instanceof ReactTextView;
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d handler) {
            kotlin.jvm.internal.q.g(handler, "handler");
            return Boolean.FALSE;
        }

        @Override // F9.q.d
        public void g(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // F9.q.d
        public void h(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    public q() {
        E0(true);
    }

    @Override // F9.AbstractC0771d
    public boolean I0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        return !this.f2775O;
    }

    @Override // F9.AbstractC0771d
    public boolean J0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        Boolean boolF = this.f2776P.f(handler);
        if (boolF != null) {
            return boolF.booleanValue();
        }
        if (super.J0(handler)) {
            return true;
        }
        if (handler instanceof q) {
            q qVar = (q) handler;
            if (qVar.Q() == 4 && qVar.f2775O) {
                return false;
            }
        }
        boolean z10 = this.f2775O;
        return !(Q() == 4 && handler.Q() == 4 && !z10) && Q() == 4 && !z10 && (!this.f2776P.a() || handler.R() > 0);
    }

    public final boolean S0() {
        return this.f2775O;
    }

    public final q T0(boolean z10) {
        this.f2775O = z10;
        return this;
    }

    public final q U0(boolean z10) {
        this.f2774N = z10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void g0() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        d dVar = this.f2776P;
        View viewU = U();
        kotlin.jvm.internal.q.d(motionEventObtain);
        dVar.e(viewU, motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        View viewU = U();
        kotlin.jvm.internal.q.d(viewU);
        Context context = viewU.getContext();
        kotlin.jvm.internal.q.f(context, "getContext(...)");
        boolean zC = com.swmansion.gesturehandler.react.a.c(context);
        if ((viewU instanceof RNGestureHandlerButtonViewManager.a) && zC) {
            return;
        }
        if (event.getActionMasked() == 1) {
            if (Q() != 0 || this.f2776P.b(event)) {
                this.f2776P.e(viewU, event);
                if ((Q() == 0 || Q() == 2) && this.f2776P.d(viewU)) {
                    i();
                }
                if (Q() == 0) {
                    o();
                } else {
                    z();
                }
            } else {
                o();
            }
            this.f2776P.h(event);
            return;
        }
        if (Q() != 0 && Q() != 2) {
            if (Q() == 4) {
                this.f2776P.e(viewU, event);
                return;
            }
            return;
        }
        if (this.f2774N) {
            f2772Q.b(viewU, event);
            this.f2776P.e(viewU, event);
            i();
        } else if (f2772Q.b(viewU, event)) {
            this.f2776P.e(viewU, event);
            i();
        } else if (this.f2776P.c()) {
            this.f2776P.g(event);
        } else {
            if (Q() == 2 || !this.f2776P.b(event)) {
                return;
            }
            n();
        }
    }

    @Override // F9.AbstractC0771d
    protected void j0() {
        KeyEvent.Callback callbackU = U();
        if (callbackU instanceof d) {
            this.f2776P = (d) callbackU;
            return;
        }
        if (callbackU instanceof ReactEditText) {
            this.f2776P = new c(this, (ReactEditText) callbackU);
            return;
        }
        if (callbackU instanceof ReactSwipeRefreshLayout) {
            this.f2776P = new g(this, (ReactSwipeRefreshLayout) callbackU);
            return;
        }
        if (callbackU instanceof ReactScrollView) {
            this.f2776P = new f();
            return;
        }
        if (callbackU instanceof ReactHorizontalScrollView) {
            this.f2776P = new f();
        } else if (callbackU instanceof ReactTextView) {
            this.f2776P = new h();
        } else if (callbackU instanceof ReactViewGroup) {
            this.f2776P = new e();
        }
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        this.f2776P = f2773R;
    }

    @Override // F9.AbstractC0771d
    public void o0() {
        super.o0();
        this.f2774N = false;
        this.f2775O = false;
    }
}
