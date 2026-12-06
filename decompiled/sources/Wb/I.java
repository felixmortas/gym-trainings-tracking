package Wb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Yb.F f9118a = new Yb.F("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Yb.F f9119b = new Yb.F("PENDING");

    public static final r a(Object obj) {
        if (obj == null) {
            obj = Xb.p.f9593a;
        }
        return new H(obj);
    }

    public static final InterfaceC1024d d(G g10, Ab.g gVar, int i10, Vb.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != Vb.a.DROP_OLDEST) ? x.d(g10, gVar, i10, aVar) : g10;
    }
}
