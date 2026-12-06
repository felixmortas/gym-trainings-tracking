package uc;

import Cc.C0714e;
import Cc.C0724o;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.V;
import Cc.X;
import Cc.Y;
import Rb.m;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.B;
import nc.D;
import nc.n;
import nc.t;
import nc.u;
import nc.z;
import tc.i;
import tc.k;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements tc.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f36267h = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f36268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final sc.f f36269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0716g f36270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0715f f36271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final uc.a f36273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t f36274g;

    private abstract class a implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0724o f36275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f36276b;

        public a() {
            this.f36275a = new C0724o(b.this.f36270c.timeout());
        }

        protected final boolean a() {
            return this.f36276b;
        }

        public final void b() {
            if (b.this.f36272e == 6) {
                return;
            }
            if (b.this.f36272e == 5) {
                b.this.r(this.f36275a);
                b.this.f36272e = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f36272e);
            }
        }

        protected final void d(boolean z10) {
            this.f36276b = z10;
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            try {
                return b.this.f36270c.read(sink, j10);
            } catch (IOException e10) {
                b.this.d().z();
                b();
                throw e10;
            }
        }

        @Override // Cc.X
        public Y timeout() {
            return this.f36275a;
        }
    }

    /* JADX INFO: renamed from: uc.b$b, reason: collision with other inner class name */
    private final class C0638b implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0724o f36278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f36279b;

        public C0638b() {
            this.f36278a = new C0724o(b.this.f36271d.timeout());
        }

        @Override // Cc.V
        public void J0(C0714e source, long j10) {
            q.g(source, "source");
            if (this.f36279b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            b.this.f36271d.T0(j10);
            b.this.f36271d.N("\r\n");
            b.this.f36271d.J0(source, j10);
            b.this.f36271d.N("\r\n");
        }

        @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f36279b) {
                return;
            }
            this.f36279b = true;
            b.this.f36271d.N("0\r\n\r\n");
            b.this.r(this.f36278a);
            b.this.f36272e = 3;
        }

        @Override // Cc.V, java.io.Flushable
        public synchronized void flush() {
            if (this.f36279b) {
                return;
            }
            b.this.f36271d.flush();
        }

        @Override // Cc.V
        public Y timeout() {
            return this.f36278a;
        }
    }

    private final class c extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u f36281d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f36282e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f36283f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f36284g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, u url) {
            super();
            q.g(url, "url");
            this.f36284g = bVar;
            this.f36281d = url;
            this.f36282e = -1L;
            this.f36283f = true;
        }

        private final void i() throws ProtocolException {
            if (this.f36282e != -1) {
                this.f36284g.f36270c.Z();
            }
            try {
                this.f36282e = this.f36284g.f36270c.l1();
                String string = m.U0(this.f36284g.f36270c.Z()).toString();
                if (this.f36282e < 0 || (string.length() > 0 && !m.I(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f36282e + string + '\"');
                }
                if (this.f36282e == 0) {
                    this.f36283f = false;
                    b bVar = this.f36284g;
                    bVar.f36274g = bVar.f36273f.a();
                    z zVar = this.f36284g.f36268a;
                    q.d(zVar);
                    n nVarO = zVar.o();
                    u uVar = this.f36281d;
                    t tVar = this.f36284g.f36274g;
                    q.d(tVar);
                    tc.e.f(nVarO, uVar, tVar);
                    b();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f36283f && !oc.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f36284g.d().z();
                b();
            }
            d(true);
        }

        @Override // uc.b.a, Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f36283f) {
                return -1L;
            }
            long j11 = this.f36282e;
            if (j11 == 0 || j11 == -1) {
                i();
                if (!this.f36283f) {
                    return -1L;
                }
            }
            long j12 = super.read(sink, Math.min(j10, this.f36282e));
            if (j12 != -1) {
                this.f36282e -= j12;
                return j12;
            }
            this.f36284g.d().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    private final class e extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f36285d;

        public e(long j10) {
            super();
            this.f36285d = j10;
            if (j10 == 0) {
                b();
            }
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f36285d != 0 && !oc.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.d().z();
                b();
            }
            d(true);
        }

        @Override // uc.b.a, Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f36285d;
            if (j11 == 0) {
                return -1L;
            }
            long j12 = super.read(sink, Math.min(j11, j10));
            if (j12 == -1) {
                b.this.d().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j13 = this.f36285d - j12;
            this.f36285d = j13;
            if (j13 == 0) {
                b();
            }
            return j12;
        }
    }

    private final class f implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0724o f36287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f36288b;

        public f() {
            this.f36287a = new C0724o(b.this.f36271d.timeout());
        }

        @Override // Cc.V
        public void J0(C0714e source, long j10) {
            q.g(source, "source");
            if (this.f36288b) {
                throw new IllegalStateException("closed");
            }
            oc.e.l(source.W0(), 0L, j10);
            b.this.f36271d.J0(source, j10);
        }

        @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f36288b) {
                return;
            }
            this.f36288b = true;
            b.this.r(this.f36287a);
            b.this.f36272e = 3;
        }

        @Override // Cc.V, java.io.Flushable
        public void flush() {
            if (this.f36288b) {
                return;
            }
            b.this.f36271d.flush();
        }

        @Override // Cc.V
        public Y timeout() {
            return this.f36287a;
        }
    }

    private final class g extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f36290d;

        public g() {
            super();
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.f36290d) {
                b();
            }
            d(true);
        }

        @Override // uc.b.a, Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f36290d) {
                return -1L;
            }
            long j11 = super.read(sink, j10);
            if (j11 != -1) {
                return j11;
            }
            this.f36290d = true;
            b();
            return -1L;
        }
    }

    public b(z zVar, sc.f connection, InterfaceC0716g source, InterfaceC0715f sink) {
        q.g(connection, "connection");
        q.g(source, "source");
        q.g(sink, "sink");
        this.f36268a = zVar;
        this.f36269b = connection;
        this.f36270c = source;
        this.f36271d = sink;
        this.f36273f = new uc.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(C0724o c0724o) {
        Y yI = c0724o.i();
        c0724o.j(Y.f1414e);
        yI.a();
        yI.b();
    }

    private final boolean s(B b10) {
        return m.x("chunked", b10.d("Transfer-Encoding"), true);
    }

    private final boolean t(D d10) {
        return m.x("chunked", D.V(d10, "Transfer-Encoding", null, 2, null), true);
    }

    private final V u() {
        if (this.f36272e == 1) {
            this.f36272e = 2;
            return new C0638b();
        }
        throw new IllegalStateException(("state: " + this.f36272e).toString());
    }

    private final X v(u uVar) {
        if (this.f36272e == 4) {
            this.f36272e = 5;
            return new c(this, uVar);
        }
        throw new IllegalStateException(("state: " + this.f36272e).toString());
    }

    private final X w(long j10) {
        if (this.f36272e == 4) {
            this.f36272e = 5;
            return new e(j10);
        }
        throw new IllegalStateException(("state: " + this.f36272e).toString());
    }

    private final V x() {
        if (this.f36272e == 1) {
            this.f36272e = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f36272e).toString());
    }

    private final X y() {
        if (this.f36272e == 4) {
            this.f36272e = 5;
            d().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f36272e).toString());
    }

    public final void A(t headers, String requestLine) {
        q.g(headers, "headers");
        q.g(requestLine, "requestLine");
        if (this.f36272e != 0) {
            throw new IllegalStateException(("state: " + this.f36272e).toString());
        }
        this.f36271d.N(requestLine).N("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f36271d.N(headers.c(i10)).N(": ").N(headers.i(i10)).N("\r\n");
        }
        this.f36271d.N("\r\n");
        this.f36272e = 1;
    }

    @Override // tc.d
    public void a() {
        this.f36271d.flush();
    }

    @Override // tc.d
    public X b(D response) {
        q.g(response, "response");
        if (!tc.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.j0().l());
        }
        long jV = oc.e.v(response);
        return jV != -1 ? w(jV) : y();
    }

    @Override // tc.d
    public long c(D response) {
        q.g(response, "response");
        if (!tc.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return oc.e.v(response);
    }

    @Override // tc.d
    public void cancel() {
        d().d();
    }

    @Override // tc.d
    public sc.f d() {
        return this.f36269b;
    }

    @Override // tc.d
    public V e(B request, long j10) throws ProtocolException {
        q.g(request, "request");
        if (request.a() != null && request.a().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (j10 != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // tc.d
    public void f(B request) {
        q.g(request, "request");
        i iVar = i.f36064a;
        Proxy.Type type = d().A().b().type();
        q.f(type, "connection.route().proxy.type()");
        A(request.f(), iVar.a(request, type));
    }

    @Override // tc.d
    public D.a g(boolean z10) {
        int i10 = this.f36272e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f36272e).toString());
        }
        try {
            k kVarA = k.f36067d.a(this.f36273f.b());
            D.a aVarK = new D.a().p(kVarA.f36068a).g(kVarA.f36069b).m(kVarA.f36070c).k(this.f36273f.a());
            if (z10 && kVarA.f36069b == 100) {
                return null;
            }
            int i11 = kVarA.f36069b;
            if (i11 == 100) {
                this.f36272e = 3;
                return aVarK;
            }
            if (102 > i11 || i11 >= 200) {
                this.f36272e = 4;
                return aVarK;
            }
            this.f36272e = 3;
            return aVarK;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + d().A().a().l().p(), e10);
        }
    }

    @Override // tc.d
    public void h() {
        this.f36271d.flush();
    }

    public final void z(D response) {
        q.g(response, "response");
        long jV = oc.e.v(response);
        if (jV == -1) {
            return;
        }
        X xW = w(jV);
        oc.e.M(xW, ViewDefaults.NUMBER_OF_LINES, TimeUnit.MILLISECONDS);
        xW.close();
    }
}
