package androidx.media3.exoplayer.dash;

import J0.a0;
import S0.O;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p152l0.C;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;
import p191o0.B;
import p191o0.N;
import p282v0.A;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.b f14637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f14638b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p334z0.c f14642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f14643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f14646j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TreeMap f14641e = new TreeMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f14640d = N.B(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p044d1.b f14639c = new p044d1.b();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14648b;

        public a(long j10, long j11) {
            this.f14647a = j10;
            this.f14648b = j11;
        }
    }

    public interface b {
        void a(long j10);

        void b();
    }

    public final class c implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f14649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A f14650b = new A();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p016b1.b f14651c = new p016b1.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f14652d = -9223372036854775807L;

        c(O0.b bVar) {
            this.f14649a = a0.l(bVar);
        }

        private p016b1.b g() {
            this.f14651c.g();
            if (this.f14649a.S(this.f14650b, this.f14651c, 0, false) != -4) {
                return null;
            }
            this.f14651c.s();
            return this.f14651c;
        }

        private void k(long j10, long j11) {
            f.this.f14640d.sendMessage(f.this.f14640d.obtainMessage(1, new a(j10, j11)));
        }

        private void l() {
            while (this.f14649a.L(false)) {
                p016b1.b bVarG = g();
                if (bVarG != null) {
                    long j10 = bVarG.f36091f;
                    p152l0.A a10 = f.this.f14639c.a(bVarG);
                    if (a10 != null) {
                        p044d1.a aVar = (p044d1.a) a10.v(0);
                        if (f.h(aVar.f27422a, aVar.f27423b)) {
                            m(j10, aVar);
                        }
                    }
                }
            }
            this.f14649a.s();
        }

        private void m(long j10, p044d1.a aVar) {
            long jF = f.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            k(j10, jF);
        }

        @Override // S0.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            this.f14649a.a(j10, i10, i11, i12, aVar);
            l();
        }

        @Override // S0.O
        public int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) {
            return this.f14649a.f(interfaceC2204k, i10, z10);
        }

        @Override // S0.O
        public void d(C2212t c2212t) {
            this.f14649a.d(c2212t);
        }

        @Override // S0.O
        public void e(B b10, int i10, int i11) {
            this.f14649a.c(b10, i10);
        }

        public boolean h(long j10) {
            return f.this.j(j10);
        }

        public void i(L0.e eVar) {
            long j10 = this.f14652d;
            if (j10 == -9223372036854775807L || eVar.f4372h > j10) {
                this.f14652d = eVar.f4372h;
            }
            f.this.m(eVar);
        }

        public boolean j(L0.e eVar) {
            long j10 = this.f14652d;
            return f.this.n(j10 != -9223372036854775807L && j10 < eVar.f4371g);
        }

        public void n() {
            this.f14649a.T();
        }
    }

    public f(p334z0.c cVar, b bVar, O0.b bVar2) {
        this.f14642f = cVar;
        this.f14638b = bVar;
        this.f14637a = bVar2;
    }

    private Map.Entry e(long j10) {
        return this.f14641e.ceilingEntry(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(p044d1.a aVar) {
        try {
            return N.b1(N.I(aVar.f27426e));
        } catch (C unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j10, long j11) {
        Long l10 = (Long) this.f14641e.get(Long.valueOf(j11));
        if (l10 == null) {
            this.f14641e.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            this.f14641e.put(Long.valueOf(j11), Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        if ("urn:mpeg:dash:event:2012".equals(str)) {
            return "1".equals(str2) || "2".equals(str2) || "3".equals(str2);
        }
        return false;
    }

    private void i() {
        if (this.f14644h) {
            this.f14645i = true;
            this.f14644h = false;
            this.f14638b.b();
        }
    }

    private void l() {
        this.f14638b.a(this.f14643g);
    }

    private void p() {
        Iterator it = this.f14641e.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f14642f.f38976h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f14646j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f14647a, aVar.f14648b);
        return true;
    }

    boolean j(long j10) {
        p334z0.c cVar = this.f14642f;
        boolean z10 = false;
        if (!cVar.f38972d) {
            return false;
        }
        if (this.f14645i) {
            return true;
        }
        Map.Entry entryE = e(cVar.f38976h);
        if (entryE != null && ((Long) entryE.getValue()).longValue() < j10) {
            this.f14643g = ((Long) entryE.getKey()).longValue();
            l();
            z10 = true;
        }
        if (z10) {
            i();
        }
        return z10;
    }

    public c k() {
        return new c(this.f14637a);
    }

    void m(L0.e eVar) {
        this.f14644h = true;
    }

    boolean n(boolean z10) {
        if (!this.f14642f.f38972d) {
            return false;
        }
        if (this.f14645i) {
            return true;
        }
        if (!z10) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f14646j = true;
        this.f14640d.removeCallbacksAndMessages(null);
    }

    public void q(p334z0.c cVar) {
        this.f14645i = false;
        this.f14643g = -9223372036854775807L;
        this.f14642f = cVar;
        p();
    }
}
