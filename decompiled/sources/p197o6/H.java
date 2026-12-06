package p197o6;

import S5.AbstractC0905q;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class H extends AbstractC2263i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33373a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f33374b = new E();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f33376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f33377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f33378f;

    H() {
    }

    private final void v() {
        AbstractC0905q.o(this.f33375c, "Task is not yet complete");
    }

    private final void w() {
        if (this.f33376d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void x() {
        if (this.f33375c) {
            throw C2256b.a(this);
        }
    }

    private final void y() {
        synchronized (this.f33373a) {
            try {
                if (this.f33375c) {
                    this.f33374b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i a(Executor executor, InterfaceC2257c interfaceC2257c) {
        this.f33374b.a(new u(executor, interfaceC2257c));
        y();
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i b(Executor executor, InterfaceC2258d interfaceC2258d) {
        this.f33374b.a(new w(executor, interfaceC2258d));
        y();
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i c(InterfaceC2258d interfaceC2258d) {
        this.f33374b.a(new w(k.f33382a, interfaceC2258d));
        y();
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i d(Executor executor, InterfaceC2259e interfaceC2259e) {
        this.f33374b.a(new y(executor, interfaceC2259e));
        y();
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i e(InterfaceC2259e interfaceC2259e) {
        d(k.f33382a, interfaceC2259e);
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i f(Executor executor, InterfaceC2260f interfaceC2260f) {
        this.f33374b.a(new A(executor, interfaceC2260f));
        y();
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i g(InterfaceC2260f interfaceC2260f) {
        f(k.f33382a, interfaceC2260f);
        return this;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i h(Executor executor, InterfaceC2255a interfaceC2255a) {
        H h10 = new H();
        this.f33374b.a(new q(executor, interfaceC2255a, h10));
        y();
        return h10;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i i(Executor executor, InterfaceC2255a interfaceC2255a) {
        H h10 = new H();
        this.f33374b.a(new s(executor, interfaceC2255a, h10));
        y();
        return h10;
    }

    @Override // p197o6.AbstractC2263i
    public final Exception j() {
        Exception exc;
        synchronized (this.f33373a) {
            exc = this.f33378f;
        }
        return exc;
    }

    @Override // p197o6.AbstractC2263i
    public final Object k() {
        Object obj;
        synchronized (this.f33373a) {
            try {
                v();
                w();
                Exception exc = this.f33378f;
                if (exc != null) {
                    throw new C2261g(exc);
                }
                obj = this.f33377e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p197o6.AbstractC2263i
    public final Object l(Class cls) {
        Object obj;
        synchronized (this.f33373a) {
            try {
                v();
                w();
                if (cls.isInstance(this.f33378f)) {
                    throw ((Throwable) cls.cast(this.f33378f));
                }
                Exception exc = this.f33378f;
                if (exc != null) {
                    throw new C2261g(exc);
                }
                obj = this.f33377e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p197o6.AbstractC2263i
    public final boolean m() {
        return this.f33376d;
    }

    @Override // p197o6.AbstractC2263i
    public final boolean n() {
        boolean z10;
        synchronized (this.f33373a) {
            z10 = this.f33375c;
        }
        return z10;
    }

    @Override // p197o6.AbstractC2263i
    public final boolean o() {
        boolean z10;
        synchronized (this.f33373a) {
            try {
                z10 = false;
                if (this.f33375c && !this.f33376d && this.f33378f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // p197o6.AbstractC2263i
    public final AbstractC2263i p(Executor executor, InterfaceC2262h interfaceC2262h) {
        H h10 = new H();
        this.f33374b.a(new C(executor, interfaceC2262h, h10));
        y();
        return h10;
    }

    public final void q(Exception exc) {
        AbstractC0905q.m(exc, "Exception must not be null");
        synchronized (this.f33373a) {
            x();
            this.f33375c = true;
            this.f33378f = exc;
        }
        this.f33374b.b(this);
    }

    public final void r(Object obj) {
        synchronized (this.f33373a) {
            x();
            this.f33375c = true;
            this.f33377e = obj;
        }
        this.f33374b.b(this);
    }

    public final boolean s() {
        synchronized (this.f33373a) {
            try {
                if (this.f33375c) {
                    return false;
                }
                this.f33375c = true;
                this.f33376d = true;
                this.f33374b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean t(Exception exc) {
        AbstractC0905q.m(exc, "Exception must not be null");
        synchronized (this.f33373a) {
            try {
                if (this.f33375c) {
                    return false;
                }
                this.f33375c = true;
                this.f33378f = exc;
                this.f33374b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean u(Object obj) {
        synchronized (this.f33373a) {
            try {
                if (this.f33375c) {
                    return false;
                }
                this.f33375c = true;
                this.f33377e = obj;
                this.f33374b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
