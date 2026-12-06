package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1198b.a f14104b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f14103a = obj;
        this.f14104b = C1198b.f14128c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
        this.f14104b.a(interfaceC1211o, aVar, this.f14103a);
    }
}
