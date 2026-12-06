package F0;

import J0.D;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1217d;
import androidx.media3.exoplayer.u0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p152l0.A;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC1217d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private A f2027A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f2028B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a f2029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f2030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f2031t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p016b1.b f2032u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f2033v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p016b1.a f2034w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f2035x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2036y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f2037z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.f2026a);
    }

    private void p0(A a10, List list) {
        for (int i10 = 0; i10 < a10.w(); i10++) {
            C2212t c2212tA = a10.v(i10).a();
            if (c2212tA == null || !this.f2029r.a(c2212tA)) {
                list.add(a10.v(i10));
            } else {
                p016b1.a aVarB = this.f2029r.b(c2212tA);
                byte[] bArr = (byte[]) AbstractC2240a.e(a10.v(i10).t());
                this.f2032u.g();
                this.f2032u.r(bArr.length);
                ((ByteBuffer) N.i(this.f2032u.f36089d)).put(bArr);
                this.f2032u.s();
                A a11 = aVarB.a(this.f2032u);
                if (a11 != null) {
                    p0(a11, list);
                }
            }
        }
    }

    private long q0(long j10) {
        AbstractC2240a.g(j10 != -9223372036854775807L);
        AbstractC2240a.g(this.f2028B != -9223372036854775807L);
        return j10 - this.f2028B;
    }

    private void r0(A a10) {
        Handler handler = this.f2031t;
        if (handler != null) {
            handler.obtainMessage(1, a10).sendToTarget();
        } else {
            s0(a10);
        }
    }

    private void s0(A a10) {
        this.f2030s.p(a10);
    }

    private boolean t0(long j10) {
        boolean z10;
        A a10 = this.f2027A;
        if (a10 == null || (!this.f2033v && a10.f31021b > q0(j10))) {
            z10 = false;
        } else {
            r0(this.f2027A);
            this.f2027A = null;
            z10 = true;
        }
        if (this.f2035x && this.f2027A == null) {
            this.f2036y = true;
        }
        return z10;
    }

    private void u0() {
        if (this.f2035x || this.f2027A != null) {
            return;
        }
        this.f2032u.g();
        p282v0.A aV = V();
        int iM0 = m0(aV, this.f2032u, 0);
        if (iM0 != -4) {
            if (iM0 == -5) {
                this.f2037z = ((C2212t) AbstractC2240a.e(aV.f36293b)).f31425s;
                return;
            }
            return;
        }
        if (this.f2032u.k()) {
            this.f2035x = true;
            return;
        }
        if (this.f2032u.f36091f >= X()) {
            p016b1.b bVar = this.f2032u;
            bVar.f16821j = this.f2037z;
            bVar.s();
            A a10 = ((p016b1.a) N.i(this.f2034w)).a(this.f2032u);
            if (a10 != null) {
                ArrayList arrayList = new ArrayList(a10.w());
                p0(a10, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f2027A = new A(q0(this.f2032u.f36091f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public int a(C2212t c2212t) {
        if (this.f2029r.a(c2212t)) {
            return u0.s(c2212t.f31405K == 0 ? 4 : 2);
        }
        return u0.s(0);
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean b() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f2027A = null;
        this.f2034w = null;
        this.f2028B = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean c() {
        return this.f2036y;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) {
        this.f2027A = null;
        this.f2035x = false;
        this.f2036y = false;
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // androidx.media3.exoplayer.t0
    public void h(long j10, long j11) {
        boolean zT0 = true;
        while (zT0) {
            u0();
            zT0 = t0(j10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        s0((A) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void k0(C2212t[] c2212tArr, long j10, long j11, D.b bVar) {
        this.f2034w = this.f2029r.b(c2212tArr[0]);
        A a10 = this.f2027A;
        if (a10 != null) {
            this.f2027A = a10.o((a10.f31021b + this.f2028B) - j11);
        }
        this.f2028B = j11;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z10) {
        super(5);
        this.f2030s = (b) AbstractC2240a.e(bVar);
        this.f2031t = looper == null ? null : N.z(looper, this);
        this.f2029r = (a) AbstractC2240a.e(aVar);
        this.f2033v = z10;
        this.f2032u = new p016b1.b();
        this.f2028B = -9223372036854775807L;
    }
}
