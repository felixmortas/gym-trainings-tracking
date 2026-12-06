package Vb;

import Tb.AbstractC0946p;
import Tb.C0942n;
import Tb.InterfaceC0940m;
import Tb.e1;
import Yb.AbstractC1037d;
import Yb.AbstractC1038e;
import Yb.AbstractC1045l;
import Yb.C;
import Yb.D;
import Yb.E;
import Yb.O;
import Yb.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.AbstractC2327e;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f8810d = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f8811e = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f8812f = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f8813g = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f8814h = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f8815i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f8816j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f8817k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f8818l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8820b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Jb.n f8821c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    private final class a implements f, e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f8822a = c.f8843p;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C0942n f8823b;

        public a() {
        }

        private final Object f(j jVar, int i10, long j10, Ab.d dVar) throws Throwable {
            Boolean boolA;
            j jVarF;
            b bVar = b.this;
            C0942n c0942nB = AbstractC0946p.b(Bb.b.c(dVar));
            try {
                this.f8823b = c0942nB;
                try {
                    Object objZ0 = bVar.z0(jVar, i10, j10, this);
                    if (objZ0 != c.f8840m) {
                        Function1 function1A = null;
                        if (objZ0 == c.f8842o) {
                            if (j10 < bVar.M()) {
                                jVar.b();
                            }
                            j jVar2 = (j) b.f8815i.get(bVar);
                            while (true) {
                                if (bVar.T()) {
                                    h();
                                    break;
                                }
                                long andIncrement = b.f8811e.getAndIncrement(bVar);
                                int i11 = c.f8829b;
                                long j11 = andIncrement / ((long) i11);
                                int i12 = (int) (andIncrement % ((long) i11));
                                if (jVar2.f9892c != j11) {
                                    jVarF = bVar.F(j11, jVar2);
                                    if (jVarF == null) {
                                    }
                                } else {
                                    jVarF = jVar2;
                                }
                                Object objZ1 = bVar.z0(jVarF, i12, andIncrement, this);
                                if (objZ1 == c.f8840m) {
                                    bVar.k0(this, jVarF, i12);
                                    break;
                                }
                                if (objZ1 == c.f8842o) {
                                    if (andIncrement < bVar.M()) {
                                        jVarF.b();
                                    }
                                    jVar2 = jVarF;
                                } else {
                                    if (objZ1 == c.f8841n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    jVarF.b();
                                    this.f8822a = objZ1;
                                    this.f8823b = null;
                                    boolA = kotlin.coroutines.jvm.internal.b.a(true);
                                    Function1 function1 = bVar.f8820b;
                                    if (function1 != null) {
                                        function1A = x.a(function1, objZ1, c0942nB.getContext());
                                    }
                                }
                            }
                        } else {
                            jVar.b();
                            this.f8822a = objZ0;
                            this.f8823b = null;
                            boolA = kotlin.coroutines.jvm.internal.b.a(true);
                            Function1 function2 = bVar.f8820b;
                            if (function2 != null) {
                                function1A = x.a(function2, objZ0, c0942nB.getContext());
                            }
                        }
                        c0942nB.i(boolA, function1A);
                        break;
                    }
                    bVar.k0(this, jVar, i10);
                    Object objY = c0942nB.y();
                    if (objY == Bb.b.e()) {
                        kotlin.coroutines.jvm.internal.h.c(dVar);
                    }
                    return objY;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c0942nB.K();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean g() throws Throwable {
            this.f8822a = c.z();
            Throwable thI = b.this.I();
            if (thI == null) {
                return false;
            }
            throw E.a(thI);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            C0942n c0942n = this.f8823b;
            kotlin.jvm.internal.q.d(c0942n);
            this.f8823b = null;
            this.f8822a = c.z();
            Throwable thI = b.this.I();
            if (thI == null) {
                vb.r.a aVar = p293vb.r.f36884b;
                c0942n.resumeWith(p293vb.r.b(Boolean.FALSE));
            } else {
                vb.r.a aVar2 = p293vb.r.f36884b;
                c0942n.resumeWith(p293vb.r.b(p293vb.s.a(thI)));
            }
        }

        @Override // Vb.f
        public Object a(Ab.d dVar) {
            b bVar = b.this;
            j jVar = (j) b.f8815i.get(bVar);
            while (!bVar.T()) {
                long andIncrement = b.f8811e.getAndIncrement(bVar);
                int i10 = c.f8829b;
                long j10 = andIncrement / ((long) i10);
                int i11 = (int) (andIncrement % ((long) i10));
                if (jVar.f9892c != j10) {
                    j jVarF = bVar.F(j10, jVar);
                    if (jVarF == null) {
                        continue;
                    } else {
                        jVar = jVarF;
                    }
                }
                Object objZ0 = bVar.z0(jVar, i11, andIncrement, null);
                if (objZ0 == c.f8840m) {
                    throw new IllegalStateException("unreachable");
                }
                if (objZ0 != c.f8842o) {
                    if (objZ0 == c.f8841n) {
                        return f(jVar, i11, andIncrement, dVar);
                    }
                    jVar.b();
                    this.f8822a = objZ0;
                    return kotlin.coroutines.jvm.internal.b.a(true);
                }
                if (andIncrement < bVar.M()) {
                    jVar.b();
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(g());
        }

        @Override // Tb.e1
        public void c(C c10, int i10) {
            C0942n c0942n = this.f8823b;
            if (c0942n != null) {
                c0942n.c(c10, i10);
            }
        }

        public final boolean i(Object obj) {
            C0942n c0942n = this.f8823b;
            kotlin.jvm.internal.q.d(c0942n);
            this.f8823b = null;
            this.f8822a = obj;
            Boolean bool = Boolean.TRUE;
            Function1 function1 = b.this.f8820b;
            return c.B(c0942n, bool, function1 != null ? x.a(function1, obj, c0942n.getContext()) : null);
        }

        public final void j() {
            C0942n c0942n = this.f8823b;
            kotlin.jvm.internal.q.d(c0942n);
            this.f8823b = null;
            this.f8822a = c.z();
            Throwable thI = b.this.I();
            if (thI == null) {
                vb.r.a aVar = p293vb.r.f36884b;
                c0942n.resumeWith(p293vb.r.b(Boolean.FALSE));
            } else {
                vb.r.a aVar2 = p293vb.r.f36884b;
                c0942n.resumeWith(p293vb.r.b(p293vb.s.a(thI)));
            }
        }

        @Override // Vb.f
        public Object next() throws Throwable {
            Object obj = this.f8822a;
            if (obj == c.f8843p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f8822a = c.f8843p;
            if (obj != c.z()) {
                return obj;
            }
            throw E.a(b.this.J());
        }
    }

    /* JADX INFO: renamed from: Vb.b$b, reason: collision with other inner class name */
    static final class C0178b extends kotlin.jvm.internal.r implements Jb.n {

        /* JADX INFO: renamed from: Vb.b$b$a */
        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f8826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f8827b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, b bVar, p027bc.a aVar) {
                super(1);
                this.f8826a = obj;
                this.f8827b = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return H.f36859a;
            }

            public final void invoke(Throwable th) {
                if (this.f8826a == c.z()) {
                    return;
                }
                Function1 function1 = this.f8827b.f8820b;
                throw null;
            }
        }

        C0178b() {
            super(3);
        }

        public final Function1 a(p027bc.a aVar, Object obj, Object obj2) {
            return new a(obj2, b.this, aVar);
        }

        @Override // Jb.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            android.support.v4.media.session.b.a(obj);
            return a(null, obj2, obj3);
        }
    }

    public b(int i10, Function1 function1) {
        this.f8819a = i10;
        this.f8820b = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd = c.A(i10);
        this.completedExpandBuffersAndPauseFlag = H();
        j jVar = new j(0L, null, this, 3);
        this.sendSegment = jVar;
        this.receiveSegment = jVar;
        if (Y()) {
            jVar = c.f8828a;
            kotlin.jvm.internal.q.e(jVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = jVar;
        this.f8821c = function1 != null ? new C0178b() : null;
        this._closeCause = c.f8846s;
    }

    private final j A(long j10) {
        j jVarX = x();
        if (X()) {
            long jZ = Z(jVarX);
            if (jZ != -1) {
                C(jZ);
            }
        }
        w(jVarX, j10);
        return jVarX;
    }

    private final Object A0(j jVar, int i10, long j10, Object obj) {
        while (true) {
            Object objW = jVar.w(i10);
            if (objW == null || objW == c.f8832e) {
                if (j10 < (f8810d.get(this) & 1152921504606846975L)) {
                    if (jVar.r(i10, objW, c.f8835h)) {
                        D();
                        return c.f8842o;
                    }
                } else {
                    if (obj == null) {
                        return c.f8841n;
                    }
                    if (jVar.r(i10, objW, obj)) {
                        D();
                        return c.f8840m;
                    }
                }
            } else {
                if (objW != c.f8831d) {
                    if (objW != c.f8837j && objW != c.f8835h) {
                        if (objW == c.z()) {
                            D();
                            return c.f8842o;
                        }
                        if (objW != c.f8834g && jVar.r(i10, objW, c.f8833f)) {
                            boolean z10 = objW instanceof u;
                            if (z10) {
                                objW = ((u) objW).f8859a;
                            }
                            if (w0(objW, jVar, i10)) {
                                jVar.A(i10, c.f8836i);
                                D();
                                return jVar.y(i10);
                            }
                            jVar.A(i10, c.f8837j);
                            jVar.x(i10, false);
                            if (z10) {
                                D();
                            }
                            return c.f8842o;
                        }
                    }
                    return c.f8842o;
                }
                if (jVar.r(i10, objW, c.f8836i)) {
                    D();
                    return jVar.y(i10);
                }
            }
        }
    }

    private final void B() {
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B0(j jVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        jVar.B(i10, obj);
        if (z10) {
            return C0(jVar, i10, obj, j10, obj2, z10);
        }
        Object objW = jVar.w(i10);
        if (objW == null) {
            if (u(j10)) {
                if (jVar.r(i10, null, c.f8831d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (jVar.r(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objW instanceof e1) {
            jVar.s(i10);
            if (v0(objW, obj)) {
                jVar.A(i10, c.f8836i);
                i0();
                return 0;
            }
            if (jVar.t(i10, c.f8838k) == c.f8838k) {
                return 5;
            }
            jVar.x(i10, true);
            return 5;
        }
        return C0(jVar, i10, obj, j10, obj2, z10);
    }

    private final int C0(j jVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objW = jVar.w(i10);
            if (objW == null) {
                if (!u(j10) || z10) {
                    if (z10) {
                        if (jVar.r(i10, null, c.f8837j)) {
                            jVar.x(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jVar.r(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (jVar.r(i10, null, c.f8831d)) {
                    return 1;
                }
            } else {
                if (objW != c.f8832e) {
                    if (objW == c.f8838k) {
                        jVar.s(i10);
                        return 5;
                    }
                    if (objW == c.f8835h) {
                        jVar.s(i10);
                        return 5;
                    }
                    if (objW == c.z()) {
                        jVar.s(i10);
                        B();
                        return 4;
                    }
                    jVar.s(i10);
                    if (objW instanceof u) {
                        objW = ((u) objW).f8859a;
                    }
                    if (v0(objW, obj)) {
                        jVar.A(i10, c.f8836i);
                        i0();
                        return 0;
                    }
                    if (jVar.t(i10, c.f8838k) != c.f8838k) {
                        jVar.x(i10, true);
                    }
                    return 5;
                }
                if (jVar.r(i10, objW, c.f8831d)) {
                    return 1;
                }
            }
        }
    }

    private final void D() {
        if (Y()) {
            return;
        }
        j jVar = (j) f8816j.get(this);
        while (true) {
            long andIncrement = f8812f.getAndIncrement(this);
            int i10 = c.f8829b;
            long j10 = andIncrement / ((long) i10);
            if (M() <= andIncrement) {
                if (jVar.f9892c < j10 && jVar.e() != null) {
                    d0(j10, jVar);
                }
                P(this, 0L, 1, null);
                return;
            }
            if (jVar.f9892c != j10) {
                j jVarE = E(j10, jVar, andIncrement);
                if (jVarE == null) {
                    continue;
                } else {
                    jVar = jVarE;
                }
            }
            if (x0(jVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                P(this, 0L, 1, null);
                return;
            }
            P(this, 0L, 1, null);
        }
    }

    private final void D0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8811e;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f8811e.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    private final j E(long j10, j jVar, long j11) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8816j;
        Function2 function2 = (Function2) c.y();
        loop0: while (true) {
            objC = AbstractC1037d.c(jVar, j10, function2);
            if (!D.c(objC)) {
                C cB = D.b(objC);
                while (true) {
                    C c10 = (C) atomicReferenceFieldUpdater.get(this);
                    if (c10.f9892c >= cB.f9892c) {
                        break loop0;
                    }
                    if (!cB.q()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, cB)) {
                        if (!c10.m()) {
                            break loop0;
                        }
                        c10.k();
                        break loop0;
                    }
                    if (cB.m()) {
                        cB.k();
                    }
                }
            } else {
                break;
            }
        }
        if (D.c(objC)) {
            B();
            d0(j10, jVar);
            P(this, 0L, 1, null);
            return null;
        }
        j jVar2 = (j) D.b(objC);
        long j12 = jVar2.f9892c;
        if (j12 <= j10) {
            return jVar2;
        }
        int i10 = c.f8829b;
        if (f8812f.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            O((jVar2.f9892c * ((long) i10)) - j11);
        } else {
            P(this, 0L, 1, null);
        }
        return null;
    }

    private final void E0(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8810d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f8810d.compareAndSet(this, j11, c.w(j12, (int) (j11 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j F(long j10, j jVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8815i;
        Function2 function2 = (Function2) c.y();
        loop0: while (true) {
            objC = AbstractC1037d.c(jVar, j10, function2);
            if (!D.c(objC)) {
                C cB = D.b(objC);
                while (true) {
                    C c10 = (C) atomicReferenceFieldUpdater.get(this);
                    if (c10.f9892c >= cB.f9892c) {
                        break loop0;
                    }
                    if (!cB.q()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, cB)) {
                        if (!c10.m()) {
                            break loop0;
                        }
                        c10.k();
                        break loop0;
                    }
                    if (cB.m()) {
                        cB.k();
                    }
                }
            } else {
                break;
            }
        }
        if (D.c(objC)) {
            B();
            if (jVar.f9892c * ((long) c.f8829b) < M()) {
                jVar.b();
            }
            return null;
        }
        j jVar2 = (j) D.b(objC);
        if (!Y() && j10 <= H() / ((long) c.f8829b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8816j;
            while (true) {
                C c11 = (C) atomicReferenceFieldUpdater2.get(this);
                if (c11.f9892c >= jVar2.f9892c || !jVar2.q()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, c11, jVar2)) {
                    if (!c11.m()) {
                        break;
                    }
                    c11.k();
                    break;
                }
                if (jVar2.m()) {
                    jVar2.k();
                }
            }
        }
        long j11 = jVar2.f9892c;
        if (j11 <= j10) {
            return jVar2;
        }
        int i10 = c.f8829b;
        D0(j11 * ((long) i10));
        if (jVar2.f9892c * ((long) i10) < M()) {
            jVar2.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j G(long j10, j jVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8814h;
        Function2 function2 = (Function2) c.y();
        loop0: while (true) {
            objC = AbstractC1037d.c(jVar, j10, function2);
            if (!D.c(objC)) {
                C cB = D.b(objC);
                while (true) {
                    C c10 = (C) atomicReferenceFieldUpdater.get(this);
                    if (c10.f9892c >= cB.f9892c) {
                        break loop0;
                    }
                    if (!cB.q()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, cB)) {
                        if (!c10.m()) {
                            break loop0;
                        }
                        c10.k();
                        break loop0;
                    }
                    if (cB.m()) {
                        cB.k();
                    }
                }
            } else {
                break;
            }
        }
        if (D.c(objC)) {
            B();
            if (jVar.f9892c * ((long) c.f8829b) < K()) {
                jVar.b();
            }
            return null;
        }
        j jVar2 = (j) D.b(objC);
        long j11 = jVar2.f9892c;
        if (j11 <= j10) {
            return jVar2;
        }
        int i10 = c.f8829b;
        E0(j11 * ((long) i10));
        if (jVar2.f9892c * ((long) i10) < K()) {
            jVar2.b();
        }
        return null;
    }

    private final long H() {
        return f8812f.get(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable J() {
        Throwable thI = I();
        return thI == null ? new m("Channel was closed") : thI;
    }

    private final void O(long j10) {
        if ((f8813g.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f8813g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void P(b bVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bVar.O(j10);
    }

    private final void Q() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8818l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? c.f8844q : c.f8845r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(I());
    }

    private final boolean R(j jVar, int i10, long j10) {
        Object objW;
        do {
            objW = jVar.w(i10);
            if (objW != null && objW != c.f8832e) {
                if (objW == c.f8831d) {
                    return true;
                }
                if (objW == c.f8837j || objW == c.z() || objW == c.f8836i || objW == c.f8835h) {
                    return false;
                }
                if (objW == c.f8834g) {
                    return true;
                }
                return objW != c.f8833f && j10 == K();
            }
        } while (!jVar.r(i10, objW, c.f8835h));
        D();
        return false;
    }

    private final boolean S(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            A(j10 & 1152921504606846975L);
            return (z10 && N()) ? false : true;
        }
        if (i10 == 3) {
            z(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    private final boolean U(long j10) {
        return S(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean W(long j10) {
        return S(j10, false);
    }

    private final boolean Y() {
        long jH = H();
        return jH == 0 || jH == Long.MAX_VALUE;
    }

    private final long Z(j jVar) {
        do {
            int i10 = c.f8829b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (jVar.f9892c * ((long) c.f8829b)) + ((long) i10);
                    if (j10 >= K()) {
                        while (true) {
                            Object objW = jVar.w(i10);
                            if (objW != null && objW != c.f8832e) {
                                if (objW != c.f8831d) {
                                    break;
                                }
                                return j10;
                            }
                            if (jVar.r(i10, objW, c.z())) {
                                jVar.p();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            jVar = (j) jVar.g();
        } while (jVar != null);
        return -1L;
    }

    private final void a0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8810d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 1)));
    }

    private final void b0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8810d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 3)));
    }

    private final void c0() {
        long j10;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8810d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = c.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = c.w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jW));
    }

    private final void d0(long j10, j jVar) {
        j jVar2;
        j jVar3;
        while (jVar.f9892c < j10 && (jVar3 = (j) jVar.e()) != null) {
            jVar = jVar3;
        }
        while (true) {
            if (!jVar.h() || (jVar2 = (j) jVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8816j;
                while (true) {
                    C c10 = (C) atomicReferenceFieldUpdater.get(this);
                    if (c10.f9892c >= jVar.f9892c) {
                        return;
                    }
                    if (!jVar.q()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, jVar)) {
                        if (c10.m()) {
                            c10.k();
                            return;
                        }
                        return;
                    } else if (jVar.m()) {
                        jVar.k();
                    }
                }
            } else {
                jVar = jVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(InterfaceC0940m interfaceC0940m) {
        vb.r.a aVar = p293vb.r.f36884b;
        interfaceC0940m.resumeWith(p293vb.r.b(p293vb.s.a(J())));
    }

    private final Object g0(Object obj, Ab.d dVar) {
        O oD;
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        Function1 function1 = this.f8820b;
        if (function1 == null || (oD = x.d(function1, obj, null, 2, null)) == null) {
            Throwable thL = L();
            vb.r.a aVar = p293vb.r.f36884b;
            c0942n.resumeWith(p293vb.r.b(p293vb.s.a(thL)));
        } else {
            AbstractC2327e.a(oD, L());
            vb.r.a aVar2 = p293vb.r.f36884b;
            c0942n.resumeWith(p293vb.r.b(p293vb.s.a(oD)));
        }
        Object objY = c0942n.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY == Bb.b.e() ? objY : H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(Object obj, InterfaceC0940m interfaceC0940m) {
        Function1 function1 = this.f8820b;
        if (function1 != null) {
            x.b(function1, obj, interfaceC0940m.getContext());
        }
        Throwable thL = L();
        vb.r.a aVar = p293vb.r.f36884b;
        interfaceC0940m.resumeWith(p293vb.r.b(p293vb.s.a(thL)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(e1 e1Var, j jVar, int i10) {
        j0();
        e1Var.c(jVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(e1 e1Var, j jVar, int i10) {
        e1Var.c(jVar, i10 + c.f8829b);
    }

    static /* synthetic */ Object m0(b bVar, Ab.d dVar) throws Throwable {
        j jVar;
        j jVar2 = (j) f8815i.get(bVar);
        while (!bVar.T()) {
            long andIncrement = f8811e.getAndIncrement(bVar);
            int i10 = c.f8829b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (jVar2.f9892c != j10) {
                j jVarF = bVar.F(j10, jVar2);
                if (jVarF == null) {
                    continue;
                } else {
                    jVar = jVarF;
                }
            } else {
                jVar = jVar2;
            }
            b bVar2 = bVar;
            Object objZ0 = bVar2.z0(jVar, i11, andIncrement, null);
            if (objZ0 == c.f8840m) {
                throw new IllegalStateException("unexpected");
            }
            if (objZ0 != c.f8842o) {
                if (objZ0 == c.f8841n) {
                    return bVar2.n0(jVar, i11, andIncrement, dVar);
                }
                jVar.b();
                return objZ0;
            }
            if (andIncrement < bVar2.M()) {
                jVar.b();
            }
            bVar = bVar2;
            jVar2 = jVar;
        }
        throw E.a(bVar.J());
    }

    private final Object n0(j jVar, int i10, long j10, Ab.d dVar) {
        j jVar2;
        C0942n c0942nB = AbstractC0946p.b(Bb.b.c(dVar));
        try {
            Object objZ0 = z0(jVar, i10, j10, c0942nB);
            if (objZ0 != c.f8840m) {
                Function1 function1A = null;
                function1A = null;
                if (objZ0 == c.f8842o) {
                    if (j10 < M()) {
                        jVar.b();
                    }
                    j jVar3 = (j) f8815i.get(this);
                    while (true) {
                        if (T()) {
                            f0(c0942nB);
                            break;
                        }
                        long andIncrement = f8811e.getAndIncrement(this);
                        int i11 = c.f8829b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (jVar3.f9892c != j11) {
                            j jVarF = F(j11, jVar3);
                            if (jVarF != null) {
                                jVar2 = jVarF;
                            }
                        } else {
                            jVar2 = jVar3;
                        }
                        objZ0 = z0(jVar2, i12, andIncrement, c0942nB);
                        j jVar4 = jVar2;
                        if (objZ0 == c.f8840m) {
                            C0942n c0942n = c0942nB != null ? c0942nB : null;
                            if (c0942n == null) {
                                break;
                            }
                            k0(c0942n, jVar4, i12);
                            break;
                        }
                        if (objZ0 == c.f8842o) {
                            if (andIncrement < M()) {
                                jVar4.b();
                            }
                            jVar3 = jVar4;
                        } else {
                            if (objZ0 == c.f8841n) {
                                throw new IllegalStateException("unexpected");
                            }
                            jVar4.b();
                            Function1 function1 = this.f8820b;
                            if (function1 != null) {
                                function1A = x.a(function1, objZ0, c0942nB.getContext());
                            }
                        }
                    }
                } else {
                    jVar.b();
                    Function1 function2 = this.f8820b;
                    if (function2 != null) {
                        function1A = x.a(function2, objZ0, c0942nB.getContext());
                    }
                }
                c0942nB.i(objZ0, function1A);
                break;
            }
            k0(c0942nB, jVar, i10);
            Object objY = c0942nB.y();
            if (objY == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objY;
        } catch (Throwable th) {
            c0942nB.K();
            throw th;
        }
    }

    private final void o0(j jVar) {
        Function1 function1 = this.f8820b;
        O oC = null;
        Object objB = AbstractC1045l.b(null, 1, null);
        loop0: do {
            for (int i10 = c.f8829b - 1; -1 < i10; i10--) {
                long j10 = (jVar.f9892c * ((long) c.f8829b)) + ((long) i10);
                while (true) {
                    Object objW = jVar.w(i10);
                    if (objW == c.f8836i) {
                        break loop0;
                    }
                    if (objW != c.f8831d) {
                        if (objW != c.f8832e && objW != null) {
                            if (!(objW instanceof e1) && !(objW instanceof u)) {
                                if (objW != c.f8834g && objW != c.f8833f) {
                                    if (objW != c.f8834g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < K()) {
                                    break loop0;
                                }
                                e1 e1Var = objW instanceof u ? ((u) objW).f8859a : (e1) objW;
                                if (jVar.r(i10, objW, c.z())) {
                                    if (function1 != null) {
                                        oC = x.c(function1, jVar.v(i10), oC);
                                    }
                                    objB = AbstractC1045l.c(objB, e1Var);
                                    jVar.s(i10);
                                    jVar.p();
                                    break;
                                }
                            }
                        } else {
                            if (jVar.r(i10, objW, c.z())) {
                                jVar.p();
                                break;
                            }
                        }
                    } else {
                        if (j10 < K()) {
                            break loop0;
                        }
                        if (jVar.r(i10, objW, c.z())) {
                            if (function1 != null) {
                                oC = x.c(function1, jVar.v(i10), oC);
                            }
                            jVar.s(i10);
                            jVar.p();
                            break;
                        }
                    }
                }
            }
            jVar = (j) jVar.g();
        } while (jVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                kotlin.jvm.internal.q.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    q0((e1) arrayList.get(size));
                }
            } else {
                q0((e1) objB);
            }
        }
        if (oC != null) {
            throw oC;
        }
    }

    private final void p0(e1 e1Var) {
        r0(e1Var, true);
    }

    private final void q0(e1 e1Var) {
        r0(e1Var, false);
    }

    private final void r0(e1 e1Var, boolean z10) {
        if (e1Var instanceof InterfaceC0940m) {
            Ab.d dVar = (Ab.d) e1Var;
            vb.r.a aVar = p293vb.r.f36884b;
            dVar.resumeWith(p293vb.r.b(p293vb.s.a(z10 ? J() : L())));
        } else {
            if (e1Var instanceof a) {
                ((a) e1Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + e1Var).toString());
        }
    }

    static /* synthetic */ Object s0(b bVar, Object obj, Ab.d dVar) {
        j jVar;
        j jVar2 = (j) f8814h.get(bVar);
        while (true) {
            long andIncrement = f8810d.getAndIncrement(bVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW = bVar.W(andIncrement);
            int i10 = c.f8829b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar2.f9892c != j11) {
                j jVarG = bVar.G(j11, jVar2);
                if (jVarG != null) {
                    jVar = jVarG;
                } else if (zW) {
                    Object objG0 = bVar.g0(obj, dVar);
                    if (objG0 != Bb.b.e()) {
                        break;
                    }
                    return objG0;
                }
            } else {
                jVar = jVar2;
            }
            b bVar2 = bVar;
            Object obj2 = obj;
            int iB0 = bVar2.B0(jVar, i11, obj2, j10, null, zW);
            if (iB0 == 0) {
                jVar.b();
                break;
            }
            if (iB0 != 1) {
                if (iB0 == 2) {
                    if (!zW) {
                        break;
                    }
                    jVar.p();
                    Object objG1 = bVar2.g0(obj2, dVar);
                    if (objG1 != Bb.b.e()) {
                        break;
                    }
                    return objG1;
                }
                if (iB0 == 3) {
                    Object objT0 = bVar2.t0(jVar, i11, obj2, j10, dVar);
                    if (objT0 != Bb.b.e()) {
                        break;
                    }
                    return objT0;
                }
                if (iB0 == 4) {
                    if (j10 < bVar2.K()) {
                        jVar.b();
                    }
                    Object objG2 = bVar2.g0(obj2, dVar);
                    if (objG2 != Bb.b.e()) {
                        break;
                    }
                    return objG2;
                }
                if (iB0 == 5) {
                    jVar.b();
                }
                bVar = bVar2;
                jVar2 = jVar;
                obj = obj2;
            } else {
                break;
            }
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    private final Object t0(j jVar, int i10, Object obj, long j10, Ab.d dVar) {
        Object objB;
        Object objY;
        j jVarG;
        C0942n c0942nB = AbstractC0946p.b(Bb.b.c(dVar));
        try {
            int iB0 = B0(jVar, i10, obj, j10, c0942nB, false);
            if (iB0 == 0) {
                jVar.b();
                vb.r.a aVar = p293vb.r.f36884b;
                objB = p293vb.r.b(H.f36859a);
            } else {
                if (iB0 != 1) {
                    if (iB0 != 2) {
                        if (iB0 != 4) {
                            String str = "unexpected";
                            if (iB0 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            jVar.b();
                            j jVar2 = (j) f8814h.get(this);
                            while (true) {
                                long andIncrement = f8810d.getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zW = W(andIncrement);
                                int i11 = c.f8829b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (jVar2.f9892c != j12) {
                                    jVarG = G(j12, jVar2);
                                    if (jVarG == null) {
                                        if (zW) {
                                        }
                                    }
                                } else {
                                    jVarG = jVar2;
                                }
                                int iB1 = B0(jVarG, i12, obj, j11, c0942nB, zW);
                                if (iB1 == 0) {
                                    jVarG.b();
                                    vb.r.a aVar2 = p293vb.r.f36884b;
                                    objB = p293vb.r.b(H.f36859a);
                                } else if (iB1 == 1) {
                                    vb.r.a aVar3 = p293vb.r.f36884b;
                                    objB = p293vb.r.b(H.f36859a);
                                } else if (iB1 == 2) {
                                    if (!zW) {
                                        C0942n c0942n = c0942nB != null ? c0942nB : null;
                                        if (c0942n == null) {
                                            break;
                                        }
                                        l0(c0942n, jVarG, i12);
                                        break;
                                    }
                                    jVarG.p();
                                } else {
                                    if (iB1 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iB1 != 4) {
                                        if (iB1 == 5) {
                                            jVarG.b();
                                        }
                                        jVar2 = jVarG;
                                    } else if (j11 < K()) {
                                        jVarG.b();
                                    }
                                }
                            }
                        } else if (j10 < K()) {
                            jVar.b();
                        }
                        h0(obj, c0942nB);
                        break;
                    } else {
                        l0(c0942nB, jVar, i10);
                    }
                    objY = c0942nB.y();
                    if (objY == Bb.b.e()) {
                        kotlin.coroutines.jvm.internal.h.c(dVar);
                    }
                    if (objY == Bb.b.e()) {
                        return objY;
                    }
                    return H.f36859a;
                }
                vb.r.a aVar4 = p293vb.r.f36884b;
                objB = p293vb.r.b(H.f36859a);
            }
            c0942nB.resumeWith(objB);
            objY = c0942nB.y();
            if (objY == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            if (objY == Bb.b.e()) {
                return objY;
            }
            return H.f36859a;
        } catch (Throwable th) {
            c0942nB.K();
            throw th;
        }
    }

    private final boolean u(long j10) {
        return j10 < H() || j10 < K() + ((long) this.f8819a);
    }

    private final boolean u0(long j10) {
        if (W(j10)) {
            return false;
        }
        return !u(j10 & 1152921504606846975L);
    }

    private final boolean v0(Object obj, Object obj2) {
        if (obj instanceof a) {
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof InterfaceC0940m) {
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0940m interfaceC0940m = (InterfaceC0940m) obj;
            Function1 function1 = this.f8820b;
            return c.B(interfaceC0940m, obj2, function1 != null ? x.a(function1, obj2, interfaceC0940m.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final void w(j jVar, long j10) {
        Object objB = AbstractC1045l.b(null, 1, null);
        loop0: while (jVar != null) {
            for (int i10 = c.f8829b - 1; -1 < i10; i10--) {
                if ((jVar.f9892c * ((long) c.f8829b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objW = jVar.w(i10);
                    if (objW != null && objW != c.f8832e) {
                        if (!(objW instanceof u)) {
                            if (!(objW instanceof e1)) {
                                break;
                            }
                            if (jVar.r(i10, objW, c.z())) {
                                objB = AbstractC1045l.c(objB, objW);
                                jVar.x(i10, true);
                                break;
                            }
                        } else {
                            if (jVar.r(i10, objW, c.z())) {
                                objB = AbstractC1045l.c(objB, ((u) objW).f8859a);
                                jVar.x(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (jVar.r(i10, objW, c.z())) {
                            jVar.p();
                            break;
                        }
                    }
                }
            }
            jVar = (j) jVar.g();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                p0((e1) objB);
                return;
            }
            kotlin.jvm.internal.q.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                p0((e1) arrayList.get(size));
            }
        }
    }

    private final boolean w0(Object obj, j jVar, int i10) {
        if (obj instanceof InterfaceC0940m) {
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return c.C((InterfaceC0940m) obj, H.f36859a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final j x() {
        Object obj = f8816j.get(this);
        j jVar = (j) f8814h.get(this);
        if (jVar.f9892c > ((j) obj).f9892c) {
            obj = jVar;
        }
        j jVar2 = (j) f8815i.get(this);
        if (jVar2.f9892c > ((j) obj).f9892c) {
            obj = jVar2;
        }
        return (j) AbstractC1037d.b((AbstractC1038e) obj);
    }

    private final boolean x0(j jVar, int i10, long j10) {
        Object objW = jVar.w(i10);
        if (!(objW instanceof e1) || j10 < f8811e.get(this) || !jVar.r(i10, objW, c.f8834g)) {
            return y0(jVar, i10, j10);
        }
        if (w0(objW, jVar, i10)) {
            jVar.A(i10, c.f8831d);
            return true;
        }
        jVar.A(i10, c.f8837j);
        jVar.x(i10, false);
        return false;
    }

    private final boolean y0(j jVar, int i10, long j10) {
        while (true) {
            Object objW = jVar.w(i10);
            if (objW instanceof e1) {
                if (j10 < f8811e.get(this)) {
                    if (jVar.r(i10, objW, new u((e1) objW))) {
                        return true;
                    }
                } else if (jVar.r(i10, objW, c.f8834g)) {
                    if (w0(objW, jVar, i10)) {
                        jVar.A(i10, c.f8831d);
                        return true;
                    }
                    jVar.A(i10, c.f8837j);
                    jVar.x(i10, false);
                    return false;
                }
            } else {
                if (objW == c.f8837j) {
                    return false;
                }
                if (objW == null) {
                    if (jVar.r(i10, objW, c.f8832e)) {
                        return true;
                    }
                } else {
                    if (objW == c.f8831d || objW == c.f8835h || objW == c.f8836i || objW == c.f8838k || objW == c.z()) {
                        return true;
                    }
                    if (objW != c.f8833f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objW).toString());
                    }
                }
            }
        }
    }

    private final void z(long j10) {
        o0(A(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z0(j jVar, int i10, long j10, Object obj) {
        Object objW = jVar.w(i10);
        if (objW == null) {
            if (j10 >= (f8810d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return c.f8841n;
                }
                if (jVar.r(i10, objW, obj)) {
                    D();
                    return c.f8840m;
                }
            }
        } else if (objW == c.f8831d && jVar.r(i10, objW, c.f8836i)) {
            D();
            return jVar.y(i10);
        }
        return A0(jVar, i10, j10, obj);
    }

    protected final void C(long j10) {
        O oD;
        j jVar = (j) f8815i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f8811e;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f8819a) + j11, H())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, 1 + j11)) {
                int i10 = c.f8829b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (jVar.f9892c != j12) {
                    j jVarF = F(j12, jVar);
                    if (jVarF == null) {
                        continue;
                    } else {
                        jVar = jVarF;
                    }
                }
                j jVar2 = jVar;
                Object objZ0 = z0(jVar2, i11, j11, null);
                if (objZ0 != c.f8842o) {
                    jVar2.b();
                    Function1 function1 = this.f8820b;
                    if (function1 != null && (oD = x.d(function1, objZ0, null, 2, null)) != null) {
                        throw oD;
                    }
                } else if (j11 < M()) {
                    jVar2.b();
                }
                jVar = jVar2;
            }
        }
    }

    public final void F0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        b bVar = this;
        if (bVar.Y()) {
            return;
        }
        while (bVar.H() <= j10) {
            bVar = this;
        }
        int i10 = c.f8830c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jH = bVar.H();
            if (jH == (4611686018427387903L & f8813g.get(bVar)) && jH == bVar.H()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f8813g;
        while (true) {
            long j11 = atomicLongFieldUpdater2.get(bVar);
            if (atomicLongFieldUpdater2.compareAndSet(bVar, j11, c.v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                bVar = this;
            }
        }
        while (true) {
            long jH2 = bVar.H();
            atomicLongFieldUpdater = f8813g;
            long j12 = atomicLongFieldUpdater.get(bVar);
            long j13 = j12 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jH2 == j13 && jH2 == bVar.H()) {
                break;
            }
            if (z10) {
                bVar = this;
            } else {
                bVar = this;
                atomicLongFieldUpdater.compareAndSet(bVar, j12, c.v(j13, true));
            }
        }
        while (true) {
            long j14 = atomicLongFieldUpdater.get(bVar);
            if (atomicLongFieldUpdater.compareAndSet(bVar, j14, c.v(j14 & 4611686018427387903L, false))) {
                return;
            } else {
                bVar = this;
            }
        }
    }

    protected final Throwable I() {
        return (Throwable) f8817k.get(this);
    }

    public final long K() {
        return f8811e.get(this);
    }

    protected final Throwable L() {
        Throwable thI = I();
        return thI == null ? new n("Channel was closed") : thI;
    }

    public final long M() {
        return f8810d.get(this) & 1152921504606846975L;
    }

    public final boolean N() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8815i;
            j jVarF = (j) atomicReferenceFieldUpdater.get(this);
            long jK = K();
            if (M() <= jK) {
                return false;
            }
            int i10 = c.f8829b;
            long j10 = jK / ((long) i10);
            if (jVarF.f9892c == j10 || (jVarF = F(j10, jVarF)) != null) {
                jVarF.b();
                if (R(jVarF, (int) (jK % ((long) i10)), jK)) {
                    return true;
                }
                f8811e.compareAndSet(this, jK, jK + 1);
            } else if (((j) atomicReferenceFieldUpdater.get(this)).f9892c < j10) {
                return false;
            }
        }
    }

    public boolean T() {
        return U(f8810d.get(this));
    }

    public boolean V() {
        return W(f8810d.get(this));
    }

    protected boolean X() {
        return false;
    }

    @Override // Vb.s
    public final void a(CancellationException cancellationException) {
        v(cancellationException);
    }

    @Override // Vb.s
    public Object c(Ab.d dVar) {
        return m0(this, dVar);
    }

    @Override // Vb.t
    public Object e(Object obj) {
        j jVar;
        if (u0(f8810d.get(this))) {
            return h.f8852a.b();
        }
        Object obj2 = c.f8837j;
        j jVar2 = (j) f8814h.get(this);
        while (true) {
            long andIncrement = f8810d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW = W(andIncrement);
            int i10 = c.f8829b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar2.f9892c != j11) {
                j jVarG = G(j11, jVar2);
                if (jVarG != null) {
                    jVar = jVarG;
                } else if (zW) {
                    return h.f8852a.a(L());
                }
            } else {
                jVar = jVar2;
            }
            int iB0 = B0(jVar, i11, obj, j10, obj2, zW);
            jVar2 = jVar;
            if (iB0 == 0) {
                jVar2.b();
                return h.f8852a.c(H.f36859a);
            }
            if (iB0 == 1) {
                return h.f8852a.c(H.f36859a);
            }
            if (iB0 == 2) {
                if (zW) {
                    jVar2.p();
                    return h.f8852a.a(L());
                }
                e1 e1Var = obj2 instanceof e1 ? (e1) obj2 : null;
                if (e1Var != null) {
                    l0(e1Var, jVar2, i11);
                }
                jVar2.p();
                return h.f8852a.b();
            }
            if (iB0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iB0 == 4) {
                if (j10 < K()) {
                    jVar2.b();
                }
                return h.f8852a.a(L());
            }
            if (iB0 == 5) {
                jVar2.b();
            }
            obj = obj;
        }
    }

    @Override // Vb.t
    public Object g(Object obj, Ab.d dVar) {
        return s0(this, obj, dVar);
    }

    @Override // Vb.s
    public f iterator() {
        return new a();
    }

    @Override // Vb.s
    public Object j() {
        j jVarF;
        long j10 = f8811e.get(this);
        long j11 = f8810d.get(this);
        if (U(j11)) {
            return h.f8852a.a(I());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return h.f8852a.b();
        }
        Object obj = c.f8838k;
        j jVar = (j) f8815i.get(this);
        while (!T()) {
            long andIncrement = f8811e.getAndIncrement(this);
            int i10 = c.f8829b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (jVar.f9892c != j12) {
                jVarF = F(j12, jVar);
                if (jVarF == null) {
                    continue;
                }
            } else {
                jVarF = jVar;
            }
            Object objZ0 = z0(jVarF, i11, andIncrement, obj);
            if (objZ0 == c.f8840m) {
                e1 e1Var = obj instanceof e1 ? (e1) obj : null;
                if (e1Var != null) {
                    k0(e1Var, jVarF, i11);
                }
                F0(andIncrement);
                jVarF.p();
                return h.f8852a.b();
            }
            if (objZ0 != c.f8842o) {
                if (objZ0 == c.f8841n) {
                    throw new IllegalStateException("unexpected");
                }
                jVarF.b();
                return h.f8852a.c(objZ0);
            }
            if (andIncrement < M()) {
                jVarF.b();
            }
            jVar = jVarF;
        }
        return h.f8852a.a(I());
    }

    @Override // Vb.t
    public boolean m(Throwable th) {
        return y(th, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f8810d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f8819a + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listN = AbstractC2399p.n(f8815i.get(this), f8814h.get(this), f8816j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((j) obj) != c.f8828a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((j) next).f9892c;
            do {
                Object next2 = it.next();
                long j11 = ((j) next2).f9892c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        j jVar = (j) next;
        long jK = K();
        long jM = M();
        loop2: while (true) {
            int i12 = c.f8829b;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (jVar.f9892c * ((long) c.f8829b)) + ((long) i13);
                if (j12 >= jM && j12 >= jK) {
                    break loop2;
                }
                Object objW = jVar.w(i13);
                Object objV = jVar.v(i13);
                boolean z11 = z10;
                if (objW instanceof InterfaceC0940m) {
                    string = (j12 >= jK || j12 < jM) ? (j12 >= jM || j12 < jK) ? "cont" : "send" : "receive";
                } else if (objW instanceof u) {
                    string = "EB(" + objW + ')';
                } else if (kotlin.jvm.internal.q.b(objW, c.f8833f) ? z11 : kotlin.jvm.internal.q.b(objW, c.f8834g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objW == null ? z11 : kotlin.jvm.internal.q.b(objW, c.f8832e) ? z11 : kotlin.jvm.internal.q.b(objW, c.f8836i) ? z11 : kotlin.jvm.internal.q.b(objW, c.f8835h) ? z11 : kotlin.jvm.internal.q.b(objW, c.f8838k) ? z11 : kotlin.jvm.internal.q.b(objW, c.f8837j) ? z11 : kotlin.jvm.internal.q.b(objW, c.z()))) {
                        string = objW.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objV != null) {
                    sb2.append('(' + string + ',' + objV + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            jVar = (j) jVar.e();
            if (jVar == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (Rb.m.Y0(sb2) == ',') {
            kotlin.jvm.internal.q.f(sb2.deleteCharAt(sb2.length() - 1), "this.deleteCharAt(index)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public boolean v(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return y(th, true);
    }

    protected boolean y(Throwable th, boolean z10) {
        if (z10) {
            a0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f8817k, this, c.f8846s, th);
        if (z10) {
            b0();
        } else {
            c0();
        }
        B();
        e0();
        if (zA) {
            Q();
        }
        return zA;
    }

    protected void e0() {
    }

    protected void i0() {
    }

    protected void j0() {
    }
}
