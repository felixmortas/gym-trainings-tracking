package p152l0;

import K6.j;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public interface F {

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f31043b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f31044c = N.I0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2211s f31045a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f31046b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C2211s.b f31047a = new C2211s.b();

            public a a(int i10) {
                this.f31047a.a(i10);
                return this;
            }

            public a b(b bVar) {
                this.f31047a.b(bVar.f31045a);
                return this;
            }

            public a c(int... iArr) {
                this.f31047a.c(iArr);
                return this;
            }

            public a d(int i10, boolean z10) {
                this.f31047a.d(i10, z10);
                return this;
            }

            public b e() {
                return new b(this.f31047a.e());
            }
        }

        public boolean b(int i10) {
            return this.f31045a.a(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f31045a.equals(((b) obj).f31045a);
            }
            return false;
        }

        public int hashCode() {
            return this.f31045a.hashCode();
        }

        private b(C2211s c2211s) {
            this.f31045a = c2211s;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2211s f31048a;

        public c(C2211s c2211s) {
            this.f31048a = c2211s;
        }

        public boolean a(int i10) {
            return this.f31048a.a(i10);
        }

        public boolean b(int... iArr) {
            return this.f31048a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f31048a.equals(((c) obj).f31048a);
            }
            return false;
        }

        public int hashCode() {
            return this.f31048a.hashCode();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f31049k = N.I0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31050l = N.I0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f31051m = N.I0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f31052n = N.I0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f31053o = N.I0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f31054p = N.I0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f31055q = N.I0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f31056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final x f31059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f31060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f31061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f31062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f31063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f31064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f31065j;

        public e(Object obj, int i10, x xVar, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f31056a = obj;
            this.f31057b = i10;
            this.f31058c = i10;
            this.f31059d = xVar;
            this.f31060e = obj2;
            this.f31061f = i11;
            this.f31062g = j10;
            this.f31063h = j11;
            this.f31064i = i12;
            this.f31065j = i13;
        }

        public boolean a(e eVar) {
            return this.f31058c == eVar.f31058c && this.f31061f == eVar.f31061f && this.f31062g == eVar.f31062g && this.f31063h == eVar.f31063h && this.f31064i == eVar.f31064i && this.f31065j == eVar.f31065j && j.a(this.f31059d, eVar.f31059d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (a(eVar) && j.a(this.f31056a, eVar.f31056a) && j.a(this.f31060e, eVar.f31060e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return j.b(this.f31056a, Integer.valueOf(this.f31058c), this.f31059d, this.f31060e, Integer.valueOf(this.f31061f), Long.valueOf(this.f31062g), Long.valueOf(this.f31063h), Integer.valueOf(this.f31064i), Integer.valueOf(this.f31065j));
        }
    }

    int A();

    long B();

    K C();

    Looper D();

    N E();

    void F();

    void G(TextureView textureView);

    void I(int i10, long j10);

    b K();

    boolean L();

    void M(boolean z10);

    long O();

    long P();

    int Q();

    void R(TextureView textureView);

    T S();

    void T(N n10);

    boolean U();

    int V();

    void W(long j10);

    long Y();

    long Z();

    void a();

    long a0();

    boolean b0();

    int c0();

    void d(E e10);

    boolean d0();

    E e();

    int e0();

    void f(float f10);

    void f0(int i10);

    void g();

    void g0(SurfaceView surfaceView);

    boolean h();

    int h0();

    long i();

    void j();

    boolean j0();

    int k();

    long k0();

    void l(d dVar);

    void m(C2197d c2197d, boolean z10);

    void m0();

    void n();

    void n0();

    void o(SurfaceView surfaceView);

    z o0();

    void p(int i10, int i11);

    long p0();

    void pause();

    void q();

    long q0();

    D r();

    boolean r0();

    void s(boolean z10);

    void stop();

    void t(d dVar);

    O u();

    boolean v();

    p178n0.b w();

    int x();

    boolean y(int i10);

    boolean z();

    public interface d {
        default void R() {
        }

        default void B(int i10) {
        }

        default void C(boolean z10) {
        }

        default void F(int i10) {
        }

        default void J(boolean z10) {
        }

        default void O(N n10) {
        }

        default void P(b bVar) {
        }

        default void Q(C2207n c2207n) {
        }

        default void T(D d10) {
        }

        default void W(C2197d c2197d) {
        }

        default void Y(int i10) {
        }

        default void a(T t10) {
        }

        default void b(boolean z10) {
        }

        default void c0(boolean z10) {
        }

        default void g0(float f10) {
        }

        default void j(E e10) {
        }

        default void l(List list) {
        }

        default void l0(D d10) {
        }

        default void n0(int i10) {
        }

        default void p(A a10) {
        }

        default void p0(z zVar) {
        }

        default void r0(O o10) {
        }

        default void s(p178n0.b bVar) {
        }

        default void s0(boolean z10) {
        }

        default void M(F f10, c cVar) {
        }

        default void N(int i10, boolean z10) {
        }

        default void U(int i10, int i11) {
        }

        default void f0(K k10, int i10) {
        }

        default void i0(x xVar, int i10) {
        }

        default void k0(boolean z10, int i10) {
        }

        default void o0(boolean z10, int i10) {
        }

        default void q0(e eVar, e eVar2, int i10) {
        }
    }
}
