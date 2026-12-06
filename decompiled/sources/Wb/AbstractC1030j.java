package Wb;

/* JADX INFO: renamed from: Wb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC1030j {
    public static final InterfaceC1024d a(InterfaceC1024d interfaceC1024d, int i10, Vb.a aVar) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && aVar != Vb.a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            aVar = Vb.a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        Vb.a aVar2 = aVar;
        if (interfaceC1024d instanceof Xb.m) {
            return Xb.m.a.a((Xb.m) interfaceC1024d, null, i11, aVar2, 1, null);
        }
        return new Xb.h(interfaceC1024d, null, i11, aVar2, 2, null);
    }

    public static /* synthetic */ InterfaceC1024d b(InterfaceC1024d interfaceC1024d, int i10, Vb.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            aVar = Vb.a.SUSPEND;
        }
        return AbstractC1026f.b(interfaceC1024d, i10, aVar);
    }

    public static final InterfaceC1024d c(InterfaceC1024d interfaceC1024d) {
        return b(interfaceC1024d, -1, null, 2, null);
    }
}
