package Tb;

import Yb.C1043j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import p293vb.C2330h;

/* JADX INFO: renamed from: Tb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0942n extends W implements InterfaceC0940m, kotlin.coroutines.jvm.internal.e, e1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7757f = AtomicIntegerFieldUpdater.newUpdater(C0942n.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7758g = AtomicReferenceFieldUpdater.newUpdater(C0942n.class, Object.class, "_state");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7759h = AtomicReferenceFieldUpdater.newUpdater(C0942n.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ab.d f7760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ab.g f7761e;

    public C0942n(Ab.d dVar, int i10) {
        super(i10);
        this.f7760d = dVar;
        this.f7761e = dVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C0922d.f7731a;
    }

    private final String A() {
        Object objZ = z();
        if (objZ instanceof K0) {
            return "Active";
        }
        return objZ instanceof C0948q ? "Cancelled" : "Completed";
    }

    private final InterfaceC0917a0 C() {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) getContext().d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 == null) {
            return null;
        }
        InterfaceC0917a0 interfaceC0917a0D = InterfaceC0956u0.a.d(interfaceC0956u0, true, false, new r(this), 2, null);
        androidx.concurrent.futures.b.a(f7759h, this, null, interfaceC0917a0D);
        return interfaceC0917a0D;
    }

    private final void D(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof C0922d)) {
                if (obj2 instanceof AbstractC0936k ? true : obj2 instanceof Yb.C) {
                    H(obj, obj2);
                } else {
                    if (obj2 instanceof A) {
                        A a10 = (A) obj2;
                        if (!a10.b()) {
                            H(obj, obj2);
                        }
                        if (obj2 instanceof C0948q) {
                            if (obj2 == null) {
                                a10 = null;
                            }
                            Throwable th = a10 != null ? a10.f7657a : null;
                            if (obj instanceof AbstractC0936k) {
                                n((AbstractC0936k) obj, th);
                                return;
                            } else {
                                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                q((Yb.C) obj, th);
                                return;
                            }
                        }
                        return;
                    }
                    if (obj2 instanceof C0965z) {
                        C0965z c0965z = (C0965z) obj2;
                        if (c0965z.f7778b != null) {
                            H(obj, obj2);
                        }
                        if (obj instanceof Yb.C) {
                            return;
                        }
                        kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        AbstractC0936k abstractC0936k = (AbstractC0936k) obj;
                        if (c0965z.c()) {
                            n(abstractC0936k, c0965z.f7781e);
                            return;
                        } else {
                            if (androidx.concurrent.futures.b.a(f7758g, this, obj2, C0965z.b(c0965z, null, abstractC0936k, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (obj instanceof Yb.C) {
                            return;
                        }
                        kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (androidx.concurrent.futures.b.a(f7758g, this, obj2, new C0965z(obj2, (AbstractC0936k) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (androidx.concurrent.futures.b.a(f7758g, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean F() {
        if (!X.c(this.f7710c)) {
            return false;
        }
        Ab.d dVar = this.f7760d;
        kotlin.jvm.internal.q.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1043j) dVar).r();
    }

    private final AbstractC0936k G(Function1 function1) {
        return function1 instanceof AbstractC0936k ? (AbstractC0936k) function1 : new C0950r0(function1);
    }

    private final void H(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void M(Object obj, int i10, Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof K0)) {
                Object obj3 = obj;
                Function1 function2 = function1;
                if (obj2 instanceof C0948q) {
                    C0948q c0948q = (C0948q) obj2;
                    if (c0948q.c()) {
                        if (function2 != null) {
                            o(function2, c0948q.f7657a);
                            return;
                        }
                        return;
                    }
                }
                m(obj3);
                throw new C2330h();
            }
            Object obj4 = obj;
            int i11 = i10;
            Function1 function3 = function1;
            if (androidx.concurrent.futures.b.a(f7758g, this, obj2, O((K0) obj2, obj4, i11, function3, null))) {
                u();
                v(i11);
                return;
            } else {
                obj = obj4;
                i10 = i11;
                function1 = function3;
            }
        }
    }

    static /* synthetic */ void N(C0942n c0942n, Object obj, int i10, Function1 function1, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        c0942n.M(obj, i10, function1);
    }

    private final Object O(K0 k10, Object obj, int i10, Function1 function1, Object obj2) {
        if (obj instanceof A) {
            return obj;
        }
        if ((X.b(i10) || obj2 != null) && !(function1 == null && !(k10 instanceof AbstractC0936k) && obj2 == null)) {
            return new C0965z(obj, k10 instanceof AbstractC0936k ? (AbstractC0936k) k10 : null, function1, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean P() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7757f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f7757f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final Yb.F Q(Object obj, Object obj2, Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof K0)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C0965z) && obj4 != null && ((C0965z) obj3).f7780d == obj4) {
                    return AbstractC0944o.f7763a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            Function1 function2 = function1;
            if (androidx.concurrent.futures.b.a(f7758g, this, obj3, O((K0) obj3, obj5, this.f7710c, function2, obj6))) {
                u();
                return AbstractC0944o.f7763a;
            }
            obj = obj5;
            function1 = function2;
            obj2 = obj6;
        }
    }

    private final boolean R() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7757f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f7757f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void m(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void q(Yb.C c10, Throwable th) {
        int i10 = f7757f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            c10.o(i10, th, getContext());
        } catch (Throwable th2) {
            I.a(getContext(), new D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean s(Throwable th) {
        if (!F()) {
            return false;
        }
        Ab.d dVar = this.f7760d;
        kotlin.jvm.internal.q.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1043j) dVar).s(th);
    }

    private final void u() {
        if (F()) {
            return;
        }
        t();
    }

    private final void v(int i10) {
        if (P()) {
            return;
        }
        X.a(this, i10);
    }

    private final InterfaceC0917a0 x() {
        return (InterfaceC0917a0) f7759h.get(this);
    }

    public void B() {
        InterfaceC0917a0 interfaceC0917a0C = C();
        if (interfaceC0917a0C != null && E()) {
            interfaceC0917a0C.dispose();
            f7759h.set(this, J0.f7692a);
        }
    }

    public boolean E() {
        return !(z() instanceof K0);
    }

    protected String I() {
        return "CancellableContinuation";
    }

    public final void J(Throwable th) {
        if (s(th)) {
            return;
        }
        r(th);
        u();
    }

    public final void K() {
        Throwable thU;
        Ab.d dVar = this.f7760d;
        C1043j c1043j = dVar instanceof C1043j ? (C1043j) dVar : null;
        if (c1043j == null || (thU = c1043j.u(this)) == null) {
            return;
        }
        t();
        r(thU);
    }

    public final boolean L() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof C0965z) && ((C0965z) obj).f7780d != null) {
            t();
            return false;
        }
        f7757f.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, C0922d.f7731a);
        return true;
    }

    @Override // Tb.W
    public void a(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof K0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof A) {
                return;
            }
            if (obj2 instanceof C0965z) {
                C0965z c0965z = (C0965z) obj2;
                if (c0965z.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.b.a(f7758g, this, obj2, C0965z.b(c0965z, null, null, null, null, th3, 15, null))) {
                    c0965z.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.b.a(f7758g, this, obj2, new C0965z(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // Tb.InterfaceC0940m
    public boolean b() {
        return z() instanceof K0;
    }

    @Override // Tb.e1
    public void c(Yb.C c10, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7757f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        D(c10);
    }

    @Override // Tb.W
    public final Ab.d d() {
        return this.f7760d;
    }

    @Override // Tb.W
    public Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // Tb.InterfaceC0940m
    public void f(Function1 function1) {
        D(G(function1));
    }

    @Override // Tb.W
    public Object g(Object obj) {
        return obj instanceof C0965z ? ((C0965z) obj).f7777a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ab.d dVar = this.f7760d;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // Ab.d
    public Ab.g getContext() {
        return this.f7761e;
    }

    @Override // Tb.InterfaceC0940m
    public void h(G g10, Object obj) {
        Ab.d dVar = this.f7760d;
        C1043j c1043j = dVar instanceof C1043j ? (C1043j) dVar : null;
        N(this, obj, (c1043j != null ? c1043j.f9921d : null) == g10 ? 4 : this.f7710c, null, 4, null);
    }

    @Override // Tb.InterfaceC0940m
    public void i(Object obj, Function1 function1) {
        M(obj, this.f7710c, function1);
    }

    @Override // Tb.W
    public Object k() {
        return z();
    }

    @Override // Tb.InterfaceC0940m
    public Object l(Object obj, Object obj2, Function1 function1) {
        return Q(obj, obj2, function1);
    }

    public final void n(AbstractC0936k abstractC0936k, Throwable th) {
        try {
            abstractC0936k.a(th);
        } catch (Throwable th2) {
            I.a(getContext(), new D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            I.a(getContext(), new D("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // Tb.InterfaceC0940m
    public void p(Object obj) {
        v(this.f7710c);
    }

    public boolean r(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7758g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f7758g, this, obj, new C0948q(this, th, (obj instanceof AbstractC0936k) || (obj instanceof Yb.C))));
        K0 k10 = (K0) obj;
        if (k10 instanceof AbstractC0936k) {
            n((AbstractC0936k) obj, th);
        } else if (k10 instanceof Yb.C) {
            q((Yb.C) obj, th);
        }
        u();
        v(this.f7710c);
        return true;
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        N(this, E.b(obj, this), this.f7710c, null, 4, null);
    }

    public final void t() {
        InterfaceC0917a0 interfaceC0917a0X = x();
        if (interfaceC0917a0X == null) {
            return;
        }
        interfaceC0917a0X.dispose();
        f7759h.set(this, J0.f7692a);
    }

    public String toString() {
        return I() + '(' + N.c(this.f7760d) + "){" + A() + "}@" + N.b(this);
    }

    public Throwable w(InterfaceC0956u0 interfaceC0956u0) {
        return interfaceC0956u0.o();
    }

    public final Object y() {
        InterfaceC0956u0 interfaceC0956u0;
        boolean zF = F();
        if (R()) {
            if (x() == null) {
                C();
            }
            if (zF) {
                K();
            }
            return Bb.b.e();
        }
        if (zF) {
            K();
        }
        Object objZ = z();
        if (objZ instanceof A) {
            throw ((A) objZ).f7657a;
        }
        if (!X.b(this.f7710c) || (interfaceC0956u0 = (InterfaceC0956u0) getContext().d(InterfaceC0956u0.f7773N)) == null || interfaceC0956u0.b()) {
            return g(objZ);
        }
        CancellationException cancellationExceptionO = interfaceC0956u0.o();
        a(objZ, cancellationExceptionO);
        throw cancellationExceptionO;
    }

    public final Object z() {
        return f7758g.get(this);
    }
}
