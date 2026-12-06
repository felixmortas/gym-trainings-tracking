package A0;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.Y;
import com.google.common.collect.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p152l0.C2208o;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p295w0.x1;

/* JADX INFO: renamed from: A0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0676h implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.c f158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0.k f165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0000h f166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private A f172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C0675g f173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C0675g f174s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f175t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f176u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f177v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f178w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private x1 f179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f180y;

    /* JADX INFO: renamed from: A0.h$b */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f184d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f181a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f182b = AbstractC2202i.f31312d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A.c f183c = I.f109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f185e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f186f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private O0.k f187g = new O0.j();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f188h = 300000;

        public C0676h a(L l10) {
            return new C0676h(this.f182b, this.f183c, l10, this.f181a, this.f184d, this.f185e, this.f186f, this.f187g, this.f188h);
        }

        public b b(Map map) {
            this.f181a.clear();
            if (map != null) {
                this.f181a.putAll(map);
            }
            return this;
        }

        public b c(O0.k kVar) {
            this.f187g = (O0.k) AbstractC2240a.e(kVar);
            return this;
        }

        public b d(boolean z10) {
            this.f184d = z10;
            return this;
        }

        public b e(boolean z10) {
            this.f186f = z10;
            return this;
        }

        public b f(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                AbstractC2240a.a(z10);
            }
            this.f185e = (int[]) iArr.clone();
            return this;
        }

        public b g(UUID uuid, A.c cVar) {
            this.f182b = (UUID) AbstractC2240a.e(uuid);
            this.f183c = (A.c) AbstractC2240a.e(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: A0.h$c */
    private class c implements A.b {
        private c() {
        }

        @Override // A0.A.b
        public void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) AbstractC2240a.e(C0676h.this.f180y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: A0.h$d */
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C0675g c0675g : C0676h.this.f168m) {
                if (c0675g.t(bArr)) {
                    c0675g.z(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A0.h$e */
    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0.h$f */
    class f implements u.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t.a f191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC0681m f192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f193d;

        public f(t.a aVar) {
            this.f191b = aVar;
        }

        public static /* synthetic */ void b(f fVar, C2212t c2212t) {
            if (C0676h.this.f171p == 0 || fVar.f193d) {
                return;
            }
            C0676h c0676h = C0676h.this;
            fVar.f192c = c0676h.t((Looper) AbstractC2240a.e(c0676h.f175t), fVar.f191b, c2212t, false);
            C0676h.this.f169n.add(fVar);
        }

        public static /* synthetic */ void c(f fVar) {
            if (fVar.f193d) {
                return;
            }
            InterfaceC0681m interfaceC0681m = fVar.f192c;
            if (interfaceC0681m != null) {
                interfaceC0681m.e(fVar.f191b);
            }
            C0676h.this.f169n.remove(fVar);
            fVar.f193d = true;
        }

        public void d(final C2212t c2212t) {
            ((Handler) AbstractC2240a.e(C0676h.this.f176u)).post(new Runnable() { // from class: A0.i
                @Override // java.lang.Runnable
                public final void run() {
                    C0676h.f.b(this.f199a, c2212t);
                }
            });
        }

        @Override // A0.u.b
        public void release() {
            p191o0.N.d1((Handler) AbstractC2240a.e(C0676h.this.f176u), new Runnable() { // from class: A0.j
                @Override // java.lang.Runnable
                public final void run() {
                    C0676h.f.c(this.f201a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A0.h$g */
    private class g implements C0675g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f195a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C0675g f196b;

        public g() {
        }

        @Override // A0.C0675g.a
        public void a(Exception exc, boolean z10) {
            this.f196b = null;
            AbstractC1768x abstractC1768xR = AbstractC1768x.r(this.f195a);
            this.f195a.clear();
            c0 it = abstractC1768xR.iterator();
            while (it.hasNext()) {
                ((C0675g) it.next()).B(exc, z10);
            }
        }

        @Override // A0.C0675g.a
        public void b() {
            this.f196b = null;
            AbstractC1768x abstractC1768xR = AbstractC1768x.r(this.f195a);
            this.f195a.clear();
            c0 it = abstractC1768xR.iterator();
            while (it.hasNext()) {
                ((C0675g) it.next()).A();
            }
        }

        @Override // A0.C0675g.a
        public void c(C0675g c0675g) {
            this.f195a.add(c0675g);
            if (this.f196b != null) {
                return;
            }
            this.f196b = c0675g;
            c0675g.F();
        }

        public void d(C0675g c0675g) {
            this.f195a.remove(c0675g);
            if (this.f196b == c0675g) {
                this.f196b = null;
                if (this.f195a.isEmpty()) {
                    return;
                }
                C0675g c0675g2 = (C0675g) this.f195a.iterator().next();
                this.f196b = c0675g2;
                c0675g2.F();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0.h$h, reason: collision with other inner class name */
    class C0000h implements C0675g.b {
        private C0000h() {
        }

        @Override // A0.C0675g.b
        public void a(C0675g c0675g, int i10) {
            if (C0676h.this.f167l != -9223372036854775807L) {
                C0676h.this.f170o.remove(c0675g);
                ((Handler) AbstractC2240a.e(C0676h.this.f176u)).removeCallbacksAndMessages(c0675g);
            }
        }

        @Override // A0.C0675g.b
        public void b(final C0675g c0675g, int i10) {
            if (i10 == 1 && C0676h.this.f171p > 0 && C0676h.this.f167l != -9223372036854775807L) {
                C0676h.this.f170o.add(c0675g);
                ((Handler) AbstractC2240a.e(C0676h.this.f176u)).postAtTime(new Runnable() { // from class: A0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0675g.e(null);
                    }
                }, c0675g, SystemClock.uptimeMillis() + C0676h.this.f167l);
            } else if (i10 == 0) {
                C0676h.this.f168m.remove(c0675g);
                if (C0676h.this.f173r == c0675g) {
                    C0676h.this.f173r = null;
                }
                if (C0676h.this.f174s == c0675g) {
                    C0676h.this.f174s = null;
                }
                C0676h.this.f164i.d(c0675g);
                if (C0676h.this.f167l != -9223372036854775807L) {
                    ((Handler) AbstractC2240a.e(C0676h.this.f176u)).removeCallbacksAndMessages(c0675g);
                    C0676h.this.f170o.remove(c0675g);
                }
            }
            C0676h.this.C();
        }
    }

    private InterfaceC0681m A(int i10, boolean z10) {
        A a10 = (A) AbstractC2240a.e(this.f172q);
        if ((a10.g() == 2 && B.f103d) || p191o0.N.S0(this.f162g, i10) == -1 || a10.g() == 1) {
            return null;
        }
        C0675g c0675g = this.f173r;
        if (c0675g == null) {
            C0675g c0675gX = x(AbstractC1768x.w(), true, null, z10);
            this.f168m.add(c0675gX);
            this.f173r = c0675gX;
        } else {
            c0675g.g(null);
        }
        return this.f173r;
    }

    private void B(Looper looper) {
        if (this.f180y == null) {
            this.f180y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.f172q != null && this.f171p == 0 && this.f168m.isEmpty() && this.f169n.isEmpty()) {
            ((A) AbstractC2240a.e(this.f172q)).release();
            this.f172q = null;
        }
    }

    private void D() {
        c0 it = com.google.common.collect.B.q(this.f170o).iterator();
        while (it.hasNext()) {
            ((InterfaceC0681m) it.next()).e(null);
        }
    }

    private void E() {
        c0 it = com.google.common.collect.B.q(this.f169n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    private void G(InterfaceC0681m interfaceC0681m, t.a aVar) {
        interfaceC0681m.e(aVar);
        if (this.f167l != -9223372036854775807L) {
            interfaceC0681m.e(null);
        }
    }

    private void H(boolean z10) {
        if (z10 && this.f175t == null) {
            p191o0.q.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) AbstractC2240a.e(this.f175t)).getThread()) {
            p191o0.q.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f175t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC0681m t(Looper looper, t.a aVar, C2212t c2212t, boolean z10) {
        List listY;
        B(looper);
        C2208o c2208o = c2212t.f31424r;
        if (c2208o == null) {
            return A(p152l0.B.k(c2212t.f31420n), z10);
        }
        C0675g c0675g = null;
        Object[] objArr = 0;
        if (this.f178w == null) {
            listY = y((C2208o) AbstractC2240a.e(c2208o), this.f157b, false);
            if (listY.isEmpty()) {
                e eVar = new e(this.f157b);
                p191o0.q.d("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new z(new InterfaceC0681m.a(eVar, 6003));
            }
        } else {
            listY = null;
        }
        if (this.f161f) {
            for (C0675g c0675g2 : this.f168m) {
                if (p191o0.N.c(c0675g2.f124a, listY)) {
                    c0675g = c0675g2;
                    break;
                }
            }
        } else {
            c0675g = this.f174s;
        }
        if (c0675g != null) {
            c0675g.g(aVar);
            return c0675g;
        }
        C0675g c0675gX = x(listY, false, aVar, z10);
        if (!this.f161f) {
            this.f174s = c0675gX;
        }
        this.f168m.add(c0675gX);
        return c0675gX;
    }

    private static boolean u(InterfaceC0681m interfaceC0681m) {
        if (interfaceC0681m.getState() != 1) {
            return false;
        }
        Throwable cause = ((InterfaceC0681m.a) AbstractC2240a.e(interfaceC0681m.getError())).getCause();
        return (cause instanceof ResourceBusyException) || x.c(cause);
    }

    private boolean v(C2208o c2208o) {
        if (this.f178w != null) {
            return true;
        }
        if (y(c2208o, this.f157b, true).isEmpty()) {
            if (c2208o.f31352d != 1 || !c2208o.w(0).v(AbstractC2202i.f31310b)) {
                return false;
            }
            p191o0.q.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f157b);
        }
        String str = c2208o.f31351c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return p191o0.N.f33109a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private C0675g w(List list, boolean z10, t.a aVar) {
        AbstractC2240a.e(this.f172q);
        C0675g c0675g = new C0675g(this.f157b, this.f172q, this.f164i, this.f166k, list, this.f177v, this.f163h | z10, z10, this.f178w, this.f160e, this.f159d, (Looper) AbstractC2240a.e(this.f175t), this.f165j, (x1) AbstractC2240a.e(this.f179x));
        c0675g.g(aVar);
        if (this.f167l != -9223372036854775807L) {
            c0675g.g(null);
        }
        return c0675g;
    }

    private C0675g x(List list, boolean z10, t.a aVar, boolean z11) {
        C0675g c0675gW = w(list, z10, aVar);
        if (u(c0675gW) && !this.f170o.isEmpty()) {
            D();
            G(c0675gW, aVar);
            c0675gW = w(list, z10, aVar);
        }
        if (!u(c0675gW) || !z11 || this.f169n.isEmpty()) {
            return c0675gW;
        }
        E();
        if (!this.f170o.isEmpty()) {
            D();
        }
        G(c0675gW, aVar);
        return w(list, z10, aVar);
    }

    private static List y(C2208o c2208o, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(c2208o.f31352d);
        for (int i10 = 0; i10 < c2208o.f31352d; i10++) {
            C2208o.b bVarW = c2208o.w(i10);
            if ((bVarW.v(uuid) || (AbstractC2202i.f31311c.equals(uuid) && bVarW.v(AbstractC2202i.f31310b))) && (bVarW.f31357e != null || z10)) {
                arrayList.add(bVarW);
            }
        }
        return arrayList;
    }

    private synchronized void z(Looper looper) {
        try {
            Looper looper2 = this.f175t;
            if (looper2 == null) {
                this.f175t = looper;
                this.f176u = new Handler(looper);
            } else {
                AbstractC2240a.g(looper2 == looper);
                AbstractC2240a.e(this.f176u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void F(int i10, byte[] bArr) {
        AbstractC2240a.g(this.f168m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            AbstractC2240a.e(bArr);
        }
        this.f177v = i10;
        this.f178w = bArr;
    }

    @Override // A0.u
    public final void a() {
        H(true);
        int i10 = this.f171p;
        this.f171p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f172q == null) {
            A a10 = this.f158c.a(this.f157b);
            this.f172q = a10;
            a10.c(new c());
        } else if (this.f167l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f168m.size(); i11++) {
                ((C0675g) this.f168m.get(i11)).g(null);
            }
        }
    }

    @Override // A0.u
    public u.b b(t.a aVar, C2212t c2212t) {
        AbstractC2240a.g(this.f171p > 0);
        AbstractC2240a.i(this.f175t);
        f fVar = new f(aVar);
        fVar.d(c2212t);
        return fVar;
    }

    @Override // A0.u
    public InterfaceC0681m c(t.a aVar, C2212t c2212t) {
        H(false);
        AbstractC2240a.g(this.f171p > 0);
        AbstractC2240a.i(this.f175t);
        return t(this.f175t, aVar, c2212t, true);
    }

    @Override // A0.u
    public void d(Looper looper, x1 x1Var) {
        z(looper);
        this.f179x = x1Var;
    }

    @Override // A0.u
    public int e(C2212t c2212t) {
        H(false);
        int iG = ((A) AbstractC2240a.e(this.f172q)).g();
        C2208o c2208o = c2212t.f31424r;
        if (c2208o == null) {
            if (p191o0.N.S0(this.f162g, p152l0.B.k(c2212t.f31420n)) == -1) {
                return 0;
            }
        } else if (!v(c2208o)) {
            return 1;
        }
        return iG;
    }

    @Override // A0.u
    public final void release() {
        H(true);
        int i10 = this.f171p - 1;
        this.f171p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f167l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f168m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C0675g) arrayList.get(i11)).e(null);
            }
        }
        E();
        C();
    }

    private C0676h(UUID uuid, A.c cVar, L l10, HashMap map, boolean z10, int[] iArr, boolean z11, O0.k kVar, long j10) {
        AbstractC2240a.e(uuid);
        AbstractC2240a.b(!AbstractC2202i.f31310b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f157b = uuid;
        this.f158c = cVar;
        this.f159d = l10;
        this.f160e = map;
        this.f161f = z10;
        this.f162g = iArr;
        this.f163h = z11;
        this.f165j = kVar;
        this.f164i = new g();
        this.f166k = new C0000h();
        this.f177v = 0;
        this.f168m = new ArrayList();
        this.f169n = Y.h();
        this.f170o = Y.h();
        this.f167l = j10;
    }
}
