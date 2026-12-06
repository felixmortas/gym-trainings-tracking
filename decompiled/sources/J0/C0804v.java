package J0;

import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0804v extends AbstractC0784a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f4094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p152l0.x f4095i;

    @Override // J0.AbstractC0784a
    protected void C(p230r0.C c10) {
        D(new e0(this.f4094h, true, false, false, null, e()));
    }

    @Override // J0.D
    public void d(C c10) {
        ((C0803u) c10).m();
    }

    @Override // J0.D
    public synchronized p152l0.x e() {
        return this.f4095i;
    }

    @Override // J0.D
    public C n(D.b bVar, O0.b bVar2, long j10) {
        p152l0.x xVarE = e();
        AbstractC2240a.e(xVarE.f31494b);
        AbstractC2240a.f(xVarE.f31494b.f31588b, "Externally loaded mediaItems require a MIME type.");
        l0.x.h hVar = xVarE.f31494b;
        return new C0803u(hVar.f31587a, hVar.f31588b, null);
    }

    @Override // J0.D
    public synchronized void p(p152l0.x xVar) {
        this.f4095i = xVar;
    }

    private C0804v(p152l0.x xVar, long j10, InterfaceC0802t interfaceC0802t) {
        this.f4095i = xVar;
        this.f4094h = j10;
    }

    @Override // J0.AbstractC0784a
    protected void E() {
    }

    @Override // J0.D
    public void r() {
    }

    /* JADX INFO: renamed from: J0.v$b */
    public static final class b implements D.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f4096c;

        public b(long j10, InterfaceC0802t interfaceC0802t) {
            this.f4096c = j10;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C0804v c(p152l0.x xVar) {
            return new C0804v(xVar, this.f4096c, null);
        }

        @Override // J0.D.a
        public D.a d(O0.k kVar) {
            return this;
        }

        @Override // J0.D.a
        public D.a f(A0.w wVar) {
            return this;
        }
    }
}
