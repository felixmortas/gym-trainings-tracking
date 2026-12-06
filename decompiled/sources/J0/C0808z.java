package J0;

import java.io.IOException;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0808z implements C, C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D.b f4111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O0.b f4113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private D f4114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C f4115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C.a f4116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f4117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4119i = -9223372036854775807L;

    /* JADX INFO: renamed from: J0.z$a */
    public interface a {
        void a(D.b bVar);

        void b(D.b bVar, IOException iOException);
    }

    public C0808z(D.b bVar, O0.b bVar2, long j10) {
        this.f4111a = bVar;
        this.f4113c = bVar2;
        this.f4112b = j10;
    }

    private long r(long j10) {
        long j11 = this.f4119i;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        C c10 = this.f4115e;
        return c10 != null && c10.a(w10);
    }

    public void c(D.b bVar) {
        long jR = r(this.f4112b);
        C cN = ((D) AbstractC2240a.e(this.f4114d)).n(bVar, this.f4113c, jR);
        this.f4115e = cN;
        if (this.f4116f != null) {
            cN.s(this, jR);
        }
    }

    @Override // J0.C, J0.c0
    public long d() {
        return ((C) p191o0.N.i(this.f4115e)).d();
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        C c10 = this.f4115e;
        return c10 != null && c10.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return ((C) p191o0.N.i(this.f4115e)).f();
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        return ((C) p191o0.N.i(this.f4115e)).g(j10, f10);
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        ((C) p191o0.N.i(this.f4115e)).h(j10);
    }

    public long j() {
        return this.f4119i;
    }

    @Override // J0.C
    public long k(long j10) {
        return ((C) p191o0.N.i(this.f4115e)).k(j10);
    }

    @Override // J0.C
    public long l() {
        return ((C) p191o0.N.i(this.f4115e)).l();
    }

    @Override // J0.C.a
    public void m(C c10) {
        ((C.a) p191o0.N.i(this.f4116f)).m(this);
        a aVar = this.f4117g;
        if (aVar != null) {
            aVar.a(this.f4111a);
        }
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f4119i;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f4112b) ? j10 : j11;
        this.f4119i = -9223372036854775807L;
        return ((C) p191o0.N.i(this.f4115e)).n(xVarArr, zArr, b0VarArr, zArr2, j12);
    }

    public long p() {
        return this.f4112b;
    }

    @Override // J0.C
    public void q() throws IOException {
        try {
            C c10 = this.f4115e;
            if (c10 != null) {
                c10.q();
                return;
            }
            D d10 = this.f4114d;
            if (d10 != null) {
                d10.r();
            }
        } catch (IOException e10) {
            a aVar = this.f4117g;
            if (aVar == null) {
                throw e10;
            }
            if (this.f4118h) {
                return;
            }
            this.f4118h = true;
            aVar.b(this.f4111a, e10);
        }
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f4116f = aVar;
        C c10 = this.f4115e;
        if (c10 != null) {
            c10.s(this, r(this.f4112b));
        }
    }

    @Override // J0.C
    public l0 t() {
        return ((C) p191o0.N.i(this.f4115e)).t();
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        ((C) p191o0.N.i(this.f4115e)).u(j10, z10);
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(C c10) {
        ((C.a) p191o0.N.i(this.f4116f)).b(this);
    }

    public void w(long j10) {
        this.f4119i = j10;
    }

    public void x() {
        if (this.f4115e != null) {
            ((D) AbstractC2240a.e(this.f4114d)).d(this.f4115e);
        }
    }

    public void y(D d10) {
        AbstractC2240a.g(this.f4114d == null);
        this.f4114d = d10;
    }
}
