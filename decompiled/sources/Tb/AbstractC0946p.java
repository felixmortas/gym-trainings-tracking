package Tb;

import Yb.C1043j;

/* JADX INFO: renamed from: Tb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0946p {
    public static final void a(InterfaceC0940m interfaceC0940m, InterfaceC0917a0 interfaceC0917a0) {
        interfaceC0940m.f(new C0919b0(interfaceC0917a0));
    }

    public static final C0942n b(Ab.d dVar) {
        if (!(dVar instanceof C1043j)) {
            return new C0942n(dVar, 1);
        }
        C0942n c0942nN = ((C1043j) dVar).n();
        if (c0942nN != null) {
            if (!c0942nN.L()) {
                c0942nN = null;
            }
            if (c0942nN != null) {
                return c0942nN;
            }
        }
        return new C0942n(dVar, 2);
    }
}
