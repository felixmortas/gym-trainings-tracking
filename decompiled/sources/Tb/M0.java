package Tb;

/* JADX INFO: loaded from: classes3.dex */
final class M0 extends B0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0942n f7699e;

    public M0(C0942n c0942n) {
        this.f7699e = c0942n;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return p293vb.H.f36859a;
    }

    @Override // Tb.C
    public void u(Throwable th) {
        Object objQ = v().Q();
        if (objQ instanceof A) {
            C0942n c0942n = this.f7699e;
            vb.r.a aVar = p293vb.r.f36884b;
            c0942n.resumeWith(p293vb.r.b(p293vb.s.a(((A) objQ).f7657a)));
        } else {
            C0942n c0942n2 = this.f7699e;
            vb.r.a aVar2 = p293vb.r.f36884b;
            c0942n2.resumeWith(p293vb.r.b(D0.h(objQ)));
        }
    }
}
