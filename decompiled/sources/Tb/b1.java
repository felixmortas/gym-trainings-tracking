package Tb;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b1 f7728c = new b1();

    private b1() {
    }

    @Override // Tb.G
    public void o1(Ab.g gVar, Runnable runnable) {
        f1 f1Var = (f1) gVar.d(f1.f7749c);
        if (f1Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        f1Var.f7750b = true;
    }

    @Override // Tb.G
    public boolean q1(Ab.g gVar) {
        return false;
    }

    @Override // Tb.G
    public G r1(int i10) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // Tb.G
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
