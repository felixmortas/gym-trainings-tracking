package S0;

import com.google.common.collect.AbstractC1768x;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y f6773a;

        public a(y yVar) {
            this.f6773a = yVar;
        }
    }

    public static boolean a(InterfaceC0885q interfaceC0885q) {
        p191o0.B b10 = new p191o0.B(4);
        interfaceC0885q.n(b10.e(), 0, 4);
        return b10.J() == 1716281667;
    }

    public static int b(InterfaceC0885q interfaceC0885q) throws p152l0.C {
        interfaceC0885q.e();
        p191o0.B b10 = new p191o0.B(2);
        interfaceC0885q.n(b10.e(), 0, 2);
        int iN = b10.N();
        if ((iN >> 2) == 16382) {
            interfaceC0885q.e();
            return iN;
        }
        interfaceC0885q.e();
        throw p152l0.C.a("First frame does not start with sync code.", null);
    }

    public static p152l0.A c(InterfaceC0885q interfaceC0885q, boolean z10) throws Throwable {
        p152l0.A a10 = new D().a(interfaceC0885q, z10 ? null : p086g1.h.f28274b);
        if (a10 == null || a10.w() == 0) {
            return null;
        }
        return a10;
    }

    public static p152l0.A d(InterfaceC0885q interfaceC0885q, boolean z10) throws Throwable {
        interfaceC0885q.e();
        long jG = interfaceC0885q.g();
        p152l0.A aC = c(interfaceC0885q, z10);
        interfaceC0885q.j((int) (interfaceC0885q.g() - jG));
        return aC;
    }

    public static boolean e(InterfaceC0885q interfaceC0885q, a aVar) {
        interfaceC0885q.e();
        p191o0.A a10 = new p191o0.A(new byte[4]);
        interfaceC0885q.n(a10.f33082a, 0, 4);
        boolean zG = a10.g();
        int iH = a10.h(7);
        int iH2 = a10.h(24) + 4;
        if (iH == 0) {
            aVar.f6773a = h(interfaceC0885q);
            return zG;
        }
        y yVar = aVar.f6773a;
        if (yVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.f6773a = yVar.b(f(interfaceC0885q, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.f6773a = yVar.c(j(interfaceC0885q, iH2));
            return zG;
        }
        if (iH != 6) {
            interfaceC0885q.j(iH2);
            return zG;
        }
        p191o0.B b10 = new p191o0.B(iH2);
        interfaceC0885q.readFully(b10.e(), 0, iH2);
        b10.V(4);
        aVar.f6773a = yVar.a(AbstractC1768x.x(p058e1.a.d(b10)));
        return zG;
    }

    private static y.a f(InterfaceC0885q interfaceC0885q, int i10) {
        p191o0.B b10 = new p191o0.B(i10);
        interfaceC0885q.readFully(b10.e(), 0, i10);
        return g(b10);
    }

    public static y.a g(p191o0.B b10) {
        b10.V(1);
        int iK = b10.K();
        long jF = ((long) b10.f()) + ((long) iK);
        int i10 = iK / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jA = b10.A();
            if (jA == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jA;
            jArrCopyOf2[i11] = b10.A();
            b10.V(2);
        }
        b10.V((int) (jF - ((long) b10.f())));
        return new y.a(jArrCopyOf, jArrCopyOf2);
    }

    private static y h(InterfaceC0885q interfaceC0885q) {
        byte[] bArr = new byte[38];
        interfaceC0885q.readFully(bArr, 0, 38);
        return new y(bArr, 4);
    }

    public static void i(InterfaceC0885q interfaceC0885q) throws p152l0.C {
        p191o0.B b10 = new p191o0.B(4);
        interfaceC0885q.readFully(b10.e(), 0, 4);
        if (b10.J() != 1716281667) {
            throw p152l0.C.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List j(InterfaceC0885q interfaceC0885q, int i10) {
        p191o0.B b10 = new p191o0.B(i10);
        interfaceC0885q.readFully(b10.e(), 0, i10);
        b10.V(4);
        return Arrays.asList(S.k(b10, false, false).f6634b);
    }
}
