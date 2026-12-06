package sc;

import Cc.C0712c;
import io.sentry.ProfilingTraceData;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C2231a;
import nc.C2237g;
import nc.D;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.p;
import nc.r;
import nc.u;
import nc.z;
import p293vb.AbstractC2327e;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements InterfaceC2235e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f35745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f35746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f35748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f35749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f35750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f35751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f35752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f35753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f35754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f35755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private sc.c f35756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile boolean f35760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile sc.c f35761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile f f35762r;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2236f f35763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AtomicInteger f35764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f35765c;

        public a(e eVar, InterfaceC2236f responseCallback) {
            q.g(responseCallback, "responseCallback");
            this.f35765c = eVar;
            this.f35763a = responseCallback;
            this.f35764b = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            q.g(executorService, "executorService");
            p pVarP = this.f35765c.l().p();
            if (oc.e.f33509h && Thread.holdsLock(pVarP)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + pVarP);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f35765c.u(interruptedIOException);
                    this.f35763a.onFailure(this.f35765c, interruptedIOException);
                    this.f35765c.l().p().g(this);
                }
            } catch (Throwable th) {
                this.f35765c.l().p().g(this);
                throw th;
            }
        }

        public final e b() {
            return this.f35765c;
        }

        public final AtomicInteger c() {
            return this.f35764b;
        }

        public final String d() {
            return this.f35765c.q().l().i();
        }

        public final void e(a other) {
            q.g(other, "other");
            this.f35764b = other.f35764b;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            p pVarP;
            String str = "OkHttp " + this.f35765c.v();
            e eVar = this.f35765c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.f35750f.v();
                try {
                    try {
                        z10 = true;
                        try {
                            this.f35763a.onResponse(eVar, eVar.r());
                            pVarP = eVar.l().p();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                xc.j.f38346a.g().k("Callback failure for " + eVar.B(), 4, e10);
                            } else {
                                this.f35763a.onFailure(eVar, e10);
                            }
                            pVarP = eVar.l().p();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                AbstractC2327e.a(iOException, th);
                                this.f35763a.onFailure(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.l().p().g(this);
                        throw th3;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th4) {
                    z10 = false;
                    th = th4;
                }
                pVarP.g(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f35766a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            q.g(referent, "referent");
            this.f35766a = obj;
        }

        public final Object a() {
            return this.f35766a;
        }
    }

    public static final class c extends C0712c {
        c() {
        }

        @Override // Cc.C0712c
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z client, B originalRequest, boolean z10) {
        q.g(client, "client");
        q.g(originalRequest, "originalRequest");
        this.f35745a = client;
        this.f35746b = originalRequest;
        this.f35747c = z10;
        this.f35748d = client.m().b();
        this.f35749e = client.r().a(this);
        c cVar = new c();
        cVar.g(client.h(), TimeUnit.MILLISECONDS);
        this.f35750f = cVar;
        this.f35751g = new AtomicBoolean();
        this.f35759o = true;
    }

    private final IOException A(IOException iOException) {
        if (this.f35755k || !this.f35750f.w()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String B() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f0() ? "canceled " : "");
        sb2.append(this.f35747c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(v());
        return sb2.toString();
    }

    private final IOException e(IOException iOException) {
        Socket socketW;
        boolean z10 = oc.e.f33509h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        f fVar = this.f35754j;
        if (fVar != null) {
            if (z10 && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketW = w();
            }
            if (this.f35754j == null) {
                if (socketW != null) {
                    oc.e.n(socketW);
                }
                this.f35749e.l(this, fVar);
            } else if (socketW != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionA = A(iOException);
        if (iOException == null) {
            this.f35749e.d(this);
            return iOExceptionA;
        }
        r rVar = this.f35749e;
        q.d(iOExceptionA);
        rVar.e(this, iOExceptionA);
        return iOExceptionA;
    }

    private final void f() {
        this.f35752h = xc.j.f38346a.g().i("response.body().close()");
        this.f35749e.f(this);
    }

    private final C2231a h(u uVar) {
        SSLSocketFactory sSLSocketFactoryJ;
        HostnameVerifier hostnameVerifierV;
        C2237g c2237gK;
        if (uVar.j()) {
            sSLSocketFactoryJ = this.f35745a.J();
            hostnameVerifierV = this.f35745a.v();
            c2237gK = this.f35745a.k();
        } else {
            sSLSocketFactoryJ = null;
            hostnameVerifierV = null;
            c2237gK = null;
        }
        return new C2231a(uVar.i(), uVar.n(), this.f35745a.q(), this.f35745a.I(), sSLSocketFactoryJ, hostnameVerifierV, c2237gK, this.f35745a.E(), this.f35745a.D(), this.f35745a.C(), this.f35745a.n(), this.f35745a.F());
    }

    @Override // nc.InterfaceC2235e
    public void Y(InterfaceC2236f responseCallback) {
        q.g(responseCallback, "responseCallback");
        if (!this.f35751g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        f();
        this.f35745a.p().b(new a(this, responseCallback));
    }

    public final void c(f connection) {
        q.g(connection, "connection");
        if (!oc.e.f33509h || Thread.holdsLock(connection)) {
            if (this.f35754j != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f35754j = connection;
            connection.n().add(new b(this, this.f35752h));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    @Override // nc.InterfaceC2235e
    public void cancel() {
        if (this.f35760p) {
            return;
        }
        this.f35760p = true;
        sc.c cVar = this.f35761q;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.f35762r;
        if (fVar != null) {
            fVar.d();
        }
        this.f35749e.g(this);
    }

    @Override // nc.InterfaceC2235e
    public D execute() {
        if (!this.f35751g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f35750f.v();
        f();
        try {
            this.f35745a.p().c(this);
            return r();
        } finally {
            this.f35745a.p().h(this);
        }
    }

    @Override // nc.InterfaceC2235e
    public boolean f0() {
        return this.f35760p;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f35745a, this.f35746b, this.f35747c);
    }

    @Override // nc.InterfaceC2235e
    public B i() {
        return this.f35746b;
    }

    public final void j(B request, boolean z10) {
        q.g(request, "request");
        if (this.f35756l != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f35758n) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f35757m) {
                throw new IllegalStateException("Check failed.");
            }
            H h10 = H.f36859a;
        }
        if (z10) {
            this.f35753i = new d(this.f35748d, h(request.l()), this, this.f35749e);
        }
    }

    public final void k(boolean z10) {
        sc.c cVar;
        synchronized (this) {
            if (!this.f35759o) {
                throw new IllegalStateException("released");
            }
            H h10 = H.f36859a;
        }
        if (z10 && (cVar = this.f35761q) != null) {
            cVar.d();
        }
        this.f35756l = null;
    }

    public final z l() {
        return this.f35745a;
    }

    public final f m() {
        return this.f35754j;
    }

    public final r n() {
        return this.f35749e;
    }

    public final boolean o() {
        return this.f35747c;
    }

    public final sc.c p() {
        return this.f35756l;
    }

    public final B q() {
        return this.f35746b;
    }

    public final D r() {
        ArrayList arrayList = new ArrayList();
        AbstractC2399p.y(arrayList, this.f35745a.w());
        arrayList.add(new tc.j(this.f35745a));
        arrayList.add(new tc.a(this.f35745a.o()));
        arrayList.add(new qc.a(this.f35745a.g()));
        arrayList.add(sc.a.f35712a);
        if (!this.f35747c) {
            AbstractC2399p.y(arrayList, this.f35745a.y());
        }
        arrayList.add(new tc.b(this.f35747c));
        try {
            try {
                D dA = new tc.g(this, arrayList, 0, null, this.f35746b, this.f35745a.l(), this.f35745a.G(), this.f35745a.L()).a(this.f35746b);
                if (f0()) {
                    oc.e.m(dA);
                    throw new IOException("Canceled");
                }
                u(null);
                return dA;
            } catch (IOException e10) {
                IOException iOExceptionU = u(e10);
                q.e(iOExceptionU, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionU;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                u(null);
            }
            throw th;
        }
    }

    public final sc.c s(tc.g chain) throws IOException {
        q.g(chain, "chain");
        synchronized (this) {
            if (!this.f35759o) {
                throw new IllegalStateException("released");
            }
            if (this.f35758n) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f35757m) {
                throw new IllegalStateException("Check failed.");
            }
            H h10 = H.f36859a;
        }
        d dVar = this.f35753i;
        q.d(dVar);
        sc.c cVar = new sc.c(this, this.f35749e, dVar, dVar.a(this.f35745a, chain));
        this.f35756l = cVar;
        this.f35761q = cVar;
        synchronized (this) {
            this.f35757m = true;
            this.f35758n = true;
        }
        if (this.f35760p) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException t(sc.c exchange, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        q.g(exchange, "exchange");
        if (q.b(exchange, this.f35761q)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.f35757m) {
                            if (z10) {
                                this.f35757m = false;
                            }
                            if (z11) {
                                this.f35758n = false;
                            }
                            z14 = this.f35757m;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.f35758n) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.f35757m = false;
                            }
                            if (z11) {
                                this.f35758n = false;
                            }
                            z14 = this.f35757m;
                            if (z14 || this.f35758n) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f35758n && !this.f35759o) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        H h10 = H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    H h11 = H.f36859a;
                }
            }
            if (z12) {
                this.f35761q = null;
                f fVar = this.f35754j;
                if (fVar != null) {
                    fVar.s();
                }
            }
            if (z13) {
                return e(iOException);
            }
        }
        return iOException;
    }

    public final IOException u(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f35759o) {
                    this.f35759o = false;
                    if (!this.f35757m && !this.f35758n) {
                        z10 = true;
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? e(iOException) : iOException;
    }

    public final String v() {
        return this.f35746b.l().p();
    }

    public final Socket w() {
        f fVar = this.f35754j;
        q.d(fVar);
        if (oc.e.f33509h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List listN = fVar.n();
        Iterator it = listN.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (q.b(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i10);
        this.f35754j = null;
        if (listN.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.f35748d.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }

    public final boolean x() {
        d dVar = this.f35753i;
        q.d(dVar);
        return dVar.e();
    }

    public final void y(f fVar) {
        this.f35762r = fVar;
    }

    public final void z() {
        if (this.f35755k) {
            throw new IllegalStateException("Check failed.");
        }
        this.f35755k = true;
        this.f35750f.w();
    }
}
