package sc;

import Cc.AbstractC0722m;
import Cc.AbstractC0723n;
import Cc.C0714e;
import Cc.H;
import Cc.V;
import Cc.X;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.r;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f35717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f35718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f35719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final tc.d f35720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f35723g;

    private final class a extends AbstractC0722m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f35724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f35726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f35728f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, V delegate, long j10) {
            super(delegate);
            q.g(delegate, "delegate");
            this.f35728f = cVar;
            this.f35724b = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f35725c) {
                return iOException;
            }
            this.f35725c = true;
            return this.f35728f.a(this.f35726d, false, true, iOException);
        }

        @Override // Cc.AbstractC0722m, Cc.V
        public void J0(C0714e source, long j10) throws IOException {
            q.g(source, "source");
            if (this.f35727e) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f35724b;
            if (j11 == -1 || this.f35726d + j10 <= j11) {
                try {
                    super.J0(source, j10);
                    this.f35726d += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f35724b + " bytes but received " + (this.f35726d + j10));
        }

        @Override // Cc.AbstractC0722m, Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f35727e) {
                return;
            }
            this.f35727e = true;
            long j10 = this.f35724b;
            if (j10 != -1 && this.f35726d != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // Cc.AbstractC0722m, Cc.V, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    public final class b extends AbstractC0723n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f35729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f35732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35733e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f35734f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, X delegate, long j10) {
            super(delegate);
            q.g(delegate, "delegate");
            this.f35734f = cVar;
            this.f35729a = j10;
            this.f35731c = true;
            if (j10 == 0) {
                a(null);
            }
        }

        public final IOException a(IOException iOException) {
            if (this.f35732d) {
                return iOException;
            }
            this.f35732d = true;
            if (iOException == null && this.f35731c) {
                this.f35731c = false;
                this.f35734f.i().w(this.f35734f.g());
            }
            return this.f35734f.a(this.f35730b, true, false, iOException);
        }

        @Override // Cc.AbstractC0723n, Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f35733e) {
                return;
            }
            this.f35733e = true;
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // Cc.AbstractC0723n, Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            if (this.f35733e) {
                throw new IllegalStateException("closed");
            }
            try {
                long j11 = delegate().read(sink, j10);
                if (this.f35731c) {
                    this.f35731c = false;
                    this.f35734f.i().w(this.f35734f.g());
                }
                if (j11 == -1) {
                    a(null);
                    return -1L;
                }
                long j12 = this.f35730b + j11;
                long j13 = this.f35729a;
                if (j13 != -1 && j12 > j13) {
                    throw new ProtocolException("expected " + this.f35729a + " bytes but received " + j12);
                }
                this.f35730b = j12;
                if (j12 == j13) {
                    a(null);
                }
                return j11;
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    public c(e call, r eventListener, d finder, tc.d codec) {
        q.g(call, "call");
        q.g(eventListener, "eventListener");
        q.g(finder, "finder");
        q.g(codec, "codec");
        this.f35717a = call;
        this.f35718b = eventListener;
        this.f35719c = finder;
        this.f35720d = codec;
        this.f35723g = codec.d();
    }

    private final void u(IOException iOException) {
        this.f35722f = true;
        this.f35719c.h(iOException);
        this.f35720d.d().H(this.f35717a, iOException);
    }

    public final IOException a(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            u(iOException);
        }
        if (z11) {
            if (iOException != null) {
                this.f35718b.s(this.f35717a, iOException);
            } else {
                this.f35718b.q(this.f35717a, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.f35718b.x(this.f35717a, iOException);
            } else {
                this.f35718b.v(this.f35717a, j10);
            }
        }
        return this.f35717a.t(this, z11, z10, iOException);
    }

    public final void b() {
        this.f35720d.cancel();
    }

    public final V c(B request, boolean z10) {
        q.g(request, "request");
        this.f35721e = z10;
        C cA = request.a();
        q.d(cA);
        long jContentLength = cA.contentLength();
        this.f35718b.r(this.f35717a);
        return new a(this, this.f35720d.e(request, jContentLength), jContentLength);
    }

    public final void d() {
        this.f35720d.cancel();
        this.f35717a.t(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f35720d.a();
        } catch (IOException e10) {
            this.f35718b.s(this.f35717a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void f() throws IOException {
        try {
            this.f35720d.h();
        } catch (IOException e10) {
            this.f35718b.s(this.f35717a, e10);
            u(e10);
            throw e10;
        }
    }

    public final e g() {
        return this.f35717a;
    }

    public final f h() {
        return this.f35723g;
    }

    public final r i() {
        return this.f35718b;
    }

    public final d j() {
        return this.f35719c;
    }

    public final boolean k() {
        return this.f35722f;
    }

    public final boolean l() {
        return !q.b(this.f35719c.d().l().i(), this.f35723g.A().a().l().i());
    }

    public final boolean m() {
        return this.f35721e;
    }

    public final Bc.d.AbstractC0018d n() {
        this.f35717a.z();
        return this.f35720d.d().x(this);
    }

    public final void o() {
        this.f35720d.d().z();
    }

    public final void p() {
        this.f35717a.t(this, true, false, null);
    }

    public final E q(D response) throws IOException {
        q.g(response, "response");
        try {
            String strV = D.V(response, "Content-Type", null, 2, null);
            long jC = this.f35720d.c(response);
            return new tc.h(strV, jC, H.d(new b(this, this.f35720d.b(response), jC)));
        } catch (IOException e10) {
            this.f35718b.x(this.f35717a, e10);
            u(e10);
            throw e10;
        }
    }

    public final D.a r(boolean z10) throws IOException {
        try {
            D.a aVarG = this.f35720d.g(z10);
            if (aVarG == null) {
                return aVarG;
            }
            aVarG.l(this);
            return aVarG;
        } catch (IOException e10) {
            this.f35718b.x(this.f35717a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void s(D response) {
        q.g(response, "response");
        this.f35718b.y(this.f35717a, response);
    }

    public final void t() {
        this.f35718b.z(this.f35717a);
    }

    public final void v() {
        a(-1L, true, true, null);
    }

    public final void w(B request) throws IOException {
        q.g(request, "request");
        try {
            this.f35718b.u(this.f35717a);
            this.f35720d.f(request);
            this.f35718b.t(this.f35717a, request);
        } catch (IOException e10) {
            this.f35718b.s(this.f35717a, e10);
            u(e10);
            throw e10;
        }
    }
}
