package Wb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
final class u extends AbstractC1021a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f9227a;

    public u(Function2 function2) {
        this.f9227a = function2;
    }

    @Override // Wb.AbstractC1021a
    public Object e(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        Object objInvoke = this.f9227a.invoke(interfaceC1025e, dVar);
        return objInvoke == Bb.b.e() ? objInvoke : p293vb.H.f36859a;
    }
}
