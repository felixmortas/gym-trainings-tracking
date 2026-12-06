package Vb;

import Tb.I;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
final class q extends e implements r {
    public q(Ab.g gVar, d dVar) {
        super(gVar, dVar, true, true);
    }

    @Override // Tb.AbstractC0916a
    protected void I0(Throwable th, boolean z10) {
        if (L0().m(th) || z10) {
            return;
        }
        I.a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Tb.AbstractC0916a
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public void J0(H h10) {
        t.a.a(L0(), null, 1, null);
    }

    @Override // Tb.AbstractC0916a, Tb.C0, Tb.InterfaceC0956u0
    public boolean b() {
        return super.b();
    }
}
