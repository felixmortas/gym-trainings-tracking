package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f14120a;

    public SavedStateHandleAttacher(D provider) {
        kotlin.jvm.internal.q.g(provider, "provider");
        this.f14120a = provider;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        if (event == AbstractC1203g.a.ON_CREATE) {
            source.getLifecycle().d(this);
            this.f14120a.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
