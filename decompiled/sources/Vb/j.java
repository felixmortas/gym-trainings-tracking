package Vb;

import Tb.e1;
import Yb.C;
import Yb.x;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f8855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReferenceArray f8856f;

    public j(long j10, j jVar, b bVar, int i10) {
        super(j10, jVar, i10);
        this.f8855e = bVar;
        this.f8856f = new AtomicReferenceArray(c.f8829b * 2);
    }

    private final void z(int i10, Object obj) {
        this.f8856f.lazySet(i10 * 2, obj);
    }

    public final void A(int i10, Object obj) {
        this.f8856f.set((i10 * 2) + 1, obj);
    }

    public final void B(int i10, Object obj) {
        z(i10, obj);
    }

    @Override // Yb.C
    public int n() {
        return c.f8829b;
    }

    @Override // Yb.C
    public void o(int i10, Throwable th, Ab.g gVar) {
        Function1 function1;
        Function1 function2;
        int i11 = c.f8829b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objV = v(i10);
        while (true) {
            Object objW = w(i10);
            if ((objW instanceof e1) || (objW instanceof u)) {
                if (r(i10, objW, z10 ? c.f8837j : c.f8838k)) {
                    s(i10);
                    x(i10, !z10);
                    if (!z10 || (function1 = u().f8820b) == null) {
                        return;
                    }
                    x.b(function1, objV, gVar);
                    return;
                }
            } else {
                if (objW == c.f8837j || objW == c.f8838k) {
                    break;
                }
                if (objW != c.f8834g && objW != c.f8833f) {
                    if (objW == c.f8836i || objW == c.f8831d || objW == c.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objW).toString());
                }
            }
        }
        s(i10);
        if (!z10 || (function2 = u().f8820b) == null) {
            return;
        }
        x.b(function2, objV, gVar);
    }

    public final boolean r(int i10, Object obj, Object obj2) {
        return i.a(this.f8856f, (i10 * 2) + 1, obj, obj2);
    }

    public final void s(int i10) {
        z(i10, null);
    }

    public final Object t(int i10, Object obj) {
        return this.f8856f.getAndSet((i10 * 2) + 1, obj);
    }

    public final b u() {
        b bVar = this.f8855e;
        kotlin.jvm.internal.q.d(bVar);
        return bVar;
    }

    public final Object v(int i10) {
        return this.f8856f.get(i10 * 2);
    }

    public final Object w(int i10) {
        return this.f8856f.get((i10 * 2) + 1);
    }

    public final void x(int i10, boolean z10) {
        if (z10) {
            u().F0((this.f9892c * ((long) c.f8829b)) + ((long) i10));
        }
        p();
    }

    public final Object y(int i10) {
        Object objV = v(i10);
        s(i10);
        return objV;
    }
}
