package p030c1;

import K6.d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p016b1.c;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    private static A c(p191o0.A a10) {
        a10.r(12);
        int iD = (a10.d() + a10.h(12)) - 4;
        a10.r(44);
        a10.s(a10.h(12));
        a10.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (a10.d() >= iD) {
                break;
            }
            a10.r(48);
            int iH = a10.h(8);
            a10.r(4);
            int iD2 = a10.d() + a10.h(12);
            String strL2 = null;
            while (a10.d() < iD2) {
                int iH2 = a10.h(8);
                int iH3 = a10.h(8);
                int iD3 = a10.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = a10.h(16);
                    a10.r(8);
                    if (iH4 == 3) {
                        while (a10.d() < iD3) {
                            strL = a10.l(a10.h(8), d.f4282a);
                            int iH5 = a10.h(8);
                            for (int i10 = 0; i10 < iH5; i10++) {
                                a10.s(a10.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = a10.l(iH3, d.f4282a);
                }
                a10.p(iD3 * 8);
            }
            a10.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new A(arrayList);
    }

    @Override // p016b1.c
    protected A b(p016b1.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new p191o0.A(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
