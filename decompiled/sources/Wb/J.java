package Wb;

import Tb.C0942n;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
final class J extends Xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9120a = AtomicReferenceFieldUpdater.newUpdater(J.class, Object.class, "_state");
    private volatile Object _state;

    @Override // Xb.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(H h10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9120a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, I.f9118a);
        return true;
    }

    public final Object e(Ab.d dVar) {
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        if (!androidx.concurrent.futures.b.a(f9120a, this, I.f9118a, c0942n)) {
            vb.r.a aVar = p293vb.r.f36884b;
            c0942n.resumeWith(p293vb.r.b(p293vb.H.f36859a));
        }
        Object objY = c0942n.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY == Bb.b.e() ? objY : p293vb.H.f36859a;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Ab.d[] b(H h10) {
        f9120a.set(this, null);
        return Xb.c.f9554a;
    }

    public final void g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9120a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == I.f9119b) {
                return;
            }
            if (obj == I.f9118a) {
                if (androidx.concurrent.futures.b.a(f9120a, this, obj, I.f9119b)) {
                    return;
                }
            } else if (androidx.concurrent.futures.b.a(f9120a, this, obj, I.f9118a)) {
                vb.r.a aVar = p293vb.r.f36884b;
                ((C0942n) obj).resumeWith(p293vb.r.b(p293vb.H.f36859a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = f9120a.getAndSet(this, I.f9118a);
        kotlin.jvm.internal.q.d(andSet);
        return andSet == I.f9119b;
    }
}
