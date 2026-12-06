package Xb;

/* JADX INFO: loaded from: classes3.dex */
final class u implements Ab.d, kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ab.d f9606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ab.g f9607b;

    public u(Ab.d dVar, Ab.g gVar) {
        this.f9606a = dVar;
        this.f9607b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ab.d dVar = this.f9606a;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // Ab.d
    public Ab.g getContext() {
        return this.f9607b;
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        this.f9606a.resumeWith(obj);
    }
}
