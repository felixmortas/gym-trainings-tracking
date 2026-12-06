package Wb;

import Tb.InterfaceC0956u0;

/* JADX INFO: loaded from: classes3.dex */
final class s implements v, InterfaceC1024d, Xb.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0956u0 f9223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ v f9224b;

    public s(v vVar, InterfaceC0956u0 interfaceC0956u0) {
        this.f9223a = interfaceC0956u0;
        this.f9224b = vVar;
    }

    @Override // Wb.v, Wb.InterfaceC1024d
    public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        return this.f9224b.a(interfaceC1025e, dVar);
    }

    @Override // Xb.m
    public InterfaceC1024d b(Ab.g gVar, int i10, Vb.a aVar) {
        return x.d(this, gVar, i10, aVar);
    }
}
