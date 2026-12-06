package Tb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class U {
    public static final Object a(long j10, Ab.d dVar) {
        if (j10 <= 0) {
            return p293vb.H.f36859a;
        }
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        if (j10 < Long.MAX_VALUE) {
            b(c0942n.getContext()).q0(j10, c0942n);
        }
        Object objY = c0942n.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY == Bb.b.e() ? objY : p293vb.H.f36859a;
    }

    public static final T b(Ab.g gVar) {
        Ab.g.b bVarD = gVar.d(Ab.e.f577J);
        T t10 = bVarD instanceof T ? (T) bVarD : null;
        return t10 == null ? P.a() : t10;
    }
}
