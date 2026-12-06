package p013ac;

import Ab.g;
import Tb.G;
import Yb.AbstractC1047n;

/* JADX INFO: loaded from: classes3.dex */
final class m extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f10464c = new m();

    private m() {
    }

    @Override // Tb.G
    public void o1(g gVar, Runnable runnable) {
        c.f10445i.t1(runnable, l.f10463h, false);
    }

    @Override // Tb.G
    public void p1(g gVar, Runnable runnable) {
        c.f10445i.t1(runnable, l.f10463h, true);
    }

    @Override // Tb.G
    public G r1(int i10) {
        AbstractC1047n.a(i10);
        return i10 >= l.f10459d ? this : super.r1(i10);
    }
}
