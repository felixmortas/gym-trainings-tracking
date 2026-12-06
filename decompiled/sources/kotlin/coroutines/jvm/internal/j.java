package kotlin.coroutines.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends a {
    public j(Ab.d dVar) {
        super(dVar);
        if (dVar != null && dVar.getContext() != Ab.h.f580a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // Ab.d
    public Ab.g getContext() {
        return Ab.h.f580a;
    }
}
