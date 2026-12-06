package p166m1;

import S0.InterfaceC0885q;
import S0.N;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f32163a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f32163a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static N b(InterfaceC0885q interfaceC0885q) {
        return c(interfaceC0885q, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[RETURN] */
    private static N c(InterfaceC0885q interfaceC0885q, boolean z10, boolean z11) {
        N n10;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        long length = interfaceC0885q.getLength();
        long j10 = -1;
        long j11 = 4096;
        if (length != -1 && length <= 4096) {
            j11 = length;
        }
        int i13 = (int) j11;
        B b10 = new B(64);
        int i14 = 0;
        int i15 = 0;
        boolean z12 = false;
        while (true) {
            if (i15 < i13) {
                b10.Q(8);
                boolean z13 = true;
                if (interfaceC0885q.c(b10.e(), i14, 8, true)) {
                    long J10 = b10.J();
                    int iQ = b10.q();
                    if (J10 == 1) {
                        j10 = j10;
                        interfaceC0885q.n(b10.e(), 8, 8);
                        i11 = 16;
                        b10.T(16);
                        J10 = b10.A();
                        i15 = i15;
                    } else {
                        j10 = j10;
                        if (J10 == 0) {
                            long length2 = interfaceC0885q.getLength();
                            if (length2 != j10) {
                                J10 = (length2 - interfaceC0885q.g()) + ((long) 8);
                            }
                        }
                        i11 = 8;
                    }
                    long j12 = J10;
                    long j13 = i11;
                    if (j12 < j13) {
                        return new c(iQ, j12, i11);
                    }
                    int i16 = i15 + i11;
                    n10 = null;
                    if (iQ == 1836019574) {
                        i13 += (int) j12;
                        if (length != -1 && i13 > length) {
                            i13 = (int) length;
                        }
                        i15 = i16;
                        i14 = 0;
                    } else if (iQ == 1836019558 || iQ == 1836475768) {
                        i10 = 1;
                    } else {
                        if (iQ == 1835295092) {
                            z12 = true;
                        }
                        long j14 = length;
                        if ((((long) i16) + j12) - j13 >= i13) {
                            i10 = 0;
                        } else {
                            int i17 = (int) (j12 - j13);
                            i15 = i16 + i17;
                            if (iQ != 1718909296) {
                                i12 = 0;
                                if (i17 != 0) {
                                    interfaceC0885q.h(i17);
                                }
                            } else {
                                if (i17 < 8) {
                                    return new c(iQ, i17, 8);
                                }
                                b10.Q(i17);
                                i12 = 0;
                                interfaceC0885q.n(b10.e(), 0, i17);
                                int iQ2 = b10.q();
                                if (a(iQ2, z11)) {
                                    z12 = true;
                                }
                                b10.V(4);
                                int iA = b10.a() / 4;
                                if (!z12 && iA > 0) {
                                    iArr = new int[iA];
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 >= iA) {
                                            z13 = z12;
                                            break;
                                        }
                                        int iQ3 = b10.q();
                                        iArr[i18] = iQ3;
                                        if (a(iQ3, z11)) {
                                            break;
                                        }
                                        i18++;
                                    }
                                } else {
                                    z13 = z12;
                                    iArr = null;
                                }
                                if (!z13) {
                                    return new w(iQ2, iArr);
                                }
                                z12 = z13;
                            }
                            i14 = i12;
                            length = j14;
                        }
                    }
                }
                if (!z12) {
                    return n.f32150a;
                }
                if (z10 != i10) {
                    return i10 != 0 ? i.f32114b : i.f32115c;
                }
                return n10;
            }
            n10 = null;
            i10 = i14;
            if (!z12) {
                return n.f32150a;
            }
            if (z10 != i10) {
                if (i10 != 0) {
                }
            }
            return n10;
        }
    }

    public static N d(InterfaceC0885q interfaceC0885q, boolean z10) {
        return c(interfaceC0885q, false, z10);
    }
}
