package p166m1;

import p100h1.d;
import p152l0.A;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    private static int a(int i10, B b10, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return 120;
        }
        if (i10 == 21 && b10.a() >= 8 && b10.f() + 8 <= i11) {
            int iQ = b10.q();
            int iQ2 = b10.q();
            if (iQ >= 12 && iQ2 == 1936877170) {
                return b10.I();
            }
        }
        return -2147483647;
    }

    public static A b(B b10, int i10) {
        b10.V(12);
        while (b10.f() < i10) {
            int iF = b10.f();
            int iQ = b10.q();
            if (b10.q() == 1935766900) {
                if (iQ < 16) {
                    return null;
                }
                b10.V(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iH = b10.H();
                    int iH2 = b10.H();
                    if (iH == 0) {
                        i11 = iH2;
                    } else if (iH == 1) {
                        i12 = iH2;
                    }
                }
                int iA = a(i11, b10, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new A(new d(iA, i12));
            }
            b10.U(iF + iQ);
        }
        return null;
    }
}
