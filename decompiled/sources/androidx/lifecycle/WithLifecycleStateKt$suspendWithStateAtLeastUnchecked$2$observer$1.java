package androidx.lifecycle;

import Tb.InterfaceC0940m;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC1203g.b f14124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC1203g f14125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC0940m f14126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Function0 f14127d;

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        Object objB;
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        if (event != AbstractC1203g.a.Companion.c(this.f14124a)) {
            if (event == AbstractC1203g.a.ON_DESTROY) {
                this.f14125b.d(this);
                InterfaceC0940m interfaceC0940m = this.f14126c;
                vb.r.a aVar = p293vb.r.f36884b;
                interfaceC0940m.resumeWith(p293vb.r.b(p293vb.s.a(new C1205i())));
                return;
            }
            return;
        }
        this.f14125b.d(this);
        InterfaceC0940m interfaceC0940m2 = this.f14126c;
        Function0 function0 = this.f14127d;
        try {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objB = p293vb.r.b(function0.invoke());
        } catch (Throwable th) {
            vb.r.a aVar3 = p293vb.r.f36884b;
            objB = p293vb.r.b(p293vb.s.a(th));
        }
        interfaceC0940m2.resumeWith(objB);
    }
}
