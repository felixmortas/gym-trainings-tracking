package J0;

import android.os.Handler;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public interface D {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f3732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3733e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f3729a.equals(obj) ? this : new b(obj, this.f3730b, this.f3731c, this.f3732d, this.f3733e);
        }

        public boolean b() {
            return this.f3730b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3729a.equals(bVar.f3729a) && this.f3730b == bVar.f3730b && this.f3731c == bVar.f3731c && this.f3732d == bVar.f3732d && this.f3733e == bVar.f3733e;
        }

        public int hashCode() {
            return ((((((((527 + this.f3729a.hashCode()) * 31) + this.f3730b) * 31) + this.f3731c) * 31) + ((int) this.f3732d)) * 31) + this.f3733e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f3729a = obj;
            this.f3730b = i10;
            this.f3731c = i11;
            this.f3732d = j10;
            this.f3733e = i12;
        }
    }

    public interface c {
        void a(D d10, p152l0.K k10);
    }

    void b(Handler handler, K k10);

    void c(Handler handler, A0.t tVar);

    void d(C c10);

    p152l0.x e();

    void f(K k10);

    void g(A0.t tVar);

    void h(c cVar);

    void j(c cVar);

    void k(c cVar, p230r0.C c10, x1 x1Var);

    void l(c cVar);

    C n(b bVar, O0.b bVar2, long j10);

    void r();

    default boolean s() {
        return true;
    }

    default p152l0.K t() {
        return null;
    }

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3728a = L.f3764b;

        D c(p152l0.x xVar);

        a d(O0.k kVar);

        a f(A0.w wVar);

        default a a(p1.s.a aVar) {
            return this;
        }

        default a b(boolean z10) {
            return this;
        }

        default a e(O0.e.a aVar) {
            return this;
        }
    }

    default void p(p152l0.x xVar) {
    }
}
