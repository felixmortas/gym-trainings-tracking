package Tb;

/* JADX INFO: loaded from: classes3.dex */
final class N0 extends B0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ab.d f7700e;

    public N0(Ab.d dVar) {
        this.f7700e = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return p293vb.H.f36859a;
    }

    @Override // Tb.C
    public void u(Throwable th) {
        Ab.d dVar = this.f7700e;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(p293vb.H.f36859a));
    }
}
