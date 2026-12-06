package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
final class F0 extends P0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ab.d f7686d;

    public F0(Ab.g gVar, Function2 function2) {
        super(gVar, false);
        this.f7686d = Bb.b.a(function2, this, this);
    }

    @Override // Tb.C0
    protected void r0() throws Throwable {
        Zb.a.b(this.f7686d, this);
    }
}
