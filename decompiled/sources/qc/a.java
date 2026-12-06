package qc;

import Cc.C0714e;
import Cc.H;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.V;
import Cc.X;
import Cc.Y;
import Rb.m;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.A;
import nc.B;
import nc.C2233c;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.r;
import nc.t;
import nc.v;
import tc.f;
import tc.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0615a f34788b = new C0615a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2233c f34789a;

    /* JADX INFO: renamed from: qc.a$a, reason: collision with other inner class name */
    public static final class C0615a {
        public /* synthetic */ C0615a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t c(t tVar, t tVar2) {
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = tVar.c(i10);
                String strI = tVar.i(i10);
                if ((!m.x("Warning", strC, true) || !m.I(strI, "1", false, 2, null)) && (d(strC) || !e(strC) || tVar2.b(strC) == null)) {
                    aVar.c(strC, strI);
                }
            }
            int size2 = tVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strC2 = tVar2.c(i11);
                if (!d(strC2) && e(strC2)) {
                    aVar.c(strC2, tVar2.i(i11));
                }
            }
            return aVar.e();
        }

        private final boolean d(String str) {
            return m.x("Content-Length", str, true) || m.x("Content-Encoding", str, true) || m.x("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (m.x("Connection", str, true) || m.x("Keep-Alive", str, true) || m.x("Proxy-Authenticate", str, true) || m.x("Proxy-Authorization", str, true) || m.x("TE", str, true) || m.x("Trailers", str, true) || m.x("Transfer-Encoding", str, true) || m.x("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final D f(D d10) {
            return (d10 != null ? d10.a() : null) != null ? d10.b0().b(null).c() : d10;
        }

        private C0615a() {
        }
    }

    public static final class b implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC0716g f34791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ qc.b f34792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC0715f f34793d;

        b(InterfaceC0716g interfaceC0716g, qc.b bVar, InterfaceC0715f interfaceC0715f) {
            this.f34791b = interfaceC0716g;
            this.f34792c = bVar;
            this.f34793d = interfaceC0715f;
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f34790a && !oc.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f34790a = true;
                this.f34792c.a();
            }
            this.f34791b.close();
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            try {
                long j11 = this.f34791b.read(sink, j10);
                if (j11 != -1) {
                    sink.o(this.f34793d.g(), sink.W0() - j11, j11);
                    this.f34793d.F();
                    return j11;
                }
                if (!this.f34790a) {
                    this.f34790a = true;
                    this.f34793d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.f34790a) {
                    throw e10;
                }
                this.f34790a = true;
                this.f34792c.a();
                throw e10;
            }
        }

        @Override // Cc.X
        public Y timeout() {
            return this.f34791b.timeout();
        }
    }

    public a(C2233c c2233c) {
        this.f34789a = c2233c;
    }

    private final D a(qc.b bVar, D d10) {
        if (bVar == null) {
            return d10;
        }
        V vB = bVar.b();
        E eA = d10.a();
        q.d(eA);
        b bVar2 = new b(eA.source(), bVar, H.c(vB));
        return d10.b0().b(new h(D.V(d10, "Content-Type", null, 2, null), d10.a().contentLength(), H.d(bVar2))).c();
    }

    @Override // nc.v
    public D intercept(v.a chain) {
        r rVarN;
        E eA;
        E eA2;
        E eA3;
        q.g(chain, "chain");
        InterfaceC2235e interfaceC2235eCall = chain.call();
        C2233c c2233c = this.f34789a;
        D dB = c2233c != null ? c2233c.b(chain.i()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), chain.i(), dB).b();
        B b10 = cVarB.b();
        D dA = cVarB.a();
        C2233c c2233c2 = this.f34789a;
        if (c2233c2 != null) {
            c2233c2.V(cVarB);
        }
        sc.e eVar = interfaceC2235eCall instanceof sc.e ? (sc.e) interfaceC2235eCall : null;
        if (eVar == null || (rVarN = eVar.n()) == null) {
            rVarN = r.f32958b;
        }
        if (dB != null && dA == null && (eA3 = dB.a()) != null) {
            oc.e.m(eA3);
        }
        if (b10 == null && dA == null) {
            D dC = new D.a().r(chain.i()).p(A.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(oc.e.f33504c).s(-1L).q(System.currentTimeMillis()).c();
            rVarN.A(interfaceC2235eCall, dC);
            return dC;
        }
        if (b10 == null) {
            q.d(dA);
            D dC2 = dA.b0().d(f34788b.f(dA)).c();
            rVarN.b(interfaceC2235eCall, dC2);
            return dC2;
        }
        if (dA != null) {
            rVarN.a(interfaceC2235eCall, dA);
        } else if (this.f34789a != null) {
            rVarN.c(interfaceC2235eCall);
        }
        try {
            D dA2 = chain.a(b10);
            if (dA2 == null && dB != null && (eA2 = dB.a()) != null) {
                oc.e.m(eA2);
            }
            if (dA != null) {
                if (dA2 != null && dA2.j() == 304) {
                    D.a aVarB0 = dA.b0();
                    C0615a c0615a = f34788b;
                    D dC3 = aVarB0.k(c0615a.c(dA.X(), dA2.X())).s(dA2.q0()).q(dA2.i0()).d(c0615a.f(dA)).n(c0615a.f(dA2)).c();
                    E eA4 = dA2.a();
                    q.d(eA4);
                    eA4.close();
                    C2233c c2233c3 = this.f34789a;
                    q.d(c2233c3);
                    c2233c3.M();
                    this.f34789a.X(dA, dC3);
                    rVarN.b(interfaceC2235eCall, dC3);
                    return dC3;
                }
                E eA5 = dA.a();
                if (eA5 != null) {
                    oc.e.m(eA5);
                }
            }
            q.d(dA2);
            D.a aVarB1 = dA2.b0();
            C0615a c0615a2 = f34788b;
            D dC4 = aVarB1.d(c0615a2.f(dA)).n(c0615a2.f(dA2)).c();
            if (this.f34789a != null) {
                if (tc.e.b(dC4) && c.f34794c.a(dC4, b10)) {
                    D dA3 = a(this.f34789a.j(dC4), dC4);
                    if (dA != null) {
                        rVarN.c(interfaceC2235eCall);
                    }
                    return dA3;
                }
                if (f.f36051a.a(b10.h())) {
                    try {
                        this.f34789a.k(b10);
                    } catch (IOException unused) {
                    }
                }
            }
            return dC4;
        } catch (Throwable th) {
            if (dB != null && (eA = dB.a()) != null) {
                oc.e.m(eA);
            }
            throw th;
        }
    }
}
