package ic;

import java.util.ArrayList;

/* JADX INFO: renamed from: ic.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2036a0 {
    public static final void a(int i10, int i11, p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.f(i13));
            }
            i12 >>>= 1;
        }
        throw new p069ec.c(arrayList, descriptor.i());
    }
}
