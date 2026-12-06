package p095ga;

/* JADX INFO: loaded from: classes2.dex */
final class g implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f28691b = new g(i.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f28692a;

    private g(i iVar) {
        this.f28692a = iVar;
    }

    @Override // p095ga.h
    public i getSpanContext() {
        return this.f28692a;
    }

    public String toString() {
        return "PropagatedSpan{" + this.f28692a + '}';
    }
}
