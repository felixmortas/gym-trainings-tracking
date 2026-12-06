package Tb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Tb.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0954t0 extends B0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f7772e;

    public C0954t0(Function1 function1) {
        this.f7772e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return p293vb.H.f36859a;
    }

    @Override // Tb.C
    public void u(Throwable th) {
        this.f7772e.invoke(th);
    }
}
