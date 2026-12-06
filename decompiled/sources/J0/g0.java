package J0;

import android.net.Uri;
import com.google.common.collect.AbstractC1768x;
import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AbstractC0784a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p230r0.k f4005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r0.g.a f4006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C2212t f4007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f4008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final O0.k f4009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f4010m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p152l0.K f4011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p152l0.x f4012o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p230r0.C f4013p;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0.g.a f4014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private O0.k f4015b = new O0.j();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4016c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f4017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4018e;

        public b(r0.g.a aVar) {
            this.f4014a = (r0.g.a) AbstractC2240a.e(aVar);
        }

        public g0 a(l0.x.k kVar, long j10) {
            return new g0(this.f4018e, kVar, this.f4014a, j10, this.f4015b, this.f4016c, this.f4017d);
        }

        public b b(O0.k kVar) {
            if (kVar == null) {
                kVar = new O0.j();
            }
            this.f4015b = kVar;
            return this;
        }
    }

    @Override // J0.AbstractC0784a
    protected void C(p230r0.C c10) {
        this.f4013p = c10;
        D(this.f4011n);
    }

    @Override // J0.D
    public void d(C c10) {
        ((f0) c10).r();
    }

    @Override // J0.D
    public p152l0.x e() {
        return this.f4012o;
    }

    @Override // J0.D
    public C n(D.b bVar, O0.b bVar2, long j10) {
        return new f0(this.f4005h, this.f4006i, this.f4013p, this.f4007j, this.f4008k, this.f4009l, x(bVar), this.f4010m);
    }

    private g0(String str, l0.x.k kVar, r0.g.a aVar, long j10, O0.k kVar2, boolean z10, Object obj) {
        this.f4006i = aVar;
        this.f4008k = j10;
        this.f4009l = kVar2;
        this.f4010m = z10;
        p152l0.x xVarA = new l0.x.c().h(Uri.EMPTY).c(kVar.f31614a.toString()).f(AbstractC1768x.x(kVar)).g(obj).a();
        this.f4012o = xVarA;
        C2212t.b bVarC0 = new C2212t.b().o0((String) K6.h.a(kVar.f31615b, "text/x-unknown")).e0(kVar.f31616c).q0(kVar.f31617d).m0(kVar.f31618e).c0(kVar.f31619f);
        String str2 = kVar.f31620g;
        this.f4007j = bVarC0.a0(str2 != null ? str2 : str).K();
        this.f4005h = new r0.k.b().i(kVar.f31614a).b(1).a();
        this.f4011n = new e0(j10, true, false, false, null, xVarA);
    }

    @Override // J0.AbstractC0784a
    protected void E() {
    }

    @Override // J0.D
    public void r() {
    }
}
