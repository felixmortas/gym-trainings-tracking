package Vb;

import Tb.e1;
import Yb.O;
import Yb.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import p293vb.AbstractC2327e;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public class o extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f8857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a f8858n;

    public o(int i10, a aVar, Function1 function1) {
        super(i10, function1);
        this.f8857m = i10;
        this.f8858n = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + K.b(b.class).d() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    static /* synthetic */ Object G0(o oVar, Object obj, Ab.d dVar) throws Throwable {
        O oD;
        Object objJ0 = oVar.J0(obj, true);
        if (!(objJ0 instanceof h.a)) {
            return H.f36859a;
        }
        h.c(objJ0);
        Function1 function1 = oVar.f8820b;
        if (function1 == null || (oD = x.d(function1, obj, null, 2, null)) == null) {
            throw oVar.L();
        }
        AbstractC2327e.a(oD, oVar.L());
        throw oD;
    }

    private final Object H0(Object obj, boolean z10) {
        Function1 function1;
        O oD;
        Object objE = super.e(obj);
        if (h.g(objE) || h.e(objE)) {
            return objE;
        }
        if (!z10 || (function1 = this.f8820b) == null || (oD = x.d(function1, obj, null, 2, null)) == null) {
            return h.f8852a.c(H.f36859a);
        }
        throw oD;
    }

    private final Object I0(Object obj) {
        j jVarG;
        Object obj2 = c.f8831d;
        j jVar = (j) b.f8814h.get(this);
        while (true) {
            long andIncrement = b.f8810d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW = W(andIncrement);
            int i10 = c.f8829b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar.f9892c != j11) {
                jVarG = G(j11, jVar);
                if (jVarG == null) {
                    if (zW) {
                        return h.f8852a.a(L());
                    }
                }
            } else {
                jVarG = jVar;
            }
            Object obj3 = obj;
            int iB0 = B0(jVarG, i11, obj3, j10, obj2, zW);
            jVar = jVarG;
            if (iB0 == 0) {
                jVar.b();
                return h.f8852a.c(H.f36859a);
            }
            if (iB0 == 1) {
                return h.f8852a.c(H.f36859a);
            }
            if (iB0 == 2) {
                if (zW) {
                    jVar.p();
                    return h.f8852a.a(L());
                }
                e1 e1Var = obj2 instanceof e1 ? (e1) obj2 : null;
                if (e1Var != null) {
                    l0(e1Var, jVar, i11);
                }
                C((jVar.f9892c * ((long) i10)) + ((long) i11));
                return h.f8852a.c(H.f36859a);
            }
            if (iB0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iB0 == 4) {
                if (j10 < K()) {
                    jVar.b();
                }
                return h.f8852a.a(L());
            }
            if (iB0 == 5) {
                jVar.b();
            }
            obj = obj3;
        }
    }

    private final Object J0(Object obj, boolean z10) {
        return this.f8858n == a.DROP_LATEST ? H0(obj, z10) : I0(obj);
    }

    @Override // Vb.b
    protected boolean X() {
        return this.f8858n == a.DROP_OLDEST;
    }

    @Override // Vb.b, Vb.t
    public Object e(Object obj) {
        return J0(obj, false);
    }

    @Override // Vb.b, Vb.t
    public Object g(Object obj, Ab.d dVar) {
        return G0(this, obj, dVar);
    }
}
