package vc;

import Cc.C0712c;
import Cc.C0714e;
import Cc.InterfaceC0716g;
import Cc.V;
import Cc.X;
import Cc.Y;
import io.sentry.ProfilingTraceData;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.t;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f37056o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f37058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f37059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f37060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f37062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f37063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f37065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f37066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f37067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f37068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private vc.b f37069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f37070n;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f37071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0714e f37072b = new C0714e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t f37073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f37074d;

        public b(boolean z10) {
            this.f37071a = z10;
        }

        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            i iVar = i.this;
            synchronized (iVar) {
                try {
                    iVar.s().v();
                    while (iVar.r() >= iVar.q() && !this.f37071a && !this.f37074d && iVar.h() == null) {
                        try {
                            iVar.D();
                        } catch (Throwable th) {
                            iVar.s().C();
                            throw th;
                        }
                    }
                    iVar.s().C();
                    iVar.c();
                    jMin = Math.min(iVar.q() - iVar.r(), this.f37072b.W0());
                    iVar.B(iVar.r() + jMin);
                    z11 = z10 && jMin == this.f37072b.W0();
                    H h10 = H.f36859a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i.this.s().v();
            try {
                i.this.g().J1(i.this.j(), z11, this.f37072b, jMin);
            } finally {
                i.this.s().C();
            }
        }

        @Override // Cc.V
        public void J0(C0714e source, long j10) throws IOException {
            q.g(source, "source");
            i iVar = i.this;
            if (!oc.e.f33509h || !Thread.holdsLock(iVar)) {
                this.f37072b.J0(source, j10);
                while (this.f37072b.W0() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
        }

        public final boolean b() {
            return this.f37074d;
        }

        @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            i iVar = i.this;
            if (oc.e.f33509h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                if (this.f37074d) {
                    return;
                }
                boolean z10 = iVar2.h() == null;
                H h10 = H.f36859a;
                if (!i.this.o().f37071a) {
                    boolean z11 = this.f37072b.W0() > 0;
                    if (this.f37073c != null) {
                        while (this.f37072b.W0() > 0) {
                            a(false);
                        }
                        f fVarG = i.this.g();
                        int iJ = i.this.j();
                        t tVar = this.f37073c;
                        q.d(tVar);
                        fVarG.K1(iJ, z10, oc.e.P(tVar));
                    } else if (z11) {
                        while (this.f37072b.W0() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        i.this.g().J1(i.this.j(), true, null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.f37074d = true;
                    H h11 = H.f36859a;
                }
                i.this.g().flush();
                i.this.b();
            }
        }

        public final boolean d() {
            return this.f37071a;
        }

        @Override // Cc.V, java.io.Flushable
        public void flush() throws IOException {
            i iVar = i.this;
            if (oc.e.f33509h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                iVar2.c();
                H h10 = H.f36859a;
            }
            while (this.f37072b.W0() > 0) {
                a(false);
                i.this.g().flush();
            }
        }

        @Override // Cc.V
        public Y timeout() {
            return i.this.s();
        }
    }

    public final class c implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f37077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0714e f37078c = new C0714e();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0714e f37079d = new C0714e();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private t f37080e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f37081f;

        public c(long j10, boolean z10) {
            this.f37076a = j10;
            this.f37077b = z10;
        }

        private final void k(long j10) {
            i iVar = i.this;
            if (!oc.e.f33509h || !Thread.holdsLock(iVar)) {
                i.this.g().I1(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
        }

        public final boolean a() {
            return this.f37081f;
        }

        public final boolean b() {
            return this.f37077b;
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long jW0;
            i iVar = i.this;
            synchronized (iVar) {
                this.f37081f = true;
                jW0 = this.f37079d.W0();
                this.f37079d.a();
                q.e(iVar, "null cannot be cast to non-null type java.lang.Object");
                iVar.notifyAll();
                H h10 = H.f36859a;
            }
            if (jW0 > 0) {
                k(jW0);
            }
            i.this.b();
        }

        public final void d(InterfaceC0716g source, long j10) throws EOFException {
            boolean z10;
            boolean z11;
            q.g(source, "source");
            i iVar = i.this;
            if (oc.e.f33509h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (i.this) {
                    z10 = this.f37077b;
                    z11 = this.f37079d.W0() + j11 > this.f37076a;
                    H h10 = H.f36859a;
                }
                if (z11) {
                    source.skip(j11);
                    i.this.f(vc.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j11);
                    return;
                }
                long j12 = source.read(this.f37078c, j11);
                if (j12 == -1) {
                    throw new EOFException();
                }
                j11 -= j12;
                i iVar2 = i.this;
                synchronized (iVar2) {
                    try {
                        if (this.f37081f) {
                            this.f37078c.a();
                        } else {
                            boolean z12 = this.f37079d.W0() == 0;
                            this.f37079d.z0(this.f37078c);
                            if (z12) {
                                q.e(iVar2, "null cannot be cast to non-null type java.lang.Object");
                                iVar2.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            k(j10);
        }

        public final void i(boolean z10) {
            this.f37077b = z10;
        }

        public final void j(t tVar) {
            this.f37080e = tVar;
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            IOException iOExceptionI;
            boolean z10;
            long j11;
            q.g(sink, "sink");
            long j12 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            while (true) {
                i iVar = i.this;
                synchronized (iVar) {
                    iVar.m().v();
                    try {
                        if (iVar.h() == null || this.f37077b) {
                            iOExceptionI = null;
                        } else {
                            iOExceptionI = iVar.i();
                            if (iOExceptionI == null) {
                                vc.b bVarH = iVar.h();
                                q.d(bVarH);
                                iOExceptionI = new n(bVarH);
                            }
                        }
                        if (this.f37081f) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.f37079d.W0() > j12) {
                            C0714e c0714e = this.f37079d;
                            j11 = c0714e.read(sink, Math.min(j10, c0714e.W0()));
                            iVar.A(iVar.l() + j11);
                            long jL = iVar.l() - iVar.k();
                            if (iOExceptionI == null && jL >= iVar.g().i1().c() / 2) {
                                iVar.g().O1(iVar.j(), jL);
                                iVar.z(iVar.l());
                            }
                        } else {
                            if (!this.f37077b && iOExceptionI == null) {
                                iVar.D();
                                z10 = true;
                            }
                            j11 = -1;
                        }
                        iVar.m().C();
                        H h10 = H.f36859a;
                    } catch (Throwable th) {
                        iVar.m().C();
                        throw th;
                    }
                    throw th;
                }
                if (!z10) {
                    if (j11 != -1) {
                        return j11;
                    }
                    if (iOExceptionI == null) {
                        return -1L;
                    }
                    throw iOExceptionI;
                }
                j12 = 0;
            }
        }

        @Override // Cc.X
        public Y timeout() {
            return i.this.m();
        }
    }

    public final class d extends C0712c {
        public d() {
        }

        @Override // Cc.C0712c
        protected void B() {
            i.this.f(vc.b.CANCEL);
            i.this.g().C1();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // Cc.C0712c
        protected IOException x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public i(int i10, f connection, boolean z10, boolean z11, t tVar) {
        q.g(connection, "connection");
        this.f37057a = i10;
        this.f37058b = connection;
        this.f37062f = connection.o1().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f37063g = arrayDeque;
        this.f37065i = new c(connection.i1().c(), z11);
        this.f37066j = new b(z10);
        this.f37067k = new d();
        this.f37068l = new d();
        if (tVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(tVar);
        }
    }

    private final boolean e(vc.b bVar, IOException iOException) {
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f37069m != null) {
                return false;
            }
            this.f37069m = bVar;
            this.f37070n = iOException;
            q.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f37065i.b() && this.f37066j.d()) {
                return false;
            }
            H h10 = H.f36859a;
            this.f37058b.B1(this.f37057a);
            return true;
        }
    }

    public final void A(long j10) {
        this.f37059c = j10;
    }

    public final void B(long j10) {
        this.f37061e = j10;
    }

    public final synchronized t C() {
        Object objRemoveFirst;
        this.f37067k.v();
        while (this.f37063g.isEmpty() && this.f37069m == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f37067k.C();
                throw th;
            }
        }
        this.f37067k.C();
        if (this.f37063g.isEmpty()) {
            IOException iOException = this.f37070n;
            if (iOException != null) {
                throw iOException;
            }
            vc.b bVar = this.f37069m;
            q.d(bVar);
            throw new n(bVar);
        }
        objRemoveFirst = this.f37063g.removeFirst();
        q.f(objRemoveFirst, "headersQueue.removeFirst()");
        return (t) objRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            q.e(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final Y E() {
        return this.f37068l;
    }

    public final void a(long j10) {
        this.f37062f += j10;
        if (j10 > 0) {
            q.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean zU;
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.f37065i.b() && this.f37065i.a() && (this.f37066j.d() || this.f37066j.b());
                zU = u();
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(vc.b.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.f37058b.B1(this.f37057a);
        }
    }

    public final void c() throws IOException {
        if (this.f37066j.b()) {
            throw new IOException("stream closed");
        }
        if (this.f37066j.d()) {
            throw new IOException("stream finished");
        }
        if (this.f37069m != null) {
            IOException iOException = this.f37070n;
            if (iOException != null) {
                throw iOException;
            }
            vc.b bVar = this.f37069m;
            q.d(bVar);
            throw new n(bVar);
        }
    }

    public final void d(vc.b rstStatusCode, IOException iOException) {
        q.g(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, iOException)) {
            this.f37058b.M1(this.f37057a, rstStatusCode);
        }
    }

    public final void f(vc.b errorCode) {
        q.g(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.f37058b.N1(this.f37057a, errorCode);
        }
    }

    public final f g() {
        return this.f37058b;
    }

    public final synchronized vc.b h() {
        return this.f37069m;
    }

    public final IOException i() {
        return this.f37070n;
    }

    public final int j() {
        return this.f37057a;
    }

    public final long k() {
        return this.f37060d;
    }

    public final long l() {
        return this.f37059c;
    }

    public final d m() {
        return this.f37067k;
    }

    public final V n() {
        synchronized (this) {
            try {
                if (!this.f37064h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f37066j;
    }

    public final b o() {
        return this.f37066j;
    }

    public final c p() {
        return this.f37065i;
    }

    public final long q() {
        return this.f37062f;
    }

    public final long r() {
        return this.f37061e;
    }

    public final d s() {
        return this.f37068l;
    }

    public final boolean t() {
        return this.f37058b.N0() == ((this.f37057a & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f37069m != null) {
                return false;
            }
            if (this.f37065i.b() || this.f37065i.a()) {
                if ((this.f37066j.d() || this.f37066j.b()) && this.f37064h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Y v() {
        return this.f37067k;
    }

    public final void w(InterfaceC0716g source, int i10) {
        q.g(source, "source");
        if (!oc.e.f33509h || !Thread.holdsLock(this)) {
            this.f37065i.d(source, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(t headers, boolean z10) {
        boolean zU;
        q.g(headers, "headers");
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f37064h && z10) {
                    this.f37065i.j(headers);
                } else {
                    this.f37064h = true;
                    this.f37063g.add(headers);
                }
                if (z10) {
                    this.f37065i.i(true);
                }
                zU = u();
                q.e(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.f37058b.B1(this.f37057a);
    }

    public final synchronized void y(vc.b errorCode) {
        q.g(errorCode, "errorCode");
        if (this.f37069m == null) {
            this.f37069m = errorCode;
            q.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.f37060d = j10;
    }
}
