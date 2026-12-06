package Tb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public class C0 implements InterfaceC0956u0, InterfaceC0955u, L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7661a = AtomicReferenceFieldUpdater.newUpdater(C0.class, Object.class, "_state");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7662b = AtomicReferenceFieldUpdater.newUpdater(C0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    private static final class a extends C0942n {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final C0 f7663i;

        public a(Ab.d dVar, C0 c10) {
            super(dVar, 1);
            this.f7663i = c10;
        }

        @Override // Tb.C0942n
        protected String I() {
            return "AwaitContinuation";
        }

        @Override // Tb.C0942n
        public Throwable w(InterfaceC0956u0 interfaceC0956u0) {
            Throwable thF;
            Object objQ = this.f7663i.Q();
            if (!(objQ instanceof c) || (thF = ((c) objQ).f()) == null) {
                return objQ instanceof A ? ((A) objQ).f7657a : interfaceC0956u0.o();
            }
            return thF;
        }
    }

    private static final class b extends B0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final C0 f7664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c f7665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C0953t f7666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Object f7667h;

        public b(C0 c10, c cVar, C0953t c0953t, Object obj) {
            this.f7664e = c10;
            this.f7665f = cVar;
            this.f7666g = c0953t;
            this.f7667h = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            u((Throwable) obj);
            return p293vb.H.f36859a;
        }

        @Override // Tb.C
        public void u(Throwable th) {
            this.f7664e.F(this.f7665f, this.f7666g, this.f7667h);
        }
    }

    private static final class c implements InterfaceC0947p0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f7668b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f7669c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f7670d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H0 f7671a;

        public c(H0 h10, boolean z10, Throwable th) {
            this.f7671a = h10;
            this._isCompleting = z10 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList d() {
            return new ArrayList(4);
        }

        private final Object e() {
            return f7670d.get(this);
        }

        private final void l(Object obj) {
            f7670d.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                m(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                l(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListD = d();
                arrayListD.add(objE);
                arrayListD.add(th);
                l(arrayListD);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // Tb.InterfaceC0947p0
        public boolean b() {
            return f() == null;
        }

        @Override // Tb.InterfaceC0947p0
        public H0 c() {
            return this.f7671a;
        }

        public final Throwable f() {
            return (Throwable) f7669c.get(this);
        }

        public final boolean g() {
            return f() != null;
        }

        public final boolean h() {
            return f7668b.get(this) != 0;
        }

        public final boolean i() {
            return e() == D0.f7678e;
        }

        public final List j(Throwable th) {
            ArrayList arrayListD;
            Object objE = e();
            if (objE == null) {
                arrayListD = d();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListD2 = d();
                arrayListD2.add(objE);
                arrayListD = arrayListD2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListD = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListD.add(0, thF);
            }
            if (th != null && !kotlin.jvm.internal.q.b(th, thF)) {
                arrayListD.add(th);
            }
            l(D0.f7678e);
            return arrayListD;
        }

        public final void k(boolean z10) {
            f7668b.set(this, z10 ? 1 : 0);
        }

        public final void m(Throwable th) {
            f7669c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + c() + ']';
        }
    }

    public static final class d extends Yb.q.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0 f7672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f7673e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Yb.q qVar, C0 c10, Object obj) {
            super(qVar);
            this.f7672d = c10;
            this.f7673e = obj;
        }

        @Override // Yb.AbstractC1035b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object d(Yb.q qVar) {
            if (this.f7672d.Q() == this.f7673e) {
                return null;
            }
            return Yb.p.a();
        }
    }

    public C0(boolean z10) {
        this._state = z10 ? D0.f7680g : D0.f7679f;
    }

    private final Object A(Object obj) {
        Object objE0;
        do {
            Object objQ = Q();
            if (!(objQ instanceof InterfaceC0947p0) || ((objQ instanceof c) && ((c) objQ).h())) {
                return D0.f7674a;
            }
            objE0 = E0(objQ, new A(G(obj), false, 2, null));
        } while (objE0 == D0.f7676c);
        return objE0;
    }

    private final boolean B(Throwable th) {
        if (W()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        InterfaceC0951s interfaceC0951sP = P();
        if (interfaceC0951sP == null || interfaceC0951sP == J0.f7692a) {
            return z10;
        }
        return interfaceC0951sP.a(th) || z10;
    }

    private final boolean C0(InterfaceC0947p0 interfaceC0947p0, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f7661a, this, interfaceC0947p0, D0.g(obj))) {
            return false;
        }
        p0(null);
        q0(obj);
        E(interfaceC0947p0, obj);
        return true;
    }

    private final boolean D0(InterfaceC0947p0 interfaceC0947p0, Throwable th) throws Throwable {
        H0 h0O = O(interfaceC0947p0);
        if (h0O == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f7661a, this, interfaceC0947p0, new c(h0O, false, th))) {
            return false;
        }
        n0(h0O, th);
        return true;
    }

    private final void E(InterfaceC0947p0 interfaceC0947p0, Object obj) throws Throwable {
        InterfaceC0951s interfaceC0951sP = P();
        if (interfaceC0951sP != null) {
            interfaceC0951sP.dispose();
            v0(J0.f7692a);
        }
        A a10 = obj instanceof A ? (A) obj : null;
        Throwable th = a10 != null ? a10.f7657a : null;
        if (!(interfaceC0947p0 instanceof B0)) {
            H0 h0C = interfaceC0947p0.c();
            if (h0C != null) {
                o0(h0C, th);
                return;
            }
            return;
        }
        try {
            ((B0) interfaceC0947p0).u(th);
        } catch (Throwable th2) {
            S(new D("Exception in completion handler " + interfaceC0947p0 + " for " + this, th2));
        }
    }

    private final Object E0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC0947p0)) {
            return D0.f7674a;
        }
        if ((!(obj instanceof C0923d0) && !(obj instanceof B0)) || (obj instanceof C0953t) || (obj2 instanceof A)) {
            return F0((InterfaceC0947p0) obj, obj2);
        }
        return C0((InterfaceC0947p0) obj, obj2) ? obj2 : D0.f7676c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(c cVar, C0953t c0953t, Object obj) {
        C0953t c0953tM0 = m0(c0953t);
        if (c0953tM0 == null || !G0(cVar, c0953tM0, obj)) {
            t(H(cVar, obj));
        }
    }

    private final Object F0(InterfaceC0947p0 interfaceC0947p0, Object obj) throws Throwable {
        H0 h0O = O(interfaceC0947p0);
        if (h0O == null) {
            return D0.f7676c;
        }
        c cVar = interfaceC0947p0 instanceof c ? (c) interfaceC0947p0 : null;
        if (cVar == null) {
            cVar = new c(h0O, false, null);
        }
        kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
        synchronized (cVar) {
            if (cVar.h()) {
                return D0.f7674a;
            }
            cVar.k(true);
            if (cVar != interfaceC0947p0 && !androidx.concurrent.futures.b.a(f7661a, this, interfaceC0947p0, cVar)) {
                return D0.f7676c;
            }
            boolean zG = cVar.g();
            A a10 = obj instanceof A ? (A) obj : null;
            if (a10 != null) {
                cVar.a(a10.f7657a);
            }
            Throwable thF = zG ? null : cVar.f();
            j10.f30994a = thF;
            p293vb.H h10 = p293vb.H.f36859a;
            if (thF != null) {
                n0(h0O, thF);
            }
            C0953t c0953tI = I(interfaceC0947p0);
            return (c0953tI == null || !G0(cVar, c0953tI, obj)) ? H(cVar, obj) : D0.f7675b;
        }
    }

    private final Throwable G(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C0958v0(C(), null, this) : th;
        }
        kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((L0) obj).f0();
    }

    private final boolean G0(c cVar, C0953t c0953t, Object obj) {
        while (InterfaceC0956u0.a.d(c0953t.f7771e, false, false, new b(this, cVar, c0953t, obj), 1, null) == J0.f7692a) {
            c0953t = m0(c0953t);
            if (c0953t == null) {
                return false;
            }
        }
        return true;
    }

    private final Object H(c cVar, Object obj) throws Throwable {
        boolean zG;
        Throwable thK;
        A a10 = obj instanceof A ? (A) obj : null;
        Throwable th = a10 != null ? a10.f7657a : null;
        synchronized (cVar) {
            zG = cVar.g();
            List listJ = cVar.j(th);
            thK = K(cVar, listJ);
            if (thK != null) {
                s(thK, listJ);
            }
        }
        if (thK != null && thK != th) {
            obj = new A(thK, false, 2, null);
        }
        if (thK != null && (B(thK) || R(thK))) {
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((A) obj).b();
        }
        if (!zG) {
            p0(thK);
        }
        q0(obj);
        androidx.concurrent.futures.b.a(f7661a, this, cVar, D0.g(obj));
        E(cVar, obj);
        return obj;
    }

    private final C0953t I(InterfaceC0947p0 interfaceC0947p0) {
        C0953t c0953t = interfaceC0947p0 instanceof C0953t ? (C0953t) interfaceC0947p0 : null;
        if (c0953t != null) {
            return c0953t;
        }
        H0 h0C = interfaceC0947p0.c();
        if (h0C != null) {
            return m0(h0C);
        }
        return null;
    }

    private final Throwable J(Object obj) {
        A a10 = obj instanceof A ? (A) obj : null;
        if (a10 != null) {
            return a10.f7657a;
        }
        return null;
    }

    private final Throwable K(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.g()) {
                return new C0958v0(C(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof Y0) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof Y0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final H0 O(InterfaceC0947p0 interfaceC0947p0) {
        H0 h0C = interfaceC0947p0.c();
        if (h0C != null) {
            return h0C;
        }
        if (interfaceC0947p0 instanceof C0923d0) {
            return new H0();
        }
        if (interfaceC0947p0 instanceof B0) {
            t0((B0) interfaceC0947p0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0947p0).toString());
    }

    private final boolean Z() {
        Object objQ;
        do {
            objQ = Q();
            if (!(objQ instanceof InterfaceC0947p0)) {
                return false;
            }
        } while (w0(objQ) < 0);
        return true;
    }

    private final Object c0(Ab.d dVar) {
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        AbstractC0946p.a(c0942n, M(new N0(c0942n)));
        Object objY = c0942n.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY == Bb.b.e() ? objY : p293vb.H.f36859a;
    }

    private final Object e0(Object obj) throws Throwable {
        Throwable thG = null;
        while (true) {
            Object objQ = Q();
            if (objQ instanceof c) {
                synchronized (objQ) {
                    if (((c) objQ).i()) {
                        return D0.f7677d;
                    }
                    boolean zG = ((c) objQ).g();
                    if (obj != null || !zG) {
                        if (thG == null) {
                            thG = G(obj);
                        }
                        ((c) objQ).a(thG);
                    }
                    Throwable thF = zG ? null : ((c) objQ).f();
                    if (thF != null) {
                        n0(((c) objQ).c(), thF);
                    }
                    return D0.f7674a;
                }
            }
            if (!(objQ instanceof InterfaceC0947p0)) {
                return D0.f7677d;
            }
            if (thG == null) {
                thG = G(obj);
            }
            InterfaceC0947p0 interfaceC0947p0 = (InterfaceC0947p0) objQ;
            if (!interfaceC0947p0.b()) {
                Object objE0 = E0(objQ, new A(thG, false, 2, null));
                if (objE0 == D0.f7674a) {
                    throw new IllegalStateException(("Cannot happen in " + objQ).toString());
                }
                if (objE0 != D0.f7676c) {
                    return objE0;
                }
            } else if (D0(interfaceC0947p0, thG)) {
                return D0.f7674a;
            }
        }
    }

    private final B0 k0(Function1 function1, boolean z10) {
        B0 c0954t0;
        if (z10) {
            c0954t0 = function1 instanceof AbstractC0960w0 ? (AbstractC0960w0) function1 : null;
            if (c0954t0 == null) {
                c0954t0 = new C0952s0(function1);
            }
        } else {
            c0954t0 = function1 instanceof B0 ? (B0) function1 : null;
            if (c0954t0 == null) {
                c0954t0 = new C0954t0(function1);
            }
        }
        c0954t0.w(this);
        return c0954t0;
    }

    private final C0953t m0(Yb.q qVar) {
        while (qVar.p()) {
            qVar = qVar.o();
        }
        while (true) {
            qVar = qVar.m();
            if (!qVar.p()) {
                if (qVar instanceof C0953t) {
                    return (C0953t) qVar;
                }
                if (qVar instanceof H0) {
                    return null;
                }
            }
        }
    }

    private final void n0(H0 h10, Throwable th) throws Throwable {
        p0(th);
        Object objL = h10.l();
        kotlin.jvm.internal.q.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        D d10 = null;
        for (Yb.q qVarM = (Yb.q) objL; !kotlin.jvm.internal.q.b(qVarM, h10); qVarM = qVarM.m()) {
            if (qVarM instanceof AbstractC0960w0) {
                B0 b10 = (B0) qVarM;
                try {
                    b10.u(th);
                } catch (Throwable th2) {
                    if (d10 != null) {
                        AbstractC2327e.a(d10, th2);
                    } else {
                        d10 = new D("Exception in completion handler " + b10 + " for " + this, th2);
                        p293vb.H h11 = p293vb.H.f36859a;
                    }
                }
            }
        }
        if (d10 != null) {
            S(d10);
        }
        B(th);
    }

    private final void o0(H0 h10, Throwable th) throws Throwable {
        Object objL = h10.l();
        kotlin.jvm.internal.q.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        D d10 = null;
        for (Yb.q qVarM = (Yb.q) objL; !kotlin.jvm.internal.q.b(qVarM, h10); qVarM = qVarM.m()) {
            if (qVarM instanceof B0) {
                B0 b10 = (B0) qVarM;
                try {
                    b10.u(th);
                } catch (Throwable th2) {
                    if (d10 != null) {
                        AbstractC2327e.a(d10, th2);
                    } else {
                        d10 = new D("Exception in completion handler " + b10 + " for " + this, th2);
                        p293vb.H h11 = p293vb.H.f36859a;
                    }
                }
            }
        }
        if (d10 != null) {
            S(d10);
        }
    }

    private final boolean r(Object obj, H0 h10, B0 b10) {
        int iT;
        d dVar = new d(b10, this, obj);
        do {
            iT = h10.o().t(b10, h10, dVar);
            if (iT == 1) {
                return true;
            }
        } while (iT != 2);
        return false;
    }

    private final void s(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                AbstractC2327e.a(th, th2);
            }
        }
    }

    private final void s0(C0923d0 c0923d0) {
        H0 h10 = new H0();
        Object c0945o0 = h10;
        if (!c0923d0.b()) {
            c0945o0 = new C0945o0(h10);
        }
        androidx.concurrent.futures.b.a(f7661a, this, c0923d0, c0945o0);
    }

    private final void t0(B0 b10) {
        b10.h(new H0());
        androidx.concurrent.futures.b.a(f7661a, this, b10, b10.m());
    }

    private final Object w(Ab.d dVar) {
        a aVar = new a(Bb.b.c(dVar), this);
        aVar.B();
        AbstractC0946p.a(aVar, M(new M0(aVar)));
        Object objY = aVar.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY;
    }

    private final int w0(Object obj) {
        if (obj instanceof C0923d0) {
            if (((C0923d0) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f7661a, this, obj, D0.f7680g)) {
                return -1;
            }
            r0();
            return 1;
        }
        if (!(obj instanceof C0945o0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f7661a, this, obj, ((C0945o0) obj).c())) {
            return -1;
        }
        r0();
        return 1;
    }

    private final String x0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC0947p0) {
                return ((InterfaceC0947p0) obj).b() ? "Active" : "New";
            }
            return obj instanceof A ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.g()) {
            return "Cancelling";
        }
        return cVar.h() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException z0(C0 c10, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c10.y0(th, str);
    }

    public final String A0() {
        return l0() + '{' + x0(Q()) + '}';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String C() {
        return "Job was cancelled";
    }

    public boolean D(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return y(th) && L();
    }

    public boolean L() {
        return true;
    }

    @Override // Tb.InterfaceC0956u0
    public final InterfaceC0917a0 M(Function1 function1) {
        return k(false, true, function1);
    }

    public boolean N() {
        return false;
    }

    @Override // Ab.g
    public Ab.g N0(Ab.g.c cVar) {
        return InterfaceC0956u0.a.e(this, cVar);
    }

    public final InterfaceC0951s P() {
        return (InterfaceC0951s) f7662b.get(this);
    }

    public final Object Q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7661a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof Yb.y)) {
                return obj;
            }
            ((Yb.y) obj).a(this);
        }
    }

    protected boolean R(Throwable th) {
        return false;
    }

    protected final void T(InterfaceC0956u0 interfaceC0956u0) {
        if (interfaceC0956u0 == null) {
            v0(J0.f7692a);
            return;
        }
        interfaceC0956u0.start();
        InterfaceC0951s interfaceC0951sW0 = interfaceC0956u0.W0(this);
        v0(interfaceC0951sW0);
        if (isCompleted()) {
            interfaceC0951sW0.dispose();
            v0(J0.f7692a);
        }
    }

    public final boolean U() {
        Object objQ = Q();
        if (objQ instanceof A) {
            return true;
        }
        return (objQ instanceof c) && ((c) objQ).g();
    }

    protected boolean W() {
        return false;
    }

    @Override // Tb.InterfaceC0956u0
    public final InterfaceC0951s W0(InterfaceC0955u interfaceC0955u) {
        InterfaceC0917a0 interfaceC0917a0D = InterfaceC0956u0.a.d(this, true, false, new C0953t(interfaceC0955u), 2, null);
        kotlin.jvm.internal.q.e(interfaceC0917a0D, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (InterfaceC0951s) interfaceC0917a0D;
    }

    @Override // Tb.InterfaceC0956u0
    public void a(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C0958v0(C(), null, this);
        }
        z(cancellationException);
    }

    @Override // Tb.InterfaceC0956u0
    public boolean b() {
        Object objQ = Q();
        return (objQ instanceof InterfaceC0947p0) && ((InterfaceC0947p0) objQ).b();
    }

    @Override // Ab.g.b, Ab.g
    public Ab.g.b d(Ab.g.c cVar) {
        return InterfaceC0956u0.a.c(this, cVar);
    }

    @Override // Tb.InterfaceC0956u0
    public final Object d0(Ab.d dVar) {
        if (Z()) {
            Object objC0 = c0(dVar);
            return objC0 == Bb.b.e() ? objC0 : p293vb.H.f36859a;
        }
        AbstractC0964y0.g(dVar.getContext());
        return p293vb.H.f36859a;
    }

    @Override // Tb.L0
    public CancellationException f0() {
        Throwable thF;
        Object objQ = Q();
        if (objQ instanceof c) {
            thF = ((c) objQ).f();
        } else if (objQ instanceof A) {
            thF = ((A) objQ).f7657a;
        } else {
            if (objQ instanceof InterfaceC0947p0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objQ).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C0958v0("Parent job is " + x0(objQ), thF, this);
    }

    public final boolean g0(Object obj) {
        Object objE0;
        do {
            objE0 = E0(Q(), obj);
            if (objE0 == D0.f7674a) {
                return false;
            }
            if (objE0 == D0.f7675b) {
                return true;
            }
        } while (objE0 == D0.f7676c);
        t(objE0);
        return true;
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 function2) {
        return InterfaceC0956u0.a.b(this, obj, function2);
    }

    @Override // Ab.g.b
    public final Ab.g.c getKey() {
        return InterfaceC0956u0.f7773N;
    }

    @Override // Tb.InterfaceC0956u0
    public InterfaceC0956u0 getParent() {
        InterfaceC0951s interfaceC0951sP = P();
        if (interfaceC0951sP != null) {
            return interfaceC0951sP.getParent();
        }
        return null;
    }

    public final Object h0(Object obj) {
        Object objE0;
        do {
            objE0 = E0(Q(), obj);
            if (objE0 == D0.f7674a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, J(obj));
            }
        } while (objE0 == D0.f7676c);
        return objE0;
    }

    @Override // Ab.g
    public Ab.g i0(Ab.g gVar) {
        return InterfaceC0956u0.a.f(this, gVar);
    }

    @Override // Tb.InterfaceC0955u
    public final void i1(L0 l10) throws Throwable {
        y(l10);
    }

    @Override // Tb.InterfaceC0956u0
    public final boolean isCompleted() {
        return !(Q() instanceof InterfaceC0947p0);
    }

    @Override // Tb.InterfaceC0956u0
    public final InterfaceC0917a0 k(boolean z10, boolean z11, Function1 function1) {
        B0 b0K0 = k0(function1, z10);
        while (true) {
            Object objQ = Q();
            if (objQ instanceof C0923d0) {
                C0923d0 c0923d0 = (C0923d0) objQ;
                if (!c0923d0.b()) {
                    s0(c0923d0);
                } else if (androidx.concurrent.futures.b.a(f7661a, this, objQ, b0K0)) {
                    break;
                }
            } else {
                Throwable thF = null;
                if (!(objQ instanceof InterfaceC0947p0)) {
                    if (z11) {
                        A a10 = objQ instanceof A ? (A) objQ : null;
                        function1.invoke(a10 != null ? a10.f7657a : null);
                    }
                    return J0.f7692a;
                }
                H0 h0C = ((InterfaceC0947p0) objQ).c();
                if (h0C == null) {
                    kotlin.jvm.internal.q.e(objQ, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    t0((B0) objQ);
                } else {
                    InterfaceC0917a0 interfaceC0917a0 = J0.f7692a;
                    if (z10 && (objQ instanceof c)) {
                        synchronized (objQ) {
                            try {
                                thF = ((c) objQ).f();
                                if (thF == null || ((function1 instanceof C0953t) && !((c) objQ).h())) {
                                    if (r(objQ, h0C, b0K0)) {
                                        if (thF == null) {
                                            return b0K0;
                                        }
                                        interfaceC0917a0 = b0K0;
                                    }
                                }
                                p293vb.H h10 = p293vb.H.f36859a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thF != null) {
                        if (z11) {
                            function1.invoke(thF);
                        }
                        return interfaceC0917a0;
                    }
                    if (r(objQ, h0C, b0K0)) {
                        break;
                    }
                }
            }
        }
        return b0K0;
    }

    public String l0() {
        return N.a(this);
    }

    @Override // Tb.InterfaceC0956u0
    public final CancellationException o() {
        Object objQ = Q();
        if (!(objQ instanceof c)) {
            if (objQ instanceof InterfaceC0947p0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objQ instanceof A) {
                return z0(this, ((A) objQ).f7657a, null, 1, null);
            }
            return new C0958v0(N.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objQ).f();
        if (thF != null) {
            CancellationException cancellationExceptionY0 = y0(thF, N.a(this) + " is cancelling");
            if (cancellationExceptionY0 != null) {
                return cancellationExceptionY0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // Tb.InterfaceC0956u0
    public final boolean start() {
        int iW0;
        do {
            iW0 = w0(Q());
            if (iW0 == 0) {
                return false;
            }
        } while (iW0 != 1);
        return true;
    }

    public String toString() {
        return A0() + '@' + N.b(this);
    }

    protected final Object u(Ab.d dVar) throws Throwable {
        Object objQ;
        do {
            objQ = Q();
            if (!(objQ instanceof InterfaceC0947p0)) {
                if (objQ instanceof A) {
                    throw ((A) objQ).f7657a;
                }
                return D0.h(objQ);
            }
        } while (w0(objQ) < 0);
        return w(dVar);
    }

    public final void u0(B0 b10) {
        Object objQ;
        do {
            objQ = Q();
            if (!(objQ instanceof B0)) {
                if (!(objQ instanceof InterfaceC0947p0) || ((InterfaceC0947p0) objQ).c() == null) {
                    return;
                }
                b10.q();
                return;
            }
            if (objQ != b10) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f7661a, this, objQ, D0.f7680g));
    }

    public final void v0(InterfaceC0951s interfaceC0951s) {
        f7662b.set(this, interfaceC0951s);
    }

    public final boolean x(Throwable th) {
        return y(th);
    }

    public final boolean y(Object obj) throws Throwable {
        Object objE0 = D0.f7674a;
        if (N() && (objE0 = A(obj)) == D0.f7675b) {
            return true;
        }
        if (objE0 == D0.f7674a) {
            objE0 = e0(obj);
        }
        if (objE0 == D0.f7674a || objE0 == D0.f7675b) {
            return true;
        }
        if (objE0 == D0.f7677d) {
            return false;
        }
        t(objE0);
        return true;
    }

    protected final CancellationException y0(Throwable th, String str) {
        CancellationException c0958v0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c0958v0 == null) {
            if (str == null) {
                str = C();
            }
            c0958v0 = new C0958v0(str, th, this);
        }
        return c0958v0;
    }

    public void z(Throwable th) throws Throwable {
        y(th);
    }

    protected void r0() {
    }

    public void S(Throwable th) throws Throwable {
        throw th;
    }

    protected void p0(Throwable th) {
    }

    protected void q0(Object obj) {
    }

    protected void t(Object obj) {
    }
}
