package p295w0;

import J0.B;
import J0.C0807y;
import J0.D;
import K6.j;
import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.exoplayer.C1221h;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.AbstractC1770z;
import com.google.common.collect.C;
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
import p152l0.O;
import p152l0.T;
import p152l0.x;
import p152l0.z;
import p178n0.b;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p191o0.InterfaceC2252m;
import p191o0.N;
import p191o0.p;
import p282v0.k;
import p282v0.l;
import p308x0.InterfaceC2430y;

/* JADX INFO: renamed from: w0.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2367r0 implements InterfaceC2333a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2243d f37340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K.b f37341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K.c f37342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f37343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f37344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f37345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private F f37346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2252m f37347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f37348i;

    /* JADX INFO: renamed from: w0.r0$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K.b f37349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC1768x f37350b = AbstractC1768x.w();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC1770z f37351c = AbstractC1770z.j();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private D.b f37352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private D.b f37353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private D.b f37354f;

        public a(K.b bVar) {
            this.f37349a = bVar;
        }

        private void b(AbstractC1770z.a aVar, D.b bVar, K k10) {
            if (bVar == null) {
                return;
            }
            if (k10.b(bVar.f3729a) != -1) {
                aVar.f(bVar, k10);
                return;
            }
            K k11 = (K) this.f37351c.get(bVar);
            if (k11 != null) {
                aVar.f(bVar, k11);
            }
        }

        private static D.b c(F f10, AbstractC1768x abstractC1768x, D.b bVar, K.b bVar2) {
            K kC = f10.C();
            int iQ = f10.Q();
            Object objM = kC.q() ? null : kC.m(iQ);
            int iD = (f10.h() || kC.q()) ? -1 : kC.f(iQ, bVar2).d(N.U0(f10.p0()) - bVar2.o());
            for (int i10 = 0; i10 < abstractC1768x.size(); i10++) {
                D.b bVar3 = (D.b) abstractC1768x.get(i10);
                if (i(bVar3, objM, f10.h(), f10.x(), f10.V(), iD)) {
                    return bVar3;
                }
            }
            if (abstractC1768x.isEmpty() && bVar != null && i(bVar, objM, f10.h(), f10.x(), f10.V(), iD)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(D.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f3729a.equals(obj)) {
                return false;
            }
            if (z10 && bVar.f3730b == i10 && bVar.f3731c == i11) {
                return true;
            }
            return !z10 && bVar.f3730b == -1 && bVar.f3733e == i12;
        }

        private void m(K k10) {
            AbstractC1770z.a aVarA = AbstractC1770z.a();
            if (this.f37350b.isEmpty()) {
                b(aVarA, this.f37353e, k10);
                if (!j.a(this.f37354f, this.f37353e)) {
                    b(aVarA, this.f37354f, k10);
                }
                if (!j.a(this.f37352d, this.f37353e) && !j.a(this.f37352d, this.f37354f)) {
                    b(aVarA, this.f37352d, k10);
                }
            } else {
                for (int i10 = 0; i10 < this.f37350b.size(); i10++) {
                    b(aVarA, (D.b) this.f37350b.get(i10), k10);
                }
                if (!this.f37350b.contains(this.f37352d)) {
                    b(aVarA, this.f37352d, k10);
                }
            }
            this.f37351c = aVarA.c();
        }

        public D.b d() {
            return this.f37352d;
        }

        public D.b e() {
            if (this.f37350b.isEmpty()) {
                return null;
            }
            return (D.b) C.d(this.f37350b);
        }

        public K f(D.b bVar) {
            return (K) this.f37351c.get(bVar);
        }

        public D.b g() {
            return this.f37353e;
        }

        public D.b h() {
            return this.f37354f;
        }

        public void j(F f10) {
            this.f37352d = c(f10, this.f37350b, this.f37353e, this.f37349a);
        }

        public void k(List list, D.b bVar, F f10) {
            this.f37350b = AbstractC1768x.r(list);
            if (!list.isEmpty()) {
                this.f37353e = (D.b) list.get(0);
                this.f37354f = (D.b) AbstractC2240a.e(bVar);
            }
            if (this.f37352d == null) {
                this.f37352d = c(f10, this.f37350b, this.f37353e, this.f37349a);
            }
            m(f10.C());
        }

        public void l(F f10) {
            this.f37352d = c(f10, this.f37350b, this.f37353e, this.f37349a);
            m(f10.C());
        }
    }

    public C2367r0(InterfaceC2243d interfaceC2243d) {
        this.f37340a = (InterfaceC2243d) AbstractC2240a.e(interfaceC2243d);
        this.f37345f = new p(N.Y(), interfaceC2243d, new p.b() { // from class: w0.w
            @Override // o0.p.b
            public final void a(Object obj, C2211s c2211s) {
                C2367r0.B1((InterfaceC2335b) obj, c2211s);
            }
        });
        K.b bVar = new K.b();
        this.f37341b = bVar;
        this.f37342c = new K.c();
        this.f37343d = new a(bVar);
        this.f37344e = new SparseArray();
    }

    public static /* synthetic */ void A1(InterfaceC2335b.a aVar, int i10, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.y(aVar);
        interfaceC2335b.v(aVar, i10);
    }

    public static /* synthetic */ void B1(InterfaceC2335b interfaceC2335b, C2211s c2211s) {
    }

    private InterfaceC2335b.a I1(D.b bVar) {
        AbstractC2240a.e(this.f37346g);
        K kF = bVar == null ? null : this.f37343d.f(bVar);
        if (bVar != null && kF != null) {
            return J1(kF, kF.h(bVar.f3729a, this.f37341b).f31083c, bVar);
        }
        int iE0 = this.f37346g.e0();
        K kC = this.f37346g.C();
        if (iE0 >= kC.p()) {
            kC = K.f31072a;
        }
        return J1(kC, iE0, null);
    }

    private InterfaceC2335b.a K1() {
        return I1(this.f37343d.e());
    }

    private InterfaceC2335b.a L1(int i10, D.b bVar) {
        AbstractC2240a.e(this.f37346g);
        if (bVar != null) {
            return this.f37343d.f(bVar) != null ? I1(bVar) : J1(K.f31072a, i10, bVar);
        }
        K kC = this.f37346g.C();
        if (i10 >= kC.p()) {
            kC = K.f31072a;
        }
        return J1(kC, i10, null);
    }

    private InterfaceC2335b.a M1() {
        return I1(this.f37343d.g());
    }

    private InterfaceC2335b.a N1() {
        return I1(this.f37343d.h());
    }

    private InterfaceC2335b.a O1(p152l0.D d10) {
        D.b bVar;
        return (!(d10 instanceof C1221h) || (bVar = ((C1221h) d10).f14718o) == null) ? H1() : I1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1() {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 1028, new p.a() { // from class: w0.T
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).r(aVarH1);
            }
        });
        this.f37345f.i();
    }

    public static /* synthetic */ void Y0(InterfaceC2335b.a aVar, boolean z10, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.C(aVar, z10);
        interfaceC2335b.E(aVar, z10);
    }

    public static /* synthetic */ void o1(InterfaceC2335b.a aVar, String str, long j10, long j11, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.L(aVar, str, j10);
        interfaceC2335b.f0(aVar, str, j11, j10);
    }

    public static /* synthetic */ void x0(InterfaceC2335b.a aVar, T t10, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.x(aVar, t10);
        interfaceC2335b.d0(aVar, t10.f31248a, t10.f31249b, t10.f31250c, t10.f31251d);
    }

    public static /* synthetic */ void y0(InterfaceC2335b.a aVar, String str, long j10, long j11, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.T(aVar, str, j10);
        interfaceC2335b.G(aVar, str, j11, j10);
    }

    public static /* synthetic */ void z0(InterfaceC2335b.a aVar, int i10, F.e eVar, F.e eVar2, InterfaceC2335b interfaceC2335b) {
        interfaceC2335b.p0(aVar, i10);
        interfaceC2335b.n0(aVar, eVar, eVar2, i10);
    }

    @Override // p295w0.InterfaceC2333a
    public final void A(final long j10, final int i10) {
        final InterfaceC2335b.a aVarM1 = M1();
        Q1(aVarM1, 1021, new p.a() { // from class: w0.x
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).V(aVarM1, j10, i10);
            }
        });
    }

    @Override // l0.F.d
    public final void B(final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 6, new p.a() { // from class: w0.p
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).W(aVarH1, i10);
            }
        });
    }

    @Override // A0.t
    public final void D(int i10, D.b bVar) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1023, new p.a() { // from class: w0.l0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).g0(aVarL1);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void E(InterfaceC2335b interfaceC2335b) {
        this.f37345f.j(interfaceC2335b);
    }

    @Override // l0.F.d
    public final void F(final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 4, new p.a() { // from class: w0.B
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).c0(aVarH1, i10);
            }
        });
    }

    @Override // O0.d.a
    public final void G(final int i10, final long j10, final long j11) {
        final InterfaceC2335b.a aVarK1 = K1();
        Q1(aVarK1, 1006, new p.a() { // from class: w0.n
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).S(aVarK1, i10, j10, j11);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void H() {
        if (this.f37348i) {
            return;
        }
        final InterfaceC2335b.a aVarH1 = H1();
        this.f37348i = true;
        Q1(aVarH1, -1, new p.a() { // from class: w0.E
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).p(aVarH1);
            }
        });
    }

    protected final InterfaceC2335b.a H1() {
        return I1(this.f37343d.d());
    }

    @Override // A0.t
    public final void I(int i10, D.b bVar, final int i11) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1022, new p.a() { // from class: w0.Z
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.A1(aVarL1, i11, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // l0.F.d
    public final void J(final boolean z10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 9, new p.a() { // from class: w0.O
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).b0(aVarH1, z10);
            }
        });
    }

    protected final InterfaceC2335b.a J1(K k10, int i10, D.b bVar) {
        D.b bVar2 = k10.q() ? null : bVar;
        long jC = this.f37340a.c();
        boolean z10 = k10.equals(this.f37346g.C()) && i10 == this.f37346g.e0();
        long jB = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z10) {
                jB = this.f37346g.Z();
            } else if (!k10.q()) {
                jB = k10.n(i10, this.f37342c).b();
            }
        } else if (z10 && this.f37346g.x() == bVar2.f3730b && this.f37346g.V() == bVar2.f3731c) {
            jB = this.f37346g.p0();
        }
        return new InterfaceC2335b.a(jC, k10, i10, bVar2, jB, this.f37346g.C(), this.f37346g.e0(), this.f37343d.d(), this.f37346g.p0(), this.f37346g.i());
    }

    @Override // A0.t
    public final void K(int i10, D.b bVar, final Exception exc) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1024, new p.a() { // from class: w0.a0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).u(aVarL1, exc);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void L(List list, D.b bVar) {
        this.f37343d.k(list, bVar, (F) AbstractC2240a.e(this.f37346g));
    }

    @Override // l0.F.d
    public void N(final int i10, final boolean z10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 30, new p.a() { // from class: w0.t
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).v0(aVarH1, i10, z10);
            }
        });
    }

    @Override // l0.F.d
    public void O(final p152l0.N n10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 19, new p.a() { // from class: w0.S
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).A(aVarH1, n10);
            }
        });
    }

    @Override // l0.F.d
    public void P(final F.b bVar) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 13, new p.a() { // from class: w0.q0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).Q(aVarH1, bVar);
            }
        });
    }

    @Override // l0.F.d
    public void Q(final C2207n c2207n) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 29, new p.a() { // from class: w0.C
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).u0(aVarH1, c2207n);
            }
        });
    }

    protected final void Q1(InterfaceC2335b.a aVar, int i10, p.a aVar2) {
        this.f37344e.put(i10, aVar);
        this.f37345f.k(i10, aVar2);
    }

    @Override // J0.K
    public final void S(int i10, D.b bVar, final C0807y c0807y, final B b10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1002, new p.a() { // from class: w0.Y
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).w(aVarL1, c0807y, b10);
            }
        });
    }

    @Override // l0.F.d
    public final void T(final p152l0.D d10) {
        final InterfaceC2335b.a aVarO1 = O1(d10);
        Q1(aVarO1, 10, new p.a() { // from class: w0.z
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).s0(aVarO1, d10);
            }
        });
    }

    @Override // l0.F.d
    public final void U(final int i10, final int i11) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 24, new p.a() { // from class: w0.P
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).l(aVarN1, i10, i11);
            }
        });
    }

    @Override // A0.t
    public final void V(int i10, D.b bVar) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1025, new p.a() { // from class: w0.k0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).q0(aVarL1);
            }
        });
    }

    @Override // l0.F.d
    public final void W(final C2197d c2197d) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 20, new p.a() { // from class: w0.j
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).o0(aVarN1, c2197d);
            }
        });
    }

    @Override // A0.t
    public final void X(int i10, D.b bVar) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1027, new p.a() { // from class: w0.f0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).m0(aVarL1);
            }
        });
    }

    @Override // J0.K
    public final void Z(int i10, D.b bVar, final C0807y c0807y, final B b10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1000, new p.a() { // from class: w0.U
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).O(aVarL1, c0807y, b10);
            }
        });
    }

    @Override // l0.F.d
    public final void a(final T t10) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 25, new p.a() { // from class: w0.c0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.x0(aVarN1, t10, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // J0.K
    public final void a0(int i10, D.b bVar, final B b10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1005, new p.a() { // from class: w0.e0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).g(aVarL1, b10);
            }
        });
    }

    @Override // l0.F.d
    public final void b(final boolean z10) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 23, new p.a() { // from class: w0.h0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).d(aVarN1, z10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void c(final Exception exc) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1014, new p.a() { // from class: w0.N
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).e(aVarN1, exc);
            }
        });
    }

    @Override // l0.F.d
    public final void c0(final boolean z10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 3, new p.a() { // from class: w0.o0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.Y0(aVarH1, z10, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void d(final InterfaceC2430y.a aVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1032, new p.a() { // from class: w0.m0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).m(aVarN1, aVar);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void d0(final F f10, Looper looper) {
        AbstractC2240a.g(this.f37346g == null || this.f37343d.f37350b.isEmpty());
        this.f37346g = (F) AbstractC2240a.e(f10);
        this.f37347h = this.f37340a.e(looper, null);
        this.f37345f = this.f37345f.e(looper, new p.b() { // from class: w0.h
            @Override // o0.p.b
            public final void a(Object obj, C2211s c2211s) {
                InterfaceC2335b interfaceC2335b = (InterfaceC2335b) obj;
                interfaceC2335b.K(f10, new InterfaceC2335b.C0649b(c2211s, this.f37295a.f37344e));
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void e(final InterfaceC2430y.a aVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1031, new p.a() { // from class: w0.j0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).j(aVarN1, aVar);
            }
        });
    }

    @Override // J0.K
    public final void e0(int i10, D.b bVar, final C0807y c0807y, final B b10, final IOException iOException, final boolean z10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1003, new p.a() { // from class: w0.X
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).b(aVarL1, c0807y, b10, iOException, z10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void f(final String str) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1019, new p.a() { // from class: w0.q
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).X(aVarN1, str);
            }
        });
    }

    @Override // l0.F.d
    public final void f0(K k10, final int i10) {
        this.f37343d.l((F) AbstractC2240a.e(this.f37346g));
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 0, new p.a() { // from class: w0.d
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).r0(aVarH1, i10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void g(final String str, final long j10, final long j11) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1016, new p.a() { // from class: w0.M
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.y0(aVarN1, str, j11, j10, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // l0.F.d
    public final void g0(final float f10) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 22, new p.a() { // from class: w0.f
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).n(aVarN1, f10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void h(final String str) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1012, new p.a() { // from class: w0.p0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).N(aVarN1, str);
            }
        });
    }

    @Override // A0.t
    public final void h0(int i10, D.b bVar) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1026, new p.a() { // from class: w0.i0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).t(aVarL1);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void i(final String str, final long j10, final long j11) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1008, new p.a() { // from class: w0.o
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.o1(aVarN1, str, j11, j10, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // l0.F.d
    public final void i0(final x xVar, final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 1, new p.a() { // from class: w0.e
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).l0(aVarH1, xVar, i10);
            }
        });
    }

    @Override // l0.F.d
    public final void j(final E e10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 12, new p.a() { // from class: w0.c
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).U(aVarH1, e10);
            }
        });
    }

    @Override // J0.K
    public final void j0(int i10, D.b bVar, final C0807y c0807y, final B b10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1001, new p.a() { // from class: w0.b0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).s(aVarL1, c0807y, b10);
            }
        });
    }

    @Override // J0.K
    public final void k(int i10, D.b bVar, final B b10) {
        final InterfaceC2335b.a aVarL1 = L1(i10, bVar);
        Q1(aVarL1, 1004, new p.a() { // from class: w0.Q
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).R(aVarL1, b10);
            }
        });
    }

    @Override // l0.F.d
    public final void k0(final boolean z10, final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, -1, new p.a() { // from class: w0.i
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).P(aVarH1, z10, i10);
            }
        });
    }

    @Override // l0.F.d
    public void l(final List list) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 27, new p.a() { // from class: w0.v
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).f(aVarH1, list);
            }
        });
    }

    @Override // l0.F.d
    public void l0(final p152l0.D d10) {
        final InterfaceC2335b.a aVarO1 = O1(d10);
        Q1(aVarO1, 10, new p.a() { // from class: w0.s
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).J(aVarO1, d10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void m(final long j10) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1010, new p.a() { // from class: w0.l
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).o(aVarN1, j10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void m0(InterfaceC2335b interfaceC2335b) {
        AbstractC2240a.e(interfaceC2335b);
        this.f37345f.c(interfaceC2335b);
    }

    @Override // p295w0.InterfaceC2333a
    public final void n(final Exception exc) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1030, new p.a() { // from class: w0.g
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).M(aVarN1, exc);
            }
        });
    }

    @Override // l0.F.d
    public final void n0(final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 8, new p.a() { // from class: w0.K
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).Y(aVarH1, i10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void o(final C2212t c2212t, final l lVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1017, new p.a() { // from class: w0.D
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).B(aVarN1, c2212t, lVar);
            }
        });
    }

    @Override // l0.F.d
    public final void o0(final boolean z10, final int i10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 5, new p.a() { // from class: w0.u
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).j0(aVarH1, z10, i10);
            }
        });
    }

    @Override // l0.F.d
    public final void p(final A a10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 28, new p.a() { // from class: w0.k
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).t0(aVarH1, a10);
            }
        });
    }

    @Override // l0.F.d
    public void p0(final z zVar) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 14, new p.a() { // from class: w0.g0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).I(aVarH1, zVar);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void q(final C2212t c2212t, final l lVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1009, new p.a() { // from class: w0.F
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).e0(aVarN1, c2212t, lVar);
            }
        });
    }

    @Override // l0.F.d
    public final void q0(final F.e eVar, final F.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f37348i = false;
        }
        this.f37343d.j((F) AbstractC2240a.e(this.f37346g));
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 11, new p.a() { // from class: w0.G
            @Override // o0.p.a
            public final void invoke(Object obj) {
                C2367r0.z0(aVarH1, i10, eVar, eVar2, (InterfaceC2335b) obj);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void r(final k kVar) {
        final InterfaceC2335b.a aVarM1 = M1();
        Q1(aVarM1, 1020, new p.a() { // from class: w0.J
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).a(aVarM1, kVar);
            }
        });
    }

    @Override // l0.F.d
    public void r0(final O o10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 2, new p.a() { // from class: w0.y
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).z(aVarH1, o10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public void release() {
        ((InterfaceC2252m) AbstractC2240a.i(this.f37347h)).i(new Runnable() { // from class: w0.I
            @Override // java.lang.Runnable
            public final void run() {
                this.f37215a.P1();
            }
        });
    }

    @Override // l0.F.d
    public void s(final b bVar) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 27, new p.a() { // from class: w0.V
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).q(aVarH1, bVar);
            }
        });
    }

    @Override // l0.F.d
    public void s0(final boolean z10) {
        final InterfaceC2335b.a aVarH1 = H1();
        Q1(aVarH1, 7, new p.a() { // from class: w0.m
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).h(aVarH1, z10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void t(final int i10, final long j10) {
        final InterfaceC2335b.a aVarM1 = M1();
        Q1(aVarM1, 1018, new p.a() { // from class: w0.r
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).i0(aVarM1, i10, j10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void u(final k kVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1007, new p.a() { // from class: w0.n0
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).a0(aVarN1, kVar);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void v(final Object obj, final long j10) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 26, new p.a() { // from class: w0.d0
            @Override // o0.p.a
            public final void invoke(Object obj2) {
                ((InterfaceC2335b) obj2).c(aVarN1, obj, j10);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void w(final k kVar) {
        final InterfaceC2335b.a aVarM1 = M1();
        Q1(aVarM1, 1013, new p.a() { // from class: w0.A
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).F(aVarM1, kVar);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void x(final Exception exc) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1029, new p.a() { // from class: w0.L
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).H(aVarN1, exc);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void y(final k kVar) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1015, new p.a() { // from class: w0.H
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).i(aVarN1, kVar);
            }
        });
    }

    @Override // p295w0.InterfaceC2333a
    public final void z(final int i10, final long j10, final long j11) {
        final InterfaceC2335b.a aVarN1 = N1();
        Q1(aVarN1, 1011, new p.a() { // from class: w0.W
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((InterfaceC2335b) obj).k0(aVarN1, i10, j10, j11);
            }
        });
    }

    @Override // l0.F.d
    public void R() {
    }

    @Override // l0.F.d
    public void C(boolean z10) {
    }

    @Override // l0.F.d
    public void Y(int i10) {
    }

    @Override // l0.F.d
    public void M(F f10, F.c cVar) {
    }
}
