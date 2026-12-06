package Q0;

import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import p152l0.C2212t;
import p152l0.T;

/* JADX INFO: loaded from: classes.dex */
public interface F {

    public static final class b extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f5914a;

        public b(Throwable th, C2212t c2212t) {
            super(th);
            this.f5914a = c2212t;
        }
    }

    boolean b();

    boolean c();

    void f();

    void h(long j10, long j11);

    boolean i();

    void j(a aVar, Executor executor);

    void k(Surface surface, p191o0.D d10);

    long l(long j10, boolean z10);

    void m(C2212t c2212t);

    void n();

    void o(List list);

    void p(p pVar);

    void q(long j10, long j11);

    boolean r();

    void release();

    void s(int i10, C2212t c2212t);

    void t(boolean z10);

    Surface u();

    void v();

    void w();

    void x(float f10);

    void y();

    void z(boolean z10);

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5913a = new C0129a();

        void a(F f10);

        void b(F f10, T t10);

        void c(F f10);

        /* JADX INFO: renamed from: Q0.F$a$a, reason: collision with other inner class name */
        class C0129a implements a {
            C0129a() {
            }

            @Override // Q0.F.a
            public void a(F f10) {
            }

            @Override // Q0.F.a
            public void c(F f10) {
            }

            @Override // Q0.F.a
            public void b(F f10, T t10) {
            }
        }
    }
}
