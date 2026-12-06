package J0;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 extends AbstractC0791h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f4055l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final D f4056k;

    protected n0(D d10) {
        this.f4056k = d10;
    }

    @Override // J0.AbstractC0791h, J0.AbstractC0784a
    protected final void C(p230r0.C c10) {
        super.C(c10);
        U();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final D.b G(Void r10, D.b bVar) {
        return L(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final long H(Void r10, long j10, D.b bVar) {
        return N(j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final int I(Void r10, int i10) {
        return P(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void J(Void r10, D d10, p152l0.K k10) {
        S(k10);
    }

    protected abstract void S(p152l0.K k10);

    protected final void T() {
        K(f4055l, this.f4056k);
    }

    protected void U() {
        T();
    }

    @Override // J0.D
    public p152l0.x e() {
        return this.f4056k.e();
    }

    @Override // J0.D
    public void p(p152l0.x xVar) {
        this.f4056k.p(xVar);
    }

    @Override // J0.D
    public boolean s() {
        return this.f4056k.s();
    }

    @Override // J0.D
    public p152l0.K t() {
        return this.f4056k.t();
    }

    protected D.b L(D.b bVar) {
        return bVar;
    }

    protected int P(int i10) {
        return i10;
    }

    protected long N(long j10, D.b bVar) {
        return j10;
    }
}
