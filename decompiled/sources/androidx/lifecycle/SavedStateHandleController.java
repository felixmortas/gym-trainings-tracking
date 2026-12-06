package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f14122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14123c;

    public SavedStateHandleController(String key, B handle) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(handle, "handle");
        this.f14121a = key;
        this.f14122b = handle;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        if (event == AbstractC1203g.a.ON_DESTROY) {
            this.f14123c = false;
            source.getLifecycle().d(this);
        }
    }

    public final void b(androidx.savedstate.a registry, AbstractC1203g lifecycle) {
        kotlin.jvm.internal.q.g(registry, "registry");
        kotlin.jvm.internal.q.g(lifecycle, "lifecycle");
        if (this.f14123c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f14123c = true;
        lifecycle.a(this);
        registry.h(this.f14121a, this.f14122b.c());
    }

    public final B c() {
        return this.f14122b;
    }

    public final boolean d() {
        return this.f14123c;
    }
}
