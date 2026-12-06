package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: S0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0874f {
    public static void a(long j10, p191o0.B b10, O[] oArr) {
        while (true) {
            if (b10.a() <= 1) {
                return;
            }
            int iC = c(b10);
            int iC2 = c(b10);
            int iF = b10.f() + iC2;
            if (iC2 == -1 || iC2 > b10.a()) {
                p191o0.q.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iF = b10.g();
            } else if (iC == 4 && iC2 >= 8) {
                int iH = b10.H();
                int iN = b10.N();
                int iQ = iN == 49 ? b10.q() : 0;
                int iH2 = b10.H();
                if (iN == 47) {
                    b10.V(1);
                }
                boolean z10 = iH == 181 && (iN == 49 || iN == 47) && iH2 == 3;
                if (iN == 49) {
                    z10 &= iQ == 1195456820;
                }
                if (z10) {
                    b(j10, b10, oArr);
                }
            }
            b10.U(iF);
        }
    }

    public static void b(long j10, p191o0.B b10, O[] oArr) {
        int iH = b10.H();
        if ((iH & 64) != 0) {
            b10.V(1);
            int i10 = (iH & 31) * 3;
            int iF = b10.f();
            for (O o10 : oArr) {
                b10.U(iF);
                o10.c(b10, i10);
                AbstractC2240a.g(j10 != -9223372036854775807L);
                o10.a(j10, 1, i10, 0, null);
            }
        }
    }

    private static int c(p191o0.B b10) {
        int i10 = 0;
        while (b10.a() != 0) {
            int iH = b10.H();
            i10 += iH;
            if (iH != 255) {
                return i10;
            }
        }
        return -1;
    }
}
