package p335z1;

import S0.InterfaceC0885q;
import android.util.Pair;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f39097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f39098b;

        private a(int i10, long j10) {
            this.f39097a = i10;
            this.f39098b = j10;
        }

        public static a a(InterfaceC0885q interfaceC0885q, B b10) {
            interfaceC0885q.n(b10.e(), 0, 8);
            b10.U(0);
            return new a(b10.q(), b10.x());
        }
    }

    public static boolean a(InterfaceC0885q interfaceC0885q) {
        B b10 = new B(8);
        int i10 = a.a(interfaceC0885q, b10).f39097a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC0885q.n(b10.e(), 0, 4);
        b10.U(0);
        int iQ = b10.q();
        if (iQ == 1463899717) {
            return true;
        }
        q.c("WavHeaderReader", "Unsupported form type: " + iQ);
        return false;
    }

    public static c b(InterfaceC0885q interfaceC0885q) throws C {
        byte[] bArr;
        B b10 = new B(16);
        a aVarD = d(1718449184, interfaceC0885q, b10);
        AbstractC2240a.g(aVarD.f39098b >= 16);
        interfaceC0885q.n(b10.e(), 0, 16);
        b10.U(0);
        int iZ = b10.z();
        int iZ2 = b10.z();
        int iY = b10.y();
        int iY2 = b10.y();
        int iZ3 = b10.z();
        int iZ4 = b10.z();
        int i10 = ((int) aVarD.f39098b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC0885q.n(bArr, 0, i10);
        } else {
            bArr = N.f33114f;
        }
        byte[] bArr2 = bArr;
        interfaceC0885q.j((int) (interfaceC0885q.g() - interfaceC0885q.getPosition()));
        return new c(iZ, iZ2, iY, iY2, iZ3, iZ4, bArr2);
    }

    public static long c(InterfaceC0885q interfaceC0885q) {
        B b10 = new B(8);
        a aVarA = a.a(interfaceC0885q, b10);
        if (aVarA.f39097a != 1685272116) {
            interfaceC0885q.e();
            return -1L;
        }
        interfaceC0885q.h(8);
        b10.U(0);
        interfaceC0885q.n(b10.e(), 0, 8);
        long jV = b10.v();
        interfaceC0885q.j(((int) aVarA.f39098b) + 8);
        return jV;
    }

    private static a d(int i10, InterfaceC0885q interfaceC0885q, B b10) throws C {
        a aVarA = a.a(interfaceC0885q, b10);
        while (aVarA.f39097a != i10) {
            q.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f39097a);
            long j10 = aVarA.f39098b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw C.d("Chunk is too large (~2GB+) to skip; id: " + aVarA.f39097a);
            }
            interfaceC0885q.j((int) j11);
            aVarA = a.a(interfaceC0885q, b10);
        }
        return aVarA;
    }

    public static Pair e(InterfaceC0885q interfaceC0885q) throws C {
        interfaceC0885q.e();
        a aVarD = d(1684108385, interfaceC0885q, new B(8));
        interfaceC0885q.j(8);
        return Pair.create(Long.valueOf(interfaceC0885q.getPosition()), Long.valueOf(aVarD.f39098b));
    }
}
