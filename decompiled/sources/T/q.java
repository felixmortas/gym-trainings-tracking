package T;

/* JADX INFO: loaded from: classes.dex */
public final class q extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f7491b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Throwable readException, int i10) {
        super(i10, null);
        kotlin.jvm.internal.q.g(readException, "readException");
        this.f7491b = readException;
    }

    public final Throwable b() {
        return this.f7491b;
    }
}
