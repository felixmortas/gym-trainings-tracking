package A0;

import J0.C0807y;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p191o0.AbstractC2240a;
import p191o0.C2248i;
import p191o0.InterfaceC2247h;
import p295w0.x1;

/* JADX INFO: renamed from: A0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C0675g implements InterfaceC0681m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2248i f132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0.k f133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x1 f134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final L f135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p269u0.b f143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InterfaceC0681m.a f144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private A.a f147x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private A.d f148y;

    /* JADX INFO: renamed from: A0.g$a */
    public interface a {
        void a(Exception exc, boolean z10);

        void b();

        void c(C0675g c0675g);
    }

    /* JADX INFO: renamed from: A0.g$b */
    public interface b {
        void a(C0675g c0675g, int i10);

        void b(C0675g c0675g, int i10);
    }

    /* JADX INFO: renamed from: A0.g$c */
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f149a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, M m10) {
            d dVar = (d) message.obj;
            if (!dVar.f152b) {
                return false;
            }
            int i10 = dVar.f155e + 1;
            dVar.f155e = i10;
            if (i10 > C0675g.this.f133j.b(3)) {
                return false;
            }
            long jD = C0675g.this.f133j.d(new O0.k.c(new C0807y(dVar.f151a, m10.f117a, m10.f118b, m10.f119c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f153c, m10.f120d), new J0.B(3), m10.getCause() instanceof IOException ? (IOException) m10.getCause() : new f(m10.getCause()), dVar.f155e));
            if (jD == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f149a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jD);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C0807y.a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f149a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objB = C0675g.this.f135l.b(C0675g.this.f136m, (A.d) dVar.f154d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objB = C0675g.this.f135l.a(C0675g.this.f136m, (A.a) dVar.f154d);
                }
            } catch (M e10) {
                boolean zA = a(message, e10);
                objB = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                p191o0.q.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objB = e11;
            }
            C0675g.this.f133j.c(dVar.f151a);
            synchronized (this) {
                try {
                    if (!this.f149a) {
                        C0675g.this.f138o.obtainMessage(message.what, Pair.create(dVar.f154d, objB)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A0.g$d */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f155e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f151a = j10;
            this.f152b = z10;
            this.f153c = j11;
            this.f154d = obj;
        }
    }

    /* JADX INFO: renamed from: A0.g$e */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                C0675g.this.C(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                C0675g.this.w(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: A0.g$f */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C0675g(UUID uuid, A a10, a aVar, b bVar, List list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap map, L l10, Looper looper, O0.k kVar, x1 x1Var) {
        if (i10 == 1 || i10 == 3) {
            AbstractC2240a.e(bArr);
        }
        this.f136m = uuid;
        this.f126c = aVar;
        this.f127d = bVar;
        this.f125b = a10;
        this.f128e = i10;
        this.f129f = z10;
        this.f130g = z11;
        if (bArr != null) {
            this.f146w = bArr;
            this.f124a = null;
        } else {
            this.f124a = Collections.unmodifiableList((List) AbstractC2240a.e(list));
        }
        this.f131h = map;
        this.f135l = l10;
        this.f132i = new C2248i();
        this.f133j = kVar;
        this.f134k = x1Var;
        this.f139p = 2;
        this.f137n = looper;
        this.f138o = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Object obj, Object obj2) {
        if (obj == this.f148y) {
            if (this.f139p == 2 || u()) {
                this.f148y = null;
                if (obj2 instanceof Exception) {
                    this.f126c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f125b.f((byte[]) obj2);
                    this.f126c.b();
                } catch (Exception e10) {
                    this.f126c.a(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    private boolean D() {
        if (u()) {
            return true;
        }
        try {
            byte[] bArrD = this.f125b.d();
            this.f145v = bArrD;
            this.f125b.h(bArrD, this.f134k);
            this.f143t = this.f125b.i(this.f145v);
            final int i10 = 3;
            this.f139p = 3;
            q(new InterfaceC2247h() { // from class: A0.b
                @Override // p191o0.InterfaceC2247h
                public final void accept(Object obj) {
                    ((t.a) obj).k(i10);
                }
            });
            AbstractC2240a.e(this.f145v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f126c.c(this);
            return false;
        } catch (Exception e10) {
            e = e10;
            if (x.b(e)) {
                this.f126c.c(this);
                return false;
            }
            v(e, 1);
            return false;
        } catch (NoSuchMethodError e11) {
            e = e11;
            if (x.b(e)) {
                this.f126c.c(this);
                return false;
            }
            v(e, 1);
            return false;
        }
    }

    private void E(byte[] bArr, int i10, boolean z10) {
        try {
            this.f147x = this.f125b.m(bArr, this.f124a, i10, this.f131h);
            ((c) p191o0.N.i(this.f142s)).b(2, AbstractC2240a.e(this.f147x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            x(e10, true);
        }
    }

    private boolean G() {
        try {
            this.f125b.e(this.f145v, this.f146w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            v(e10, 1);
            return false;
        }
    }

    private void H() {
        if (Thread.currentThread() != this.f137n.getThread()) {
            p191o0.q.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f137n.getThread().getName(), new IllegalStateException());
        }
    }

    private void q(InterfaceC2247h interfaceC2247h) {
        Iterator it = this.f132i.e().iterator();
        while (it.hasNext()) {
            interfaceC2247h.accept((t.a) it.next());
        }
    }

    private void r(boolean z10) {
        if (this.f130g) {
            return;
        }
        byte[] bArr = (byte[]) p191o0.N.i(this.f145v);
        int i10 = this.f128e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f146w == null || G()) {
                    E(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            AbstractC2240a.e(this.f146w);
            AbstractC2240a.e(this.f145v);
            E(this.f146w, 3, z10);
            return;
        }
        if (this.f146w == null) {
            E(bArr, 1, z10);
            return;
        }
        if (this.f139p == 4 || G()) {
            long jS = s();
            if (this.f128e != 0 || jS > 60) {
                if (jS <= 0) {
                    v(new K(), 2);
                    return;
                } else {
                    this.f139p = 4;
                    q(new InterfaceC2247h() { // from class: A0.f
                        @Override // p191o0.InterfaceC2247h
                        public final void accept(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            p191o0.q.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jS);
            E(bArr, 2, z10);
        }
    }

    private long s() {
        if (!AbstractC2202i.f31312d.equals(this.f136m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) AbstractC2240a.e(O.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean u() {
        int i10 = this.f139p;
        return i10 == 3 || i10 == 4;
    }

    private void v(final Throwable th, int i10) {
        this.f144u = new InterfaceC0681m.a(th, x.a(th, i10));
        p191o0.q.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            q(new InterfaceC2247h() { // from class: A0.e
                @Override // p191o0.InterfaceC2247h
                public final void accept(Object obj) {
                    ((t.a) obj).l((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!x.c(th) && !x.b(th)) {
                throw ((Error) th);
            }
        }
        if (this.f139p != 4) {
            this.f139p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(Object obj, Object obj2) {
        if (obj == this.f147x && u()) {
            this.f147x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                x((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f128e == 3) {
                    this.f125b.l((byte[]) p191o0.N.i(this.f146w), bArr);
                    q(new InterfaceC2247h() { // from class: A0.c
                        @Override // p191o0.InterfaceC2247h
                        public final void accept(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrL = this.f125b.l(this.f145v, bArr);
                int i10 = this.f128e;
                if ((i10 == 2 || (i10 == 0 && this.f146w != null)) && bArrL != null && bArrL.length != 0) {
                    this.f146w = bArrL;
                }
                this.f139p = 4;
                q(new InterfaceC2247h() { // from class: A0.d
                    @Override // p191o0.InterfaceC2247h
                    public final void accept(Object obj3) {
                        ((t.a) obj3).h();
                    }
                });
            } catch (Exception e10) {
                e = e10;
                x(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                x(e, true);
            }
        }
    }

    private void x(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || x.b(th)) {
            this.f126c.c(this);
        } else {
            v(th, z10 ? 1 : 2);
        }
    }

    private void y() {
        if (this.f128e == 0 && this.f139p == 4) {
            p191o0.N.i(this.f145v);
            r(false);
        }
    }

    void A() {
        if (D()) {
            r(true);
        }
    }

    void B(Exception exc, boolean z10) {
        v(exc, z10 ? 1 : 3);
    }

    void F() {
        this.f148y = this.f125b.b();
        ((c) p191o0.N.i(this.f142s)).b(1, AbstractC2240a.e(this.f148y), true);
    }

    @Override // A0.InterfaceC0681m
    public final UUID a() {
        H();
        return this.f136m;
    }

    @Override // A0.InterfaceC0681m
    public boolean b() {
        H();
        return this.f129f;
    }

    @Override // A0.InterfaceC0681m
    public final p269u0.b c() {
        H();
        return this.f143t;
    }

    @Override // A0.InterfaceC0681m
    public void e(t.a aVar) {
        H();
        int i10 = this.f140q;
        if (i10 <= 0) {
            p191o0.q.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f140q = i11;
        if (i11 == 0) {
            this.f139p = 0;
            ((e) p191o0.N.i(this.f138o)).removeCallbacksAndMessages(null);
            ((c) p191o0.N.i(this.f142s)).c();
            this.f142s = null;
            ((HandlerThread) p191o0.N.i(this.f141r)).quit();
            this.f141r = null;
            this.f143t = null;
            this.f144u = null;
            this.f147x = null;
            this.f148y = null;
            byte[] bArr = this.f145v;
            if (bArr != null) {
                this.f125b.k(bArr);
                this.f145v = null;
            }
        }
        if (aVar != null) {
            this.f132i.f(aVar);
            if (this.f132i.c(aVar) == 0) {
                aVar.m();
            }
        }
        this.f127d.b(this, this.f140q);
    }

    @Override // A0.InterfaceC0681m
    public Map f() {
        H();
        byte[] bArr = this.f145v;
        if (bArr == null) {
            return null;
        }
        return this.f125b.a(bArr);
    }

    @Override // A0.InterfaceC0681m
    public void g(t.a aVar) {
        H();
        if (this.f140q < 0) {
            p191o0.q.c("DefaultDrmSession", "Session reference count less than zero: " + this.f140q);
            this.f140q = 0;
        }
        if (aVar != null) {
            this.f132i.b(aVar);
        }
        int i10 = this.f140q + 1;
        this.f140q = i10;
        if (i10 == 1) {
            AbstractC2240a.g(this.f139p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f141r = handlerThread;
            handlerThread.start();
            this.f142s = new c(this.f141r.getLooper());
            if (D()) {
                r(true);
            }
        } else if (aVar != null && u() && this.f132i.c(aVar) == 1) {
            aVar.k(this.f139p);
        }
        this.f127d.a(this, this.f140q);
    }

    @Override // A0.InterfaceC0681m
    public final InterfaceC0681m.a getError() {
        H();
        if (this.f139p == 1) {
            return this.f144u;
        }
        return null;
    }

    @Override // A0.InterfaceC0681m
    public final int getState() {
        H();
        return this.f139p;
    }

    @Override // A0.InterfaceC0681m
    public boolean h(String str) {
        H();
        return this.f125b.j((byte[]) AbstractC2240a.i(this.f145v), str);
    }

    public boolean t(byte[] bArr) {
        H();
        return Arrays.equals(this.f145v, bArr);
    }

    void z(int i10) {
        if (i10 != 2) {
            return;
        }
        y();
    }
}
