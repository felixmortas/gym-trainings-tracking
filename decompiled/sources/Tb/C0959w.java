package Tb;

/* JADX INFO: renamed from: Tb.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0959w extends C0 implements InterfaceC0957v {
    public C0959w(InterfaceC0956u0 interfaceC0956u0) {
        super(true);
        T(interfaceC0956u0);
    }

    @Override // Tb.C0
    public boolean N() {
        return true;
    }

    @Override // Tb.InterfaceC0957v
    public boolean a0(Throwable th) {
        return g0(new A(th, false, 2, null));
    }

    @Override // Tb.InterfaceC0957v
    public boolean b0(Object obj) {
        return g0(obj);
    }

    @Override // Tb.Q
    public Object v(Ab.d dVar) throws Throwable {
        Object objU = u(dVar);
        Bb.b.e();
        return objU;
    }
}
