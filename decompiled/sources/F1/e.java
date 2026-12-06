package F1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements J1.h.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J1.h.c f2089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0746c f2090b;

    public e(J1.h.c delegate, C0746c autoCloser) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
        this.f2089a = delegate;
        this.f2090b = autoCloser;
    }

    @Override // J1.h.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(J1.h.b configuration) {
        kotlin.jvm.internal.q.g(configuration, "configuration");
        return new d(this.f2089a.a(configuration), this.f2090b);
    }
}
