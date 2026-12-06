package Yb;

/* JADX INFO: renamed from: Yb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1039f implements Tb.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ab.g f9917a;

    public C1039f(Ab.g gVar) {
        this.f9917a = gVar;
    }

    @Override // Tb.J
    public Ab.g X() {
        return this.f9917a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + X() + ')';
    }
}
