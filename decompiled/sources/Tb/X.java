package Tb;

import Yb.C1043j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class X {
    public static final void a(W w10, int i10) {
        Ab.d dVarD = w10.d();
        boolean z10 = i10 == 4;
        if (z10 || !(dVarD instanceof C1043j) || b(i10) != b(w10.f7710c)) {
            d(w10, dVarD, z10);
            return;
        }
        G g10 = ((C1043j) dVarD).f9921d;
        Ab.g context = dVarD.getContext();
        if (g10.q1(context)) {
            g10.o1(context, w10);
        } else {
            e(w10);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final void d(W w10, Ab.d dVar, boolean z10) {
        Object objG;
        Object objK = w10.k();
        Throwable thE = w10.e(objK);
        if (thE != null) {
            vb.r.a aVar = p293vb.r.f36884b;
            objG = p293vb.s.a(thE);
        } else {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objG = w10.g(objK);
        }
        Object objB = p293vb.r.b(objG);
        if (!z10) {
            dVar.resumeWith(objB);
            return;
        }
        kotlin.jvm.internal.q.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C1043j c1043j = (C1043j) dVar;
        Ab.d dVar2 = c1043j.f9922e;
        Object obj = c1043j.f9924g;
        Ab.g context = dVar2.getContext();
        Object objC = Yb.J.c(context, obj);
        c1 c1VarG = objC != Yb.J.f9898a ? F.g(dVar2, context, objC) : null;
        try {
            c1043j.f9922e.resumeWith(objB);
            p293vb.H h10 = p293vb.H.f36859a;
        } finally {
            if (c1VarG == null || c1VarG.L0()) {
                Yb.J.a(context, objC);
            }
        }
    }

    private static final void e(W w10) {
        AbstractC0925e0 abstractC0925e0B = T0.f7707a.b();
        if (abstractC0925e0B.z1()) {
            abstractC0925e0B.v1(w10);
            return;
        }
        abstractC0925e0B.x1(true);
        try {
            d(w10, w10.d(), true);
            do {
            } while (abstractC0925e0B.C1());
        } catch (Throwable th) {
            try {
                w10.j(th, null);
            } finally {
                abstractC0925e0B.s1(true);
            }
        }
    }
}
