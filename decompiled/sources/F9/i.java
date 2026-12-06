package F9;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f2734m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final PointF f2735n = new PointF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f2736o = new float[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Matrix f2737p = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float[] f2738q = new float[2];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Comparator f2739r = new Comparator() { // from class: F9.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return i.t((AbstractC0771d) obj, (AbstractC0771d) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f2740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f2741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f2742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f2744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f2745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f2746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet f2747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2751l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(AbstractC0771d abstractC0771d, AbstractC0771d abstractC0771d2) {
            return abstractC0771d == abstractC0771d2 || abstractC0771d.J0(abstractC0771d2) || abstractC0771d2.J0(abstractC0771d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(int i10) {
            return i10 == 3 || i10 == 1 || i10 == 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(float f10, float f11, View view) {
            return 0.0f <= f10 && f10 <= ((float) view.getWidth()) && 0.0f <= f11 && f11 <= ((float) view.getHeight());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(AbstractC0771d abstractC0771d, AbstractC0771d abstractC0771d2) {
            if (!abstractC0771d.W(abstractC0771d2) || h(abstractC0771d, abstractC0771d2)) {
                return false;
            }
            if (abstractC0771d == abstractC0771d2) {
                return true;
            }
            if (abstractC0771d.Y() || abstractC0771d.Q() == 4) {
                return abstractC0771d.I0(abstractC0771d2);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l(AbstractC0771d abstractC0771d, AbstractC0771d abstractC0771d2) {
            if (abstractC0771d != abstractC0771d2) {
                return abstractC0771d.L0(abstractC0771d2) || abstractC0771d2.K0(abstractC0771d);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(View view, float[] fArr) {
            return !((view instanceof ViewGroup) && view.getBackground() == null) && j(fArr[0], fArr[1], view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void n(float f10, float f11, ViewGroup viewGroup, View view, PointF pointF) {
            float scrollX = (f10 + viewGroup.getScrollX()) - view.getLeft();
            float scrollY = (f11 + viewGroup.getScrollY()) - view.getTop();
            Matrix matrix = view.getMatrix();
            if (!matrix.isIdentity()) {
                float[] fArr = i.f2736o;
                fArr[0] = scrollX;
                fArr[1] = scrollY;
                matrix.invert(i.f2737p);
                i.f2737p.mapPoints(fArr);
                float f12 = fArr[0];
                scrollY = fArr[1];
                scrollX = f12;
            }
            pointF.set(scrollX, scrollY);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2752a;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v.BOX_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2752a = iArr;
        }
    }

    public i(ViewGroup wrapperView, j handlerRegistry, D viewConfigHelper) {
        kotlin.jvm.internal.q.g(wrapperView, "wrapperView");
        kotlin.jvm.internal.q.g(handlerRegistry, "handlerRegistry");
        kotlin.jvm.internal.q.g(viewConfigHelper, "viewConfigHelper");
        this.f2740a = wrapperView;
        this.f2741b = handlerRegistry;
        this.f2742c = viewConfigHelper;
        this.f2744e = new ArrayList();
        this.f2745f = new ArrayList();
        this.f2746g = new ArrayList();
        this.f2747h = new HashSet();
    }

    private final void C(AbstractC0771d abstractC0771d, View view) {
        if (this.f2744e.contains(abstractC0771d)) {
            return;
        }
        this.f2744e.add(abstractC0771d);
        abstractC0771d.t0(false);
        abstractC0771d.u0(false);
        abstractC0771d.s0(ViewDefaults.NUMBER_OF_LINES);
        abstractC0771d.m0(view, this);
    }

    private final boolean D(View view, float[] fArr, int i10, MotionEvent motionEvent) {
        boolean z10;
        ArrayList arrayListA = this.f2741b.a(view);
        if (arrayListA != null) {
            synchronized (arrayListA) {
                try {
                    Iterator it = arrayListA.iterator();
                    kotlin.jvm.internal.q.f(it, "iterator(...)");
                    z10 = false;
                    while (it.hasNext()) {
                        AbstractC0771d abstractC0771d = (AbstractC0771d) it.next();
                        if (abstractC0771d.b0() && abstractC0771d.d0(view, fArr[0], fArr[1]) && !I(abstractC0771d, motionEvent.getAction())) {
                            C(abstractC0771d, view);
                            abstractC0771d.M0(i10);
                            z10 = true;
                        }
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            z10 = false;
        }
        float width = view.getWidth();
        float f10 = fArr[0];
        if (0.0f <= f10 && f10 <= width) {
            float height = view.getHeight();
            float f11 = fArr[1];
            if (0.0f <= f11 && f11 <= height && y(view) && p(view, fArr, i10)) {
                return true;
            }
        }
        return z10;
    }

    private final void E() {
        if (this.f2748i || this.f2749j != 0) {
            this.f2750k = true;
        } else {
            l();
        }
    }

    private final boolean G(AbstractC0771d abstractC0771d) {
        ArrayList<AbstractC0771d> arrayList = this.f2744e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0771d abstractC0771d2 : arrayList) {
            if (abstractC0771d.W(abstractC0771d2) && abstractC0771d2.Q() == 4 && !f2734m.h(abstractC0771d, abstractC0771d2) && abstractC0771d.a0(abstractC0771d2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean H(AbstractC0771d abstractC0771d) {
        ArrayList<AbstractC0771d> arrayList = this.f2744e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0771d abstractC0771d2 : arrayList) {
            if (f2734m.l(abstractC0771d, abstractC0771d2) && abstractC0771d2.Q() == 5) {
                return true;
            }
        }
        return false;
    }

    private final boolean I(AbstractC0771d abstractC0771d, int i10) {
        return ((abstractC0771d instanceof m) || (abstractC0771d instanceof com.swmansion.gesturehandler.react.i.b) || !AbstractC2399p.n(10, 9, 7).contains(Integer.valueOf(i10))) ? false : true;
    }

    private final boolean L(View view, float[] fArr, int i10, MotionEvent motionEvent) {
        int i11 = b.f2752a[this.f2742c.a(view).ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            return D(view, fArr, i10, motionEvent) || f2734m.m(view, fArr);
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return D(view, fArr, i10, motionEvent) || (view instanceof ViewGroup ? r((ViewGroup) view, fArr, i10, motionEvent) : false) || f2734m.m(view, fArr);
            }
            throw new p293vb.o();
        }
        if (!(view instanceof ViewGroup)) {
            if (view instanceof EditText) {
                return D(view, fArr, i10, motionEvent);
            }
            return false;
        }
        boolean zR = r((ViewGroup) view, fArr, i10, motionEvent);
        if (zR) {
            D(view, fArr, i10, motionEvent);
        }
        return zR;
    }

    private final void M(AbstractC0771d abstractC0771d) {
        if (H(abstractC0771d) || G(abstractC0771d)) {
            abstractC0771d.o();
        } else if (u(abstractC0771d)) {
            h(abstractC0771d);
        } else {
            z(abstractC0771d);
            abstractC0771d.u0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H g(AbstractC0771d abstractC0771d) {
        q qVar = (q) abstractC0771d;
        qVar.n();
        qVar.i();
        qVar.z();
        return H.f36859a;
    }

    private final void h(AbstractC0771d abstractC0771d) {
        if (this.f2745f.contains(abstractC0771d)) {
            return;
        }
        this.f2745f.add(abstractC0771d);
        this.f2747h.add(Integer.valueOf(abstractC0771d.R()));
        abstractC0771d.u0(true);
        int i10 = this.f2751l;
        this.f2751l = i10 + 1;
        abstractC0771d.s0(i10);
    }

    private final boolean i(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.f2743d;
    }

    private final void j() {
        Iterator it = AbstractC2399p.s0(this.f2745f).iterator();
        while (it.hasNext()) {
            ((AbstractC0771d) it.next()).o();
        }
        this.f2746g.clear();
        this.f2746g.addAll(this.f2744e);
        Iterator it2 = AbstractC2399p.s0(this.f2744e).iterator();
        while (it2.hasNext()) {
            ((AbstractC0771d) it2.next()).o();
        }
    }

    private final void k() {
        for (AbstractC0771d abstractC0771d : AbstractC2399p.F0(this.f2745f)) {
            if (!abstractC0771d.Y()) {
                this.f2745f.remove(abstractC0771d);
                this.f2747h.remove(Integer.valueOf(abstractC0771d.R()));
            }
        }
    }

    private final void l() {
        for (AbstractC0771d abstractC0771d : AbstractC2399p.N(this.f2744e)) {
            if (f2734m.i(abstractC0771d.Q()) && !abstractC0771d.Y()) {
                abstractC0771d.n0();
                abstractC0771d.t0(false);
                abstractC0771d.u0(false);
                abstractC0771d.s0(ViewDefaults.NUMBER_OF_LINES);
            }
        }
        AbstractC2399p.E(this.f2744e, new Function1() { // from class: F9.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i.m((AbstractC0771d) obj));
            }
        });
        this.f2750k = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(AbstractC0771d it) {
        kotlin.jvm.internal.q.g(it, "it");
        return f2734m.i(it.Q()) && !it.Y();
    }

    private final void n(AbstractC0771d abstractC0771d, MotionEvent motionEvent) {
        if (!x(abstractC0771d.U())) {
            abstractC0771d.o();
            return;
        }
        if (abstractC0771d.Q0()) {
            int actionMasked = motionEvent.getActionMasked();
            View viewU = abstractC0771d.U();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            kotlin.jvm.internal.q.f(motionEventObtain, "obtain(...)");
            MotionEvent motionEventJ = J(viewU, motionEventObtain);
            if (abstractC0771d.L() && abstractC0771d.Q() != 0) {
                abstractC0771d.P0(motionEventJ, motionEvent);
            }
            if (!abstractC0771d.Y() || actionMasked != 2) {
                boolean z10 = abstractC0771d.Q() == 0;
                abstractC0771d.V(motionEventJ, motionEvent);
                if (abstractC0771d.X()) {
                    if (abstractC0771d.P()) {
                        abstractC0771d.F0(false);
                        abstractC0771d.p0();
                    }
                    abstractC0771d.t(motionEventJ);
                }
                if (abstractC0771d.L() && z10) {
                    abstractC0771d.P0(motionEventJ, motionEvent);
                }
                if (actionMasked == 1 || actionMasked == 6 || actionMasked == 10) {
                    abstractC0771d.N0(motionEventJ.getPointerId(motionEventJ.getActionIndex()));
                }
            }
            motionEventJ.recycle();
        }
    }

    private final void o(MotionEvent motionEvent) {
        this.f2746g.clear();
        this.f2746g.addAll(this.f2744e);
        AbstractC2399p.x(this.f2746g, f2739r);
        Iterator it = this.f2746g.iterator();
        kotlin.jvm.internal.q.f(it, "iterator(...)");
        while (it.hasNext()) {
            n((AbstractC0771d) it.next(), motionEvent);
        }
    }

    private final boolean p(View view, float[] fArr, int i10) {
        boolean z10 = false;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ArrayList arrayListA = this.f2741b.a((View) parent);
                if (arrayListA != null) {
                    synchronized (arrayListA) {
                        try {
                            Iterator it = arrayListA.iterator();
                            kotlin.jvm.internal.q.f(it, "iterator(...)");
                            while (it.hasNext()) {
                                AbstractC0771d abstractC0771d = (AbstractC0771d) it.next();
                                if (abstractC0771d.b0() && abstractC0771d.d0(view, fArr[0], fArr[1])) {
                                    C(abstractC0771d, viewGroup);
                                    abstractC0771d.M0(i10);
                                    z10 = true;
                                }
                            }
                            H h10 = H.f36859a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return z10;
    }

    private final void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float[] fArr = f2738q;
        fArr[0] = motionEvent.getX(actionIndex);
        fArr[1] = motionEvent.getY(actionIndex);
        L(this.f2740a, fArr, pointerId, motionEvent);
        r(this.f2740a, fArr, pointerId, motionEvent);
    }

    private final boolean r(ViewGroup viewGroup, float[] fArr, int i10, MotionEvent motionEvent) {
        ViewGroup viewGroup2;
        int childCount = viewGroup.getChildCount() - 1;
        while (-1 < childCount) {
            View viewC = this.f2742c.c(viewGroup, childCount);
            if (i(viewC)) {
                PointF pointF = f2735n;
                a aVar = f2734m;
                viewGroup2 = viewGroup;
                aVar.n(fArr[0], fArr[1], viewGroup2, viewC, pointF);
                float f10 = fArr[0];
                float f11 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                boolean zL = (!w(viewC) || aVar.j(fArr[0], fArr[1], viewC)) ? L(viewC, fArr, i10, motionEvent) : false;
                fArr[0] = f10;
                fArr[1] = f11;
                if (zL) {
                    return true;
                }
            } else {
                viewGroup2 = viewGroup;
            }
            childCount--;
            viewGroup = viewGroup2;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(AbstractC0771d abstractC0771d, AbstractC0771d abstractC0771d2) {
        if ((abstractC0771d.X() && abstractC0771d2.X()) || (abstractC0771d.Y() && abstractC0771d2.Y())) {
            return Integer.signum(abstractC0771d2.E() - abstractC0771d.E());
        }
        if (abstractC0771d.X()) {
            return -1;
        }
        if (abstractC0771d2.X()) {
            return 1;
        }
        if (abstractC0771d.Y()) {
            return -1;
        }
        return abstractC0771d2.Y() ? 1 : 0;
    }

    private final boolean u(AbstractC0771d abstractC0771d) {
        ArrayList<AbstractC0771d> arrayList = this.f2744e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0771d abstractC0771d2 : arrayList) {
            a aVar = f2734m;
            if (!aVar.i(abstractC0771d2.Q()) && aVar.l(abstractC0771d, abstractC0771d2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean w(View view) {
        return !(view instanceof ViewGroup) || this.f2742c.b((ViewGroup) view);
    }

    private final boolean x(View view) {
        if (view == null) {
            return false;
        }
        if (view == this.f2740a) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (parent != null && parent != this.f2740a) {
            parent = parent.getParent();
        }
        return parent == this.f2740a;
    }

    private final boolean y(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return false;
        }
        Matrix matrix = view.getMatrix();
        float[] fArr = f2736o;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        matrix.mapPoints(fArr);
        float left = fArr[0] + view.getLeft();
        float top = fArr[1] + view.getTop();
        return left < 0.0f || left + ((float) view.getWidth()) > ((float) viewGroup.getWidth()) || top < 0.0f || top + ((float) view.getHeight()) > ((float) viewGroup.getHeight());
    }

    private final void z(AbstractC0771d abstractC0771d) {
        int iQ = abstractC0771d.Q();
        abstractC0771d.u0(false);
        abstractC0771d.t0(true);
        abstractC0771d.F0(true);
        int i10 = this.f2751l;
        this.f2751l = i10 + 1;
        abstractC0771d.s0(i10);
        for (AbstractC0771d abstractC0771d2 : AbstractC2399p.N(this.f2744e)) {
            if (f2734m.k(abstractC0771d2, abstractC0771d)) {
                abstractC0771d2.o();
            }
        }
        for (AbstractC0771d abstractC0771d3 : AbstractC2399p.s0(this.f2745f)) {
            if (f2734m.k(abstractC0771d3, abstractC0771d)) {
                abstractC0771d3.u0(false);
            }
        }
        k();
        if (iQ == 1 || iQ == 3) {
            return;
        }
        abstractC0771d.u(4, 2);
        if (iQ != 4) {
            abstractC0771d.u(5, 4);
            if (iQ != 5) {
                abstractC0771d.u(0, 5);
            }
        }
    }

    public final void A(AbstractC0771d handler, int i10, int i11) {
        kotlin.jvm.internal.q.g(handler, "handler");
        this.f2749j++;
        if (f2734m.i(i10)) {
            for (AbstractC0771d abstractC0771d : AbstractC2399p.F0(this.f2745f)) {
                if (f2734m.l(abstractC0771d, handler) && this.f2747h.contains(Integer.valueOf(abstractC0771d.R()))) {
                    if (i10 == 5) {
                        abstractC0771d.o();
                        if (abstractC0771d.Q() == 5) {
                            abstractC0771d.u(3, 2);
                        }
                        abstractC0771d.u0(false);
                    } else {
                        M(abstractC0771d);
                    }
                }
            }
            k();
        }
        if (i10 == 4) {
            M(handler);
        } else if (i11 == 4 || i11 == 5) {
            if (handler.X()) {
                handler.u(i10, i11);
            } else if (i11 == 4 && (i10 == 3 || i10 == 1)) {
                handler.u(i10, 2);
            }
        } else if (i11 != 0 || i10 != 3) {
            handler.u(i10, i11);
        }
        this.f2749j--;
        E();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public final boolean B(MotionEvent event) {
        kotlin.jvm.internal.q.g(event, "event");
        this.f2748i = true;
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            q(event);
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5 || actionMasked == 7) {
            q(event);
        }
        o(event);
        this.f2748i = false;
        if (this.f2750k && this.f2749j == 0) {
            l();
        }
        return true;
    }

    public final void F(float f10) {
        this.f2743d = f10;
    }

    public final MotionEvent J(View view, MotionEvent event) {
        kotlin.jvm.internal.q.g(event, "event");
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (!kotlin.jvm.internal.q.b(viewGroup, this.f2740a)) {
                J(viewGroup, event);
            }
            if (viewGroup != null) {
                event.setLocation((event.getX() + viewGroup.getScrollX()) - view.getLeft(), (event.getY() + viewGroup.getScrollY()) - view.getTop());
            }
            if (!view.getMatrix().isIdentity()) {
                Matrix matrix = view.getMatrix();
                Matrix matrix2 = f2737p;
                matrix.invert(matrix2);
                event.transform(matrix2);
            }
        }
        return event;
    }

    public final PointF K(View view, PointF point) {
        kotlin.jvm.internal.q.g(point, "point");
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (!kotlin.jvm.internal.q.b(viewGroup, this.f2740a)) {
                K(viewGroup, point);
            }
            if (viewGroup != null) {
                point.x += viewGroup.getScrollX() - view.getLeft();
                point.y += viewGroup.getScrollY() - view.getTop();
            }
            if (!view.getMatrix().isIdentity()) {
                Matrix matrix = view.getMatrix();
                Matrix matrix2 = f2737p;
                matrix.invert(matrix2);
                float[] fArr = f2738q;
                fArr[0] = point.x;
                fArr[1] = point.y;
                matrix2.mapPoints(fArr);
                point.x = fArr[0];
                point.y = fArr[1];
            }
        }
        return point;
    }

    public final void f(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        ArrayList<AbstractC0771d> arrayListA = this.f2741b.a(view);
        if (arrayListA != null) {
            for (final AbstractC0771d abstractC0771d : arrayListA) {
                if (abstractC0771d instanceof q) {
                    C(abstractC0771d, view);
                    ((q) abstractC0771d).R0(new Function0() { // from class: F9.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return i.g(abstractC0771d);
                        }
                    });
                }
            }
        }
    }

    public final ArrayList s(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        return this.f2741b.a(view);
    }

    public final boolean v() {
        ArrayList arrayList = this.f2744e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((AbstractC0771d) it.next()).Q() == 4) {
                return true;
            }
        }
        return false;
    }
}
