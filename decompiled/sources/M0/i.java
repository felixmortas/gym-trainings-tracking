package M0;

import J0.D;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1217d;
import androidx.media3.exoplayer.u0;
import com.google.common.collect.AbstractC1768x;
import java.nio.ByteBuffer;
import java.util.Objects;
import p152l0.B;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;
import p205p1.l;
import p205p1.m;
import p205p1.p;
import p205p1.q;
import p282v0.A;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC1217d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private q f4659A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f4660B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Handler f4661C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final h f4662D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final A f4663E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f4664F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f4665G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private C2212t f4666H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f4667I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f4668Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f4669R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f4670S;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p205p1.b f4671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p269u0.f f4672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f4673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f4674u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f4675v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4676w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l f4677x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p f4678y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f4679z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.f4657a);
    }

    private void A0() {
        z0();
        ((l) AbstractC2240a.e(this.f4677x)).release();
        this.f4677x = null;
        this.f4676w = 0;
    }

    private void B0(long j10) {
        boolean zY0 = y0(j10);
        long jD = this.f4673t.d(this.f4668Q);
        if (jD == Long.MIN_VALUE && this.f4664F && !zY0) {
            this.f4665G = true;
        }
        if (jD != Long.MIN_VALUE && jD <= j10) {
            zY0 = true;
        }
        if (zY0) {
            AbstractC1768x abstractC1768xA = this.f4673t.a(j10);
            long jC = this.f4673t.c(j10);
            F0(new p178n0.b(abstractC1768xA, t0(jC)));
            this.f4673t.e(jC);
        }
        this.f4668Q = j10;
    }

    private void C0(long j10) {
        boolean z10;
        this.f4668Q = j10;
        if (this.f4659A == null) {
            ((l) AbstractC2240a.e(this.f4677x)).b(j10);
            try {
                this.f4659A = (q) ((l) AbstractC2240a.e(this.f4677x)).a();
            } catch (m e10) {
                u0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f4679z != null) {
            long jS0 = s0();
            z10 = false;
            while (jS0 <= j10) {
                this.f4660B++;
                jS0 = s0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        q qVar = this.f4659A;
        if (qVar != null) {
            if (qVar.k()) {
                if (!z10 && s0() == Long.MAX_VALUE) {
                    if (this.f4676w == 2) {
                        D0();
                    } else {
                        z0();
                        this.f4665G = true;
                    }
                }
            } else if (qVar.f36097b <= j10) {
                q qVar2 = this.f4679z;
                if (qVar2 != null) {
                    qVar2.q();
                }
                this.f4660B = qVar.a(j10);
                this.f4679z = qVar;
                this.f4659A = null;
                z10 = true;
            }
        }
        if (z10) {
            AbstractC2240a.e(this.f4679z);
            F0(new p178n0.b(this.f4679z.b(j10), t0(r0(j10))));
        }
        if (this.f4676w == 2) {
            return;
        }
        while (!this.f4664F) {
            try {
                p pVar = this.f4678y;
                if (pVar == null) {
                    pVar = (p) ((l) AbstractC2240a.e(this.f4677x)).f();
                    if (pVar == null) {
                        return;
                    } else {
                        this.f4678y = pVar;
                    }
                }
                if (this.f4676w == 1) {
                    pVar.p(4);
                    ((l) AbstractC2240a.e(this.f4677x)).d(pVar);
                    this.f4678y = null;
                    this.f4676w = 2;
                    return;
                }
                int iM0 = m0(this.f4663E, pVar, 0);
                if (iM0 == -4) {
                    if (pVar.k()) {
                        this.f4664F = true;
                        this.f4675v = false;
                    } else {
                        C2212t c2212t = this.f4663E.f36293b;
                        if (c2212t == null) {
                            return;
                        }
                        pVar.f33605j = c2212t.f31425s;
                        pVar.s();
                        this.f4675v &= !pVar.m();
                    }
                    if (!this.f4675v) {
                        ((l) AbstractC2240a.e(this.f4677x)).d(pVar);
                        this.f4678y = null;
                    }
                } else if (iM0 == -3) {
                    return;
                }
            } catch (m e11) {
                u0(e11);
                return;
            }
        }
    }

    private void D0() {
        A0();
        v0();
    }

    private void F0(p178n0.b bVar) {
        Handler handler = this.f4661C;
        if (handler != null) {
            handler.obtainMessage(1, bVar).sendToTarget();
        } else {
            w0(bVar);
        }
    }

    private void p0() {
        AbstractC2240a.h(this.f4670S || Objects.equals(this.f4666H.f31420n, "application/cea-608") || Objects.equals(this.f4666H.f31420n, "application/x-mp4-cea-608") || Objects.equals(this.f4666H.f31420n, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f4666H.f31420n + " samples (expected application/x-media3-cues).");
    }

    private void q0() {
        F0(new p178n0.b(AbstractC1768x.w(), t0(this.f4668Q)));
    }

    private long r0(long j10) {
        int iA = this.f4679z.a(j10);
        if (iA == 0 || this.f4679z.e() == 0) {
            return this.f4679z.f36097b;
        }
        if (iA != -1) {
            return this.f4679z.c(iA - 1);
        }
        q qVar = this.f4679z;
        return qVar.c(qVar.e() - 1);
    }

    private long s0() {
        if (this.f4660B == -1) {
            return Long.MAX_VALUE;
        }
        AbstractC2240a.e(this.f4679z);
        if (this.f4660B >= this.f4679z.e()) {
            return Long.MAX_VALUE;
        }
        return this.f4679z.c(this.f4660B);
    }

    private long t0(long j10) {
        AbstractC2240a.g(j10 != -9223372036854775807L);
        AbstractC2240a.g(this.f4667I != -9223372036854775807L);
        return j10 - this.f4667I;
    }

    private void u0(m mVar) {
        p191o0.q.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f4666H, mVar);
        q0();
        D0();
    }

    private void v0() {
        this.f4675v = true;
        l lVarB = this.f4674u.b((C2212t) AbstractC2240a.e(this.f4666H));
        this.f4677x = lVarB;
        lVarB.e(X());
    }

    private void w0(p178n0.b bVar) {
        this.f4662D.l(bVar.f32378a);
        this.f4662D.s(bVar);
    }

    private static boolean x0(C2212t c2212t) {
        return Objects.equals(c2212t.f31420n, "application/x-media3-cues");
    }

    private boolean y0(long j10) {
        if (this.f4664F || m0(this.f4663E, this.f4672s, 0) != -4) {
            return false;
        }
        if (this.f4672s.k()) {
            this.f4664F = true;
            return false;
        }
        this.f4672s.s();
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(this.f4672s.f36089d);
        p205p1.e eVarA = this.f4671r.a(this.f4672s.f36091f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f4672s.g();
        return this.f4673t.b(eVarA, j10);
    }

    private void z0() {
        this.f4678y = null;
        this.f4660B = -1;
        q qVar = this.f4679z;
        if (qVar != null) {
            qVar.q();
            this.f4679z = null;
        }
        q qVar2 = this.f4659A;
        if (qVar2 != null) {
            qVar2.q();
            this.f4659A = null;
        }
    }

    public void E0(long j10) {
        AbstractC2240a.g(z());
        this.f4669R = j10;
    }

    @Override // androidx.media3.exoplayer.u0
    public int a(C2212t c2212t) {
        if (x0(c2212t) || this.f4674u.a(c2212t)) {
            return u0.s(c2212t.f31405K == 0 ? 4 : 2);
        }
        return B.r(c2212t.f31420n) ? u0.s(1) : u0.s(0);
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean b() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f4666H = null;
        this.f4669R = -9223372036854775807L;
        q0();
        this.f4667I = -9223372036854775807L;
        this.f4668Q = -9223372036854775807L;
        if (this.f4677x != null) {
            A0();
        }
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean c() {
        return this.f4665G;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) {
        this.f4668Q = j10;
        a aVar = this.f4673t;
        if (aVar != null) {
            aVar.clear();
        }
        q0();
        this.f4664F = false;
        this.f4665G = false;
        this.f4669R = -9223372036854775807L;
        C2212t c2212t = this.f4666H;
        if (c2212t == null || x0(c2212t)) {
            return;
        }
        if (this.f4676w != 0) {
            D0();
            return;
        }
        z0();
        l lVar = (l) AbstractC2240a.e(this.f4677x);
        lVar.flush();
        lVar.e(X());
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "TextRenderer";
    }

    @Override // androidx.media3.exoplayer.t0
    public void h(long j10, long j11) {
        if (z()) {
            long j12 = this.f4669R;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                z0();
                this.f4665G = true;
            }
        }
        if (this.f4665G) {
            return;
        }
        if (x0((C2212t) AbstractC2240a.e(this.f4666H))) {
            AbstractC2240a.e(this.f4673t);
            B0(j10);
        } else {
            p0();
            C0(j10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        w0((p178n0.b) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void k0(C2212t[] c2212tArr, long j10, long j11, D.b bVar) {
        this.f4667I = j11;
        C2212t c2212t = c2212tArr[0];
        this.f4666H = c2212t;
        if (x0(c2212t)) {
            this.f4673t = this.f4666H.f31402H == 1 ? new e() : new f();
            return;
        }
        p0();
        if (this.f4677x != null) {
            this.f4676w = 1;
        } else {
            v0();
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.f4662D = (h) AbstractC2240a.e(hVar);
        this.f4661C = looper == null ? null : N.z(looper, this);
        this.f4674u = gVar;
        this.f4671r = new p205p1.b();
        this.f4672s = new p269u0.f(1);
        this.f4663E = new A();
        this.f4669R = -9223372036854775807L;
        this.f4667I = -9223372036854775807L;
        this.f4668Q = -9223372036854775807L;
        this.f4670S = false;
    }
}
