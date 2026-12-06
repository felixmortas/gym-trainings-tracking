package A0;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public interface t {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J0.D.b f225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f226c;

        /* JADX INFO: renamed from: A0.t$a$a, reason: collision with other inner class name */
        private static final class C0001a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f227a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public t f228b;

            public C0001a(Handler handler, t tVar) {
                this.f227a = handler;
                this.f228b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void c(a aVar, t tVar, int i10) {
            tVar.b0(aVar.f224a, aVar.f225b);
            tVar.I(aVar.f224a, aVar.f225b, i10);
        }

        public void g(Handler handler, t tVar) {
            AbstractC2240a.e(handler);
            AbstractC2240a.e(tVar);
            this.f226c.add(new C0001a(handler, tVar));
        }

        public void h() {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f222a;
                        tVar.D(aVar.f224a, aVar.f225b);
                    }
                });
            }
        }

        public void i() {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f218a;
                        tVar.h0(aVar.f224a, aVar.f225b);
                    }
                });
            }
        }

        public void j() {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f220a;
                        tVar.V(aVar.f224a, aVar.f225b);
                    }
                });
            }
        }

        public void k(final int i10) {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a.c(this.f213a, tVar, i10);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f210a;
                        tVar.K(aVar.f224a, aVar.f225b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0001a c0001a : this.f226c) {
                final t tVar = c0001a.f228b;
                p191o0.N.d1(c0001a.f227a, new Runnable() { // from class: A0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f216a;
                        tVar.X(aVar.f224a, aVar.f225b);
                    }
                });
            }
        }

        public void n(t tVar) {
            for (C0001a c0001a : this.f226c) {
                if (c0001a.f228b == tVar) {
                    this.f226c.remove(c0001a);
                }
            }
        }

        public a o(int i10, J0.D.b bVar) {
            return new a(this.f226c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, J0.D.b bVar) {
            this.f226c = copyOnWriteArrayList;
            this.f224a = i10;
            this.f225b = bVar;
        }
    }

    void D(int i10, J0.D.b bVar);

    void I(int i10, J0.D.b bVar, int i11);

    void K(int i10, J0.D.b bVar, Exception exc);

    void V(int i10, J0.D.b bVar);

    void X(int i10, J0.D.b bVar);

    void h0(int i10, J0.D.b bVar);

    default void b0(int i10, J0.D.b bVar) {
    }
}
