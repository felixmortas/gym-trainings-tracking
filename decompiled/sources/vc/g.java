package vc;

import Cc.V;
import Cc.X;
import Cc.Y;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.A;
import nc.B;
import nc.D;
import nc.t;
import nc.z;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements tc.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f37035g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f37036h = oc.e.w("connection", DiagnosticsTracker.HOST_KEY, "keep-alive", "proxy-connection", "te", "transfer-encoding", RRWebVideoEvent.JsonKeys.ENCODING, "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f37037i = oc.e.w("connection", DiagnosticsTracker.HOST_KEY, "keep-alive", "proxy-connection", "te", "transfer-encoding", RRWebVideoEvent.JsonKeys.ENCODING, "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sc.f f37038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final tc.g f37039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f37040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i f37041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A f37042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f37043f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a(B request) {
            q.g(request, "request");
            t tVarF = request.f();
            ArrayList arrayList = new ArrayList(tVarF.size() + 4);
            arrayList.add(new c(c.f36925g, request.h()));
            arrayList.add(new c(c.f36926h, tc.i.f36064a.c(request.l())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new c(c.f36928j, strD));
            }
            arrayList.add(new c(c.f36927i, request.l().r()));
            int size = tVarF.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = tVarF.c(i10);
                Locale US = Locale.US;
                q.f(US, "US");
                String lowerCase = strC.toLowerCase(US);
                q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!g.f37036h.contains(lowerCase) || (q.b(lowerCase, "te") && q.b(tVarF.i(i10), "trailers"))) {
                    arrayList.add(new c(lowerCase, tVarF.i(i10)));
                }
            }
            return arrayList;
        }

        public final D.a b(t headerBlock, A protocol) throws ProtocolException {
            q.g(headerBlock, "headerBlock");
            q.g(protocol, "protocol");
            t.a aVar = new t.a();
            int size = headerBlock.size();
            tc.k kVarA = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strC = headerBlock.c(i10);
                String strI = headerBlock.i(i10);
                if (q.b(strC, ":status")) {
                    kVarA = tc.k.f36067d.a("HTTP/1.1 " + strI);
                } else if (!g.f37037i.contains(strC)) {
                    aVar.c(strC, strI);
                }
            }
            if (kVarA != null) {
                return new D.a().p(protocol).g(kVarA.f36069b).m(kVarA.f36070c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private a() {
        }
    }

    public g(z client, sc.f connection, tc.g chain, f http2Connection) {
        q.g(client, "client");
        q.g(connection, "connection");
        q.g(chain, "chain");
        q.g(http2Connection, "http2Connection");
        this.f37038a = connection;
        this.f37039b = chain;
        this.f37040c = http2Connection;
        List listC = client.C();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        this.f37042e = listC.contains(a10) ? a10 : A.HTTP_2;
    }

    @Override // tc.d
    public void a() {
        i iVar = this.f37041d;
        q.d(iVar);
        iVar.n().close();
    }

    @Override // tc.d
    public X b(D response) {
        q.g(response, "response");
        i iVar = this.f37041d;
        q.d(iVar);
        return iVar.p();
    }

    @Override // tc.d
    public long c(D response) {
        q.g(response, "response");
        if (tc.e.b(response)) {
            return oc.e.v(response);
        }
        return 0L;
    }

    @Override // tc.d
    public void cancel() {
        this.f37043f = true;
        i iVar = this.f37041d;
        if (iVar != null) {
            iVar.f(b.CANCEL);
        }
    }

    @Override // tc.d
    public sc.f d() {
        return this.f37038a;
    }

    @Override // tc.d
    public V e(B request, long j10) {
        q.g(request, "request");
        i iVar = this.f37041d;
        q.d(iVar);
        return iVar.n();
    }

    @Override // tc.d
    public void f(B request) throws IOException {
        q.g(request, "request");
        if (this.f37041d != null) {
            return;
        }
        this.f37041d = this.f37040c.v1(f37035g.a(request), request.a() != null);
        if (this.f37043f) {
            i iVar = this.f37041d;
            q.d(iVar);
            iVar.f(b.CANCEL);
            throw new IOException("Canceled");
        }
        i iVar2 = this.f37041d;
        q.d(iVar2);
        Y yV = iVar2.v();
        long jG = this.f37039b.g();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yV.g(jG, timeUnit);
        i iVar3 = this.f37041d;
        q.d(iVar3);
        iVar3.E().g(this.f37039b.j(), timeUnit);
    }

    @Override // tc.d
    public D.a g(boolean z10) throws IOException {
        i iVar = this.f37041d;
        if (iVar == null) {
            throw new IOException("stream wasn't created");
        }
        D.a aVarB = f37035g.b(iVar.C(), this.f37042e);
        if (z10 && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // tc.d
    public void h() {
        this.f37040c.flush();
    }
}
