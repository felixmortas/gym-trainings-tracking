package Tb;

/* JADX INFO: renamed from: Tb.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0962x0 extends C0 implements InterfaceC0963y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7776c;

    public C0962x0(InterfaceC0956u0 interfaceC0956u0) {
        super(true);
        T(interfaceC0956u0);
        this.f7776c = H0();
    }

    private final boolean H0() {
        C0 c0V;
        InterfaceC0951s interfaceC0951sP = P();
        C0953t c0953t = interfaceC0951sP instanceof C0953t ? (C0953t) interfaceC0951sP : null;
        if (c0953t != null && (c0V = c0953t.v()) != null) {
            while (!c0V.L()) {
                InterfaceC0951s interfaceC0951sP2 = c0V.P();
                C0953t c0953t2 = interfaceC0951sP2 instanceof C0953t ? (C0953t) interfaceC0951sP2 : null;
                if (c0953t2 == null || (c0V = c0953t2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Tb.C0
    public boolean L() {
        return this.f7776c;
    }

    @Override // Tb.C0
    public boolean N() {
        return true;
    }
}
