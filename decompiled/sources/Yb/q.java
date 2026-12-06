package Yb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9936a = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9937b = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_prev");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9938c = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public static abstract class a extends AbstractC1035b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f9939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public q f9940c;

        public a(q qVar) {
            this.f9939b = qVar;
        }

        @Override // Yb.AbstractC1035b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(q qVar, Object obj) {
            boolean z10 = obj == null;
            q qVar2 = z10 ? this.f9939b : this.f9940c;
            if (qVar2 != null && androidx.concurrent.futures.b.a(q.f9936a, qVar, this, qVar2) && z10) {
                q qVar3 = this.f9939b;
                q qVar4 = this.f9940c;
                kotlin.jvm.internal.q.d(qVar4);
                qVar3.k(qVar4);
            }
        }
    }

    private final q i(y yVar) {
        q qVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            q qVar2 = (q) f9937b.get(this);
            qVar = qVar2;
            while (true) {
                q qVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f9936a;
                    obj = atomicReferenceFieldUpdater.get(qVar);
                    if (obj == this) {
                        if (qVar2 != qVar && !androidx.concurrent.futures.b.a(f9937b, this, qVar2, qVar)) {
                            break;
                        }
                        break;
                    }
                    if (p()) {
                        return null;
                    }
                    if (obj == yVar) {
                        break loop0;
                    }
                    if (obj instanceof y) {
                        ((y) obj).a(qVar);
                        break;
                    }
                    if (!(obj instanceof z)) {
                        kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        qVar3 = qVar;
                        qVar = (q) obj;
                    } else {
                        if (qVar3 != null) {
                            break;
                        }
                        qVar = (q) f9937b.get(qVar);
                    }
                }
                if (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, qVar3, qVar, ((z) obj).f9956a)) {
                    break;
                }
                qVar = qVar3;
            }
        }
        return qVar;
    }

    private final q j(q qVar) {
        while (qVar.p()) {
            qVar = (q) f9937b.get(qVar);
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(q qVar) {
        q qVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9937b;
        do {
            qVar2 = (q) atomicReferenceFieldUpdater.get(qVar);
            if (l() != qVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f9937b, qVar, qVar2, this));
        if (p()) {
            qVar.i(null);
        }
    }

    private final z s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9938c;
        z zVar = (z) atomicReferenceFieldUpdater.get(this);
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this);
        atomicReferenceFieldUpdater.lazySet(this, zVar2);
        return zVar2;
    }

    public final boolean h(q qVar) {
        f9937b.lazySet(qVar, this);
        f9936a.lazySet(qVar, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f9936a, this, this, qVar)) {
                qVar.k(this);
                return true;
            }
        }
        return false;
    }

    public final Object l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9936a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof y)) {
                return obj;
            }
            ((y) obj).a(this);
        }
    }

    public final q m() {
        return p.b(l());
    }

    public final q o() {
        q qVarI = i(null);
        return qVarI == null ? j((q) f9937b.get(this)) : qVarI;
    }

    public boolean p() {
        return l() instanceof z;
    }

    public boolean q() {
        return r() == null;
    }

    public final q r() {
        Object objL;
        q qVar;
        do {
            objL = l();
            if (objL instanceof z) {
                return ((z) objL).f9956a;
            }
            if (objL == this) {
                return (q) objL;
            }
            kotlin.jvm.internal.q.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            qVar = (q) objL;
        } while (!androidx.concurrent.futures.b.a(f9936a, this, objL, qVar.s()));
        qVar.i(null);
        return null;
    }

    public final int t(q qVar, q qVar2, a aVar) {
        f9937b.lazySet(qVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9936a;
        atomicReferenceFieldUpdater.lazySet(qVar, qVar2);
        aVar.f9940c = qVar2;
        if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, qVar2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new kotlin.jvm.internal.A(this) { // from class: Yb.q.b
            @Override // Pb.j
            public Object get() {
                return Tb.N.a(this.receiver);
            }
        } + '@' + Tb.N.b(this);
    }
}
