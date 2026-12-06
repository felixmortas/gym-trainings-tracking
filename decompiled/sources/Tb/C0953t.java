package Tb;

/* JADX INFO: renamed from: Tb.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0953t extends AbstractC0960w0 implements InterfaceC0951s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0955u f7771e;

    public C0953t(InterfaceC0955u interfaceC0955u) {
        this.f7771e = interfaceC0955u;
    }

    @Override // Tb.InterfaceC0951s
    public boolean a(Throwable th) {
        return v().D(th);
    }

    @Override // Tb.InterfaceC0951s
    public InterfaceC0956u0 getParent() {
        return v();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return p293vb.H.f36859a;
    }

    @Override // Tb.C
    public void u(Throwable th) {
        this.f7771e.i1(v());
    }
}
