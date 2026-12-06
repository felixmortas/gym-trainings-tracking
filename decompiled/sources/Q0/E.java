package Q0;

import android.os.Handler;
import android.os.SystemClock;
import p152l0.C2212t;
import p152l0.T;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public interface E {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f5911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final E f5912b;

        public a(Handler handler, E e10) {
            this.f5911a = e10 != null ? (Handler) AbstractC2240a.e(handler) : null;
            this.f5912b = e10;
        }

        public static /* synthetic */ void d(a aVar, p282v0.k kVar) {
            aVar.getClass();
            kVar.c();
            ((E) N.i(aVar.f5912b)).r(kVar);
        }

        public void k(final String str, final long j10, final long j11) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6098a.f5912b)).g(str, j10, j11);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f5909a.f5912b)).f(str);
                    }
                });
            }
        }

        public void m(final p282v0.k kVar) {
            kVar.c();
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        E.a.d(this.f5907a, kVar);
                    }
                });
            }
        }

        public void n(final int i10, final long j10) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6104a.f5912b)).t(i10, j10);
                    }
                });
            }
        }

        public void o(final p282v0.k kVar) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f5902a.f5912b)).y(kVar);
                    }
                });
            }
        }

        public void p(final C2212t c2212t, final p282v0.l lVar) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f5904a.f5912b)).o(c2212t, lVar);
                    }
                });
            }
        }

        public void q(final Object obj) {
            if (this.f5911a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f5911a.post(new Runnable() { // from class: Q0.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6107a.f5912b)).v(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void r(final long j10, final int i10) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6110a.f5912b)).A(j10, i10);
                    }
                });
            }
        }

        public void s(final Exception exc) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6113a.f5912b)).n(exc);
                    }
                });
            }
        }

        public void t(final T t10) {
            Handler handler = this.f5911a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: Q0.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((E) N.i(this.f6102a.f5912b)).a(t10);
                    }
                });
            }
        }
    }

    void A(long j10, int i10);

    void a(T t10);

    void f(String str);

    void g(String str, long j10, long j11);

    void n(Exception exc);

    void o(C2212t c2212t, p282v0.l lVar);

    void r(p282v0.k kVar);

    void t(int i10, long j10);

    void v(Object obj, long j10);

    void y(p282v0.k kVar);
}
