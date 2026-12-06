package Tb;

/* JADX INFO: renamed from: Tb.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0919b0 extends AbstractC0936k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0917a0 f7727a;

    public C0919b0(InterfaceC0917a0 interfaceC0917a0) {
        this.f7727a = interfaceC0917a0;
    }

    @Override // Tb.AbstractC0938l
    public void a(Throwable th) {
        this.f7727a.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return p293vb.H.f36859a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f7727a + ']';
    }
}
