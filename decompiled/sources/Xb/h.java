package Xb;

import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends g {
    public /* synthetic */ h(InterfaceC1024d interfaceC1024d, Ab.g gVar, int i10, Vb.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1024d, (i11 & 2) != 0 ? Ab.h.f580a : gVar, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? Vb.a.SUSPEND : aVar);
    }

    @Override // Xb.e
    protected e h(Ab.g gVar, int i10, Vb.a aVar) {
        return new h(this.f9565d, gVar, i10, aVar);
    }

    @Override // Xb.e
    public InterfaceC1024d i() {
        return this.f9565d;
    }

    @Override // Xb.g
    protected Object r(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        Object objA = this.f9565d.a(interfaceC1025e, dVar);
        return objA == Bb.b.e() ? objA : H.f36859a;
    }

    public h(InterfaceC1024d interfaceC1024d, Ab.g gVar, int i10, Vb.a aVar) {
        super(interfaceC1024d, gVar, i10, aVar);
    }
}
