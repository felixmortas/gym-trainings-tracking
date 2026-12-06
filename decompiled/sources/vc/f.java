package vc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import com.airbnb.lottie.utils.Utils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final b f36958C = new b(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final m f36959D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f36960A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Set f36961B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f36963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f36964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f36965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final rc.e f36969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final rc.d f36970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final rc.d f36971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final rc.d f36972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final vc.l f36973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f36974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f36975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f36978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final m f36980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private m f36981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f36982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f36983v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36984w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f36985x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Socket f36986y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final vc.j f36987z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f36988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final rc.e f36989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f36990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f36991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC0716g f36992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InterfaceC0715f f36993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f36994g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private vc.l f36995h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f36996i;

        public a(boolean z10, rc.e taskRunner) {
            q.g(taskRunner, "taskRunner");
            this.f36988a = z10;
            this.f36989b = taskRunner;
            this.f36994g = c.f36998b;
            this.f36995h = vc.l.f37100b;
        }

        public final f a() {
            return new f(this);
        }

        public final boolean b() {
            return this.f36988a;
        }

        public final String c() {
            String str = this.f36991d;
            if (str != null) {
                return str;
            }
            q.v("connectionName");
            return null;
        }

        public final c d() {
            return this.f36994g;
        }

        public final int e() {
            return this.f36996i;
        }

        public final vc.l f() {
            return this.f36995h;
        }

        public final InterfaceC0715f g() {
            InterfaceC0715f interfaceC0715f = this.f36993f;
            if (interfaceC0715f != null) {
                return interfaceC0715f;
            }
            q.v("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.f36990c;
            if (socket != null) {
                return socket;
            }
            q.v("socket");
            return null;
        }

        public final InterfaceC0716g i() {
            InterfaceC0716g interfaceC0716g = this.f36992e;
            if (interfaceC0716g != null) {
                return interfaceC0716g;
            }
            q.v("source");
            return null;
        }

        public final rc.e j() {
            return this.f36989b;
        }

        public final a k(c listener) {
            q.g(listener, "listener");
            this.f36994g = listener;
            return this;
        }

        public final a l(int i10) {
            this.f36996i = i10;
            return this;
        }

        public final void m(String str) {
            q.g(str, "<set-?>");
            this.f36991d = str;
        }

        public final void n(InterfaceC0715f interfaceC0715f) {
            q.g(interfaceC0715f, "<set-?>");
            this.f36993f = interfaceC0715f;
        }

        public final void o(Socket socket) {
            q.g(socket, "<set-?>");
            this.f36990c = socket;
        }

        public final void p(InterfaceC0716g interfaceC0716g) {
            q.g(interfaceC0716g, "<set-?>");
            this.f36992e = interfaceC0716g;
        }

        public final a q(Socket socket, String peerName, InterfaceC0716g source, InterfaceC0715f sink) {
            String str;
            q.g(socket, "socket");
            q.g(peerName, "peerName");
            q.g(source, "source");
            q.g(sink, "sink");
            o(socket);
            if (this.f36988a) {
                str = oc.e.f33510i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m(str);
            p(source);
            n(sink);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a() {
            return f.f36959D;
        }

        private b() {
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f36997a = new b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f36998b = new a();

        public static final class a extends c {
            a() {
            }

            @Override // vc.f.c
            public void b(vc.i stream) {
                q.g(stream, "stream");
                stream.d(vc.b.REFUSED_STREAM, null);
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public void a(f connection, m settings) {
            q.g(connection, "connection");
            q.g(settings, "settings");
        }

        public abstract void b(vc.i iVar);
    }

    public static final class e extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37011e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37012f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C0714e f37013g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f37014h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f37015i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, f fVar, int i10, C0714e c0714e, int i11, boolean z11) {
            super(str, z10);
            this.f37011e = fVar;
            this.f37012f = i10;
            this.f37013g = c0714e;
            this.f37014h = i11;
            this.f37015i = z11;
        }

        @Override // rc.a
        public long f() {
            try {
                boolean zA = this.f37011e.f36973l.a(this.f37012f, this.f37013g, this.f37014h, this.f37015i);
                if (zA) {
                    this.f37011e.s1().X(this.f37012f, vc.b.CANCEL);
                }
                if (!zA && !this.f37015i) {
                    return -1L;
                }
                synchronized (this.f37011e) {
                    this.f37011e.f36961B.remove(Integer.valueOf(this.f37012f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: vc.f$f, reason: collision with other inner class name */
    public static final class C0647f extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f37018g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f37019h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0647f(String str, boolean z10, f fVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f37016e = fVar;
            this.f37017f = i10;
            this.f37018g = list;
            this.f37019h = z11;
        }

        @Override // rc.a
        public long f() {
            boolean zC = this.f37016e.f36973l.c(this.f37017f, this.f37018g, this.f37019h);
            if (zC) {
                try {
                    this.f37016e.s1().X(this.f37017f, vc.b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zC && !this.f37019h) {
                return -1L;
            }
            synchronized (this.f37016e) {
                this.f37016e.f36961B.remove(Integer.valueOf(this.f37017f));
            }
            return -1L;
        }
    }

    public static final class g extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37021f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f37022g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, f fVar, int i10, List list) {
            super(str, z10);
            this.f37020e = fVar;
            this.f37021f = i10;
            this.f37022g = list;
        }

        @Override // rc.a
        public long f() {
            if (!this.f37020e.f36973l.b(this.f37021f, this.f37022g)) {
                return -1L;
            }
            try {
                this.f37020e.s1().X(this.f37021f, vc.b.CANCEL);
                synchronized (this.f37020e) {
                    this.f37020e.f36961B.remove(Integer.valueOf(this.f37021f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class h extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37023e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37024f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ vc.b f37025g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, f fVar, int i10, vc.b bVar) {
            super(str, z10);
            this.f37023e = fVar;
            this.f37024f = i10;
            this.f37025g = bVar;
        }

        @Override // rc.a
        public long f() {
            this.f37023e.f36973l.d(this.f37024f, this.f37025g);
            synchronized (this.f37023e) {
                this.f37023e.f36961B.remove(Integer.valueOf(this.f37024f));
                H h10 = H.f36859a;
            }
            return -1L;
        }
    }

    public static final class i extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37026e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, f fVar) {
            super(str, z10);
            this.f37026e = fVar;
        }

        @Override // rc.a
        public long f() {
            this.f37026e.L1(false, 2, 0);
            return -1L;
        }
    }

    public static final class j extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f37028f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, f fVar, long j10) {
            super(str, false, 2, null);
            this.f37027e = fVar;
            this.f37028f = j10;
        }

        @Override // rc.a
        public long f() {
            boolean z10;
            synchronized (this.f37027e) {
                if (this.f37027e.f36975n < this.f37027e.f36974m) {
                    z10 = true;
                } else {
                    this.f37027e.f36974m++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f37027e.B0(null);
                return -1L;
            }
            this.f37027e.L1(false, 1, 0);
            return this.f37028f;
        }
    }

    public static final class k extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37029e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37030f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ vc.b f37031g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, f fVar, int i10, vc.b bVar) {
            super(str, z10);
            this.f37029e = fVar;
            this.f37030f = i10;
            this.f37031g = bVar;
        }

        @Override // rc.a
        public long f() {
            try {
                this.f37029e.M1(this.f37030f, this.f37031g);
                return -1L;
            } catch (IOException e10) {
                this.f37029e.B0(e10);
                return -1L;
            }
        }
    }

    public static final class l extends rc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f37032e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37033f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f37034g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, f fVar, int i10, long j10) {
            super(str, z10);
            this.f37032e = fVar;
            this.f37033f = i10;
            this.f37034g = j10;
        }

        @Override // rc.a
        public long f() {
            try {
                this.f37032e.s1().a0(this.f37033f, this.f37034g);
                return -1L;
            } catch (IOException e10) {
                this.f37032e.B0(e10);
                return -1L;
            }
        }
    }

    static {
        m mVar = new m();
        mVar.h(7, 65535);
        mVar.h(5, 16384);
        f36959D = mVar;
    }

    public f(a builder) {
        q.g(builder, "builder");
        boolean zB = builder.b();
        this.f36962a = zB;
        this.f36963b = builder.d();
        this.f36964c = new LinkedHashMap();
        String strC = builder.c();
        this.f36965d = strC;
        this.f36967f = builder.b() ? 3 : 2;
        rc.e eVarJ = builder.j();
        this.f36969h = eVarJ;
        rc.d dVarI = eVarJ.i();
        this.f36970i = dVarI;
        this.f36971j = eVarJ.i();
        this.f36972k = eVarJ.i();
        this.f36973l = builder.f();
        m mVar = new m();
        if (builder.b()) {
            mVar.h(7, 16777216);
        }
        this.f36980s = mVar;
        m mVar2 = f36959D;
        this.f36981t = mVar2;
        this.f36985x = mVar2.c();
        this.f36986y = builder.h();
        this.f36987z = new vc.j(builder.g(), zB);
        this.f36960A = new d(this, new vc.h(builder.i(), zB));
        this.f36961B = new LinkedHashSet();
        if (builder.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.e());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(IOException iOException) {
        vc.b bVar = vc.b.PROTOCOL_ERROR;
        q0(bVar, bVar, iOException);
    }

    public static /* synthetic */ void H1(f fVar, boolean z10, rc.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar = rc.e.f35391i;
        }
        fVar.G1(z10, eVar);
    }

    private final vc.i u1(int i10, List list, boolean z10) throws Throwable {
        Throwable th;
        boolean z11 = true;
        boolean z12 = !z10;
        synchronized (this.f36987z) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f36967f > 1073741823) {
                                try {
                                    F1(vc.b.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f36968g) {
                                    throw new vc.a();
                                }
                                int i11 = this.f36967f;
                                this.f36967f = i11 + 2;
                                vc.i iVar = new vc.i(i11, this, z12, false, null);
                                if (z10 && this.f36984w < this.f36985x && iVar.r() < iVar.q()) {
                                    z11 = false;
                                }
                                if (iVar.u()) {
                                    this.f36964c.put(Integer.valueOf(i11), iVar);
                                }
                                H h10 = H.f36859a;
                                if (i10 == 0) {
                                    this.f36987z.o(z12, i11, list);
                                } else {
                                    if (this.f36962a) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.f36987z.V(i10, i11, list);
                                }
                                if (z11) {
                                    this.f36987z.flush();
                                }
                                return iVar;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public final boolean A1(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final synchronized vc.i B1(int i10) {
        vc.i iVar;
        iVar = (vc.i) this.f36964c.remove(Integer.valueOf(i10));
        q.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return iVar;
    }

    public final void C1() {
        synchronized (this) {
            long j10 = this.f36977p;
            long j11 = this.f36976o;
            if (j10 < j11) {
                return;
            }
            this.f36976o = j11 + 1;
            this.f36979r = System.nanoTime() + ((long) Utils.SECOND_IN_NANOS);
            H h10 = H.f36859a;
            this.f36970i.i(new i(this.f36965d + " ping", true, this), 0L);
        }
    }

    public final void D1(int i10) {
        this.f36966e = i10;
    }

    public final void E1(m mVar) {
        q.g(mVar, "<set-?>");
        this.f36981t = mVar;
    }

    public final void F1(vc.b statusCode) {
        q.g(statusCode, "statusCode");
        synchronized (this.f36987z) {
            kotlin.jvm.internal.H h10 = new kotlin.jvm.internal.H();
            synchronized (this) {
                if (this.f36968g) {
                    return;
                }
                this.f36968g = true;
                int i10 = this.f36966e;
                h10.f30992a = i10;
                H h11 = H.f36859a;
                this.f36987z.k(i10, statusCode, oc.e.f33502a);
            }
        }
    }

    public final void G1(boolean z10, rc.e taskRunner) {
        q.g(taskRunner, "taskRunner");
        if (z10) {
            this.f36987z.b();
            this.f36987z.Y(this.f36980s);
            int iC = this.f36980s.c();
            if (iC != 65535) {
                this.f36987z.a0(0, iC - 65535);
            }
        }
        taskRunner.i().i(new rc.c(this.f36965d, true, this.f36960A), 0L);
    }

    public final synchronized void I1(long j10) {
        long j11 = this.f36982u + j10;
        this.f36982u = j11;
        long j12 = j11 - this.f36983v;
        if (j12 >= this.f36980s.c() / 2) {
            O1(0, j12);
            this.f36983v += j12;
        }
    }

    public final void J1(int i10, boolean z10, C0714e c0714e, long j10) {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.f36987z.d(z10, i10, c0714e, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.f36984w;
                            j12 = this.f36985x;
                            if (j11 >= j12) {
                                if (!this.f36964c.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                q.e(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.f36987z.v());
                j13 = iMin;
                this.f36984w += j13;
                H h10 = H.f36859a;
            }
            j10 -= j13;
            this.f36987z.d(z10 && j10 == 0, i10, c0714e, iMin);
        }
    }

    public final void K1(int i10, boolean z10, List alternating) {
        q.g(alternating, "alternating");
        this.f36987z.o(z10, i10, alternating);
    }

    public final void L1(boolean z10, int i10, int i11) {
        try {
            this.f36987z.M(z10, i10, i11);
        } catch (IOException e10) {
            B0(e10);
        }
    }

    public final void M1(int i10, vc.b statusCode) {
        q.g(statusCode, "statusCode");
        this.f36987z.X(i10, statusCode);
    }

    public final boolean N0() {
        return this.f36962a;
    }

    public final void N1(int i10, vc.b errorCode) {
        q.g(errorCode, "errorCode");
        this.f36970i.i(new k(this.f36965d + '[' + i10 + "] writeSynReset", true, this, i10, errorCode), 0L);
    }

    public final String O0() {
        return this.f36965d;
    }

    public final void O1(int i10, long j10) {
        this.f36970i.i(new l(this.f36965d + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final int R0() {
        return this.f36966e;
    }

    public final c W0() {
        return this.f36963b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        q0(vc.b.NO_ERROR, vc.b.CANCEL, null);
    }

    public final void flush() {
        this.f36987z.flush();
    }

    public final int g1() {
        return this.f36967f;
    }

    public final m i1() {
        return this.f36980s;
    }

    public final m o1() {
        return this.f36981t;
    }

    public final synchronized vc.i p1(int i10) {
        return (vc.i) this.f36964c.get(Integer.valueOf(i10));
    }

    public final void q0(vc.b connectionCode, vc.b streamCode, IOException iOException) {
        int i10;
        Object[] array;
        q.g(connectionCode, "connectionCode");
        q.g(streamCode, "streamCode");
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            F1(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f36964c.isEmpty()) {
                    array = null;
                } else {
                    array = this.f36964c.values().toArray(new vc.i[0]);
                    this.f36964c.clear();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        vc.i[] iVarArr = (vc.i[]) array;
        if (iVarArr != null) {
            for (vc.i iVar : iVarArr) {
                try {
                    iVar.d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f36987z.close();
        } catch (IOException unused3) {
        }
        try {
            this.f36986y.close();
        } catch (IOException unused4) {
        }
        this.f36970i.n();
        this.f36971j.n();
        this.f36972k.n();
    }

    public final Map q1() {
        return this.f36964c;
    }

    public final long r1() {
        return this.f36985x;
    }

    public final vc.j s1() {
        return this.f36987z;
    }

    public final synchronized boolean t1(long j10) {
        if (this.f36968g) {
            return false;
        }
        return this.f36977p >= this.f36976o || j10 < this.f36979r;
    }

    public final vc.i v1(List requestHeaders, boolean z10) {
        q.g(requestHeaders, "requestHeaders");
        return u1(0, requestHeaders, z10);
    }

    public final void w1(int i10, InterfaceC0716g source, int i11, boolean z10) {
        q.g(source, "source");
        C0714e c0714e = new C0714e();
        long j10 = i11;
        source.l0(j10);
        source.read(c0714e, j10);
        this.f36971j.i(new e(this.f36965d + '[' + i10 + "] onData", true, this, i10, c0714e, i11, z10), 0L);
    }

    public final void x1(int i10, List requestHeaders, boolean z10) {
        q.g(requestHeaders, "requestHeaders");
        this.f36971j.i(new C0647f(this.f36965d + '[' + i10 + "] onHeaders", true, this, i10, requestHeaders, z10), 0L);
    }

    public final void y1(int i10, List requestHeaders) throws Throwable {
        Throwable th;
        q.g(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.f36961B.contains(Integer.valueOf(i10))) {
                    this.f36961B.add(Integer.valueOf(i10));
                    this.f36971j.i(new g(this.f36965d + '[' + i10 + "] onRequest", true, this, i10, requestHeaders), 0L);
                    return;
                }
                try {
                    N1(i10, vc.b.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    public final void z1(int i10, vc.b errorCode) {
        q.g(errorCode, "errorCode");
        this.f36971j.i(new h(this.f36965d + '[' + i10 + "] onReset", true, this, i10, errorCode), 0L);
    }

    public final class d implements vc.h.c, Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final vc.h f36999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f37000b;

        public static final class a extends rc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f37001e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ J f37002f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, f fVar, J j10) {
                super(str, z10);
                this.f37001e = fVar;
                this.f37002f = j10;
            }

            @Override // rc.a
            public long f() {
                this.f37001e.W0().a(this.f37001e, (m) this.f37002f.f30994a);
                return -1L;
            }
        }

        public static final class b extends rc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f37003e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ vc.i f37004f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, f fVar, vc.i iVar) {
                super(str, z10);
                this.f37003e = fVar;
                this.f37004f = iVar;
            }

            @Override // rc.a
            public long f() {
                try {
                    this.f37003e.W0().b(this.f37004f);
                    return -1L;
                } catch (IOException e10) {
                    xc.j.f38346a.g().k("Http2Connection.Listener failure for " + this.f37003e.O0(), 4, e10);
                    try {
                        this.f37004f.d(vc.b.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        public static final class c extends rc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f37005e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f37006f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f37007g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, f fVar, int i10, int i11) {
                super(str, z10);
                this.f37005e = fVar;
                this.f37006f = i10;
                this.f37007g = i11;
            }

            @Override // rc.a
            public long f() {
                this.f37005e.L1(true, this.f37006f, this.f37007g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: vc.f$d$d, reason: collision with other inner class name */
        public static final class C0646d extends rc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f37008e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f37009f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ m f37010g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0646d(String str, boolean z10, d dVar, boolean z11, m mVar) {
                super(str, z10);
                this.f37008e = dVar;
                this.f37009f = z11;
                this.f37010g = mVar;
            }

            @Override // rc.a
            public long f() {
                this.f37008e.m(this.f37009f, this.f37010g);
                return -1L;
            }
        }

        public d(f fVar, vc.h reader) {
            q.g(reader, "reader");
            this.f37000b = fVar;
            this.f36999a = reader;
        }

        @Override // vc.h.c
        public void a(boolean z10, m settings) {
            q.g(settings, "settings");
            this.f37000b.f36970i.i(new C0646d(this.f37000b.O0() + " applyAndAckSettings", true, this, z10, settings), 0L);
        }

        @Override // vc.h.c
        public void b(boolean z10, int i10, int i11, List headerBlock) {
            q.g(headerBlock, "headerBlock");
            if (this.f37000b.A1(i10)) {
                this.f37000b.x1(i10, headerBlock, z10);
                return;
            }
            f fVar = this.f37000b;
            synchronized (fVar) {
                vc.i iVarP1 = fVar.p1(i10);
                if (iVarP1 != null) {
                    H h10 = H.f36859a;
                    iVarP1.x(oc.e.Q(headerBlock), z10);
                    return;
                }
                if (fVar.f36968g) {
                    return;
                }
                if (i10 <= fVar.R0()) {
                    return;
                }
                if (i10 % 2 == fVar.g1() % 2) {
                    return;
                }
                vc.i iVar = new vc.i(i10, fVar, false, z10, oc.e.Q(headerBlock));
                fVar.D1(i10);
                fVar.q1().put(Integer.valueOf(i10), iVar);
                fVar.f36969h.i().i(new b(fVar.O0() + '[' + i10 + "] onStream", true, fVar, iVar), 0L);
            }
        }

        @Override // vc.h.c
        public void c(int i10, long j10) {
            if (i10 == 0) {
                f fVar = this.f37000b;
                synchronized (fVar) {
                    fVar.f36985x = fVar.r1() + j10;
                    q.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                    fVar.notifyAll();
                    H h10 = H.f36859a;
                }
                return;
            }
            vc.i iVarP1 = this.f37000b.p1(i10);
            if (iVarP1 != null) {
                synchronized (iVarP1) {
                    iVarP1.a(j10);
                    H h11 = H.f36859a;
                }
            }
        }

        @Override // vc.h.c
        public void d(boolean z10, int i10, InterfaceC0716g source, int i11) {
            q.g(source, "source");
            if (this.f37000b.A1(i10)) {
                this.f37000b.w1(i10, source, i11, z10);
                return;
            }
            vc.i iVarP1 = this.f37000b.p1(i10);
            if (iVarP1 == null) {
                this.f37000b.N1(i10, vc.b.PROTOCOL_ERROR);
                long j10 = i11;
                this.f37000b.I1(j10);
                source.skip(j10);
                return;
            }
            iVarP1.w(source, i11);
            if (z10) {
                iVarP1.x(oc.e.f33503b, true);
            }
        }

        @Override // vc.h.c
        public void f(int i10, int i11, List requestHeaders) throws Throwable {
            q.g(requestHeaders, "requestHeaders");
            this.f37000b.y1(i11, requestHeaders);
        }

        @Override // vc.h.c
        public void i(int i10, vc.b errorCode) {
            q.g(errorCode, "errorCode");
            if (this.f37000b.A1(i10)) {
                this.f37000b.z1(i10, errorCode);
                return;
            }
            vc.i iVarB1 = this.f37000b.B1(i10);
            if (iVarB1 != null) {
                iVarB1.y(errorCode);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            o();
            return H.f36859a;
        }

        @Override // vc.h.c
        public void j(int i10, vc.b errorCode, C0717h debugData) {
            int i11;
            Object[] array;
            q.g(errorCode, "errorCode");
            q.g(debugData, "debugData");
            debugData.H();
            f fVar = this.f37000b;
            synchronized (fVar) {
                array = fVar.q1().values().toArray(new vc.i[0]);
                fVar.f36968g = true;
                H h10 = H.f36859a;
            }
            for (vc.i iVar : (vc.i[]) array) {
                if (iVar.j() > i10 && iVar.t()) {
                    iVar.y(vc.b.REFUSED_STREAM);
                    this.f37000b.B1(iVar.j());
                }
            }
        }

        @Override // vc.h.c
        public void k(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f37000b.f36970i.i(new c(this.f37000b.O0() + " ping", true, this.f37000b, i10, i11), 0L);
                return;
            }
            f fVar = this.f37000b;
            synchronized (fVar) {
                try {
                    if (i10 == 1) {
                        fVar.f36975n++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            fVar.f36978q++;
                            q.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                            fVar.notifyAll();
                        }
                        H h10 = H.f36859a;
                    } else {
                        fVar.f36977p++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void m(boolean z10, m settings) {
            long jC;
            int i10;
            vc.i[] iVarArr;
            q.g(settings, "settings");
            J j10 = new J();
            vc.j jVarS1 = this.f37000b.s1();
            f fVar = this.f37000b;
            synchronized (jVarS1) {
                synchronized (fVar) {
                    try {
                        m mVarO1 = fVar.o1();
                        if (!z10) {
                            m mVar = new m();
                            mVar.g(mVarO1);
                            mVar.g(settings);
                            settings = mVar;
                        }
                        j10.f30994a = settings;
                        jC = ((long) settings.c()) - ((long) mVarO1.c());
                        iVarArr = (jC == 0 || fVar.q1().isEmpty()) ? null : (vc.i[]) fVar.q1().values().toArray(new vc.i[0]);
                        fVar.E1((m) j10.f30994a);
                        fVar.f36972k.i(new a(fVar.O0() + " onSettings", true, fVar, j10), 0L);
                        H h10 = H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    fVar.s1().a((m) j10.f30994a);
                } catch (IOException e10) {
                    fVar.B0(e10);
                }
                H h11 = H.f36859a;
            }
            if (iVarArr != null) {
                for (vc.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(jC);
                        H h12 = H.f36859a;
                    }
                }
            }
        }

        public void o() throws Throwable {
            vc.b bVar = vc.b.INTERNAL_ERROR;
            try {
                try {
                    this.f36999a.d(this);
                    while (this.f36999a.b(false, this)) {
                    }
                    try {
                        this.f37000b.q0(vc.b.NO_ERROR, vc.b.CANCEL, null);
                        oc.e.m(this.f36999a);
                    } catch (IOException e10) {
                        e = e10;
                        vc.b bVar2 = vc.b.PROTOCOL_ERROR;
                        this.f37000b.q0(bVar2, bVar2, e);
                        oc.e.m(this.f36999a);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f37000b.q0(bVar, bVar, null);
                    oc.e.m(this.f36999a);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (Throwable th2) {
                th = th2;
                this.f37000b.q0(bVar, bVar, null);
                oc.e.m(this.f36999a);
                throw th;
            }
        }

        @Override // vc.h.c
        public void h() {
        }

        @Override // vc.h.c
        public void l(int i10, int i11, int i12, boolean z10) {
        }
    }
}
