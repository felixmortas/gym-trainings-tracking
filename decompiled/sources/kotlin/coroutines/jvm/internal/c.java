package kotlin.coroutines.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Ab.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30983a = new c();

    private c() {
    }

    @Override // Ab.d
    public Ab.g getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
