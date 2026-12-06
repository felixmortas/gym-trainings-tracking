package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1201e[] f14018a;

    public CompositeGeneratedAdaptersObserver(InterfaceC1201e[] generatedAdapters) {
        kotlin.jvm.internal.q.g(generatedAdapters, "generatedAdapters");
        this.f14018a = generatedAdapters;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        new t();
        InterfaceC1201e[] interfaceC1201eArr = this.f14018a;
        if (interfaceC1201eArr.length > 0) {
            InterfaceC1201e interfaceC1201e = interfaceC1201eArr[0];
            throw null;
        }
        if (interfaceC1201eArr.length <= 0) {
            return;
        }
        InterfaceC1201e interfaceC1201e2 = interfaceC1201eArr[0];
        throw null;
    }
}
