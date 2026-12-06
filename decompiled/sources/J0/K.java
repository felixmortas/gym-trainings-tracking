package J0;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public interface K {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.b f3760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f3761c;

        /* JADX INFO: renamed from: J0.K$a$a, reason: collision with other inner class name */
        private static final class C0084a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f3762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public K f3763b;

            public C0084a(Handler handler, K k10) {
                this.f3762a = handler;
                this.f3763b = k10;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void g(Handler handler, K k10) {
            AbstractC2240a.e(handler);
            AbstractC2240a.e(k10);
            this.f3761c.add(new C0084a(handler, k10));
        }

        public void h(int i10, C2212t c2212t, int i11, Object obj, long j10) {
            i(new B(1, i10, c2212t, i11, obj, p191o0.N.A1(j10), -9223372036854775807L));
        }

        public void i(final B b10) {
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        K.a aVar = this.f3734a;
                        k10.k(aVar.f3759a, aVar.f3760b, b10);
                    }
                });
            }
        }

        public void j(C0807y c0807y, int i10) {
            k(c0807y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void k(C0807y c0807y, int i10, int i11, C2212t c2212t, int i12, Object obj, long j10, long j11) {
            l(c0807y, new B(i10, i11, c2212t, i12, obj, p191o0.N.A1(j10), p191o0.N.A1(j11)));
        }

        public void l(final C0807y c0807y, final B b10) {
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        K.a aVar = this.f3751a;
                        k10.S(aVar.f3759a, aVar.f3760b, c0807y, b10);
                    }
                });
            }
        }

        public void m(C0807y c0807y, int i10) {
            n(c0807y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void n(C0807y c0807y, int i10, int i11, C2212t c2212t, int i12, Object obj, long j10, long j11) {
            o(c0807y, new B(i10, i11, c2212t, i12, obj, p191o0.N.A1(j10), p191o0.N.A1(j11)));
        }

        public void o(final C0807y c0807y, final B b10) {
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        K.a aVar = this.f3741a;
                        k10.j0(aVar.f3759a, aVar.f3760b, c0807y, b10);
                    }
                });
            }
        }

        public void p(C0807y c0807y, int i10, int i11, C2212t c2212t, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            r(c0807y, new B(i10, i11, c2212t, i12, obj, p191o0.N.A1(j10), p191o0.N.A1(j11)), iOException, z10);
        }

        public void q(C0807y c0807y, int i10, IOException iOException, boolean z10) {
            p(c0807y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void r(final C0807y c0807y, final B b10, final IOException iOException, final boolean z10) {
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        K.a aVar = this.f3745a;
                        k10.e0(aVar.f3759a, aVar.f3760b, c0807y, b10, iOException, z10);
                    }
                });
            }
        }

        public void s(C0807y c0807y, int i10) {
            t(c0807y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void t(C0807y c0807y, int i10, int i11, C2212t c2212t, int i12, Object obj, long j10, long j11) {
            u(c0807y, new B(i10, i11, c2212t, i12, obj, p191o0.N.A1(j10), p191o0.N.A1(j11)));
        }

        public void u(final C0807y c0807y, final B b10) {
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        K.a aVar = this.f3737a;
                        k10.Z(aVar.f3759a, aVar.f3760b, c0807y, b10);
                    }
                });
            }
        }

        public void v(K k10) {
            for (C0084a c0084a : this.f3761c) {
                if (c0084a.f3763b == k10) {
                    this.f3761c.remove(c0084a);
                }
            }
        }

        public void w(int i10, long j10, long j11) {
            x(new B(1, i10, null, 3, null, p191o0.N.A1(j10), p191o0.N.A1(j11)));
        }

        public void x(final B b10) {
            final D.b bVar = (D.b) AbstractC2240a.e(this.f3760b);
            for (C0084a c0084a : this.f3761c) {
                final K k10 = c0084a.f3763b;
                p191o0.N.d1(c0084a.f3762a, new Runnable() { // from class: J0.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        k10.a0(this.f3755a.f3759a, bVar, b10);
                    }
                });
            }
        }

        public a y(int i10, D.b bVar) {
            return new a(this.f3761c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, D.b bVar) {
            this.f3761c = copyOnWriteArrayList;
            this.f3759a = i10;
            this.f3760b = bVar;
        }
    }

    void S(int i10, D.b bVar, C0807y c0807y, B b10);

    void Z(int i10, D.b bVar, C0807y c0807y, B b10);

    void a0(int i10, D.b bVar, B b10);

    void e0(int i10, D.b bVar, C0807y c0807y, B b10, IOException iOException, boolean z10);

    void j0(int i10, D.b bVar, C0807y c0807y, B b10);

    void k(int i10, D.b bVar, B b10);
}
