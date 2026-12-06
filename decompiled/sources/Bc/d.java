package Bc;

import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Rb.m;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.A;
import nc.B;
import nc.D;
import nc.H;
import nc.I;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.r;
import nc.z;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements H, Bc.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bc.e f796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2235e f799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private rc.a f800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Bc.g f801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bc.h f802k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private rc.d f803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f804m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AbstractC0018d f805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayDeque f807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f791z = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final List f790A = AbstractC2399p.e(A.HTTP_1_1);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0717h f818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f819c;

        public a(int i10, C0717h c0717h, long j10) {
            this.f817a = i10;
            this.f818b = c0717h;
            this.f819c = j10;
        }

        public final long a() {
            return this.f819c;
        }

        public final int b() {
            return this.f817a;
        }

        public final C0717h c() {
            return this.f818b;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0717h f821b;

        public c(int i10, C0717h data) {
            q.g(data, "data");
            this.f820a = i10;
            this.f821b = data;
        }

        public final C0717h a() {
            return this.f821b;
        }

        public final int b() {
            return this.f820a;
        }
    }

    /* JADX INFO: renamed from: Bc.d$d, reason: collision with other inner class name */
    public static abstract class AbstractC0018d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0716g f823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC0715f f824c;

        public AbstractC0018d(boolean z10, InterfaceC0716g source, InterfaceC0715f sink) {
            q.g(source, "source");
            q.g(sink, "sink");
            this.f822a = z10;
            this.f823b = source;
            this.f824c = sink;
        }

        public final boolean a() {
            return this.f822a;
        }

        public final InterfaceC0715f b() {
            return this.f824c;
        }

        public final InterfaceC0716g d() {
            return this.f823b;
        }
    }

    private final class e extends rc.a {
        public e() {
            super(d.this.f804m + " writer", false, 2, null);
        }

        @Override // rc.a
        public long f() {
            try {
                return d.this.w() ? 0L : -1L;
            } catch (IOException e10) {
                d.this.p(e10, null);
                return -1L;
            }
        }
    }

    public static final class f implements InterfaceC2236f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B f827b;

        f(B b10) {
            this.f827b = b10;
        }

        @Override // nc.InterfaceC2236f
        public void onFailure(InterfaceC2235e call, IOException e10) {
            q.g(call, "call");
            q.g(e10, "e");
            d.this.p(e10, null);
        }

        @Override // nc.InterfaceC2236f
        public void onResponse(InterfaceC2235e call, D response) throws Throwable {
            q.g(call, "call");
            q.g(response, "response");
            sc.c cVarK = response.k();
            try {
                d.this.m(response, cVarK);
                q.d(cVarK);
                AbstractC0018d abstractC0018dN = cVarK.n();
                Bc.e eVarA = Bc.e.f831g.a(response.X());
                d.this.f796e = eVarA;
                if (!d.this.s(eVarA)) {
                    d dVar = d.this;
                    synchronized (dVar) {
                        dVar.f807p.clear();
                        dVar.d(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.r(oc.e.f33510i + " WebSocket " + this.f827b.l().p(), abstractC0018dN);
                    d.this.q().onOpen(d.this, response);
                    d.this.t();
                } catch (Exception e10) {
                    d.this.p(e10, null);
                }
            } catch (IOException e11) {
                d.this.p(e11, response);
                oc.e.m(response);
                if (cVarK != null) {
                    cVarK.v();
                }
            }
        }
    }

    public static final class g extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f829f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, d dVar, long j10) {
            super(str, false, 2, null);
            this.f828e = dVar;
            this.f829f = j10;
        }

        @Override // rc.a
        public long f() {
            this.f828e.x();
            return this.f829f;
        }
    }

    public static final class h extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f830e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, d dVar) {
            super(str, z10);
            this.f830e = dVar;
        }

        @Override // rc.a
        public long f() {
            this.f830e.l();
            return -1L;
        }
    }

    public d(rc.e taskRunner, B originalRequest, I listener, Random random, long j10, Bc.e eVar, long j11) {
        q.g(taskRunner, "taskRunner");
        q.g(originalRequest, "originalRequest");
        q.g(listener, "listener");
        q.g(random, "random");
        this.f792a = originalRequest;
        this.f793b = listener;
        this.f794c = random;
        this.f795d = j10;
        this.f796e = eVar;
        this.f797f = j11;
        this.f803l = taskRunner.i();
        this.f806o = new ArrayDeque();
        this.f807p = new ArrayDeque();
        this.f810s = -1;
        if (!q.b("GET", originalRequest.h())) {
            throw new IllegalArgumentException(("Request must be GET: " + originalRequest.h()).toString());
        }
        C0717h.a aVar = C0717h.f1452d;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        p293vb.H h10 = p293vb.H.f36859a;
        this.f798g = C0717h.a.g(aVar, bArr, 0, 0, 3, null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s(Bc.e eVar) {
        if (!eVar.f837f && eVar.f833b == null) {
            return eVar.f835d == null || new Ob.g(8, 15).contains(eVar.f835d.intValue());
        }
        return false;
    }

    private final void u() {
        if (!oc.e.f33509h || Thread.holdsLock(this)) {
            rc.a aVar = this.f800i;
            if (aVar != null) {
                rc.d.j(this.f803l, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final synchronized boolean v(C0717h c0717h, int i10) {
        if (!this.f812u && !this.f809r) {
            if (this.f808q + ((long) c0717h.H()) > 16777216) {
                d(1001, null);
                return false;
            }
            this.f808q += (long) c0717h.H();
            this.f807p.add(new c(i10, c0717h));
            u();
            return true;
        }
        return false;
    }

    @Override // Bc.g.a
    public void a(String text) {
        q.g(text, "text");
        this.f793b.onMessage(this, text);
    }

    @Override // nc.H
    public boolean b(C0717h bytes) {
        q.g(bytes, "bytes");
        return v(bytes, 2);
    }

    @Override // Bc.g.a
    public synchronized void c(C0717h payload) {
        q.g(payload, "payload");
        this.f815x++;
        this.f816y = false;
    }

    @Override // nc.H
    public boolean d(int i10, String str) {
        return n(i10, str, 60000L);
    }

    @Override // Bc.g.a
    public void e(C0717h bytes) {
        q.g(bytes, "bytes");
        this.f793b.onMessage(this, bytes);
    }

    @Override // Bc.g.a
    public synchronized void f(C0717h payload) {
        try {
            q.g(payload, "payload");
            if (!this.f812u && (!this.f809r || !this.f807p.isEmpty())) {
                this.f806o.add(payload);
                u();
                this.f814w++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Bc.g.a
    public void g(int i10, String reason) {
        AbstractC0018d abstractC0018d;
        Bc.g gVar;
        Bc.h hVar;
        q.g(reason, "reason");
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (this.f810s != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.f810s = i10;
                this.f811t = reason;
                abstractC0018d = null;
                if (this.f809r && this.f807p.isEmpty()) {
                    AbstractC0018d abstractC0018d2 = this.f805n;
                    this.f805n = null;
                    gVar = this.f801j;
                    this.f801j = null;
                    hVar = this.f802k;
                    this.f802k = null;
                    this.f803l.n();
                    abstractC0018d = abstractC0018d2;
                } else {
                    gVar = null;
                    hVar = null;
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f793b.onClosing(this, i10, reason);
            if (abstractC0018d != null) {
                this.f793b.onClosed(this, i10, reason);
            }
        } finally {
            if (abstractC0018d != null) {
                oc.e.m(abstractC0018d);
            }
            if (gVar != null) {
                oc.e.m(gVar);
            }
            if (hVar != null) {
                oc.e.m(hVar);
            }
        }
    }

    public void l() {
        InterfaceC2235e interfaceC2235e = this.f799h;
        q.d(interfaceC2235e);
        interfaceC2235e.cancel();
    }

    public final void m(D response, sc.c cVar) throws ProtocolException {
        q.g(response, "response");
        if (response.j() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.j() + ' ' + response.Y() + '\'');
        }
        String strV = D.V(response, "Connection", null, 2, null);
        if (!m.x("Upgrade", strV, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strV + '\'');
        }
        String strV2 = D.V(response, "Upgrade", null, 2, null);
        if (!m.x("websocket", strV2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strV2 + '\'');
        }
        String strV3 = D.V(response, "Sec-WebSocket-Accept", null, 2, null);
        String strA = C0717h.f1452d.d(this.f798g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").F().a();
        if (q.b(strA, strV3)) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + strV3 + '\'');
    }

    public final synchronized boolean n(int i10, String str, long j10) {
        C0717h c0717hD;
        try {
            Bc.f.f838a.c(i10);
            if (str != null) {
                c0717hD = C0717h.f1452d.d(str);
                if (c0717hD.H() > 123) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                c0717hD = null;
            }
            if (!this.f812u && !this.f809r) {
                this.f809r = true;
                this.f807p.add(new a(i10, c0717hD, j10));
                u();
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o(z client) {
        q.g(client, "client");
        if (this.f792a.d("Sec-WebSocket-Extensions") != null) {
            p(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z zVarC = client.z().l(r.f32958b).S(f790A).c();
        B b10 = this.f792a.i().e("Upgrade", "websocket").e("Connection", "Upgrade").e("Sec-WebSocket-Key", this.f798g).e("Sec-WebSocket-Version", "13").e("Sec-WebSocket-Extensions", "permessage-deflate").b();
        sc.e eVar = new sc.e(zVarC, b10, true);
        this.f799h = eVar;
        q.d(eVar);
        eVar.Y(new f(b10));
    }

    public final void p(Exception e10, D d10) {
        q.g(e10, "e");
        synchronized (this) {
            if (this.f812u) {
                return;
            }
            this.f812u = true;
            AbstractC0018d abstractC0018d = this.f805n;
            this.f805n = null;
            Bc.g gVar = this.f801j;
            this.f801j = null;
            Bc.h hVar = this.f802k;
            this.f802k = null;
            this.f803l.n();
            p293vb.H h10 = p293vb.H.f36859a;
            try {
                this.f793b.onFailure(this, e10, d10);
            } finally {
                if (abstractC0018d != null) {
                    oc.e.m(abstractC0018d);
                }
                if (gVar != null) {
                    oc.e.m(gVar);
                }
                if (hVar != null) {
                    oc.e.m(hVar);
                }
            }
        }
    }

    public final I q() {
        return this.f793b;
    }

    public final void r(String name, AbstractC0018d streams) throws Throwable {
        Throwable th;
        q.g(name, "name");
        q.g(streams, "streams");
        Bc.e eVar = this.f796e;
        q.d(eVar);
        synchronized (this) {
            try {
                this.f804m = name;
                this.f805n = streams;
                this.f802k = new Bc.h(streams.a(), streams.b(), this.f794c, eVar.f832a, eVar.a(streams.a()), this.f797f);
                this.f800i = new e();
                long j10 = this.f795d;
                if (j10 != 0) {
                    try {
                        long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                        this.f803l.i(new g(name + " ping", this, nanos), nanos);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (!this.f807p.isEmpty()) {
                    u();
                }
                p293vb.H h10 = p293vb.H.f36859a;
                this.f801j = new Bc.g(streams.a(), streams.d(), this, eVar.f832a, eVar.a(!streams.a()));
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // nc.H
    public boolean send(String text) {
        q.g(text, "text");
        return v(C0717h.f1452d.d(text), 1);
    }

    public final void t() {
        while (this.f810s == -1) {
            Bc.g gVar = this.f801j;
            q.d(gVar);
            gVar.a();
        }
    }

    public final boolean w() {
        String str;
        Bc.g gVar;
        Bc.h hVar;
        int i10;
        AbstractC0018d abstractC0018d;
        synchronized (this) {
            try {
                if (this.f812u) {
                    return false;
                }
                Bc.h hVar2 = this.f802k;
                Object objPoll = this.f806o.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.f807p.poll();
                    if (objPoll2 instanceof a) {
                        i10 = this.f810s;
                        str = this.f811t;
                        if (i10 != -1) {
                            abstractC0018d = this.f805n;
                            this.f805n = null;
                            gVar = this.f801j;
                            this.f801j = null;
                            hVar = this.f802k;
                            this.f802k = null;
                            this.f803l.n();
                        } else {
                            long jA = ((a) objPoll2).a();
                            this.f803l.i(new h(this.f804m + " cancel", true, this), TimeUnit.MILLISECONDS.toNanos(jA));
                            abstractC0018d = null;
                            gVar = null;
                            hVar = null;
                        }
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        str = null;
                        gVar = null;
                        hVar = null;
                        i10 = -1;
                        abstractC0018d = null;
                    }
                    obj = objPoll2;
                } else {
                    str = null;
                    gVar = null;
                    hVar = null;
                    i10 = -1;
                    abstractC0018d = null;
                }
                p293vb.H h10 = p293vb.H.f36859a;
                try {
                    if (objPoll != null) {
                        q.d(hVar2);
                        hVar2.j((C0717h) objPoll);
                    } else if (obj instanceof c) {
                        c cVar = (c) obj;
                        q.d(hVar2);
                        hVar2.d(cVar.b(), cVar.a());
                        synchronized (this) {
                            this.f808q -= (long) cVar.a().H();
                        }
                    } else {
                        if (!(obj instanceof a)) {
                            throw new AssertionError();
                        }
                        a aVar = (a) obj;
                        q.d(hVar2);
                        hVar2.a(aVar.b(), aVar.c());
                        if (abstractC0018d != null) {
                            I i11 = this.f793b;
                            q.d(str);
                            i11.onClosed(this, i10, str);
                        }
                    }
                    if (abstractC0018d != null) {
                        oc.e.m(abstractC0018d);
                    }
                    if (gVar != null) {
                        oc.e.m(gVar);
                    }
                    if (hVar != null) {
                        oc.e.m(hVar);
                    }
                    return true;
                } catch (Throwable th) {
                    if (abstractC0018d != null) {
                        oc.e.m(abstractC0018d);
                    }
                    if (gVar != null) {
                        oc.e.m(gVar);
                    }
                    if (hVar != null) {
                        oc.e.m(hVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x() {
        synchronized (this) {
            try {
                if (this.f812u) {
                    return;
                }
                Bc.h hVar = this.f802k;
                if (hVar == null) {
                    return;
                }
                int i10 = this.f816y ? this.f813v : -1;
                this.f813v++;
                this.f816y = true;
                p293vb.H h10 = p293vb.H.f36859a;
                if (i10 == -1) {
                    try {
                        hVar.i(C0717h.f1453e);
                        return;
                    } catch (IOException e10) {
                        p(e10, null);
                        return;
                    }
                }
                p(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f795d + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
