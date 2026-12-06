package p308x0;

import android.os.Handler;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;
import p282v0.k;
import p282v0.l;

/* JADX INFO: renamed from: x0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2429x {

    /* JADX INFO: renamed from: x0.x$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f38011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2429x f38012b;

        public a(Handler handler, InterfaceC2429x interfaceC2429x) {
            this.f38011a = interfaceC2429x != null ? (Handler) AbstractC2240a.e(handler) : null;
            this.f38012b = interfaceC2429x;
        }

        public static /* synthetic */ void d(a aVar, k kVar) {
            aVar.getClass();
            kVar.c();
            ((InterfaceC2429x) N.i(aVar.f38012b)).w(kVar);
        }

        public void m(final Exception exc) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37988a.f38012b)).x(exc);
                    }
                });
            }
        }

        public void n(final Exception exc) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37990a.f38012b)).c(exc);
                    }
                });
            }
        }

        public void o(final InterfaceC2430y.a aVar) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37984a.f38012b)).e(aVar);
                    }
                });
            }
        }

        public void p(final InterfaceC2430y.a aVar) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37986a.f38012b)).d(aVar);
                    }
                });
            }
        }

        public void q(final String str, final long j10, final long j11) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37995a.f38012b)).i(str, j10, j11);
                    }
                });
            }
        }

        public void r(final String str) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37999a.f38012b)).h(str);
                    }
                });
            }
        }

        public void s(final k kVar) {
            kVar.c();
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2429x.a.d(this.f38001a, kVar);
                    }
                });
            }
        }

        public void t(final k kVar) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37982a.f38012b)).u(kVar);
                    }
                });
            }
        }

        public void u(final C2212t c2212t, final l lVar) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f37992a.f38012b)).q(c2212t, lVar);
                    }
                });
            }
        }

        public void v(final long j10) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f38003a.f38012b)).m(j10);
                    }
                });
            }
        }

        public void w(final boolean z10) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f38009a.f38012b)).b(z10);
                    }
                });
            }
        }

        public void x(final int i10, final long j10, final long j11) {
            Handler handler = this.f38011a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2429x) N.i(this.f38005a.f38012b)).z(i10, j10, j11);
                    }
                });
            }
        }
    }

    void b(boolean z10);

    void c(Exception exc);

    void d(InterfaceC2430y.a aVar);

    void e(InterfaceC2430y.a aVar);

    void h(String str);

    void i(String str, long j10, long j11);

    void m(long j10);

    void q(C2212t c2212t, l lVar);

    void u(k kVar);

    void w(k kVar);

    void x(Exception exc);

    void z(int i10, long j10, long j11);
}
