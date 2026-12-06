package Xb;

import Wb.InterfaceC1024d;

/* JADX INFO: loaded from: classes3.dex */
public interface m extends InterfaceC1024d {

    public static final class a {
        public static /* synthetic */ InterfaceC1024d a(m mVar, Ab.g gVar, int i10, Vb.a aVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                gVar = Ab.h.f580a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                aVar = Vb.a.SUSPEND;
            }
            return mVar.b(gVar, i10, aVar);
        }
    }

    InterfaceC1024d b(Ab.g gVar, int i10, Vb.a aVar);
}
