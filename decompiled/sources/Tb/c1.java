package Tb;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 extends Yb.B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ThreadLocal f7730e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public c1(Ab.g gVar, Ab.d dVar) {
        d1 d1Var = d1.f7733a;
        super(gVar.d(d1Var) == null ? gVar.i0(d1Var) : gVar, dVar);
        this.f7730e = new ThreadLocal();
        if (dVar.getContext().d(Ab.e.f577J) instanceof G) {
            return;
        }
        Object objC = Yb.J.c(gVar, null);
        Yb.J.a(gVar, objC);
        M0(gVar, objC);
    }

    @Override // Yb.B, Tb.AbstractC0916a
    protected void H0(Object obj) {
        if (this.threadLocalIsSet) {
            p293vb.q qVar = (p293vb.q) this.f7730e.get();
            if (qVar != null) {
                Yb.J.a((Ab.g) qVar.a(), qVar.b());
            }
            this.f7730e.remove();
        }
        Object objA = E.a(obj, this.f9890d);
        Ab.d dVar = this.f9890d;
        Ab.g context = dVar.getContext();
        Object objC = Yb.J.c(context, null);
        c1 c1VarG = objC != Yb.J.f9898a ? F.g(dVar, context, objC) : null;
        try {
            this.f9890d.resumeWith(objA);
            p293vb.H h10 = p293vb.H.f36859a;
        } finally {
            if (c1VarG == null || c1VarG.L0()) {
                Yb.J.a(context, objC);
            }
        }
    }

    public final boolean L0() {
        boolean z10 = this.threadLocalIsSet && this.f7730e.get() == null;
        this.f7730e.remove();
        return !z10;
    }

    public final void M0(Ab.g gVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f7730e.set(p293vb.w.a(gVar, obj));
    }
}
