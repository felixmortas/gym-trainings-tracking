package p295w0;

import J0.B;
import J0.C0807y;
import J0.D;
import K6.j;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p152l0.A;
import p152l0.C2197d;
import p152l0.C2207n;
import p152l0.C2211s;
import p152l0.C2212t;
import p152l0.E;
import p152l0.F;
import p152l0.K;
import p152l0.N;
import p152l0.O;
import p152l0.T;
import p152l0.x;
import p152l0.z;
import p178n0.b;
import p191o0.AbstractC2240a;
import p282v0.k;
import p282v0.l;
import p308x0.InterfaceC2430y;

/* JADX INFO: renamed from: w0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2335b {

    /* JADX INFO: renamed from: w0.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f37259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f37260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final D.b f37262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f37263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f37264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f37265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final D.b f37266h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f37267i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f37268j;

        public a(long j10, K k10, int i10, D.b bVar, long j11, K k11, int i11, D.b bVar2, long j12, long j13) {
            this.f37259a = j10;
            this.f37260b = k10;
            this.f37261c = i10;
            this.f37262d = bVar;
            this.f37263e = j11;
            this.f37264f = k11;
            this.f37265g = i11;
            this.f37266h = bVar2;
            this.f37267i = j12;
            this.f37268j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f37259a == aVar.f37259a && this.f37261c == aVar.f37261c && this.f37263e == aVar.f37263e && this.f37265g == aVar.f37265g && this.f37267i == aVar.f37267i && this.f37268j == aVar.f37268j && j.a(this.f37260b, aVar.f37260b) && j.a(this.f37262d, aVar.f37262d) && j.a(this.f37264f, aVar.f37264f) && j.a(this.f37266h, aVar.f37266h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return j.b(Long.valueOf(this.f37259a), this.f37260b, Integer.valueOf(this.f37261c), this.f37262d, Long.valueOf(this.f37263e), this.f37264f, Integer.valueOf(this.f37265g), this.f37266h, Long.valueOf(this.f37267i), Long.valueOf(this.f37268j));
        }
    }

    /* JADX INFO: renamed from: w0.b$b, reason: collision with other inner class name */
    public static final class C0649b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2211s f37269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f37270b;

        public C0649b(C2211s c2211s, SparseArray sparseArray) {
            this.f37269a = c2211s;
            SparseArray sparseArray2 = new SparseArray(c2211s.d());
            for (int i10 = 0; i10 < c2211s.d(); i10++) {
                int iC = c2211s.c(i10);
                sparseArray2.append(iC, (a) AbstractC2240a.e((a) sparseArray.get(iC)));
            }
            this.f37270b = sparseArray2;
        }

        public boolean a(int i10) {
            return this.f37269a.a(i10);
        }

        public int b(int i10) {
            return this.f37269a.c(i10);
        }

        public a c(int i10) {
            return (a) AbstractC2240a.e((a) this.f37270b.get(i10));
        }

        public int d() {
            return this.f37269a.d();
        }
    }

    void R(a aVar, B b10);

    void S(a aVar, int i10, long j10, long j11);

    void a(a aVar, k kVar);

    void b(a aVar, C0807y c0807y, B b10, IOException iOException, boolean z10);

    void n0(a aVar, F.e eVar, F.e eVar2, int i10);

    void s0(a aVar, p152l0.D d10);

    void x(a aVar, T t10);

    default void g0(a aVar) {
    }

    default void m0(a aVar) {
    }

    default void p(a aVar) {
    }

    default void q0(a aVar) {
    }

    default void r(a aVar) {
    }

    default void t(a aVar) {
    }

    default void y(a aVar) {
    }

    default void A(a aVar, N n10) {
    }

    default void C(a aVar, boolean z10) {
    }

    default void E(a aVar, boolean z10) {
    }

    default void F(a aVar, k kVar) {
    }

    default void H(a aVar, Exception exc) {
    }

    default void I(a aVar, z zVar) {
    }

    default void J(a aVar, p152l0.D d10) {
    }

    default void K(F f10, C0649b c0649b) {
    }

    default void M(a aVar, Exception exc) {
    }

    default void N(a aVar, String str) {
    }

    default void Q(a aVar, F.b bVar) {
    }

    default void U(a aVar, E e10) {
    }

    default void W(a aVar, int i10) {
    }

    default void X(a aVar, String str) {
    }

    default void Y(a aVar, int i10) {
    }

    default void a0(a aVar, k kVar) {
    }

    default void b0(a aVar, boolean z10) {
    }

    default void c0(a aVar, int i10) {
    }

    default void d(a aVar, boolean z10) {
    }

    default void e(a aVar, Exception exc) {
    }

    default void f(a aVar, List list) {
    }

    default void g(a aVar, B b10) {
    }

    default void h(a aVar, boolean z10) {
    }

    default void i(a aVar, k kVar) {
    }

    default void j(a aVar, InterfaceC2430y.a aVar2) {
    }

    default void m(a aVar, InterfaceC2430y.a aVar2) {
    }

    default void n(a aVar, float f10) {
    }

    default void o(a aVar, long j10) {
    }

    default void o0(a aVar, C2197d c2197d) {
    }

    default void p0(a aVar, int i10) {
    }

    default void q(a aVar, b bVar) {
    }

    default void r0(a aVar, int i10) {
    }

    default void t0(a aVar, A a10) {
    }

    default void u(a aVar, Exception exc) {
    }

    default void u0(a aVar, C2207n c2207n) {
    }

    default void v(a aVar, int i10) {
    }

    default void z(a aVar, O o10) {
    }

    default void B(a aVar, C2212t c2212t, l lVar) {
    }

    default void L(a aVar, String str, long j10) {
    }

    default void O(a aVar, C0807y c0807y, B b10) {
    }

    default void P(a aVar, boolean z10, int i10) {
    }

    default void T(a aVar, String str, long j10) {
    }

    default void V(a aVar, long j10, int i10) {
    }

    default void c(a aVar, Object obj, long j10) {
    }

    default void e0(a aVar, C2212t c2212t, l lVar) {
    }

    default void i0(a aVar, int i10, long j10) {
    }

    default void j0(a aVar, boolean z10, int i10) {
    }

    default void l(a aVar, int i10, int i11) {
    }

    default void l0(a aVar, x xVar, int i10) {
    }

    default void s(a aVar, C0807y c0807y, B b10) {
    }

    default void v0(a aVar, int i10, boolean z10) {
    }

    default void w(a aVar, C0807y c0807y, B b10) {
    }

    default void G(a aVar, String str, long j10, long j11) {
    }

    default void f0(a aVar, String str, long j10, long j11) {
    }

    default void k0(a aVar, int i10, long j10, long j11) {
    }

    default void d0(a aVar, int i10, int i11, int i12, float f10) {
    }
}
