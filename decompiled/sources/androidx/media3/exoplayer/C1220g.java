package androidx.media3.exoplayer;

import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1220g implements p282v0.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p282v0.G f14697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t0 f14699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p282v0.C f14700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14701e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14702f;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.g$a */
    public interface a {
        void j(p152l0.E e10);
    }

    public C1220g(a aVar, InterfaceC2243d interfaceC2243d) {
        this.f14698b = aVar;
        this.f14697a = new p282v0.G(interfaceC2243d);
    }

    private boolean f(boolean z10) {
        t0 t0Var = this.f14699c;
        if (t0Var == null || t0Var.c()) {
            return true;
        }
        if (z10 && this.f14699c.getState() != 2) {
            return true;
        }
        if (this.f14699c.b()) {
            return false;
        }
        return z10 || this.f14699c.j();
    }

    private void j(boolean z10) {
        if (f(z10)) {
            this.f14701e = true;
            if (this.f14702f) {
                this.f14697a.b();
                return;
            }
            return;
        }
        p282v0.C c10 = (p282v0.C) AbstractC2240a.e(this.f14700d);
        long jH = c10.H();
        if (this.f14701e) {
            if (jH < this.f14697a.H()) {
                this.f14697a.c();
                return;
            } else {
                this.f14701e = false;
                if (this.f14702f) {
                    this.f14697a.b();
                }
            }
        }
        this.f14697a.a(jH);
        p152l0.E e10 = c10.e();
        if (e10.equals(this.f14697a.e())) {
            return;
        }
        this.f14697a.d(e10);
        this.f14698b.j(e10);
    }

    @Override // p282v0.C
    public long H() {
        return this.f14701e ? this.f14697a.H() : ((p282v0.C) AbstractC2240a.e(this.f14700d)).H();
    }

    public void a(t0 t0Var) {
        if (t0Var == this.f14699c) {
            this.f14700d = null;
            this.f14699c = null;
            this.f14701e = true;
        }
    }

    public void b(t0 t0Var) throws C1221h {
        p282v0.C c10;
        p282v0.C cP = t0Var.P();
        if (cP == null || cP == (c10 = this.f14700d)) {
            return;
        }
        if (c10 != null) {
            throw C1221h.f(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f14700d = cP;
        this.f14699c = t0Var;
        cP.d(this.f14697a.e());
    }

    public void c(long j10) {
        this.f14697a.a(j10);
    }

    @Override // p282v0.C
    public void d(p152l0.E e10) {
        p282v0.C c10 = this.f14700d;
        if (c10 != null) {
            c10.d(e10);
            e10 = this.f14700d.e();
        }
        this.f14697a.d(e10);
    }

    @Override // p282v0.C
    public p152l0.E e() {
        p282v0.C c10 = this.f14700d;
        return c10 != null ? c10.e() : this.f14697a.e();
    }

    public void g() {
        this.f14702f = true;
        this.f14697a.b();
    }

    public void h() {
        this.f14702f = false;
        this.f14697a.c();
    }

    public long i(boolean z10) {
        j(z10);
        return H();
    }

    @Override // p282v0.C
    public boolean t() {
        return this.f14701e ? this.f14697a.t() : ((p282v0.C) AbstractC2240a.e(this.f14700d)).t();
    }
}
