package R0;

import java.util.ArrayList;
import java.util.zip.Inflater;
import p191o0.A;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    public static e a(byte[] bArr, int i10) {
        ArrayList arrayListF;
        B b10 = new B(bArr);
        try {
            arrayListF = c(b10) ? f(b10) : e(b10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new e((e.a) arrayListF.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new e((e.a) arrayListF.get(0), (e.a) arrayListF.get(1), i10);
    }

    private static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean c(B b10) {
        b10.V(4);
        int iQ = b10.q();
        b10.U(0);
        return iQ == 1886547818;
    }

    private static e.a d(B b10) {
        int iQ = b10.q();
        e.a aVar = null;
        if (iQ > 10000) {
            return null;
        }
        float[] fArr = new float[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            fArr[i10] = b10.p();
        }
        int iQ2 = b10.q();
        if (iQ2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iQ) * 2.0d) / dLog);
        A a10 = new A(b10.e());
        int i11 = 8;
        a10.p(b10.f() * 8);
        float[] fArr2 = new float[iQ2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iQ2) {
            e.a aVar2 = aVar;
            int i14 = 0;
            while (i14 < 5) {
                int iB = iArr[i14] + b(a10.h(iCeil));
                if (iB >= iQ || iB < 0) {
                    return aVar2;
                }
                fArr2[i13] = fArr[iB];
                iArr[i14] = iB;
                i14++;
                i13++;
            }
            i12++;
            aVar = aVar2;
        }
        e.a aVar3 = aVar;
        a10.p((a10.e() + 7) & (-8));
        int i15 = 32;
        int iH = a10.h(32);
        e.b[] bVarArr = new e.b[iH];
        int i16 = 0;
        while (i16 < iH) {
            int iH2 = a10.h(i11);
            int iH3 = a10.h(i11);
            int iH4 = a10.h(i15);
            if (iH4 > 128000) {
                return aVar3;
            }
            int i17 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iQ2) * d10) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iH4) {
                int iB2 = i19 + b(a10.h(iCeil2));
                if (iB2 < 0 || iB2 >= iQ2) {
                    return aVar3;
                }
                int i20 = i18 * 3;
                int i21 = iB2 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iB2;
            }
            bVarArr[i16] = new e.b(iH2, fArr3, fArr4, iH3);
            i16++;
            iH = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new e.a(bVarArr);
    }

    private static ArrayList e(B b10) {
        if (b10.H() != 0) {
            return null;
        }
        b10.V(7);
        int iQ = b10.q();
        if (iQ == 1684433976) {
            B b11 = new B();
            Inflater inflater = new Inflater(true);
            try {
                if (!N.H0(b10, b11, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                b10 = b11;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iQ != 1918990112) {
            return null;
        }
        return g(b10);
    }

    private static ArrayList f(B b10) {
        int iQ;
        b10.V(8);
        int iF = b10.f();
        int iG = b10.g();
        while (iF < iG && (iQ = b10.q() + iF) > iF && iQ <= iG) {
            int iQ2 = b10.q();
            if (iQ2 == 2037673328 || iQ2 == 1836279920) {
                b10.T(iQ);
                return e(b10);
            }
            b10.U(iQ);
            iF = iQ;
        }
        return null;
    }

    private static ArrayList g(B b10) {
        ArrayList arrayList = new ArrayList();
        int iF = b10.f();
        int iG = b10.g();
        while (iF < iG) {
            int iQ = b10.q() + iF;
            if (iQ <= iF || iQ > iG) {
                return null;
            }
            if (b10.q() == 1835365224) {
                e.a aVarD = d(b10);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            b10.U(iQ);
            iF = iQ;
        }
        return arrayList;
    }
}
