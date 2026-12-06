package Tb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Tb.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0950r0 extends AbstractC0936k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f7768a;

    public C0950r0(Function1 function1) {
        this.f7768a = function1;
    }

    @Override // Tb.AbstractC0938l
    public void a(Throwable th) {
        this.f7768a.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return p293vb.H.f36859a;
    }

    public String toString() {
        return "InvokeOnCancel[" + N.a(this.f7768a) + '@' + N.b(this) + ']';
    }
}
