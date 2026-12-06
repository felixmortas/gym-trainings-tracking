package Wb;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Wb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C1022b extends Xb.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f9126d;

    public /* synthetic */ C1022b(Function2 function2, Ab.g gVar, int i10, Vb.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? Ab.h.f580a : gVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? Vb.a.SUSPEND : aVar);
    }

    static /* synthetic */ Object o(C1022b c1022b, Vb.r rVar, Ab.d dVar) {
        Object objInvoke = c1022b.f9126d.invoke(rVar, dVar);
        return objInvoke == Bb.b.e() ? objInvoke : p293vb.H.f36859a;
    }

    @Override // Xb.e
    protected Object g(Vb.r rVar, Ab.d dVar) {
        return o(this, rVar, dVar);
    }

    @Override // Xb.e
    protected Xb.e h(Ab.g gVar, int i10, Vb.a aVar) {
        return new C1022b(this.f9126d, gVar, i10, aVar);
    }

    @Override // Xb.e
    public String toString() {
        return "block[" + this.f9126d + "] -> " + super.toString();
    }

    public C1022b(Function2 function2, Ab.g gVar, int i10, Vb.a aVar) {
        super(gVar, i10, aVar);
        this.f9126d = function2;
    }
}
