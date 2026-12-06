package U0;

import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.c0;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1768x f7825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7826b;

    private f(int i10, AbstractC1768x abstractC1768x) {
        this.f7826b = i10;
        this.f7825a = abstractC1768x;
    }

    private static a a(int i10, int i11, B b10) {
        switch (i10) {
            case 1718776947:
                return g.d(i11, b10);
            case 1751742049:
                return c.b(b10);
            case 1752331379:
                return d.c(b10);
            case 1852994675:
                return h.a(b10);
            default:
                return null;
        }
    }

    public static f c(int i10, B b10) {
        AbstractC1768x.a aVar = new AbstractC1768x.a();
        int iG = b10.g();
        int iB = -2;
        while (b10.a() > 8) {
            int iU = b10.u();
            int iF = b10.f() + b10.u();
            b10.T(iF);
            a aVarC = iU == 1414744396 ? c(b10.u(), b10) : a(iU, iB, b10);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.a(aVarC);
            }
            b10.U(iF);
            b10.T(iG);
        }
        return new f(i10, aVar.k());
    }

    public a b(Class cls) {
        c0 it = this.f7825a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }

    @Override // U0.a
    public int getType() {
        return this.f7826b;
    }
}
