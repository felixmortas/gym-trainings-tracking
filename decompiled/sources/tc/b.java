package tc;

import Cc.H;
import Cc.InterfaceC0715f;
import Rb.m;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.v;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36045a;

    public b(boolean z10) {
        this.f36045a = z10;
    }

    private final boolean a(int i10) {
        if (i10 == 100) {
            return true;
        }
        return 102 <= i10 && i10 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, nc.D$a] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [nc.D$a] */
    @Override // nc.v
    public D intercept(v.a chain) throws IOException {
        boolean z10;
        ?? r10;
        ?? R10;
        D.a aVar;
        q.g(chain, "chain");
        g gVar = (g) chain;
        sc.c cVarF = gVar.f();
        q.d(cVarF);
        B bH = gVar.h();
        C cA = bH.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarF.w(bH);
            ?? B10 = f.b(bH.h());
            try {
                if (B10 == 0 || cA == null) {
                    cVarF.p();
                    z10 = true;
                    B10 = 0;
                } else {
                    if (m.x("100-continue", bH.d("Expect"), true)) {
                        cVarF.f();
                        D.a aVarR = cVarF.r(true);
                        try {
                            cVarF.t();
                            z10 = false;
                            aVar = aVarR;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarR;
                            if (e instanceof vc.a) {
                                throw e;
                            }
                            R10 = r10;
                            if (!cVarF.k()) {
                                throw e;
                            }
                        }
                    } else {
                        z10 = true;
                        aVar = null;
                    }
                    if (aVar != null) {
                        cVarF.p();
                        B10 = aVar;
                        if (!cVarF.h().v()) {
                            cVarF.o();
                            B10 = aVar;
                        }
                    } else if (cA.isDuplex()) {
                        cVarF.f();
                        cA.writeTo(H.c(cVarF.c(bH, true)));
                        B10 = aVar;
                    } else {
                        InterfaceC0715f interfaceC0715fC = H.c(cVarF.c(bH, false));
                        cA.writeTo(interfaceC0715fC);
                        interfaceC0715fC.close();
                        B10 = aVar;
                    }
                }
                if (cA == null || !cA.isDuplex()) {
                    cVarF.e();
                }
                e = null;
                R10 = B10;
            } catch (IOException e11) {
                e = e11;
                r10 = B10;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (R10 == 0) {
            try {
                R10 = cVarF.r(false);
                q.d(R10);
                if (z10) {
                    cVarF.t();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                AbstractC2327e.a(e, e13);
                throw e;
            }
        }
        D dC = R10.r(bH).i(cVarF.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int iJ = dC.j();
        if (a(iJ)) {
            D.a aVarR2 = cVarF.r(false);
            q.d(aVarR2);
            if (z10) {
                cVarF.t();
            }
            dC = aVarR2.r(bH).i(cVarF.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            iJ = dC.j();
        }
        cVarF.s(dC);
        D dC2 = (this.f36045a && iJ == 101) ? dC.b0().b(oc.e.f33504c).c() : dC.b0().b(cVarF.q(dC)).c();
        if (m.x("close", dC2.j0().d("Connection"), true) || m.x("close", D.V(dC2, "Connection", null, 2, null), true)) {
            cVarF.o();
        }
        if (iJ == 204 || iJ == 205) {
            E eA = dC2.a();
            if ((eA != null ? eA.contentLength() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(iJ);
                sb2.append(" had non-zero Content-Length: ");
                E eA2 = dC2.a();
                sb2.append(eA2 != null ? Long.valueOf(eA2.contentLength()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return dC2;
    }
}
