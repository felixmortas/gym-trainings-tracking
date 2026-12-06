package p205p1;

import java.util.List;
import p191o0.InterfaceC2247h;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    private static int a(k kVar, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iA = kVar.a(j10);
        if (iA == -1) {
            iA = kVar.e();
        }
        return (iA <= 0 || kVar.c(iA + (-1)) != j10) ? iA : iA - 1;
    }

    private static void b(k kVar, int i10, InterfaceC2247h interfaceC2247h) {
        long jC = kVar.c(i10);
        List listB = kVar.b(jC);
        if (listB.isEmpty()) {
            return;
        }
        if (i10 == kVar.e() - 1) {
            throw new IllegalStateException();
        }
        long jC2 = kVar.c(i10 + 1) - kVar.c(i10);
        if (jC2 > 0) {
            interfaceC2247h.accept(new e(listB, jC, jC2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static void c(k kVar, s.b bVar, InterfaceC2247h interfaceC2247h) {
        boolean z10;
        int iA = a(kVar, bVar.f33611a);
        if (bVar.f33611a == -9223372036854775807L || iA >= kVar.e()) {
            z10 = false;
        } else {
            List listB = kVar.b(bVar.f33611a);
            long jC = kVar.c(iA);
            if (listB.isEmpty()) {
                z10 = false;
            } else {
                long j10 = bVar.f33611a;
                if (j10 < jC) {
                    interfaceC2247h.accept(new e(listB, j10, jC - j10));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = iA; i10 < kVar.e(); i10++) {
            b(kVar, i10, interfaceC2247h);
        }
        if (bVar.f33612b) {
            if (z10) {
                iA--;
            }
            for (int i11 = 0; i11 < iA; i11++) {
                b(kVar, i11, interfaceC2247h);
            }
            if (z10) {
                interfaceC2247h.accept(new e(kVar.b(bVar.f33611a), kVar.c(iA), bVar.f33611a - kVar.c(iA)));
            }
        }
    }
}
