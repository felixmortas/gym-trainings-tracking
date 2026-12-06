package Tb;

/* JADX INFO: renamed from: Tb.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0961x {
    public static final InterfaceC0957v a(InterfaceC0956u0 interfaceC0956u0) {
        return new C0959w(interfaceC0956u0);
    }

    public static /* synthetic */ InterfaceC0957v b(InterfaceC0956u0 interfaceC0956u0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0956u0 = null;
        }
        return a(interfaceC0956u0);
    }

    public static final boolean c(InterfaceC0957v interfaceC0957v, Object obj) {
        Throwable thE = p293vb.r.e(obj);
        return thE == null ? interfaceC0957v.b0(obj) : interfaceC0957v.a0(thE);
    }
}
