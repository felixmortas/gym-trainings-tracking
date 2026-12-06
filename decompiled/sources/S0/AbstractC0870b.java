package S0;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.ByteBuffer;
import p152l0.C2208o;
import p152l0.C2212t;

/* JADX INFO: renamed from: S0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0870b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f6655a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f6656b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6657c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f6658d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f6659e = {32, 40, 48, 56, 64, 80, 96, 112, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f6660f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: S0.b$b, reason: collision with other inner class name */
    public static final class C0140b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6665e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6666f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6667g;

        private C0140b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f6661a = str;
            this.f6662b = i10;
            this.f6664d = i11;
            this.f6663c = i12;
            this.f6665e = i13;
            this.f6666f = i14;
            this.f6667g = i15;
        }
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((p191o0.N.R(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f6656b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f6660f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f6659e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static C2212t d(p191o0.B b10, String str, String str2, C2208o c2208o) {
        p191o0.A a10 = new p191o0.A();
        a10.m(b10);
        int i10 = f6656b[a10.h(2)];
        a10.r(8);
        int i11 = f6658d[a10.h(3)];
        if (a10.h(1) != 0) {
            i11++;
        }
        int i12 = f6659e[a10.h(5)] * 1000;
        a10.c();
        b10.U(a10.d());
        return new C2212t.b().a0(str).o0("audio/ac3").N(i11).p0(i10).U(c2208o).e0(str2).M(i12).j0(i12).K();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f6655a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0140b f(p191o0.A a10) {
        int iC;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iE = a10.e();
        a10.r(40);
        boolean z10 = a10.h(5) > 10;
        a10.p(iE);
        int i19 = -1;
        if (z10) {
            a10.r(16);
            int iH = a10.h(2);
            if (iH == 0) {
                i19 = 0;
            } else if (iH == 1) {
                i19 = 1;
            } else if (iH == 2) {
                i19 = 2;
            }
            a10.r(3);
            iC = (a10.h(11) + 1) * 2;
            int iH2 = a10.h(2);
            if (iH2 == 3) {
                i10 = f6657c[a10.h(2)];
                i14 = 3;
                i15 = 6;
            } else {
                int iH3 = a10.h(2);
                int i20 = f6655a[iH3];
                i14 = iH3;
                i10 = f6656b[iH2];
                i15 = i20;
            }
            i12 = i15 * 256;
            int iA = a(iC, i10, i15);
            int iH4 = a10.h(3);
            boolean zG = a10.g();
            i11 = f6658d[iH4] + (zG ? 1 : 0);
            a10.r(10);
            if (a10.g()) {
                a10.r(8);
            }
            if (iH4 == 0) {
                a10.r(5);
                if (a10.g()) {
                    a10.r(8);
                }
            }
            if (i19 == 1 && a10.g()) {
                a10.r(16);
            }
            if (a10.g()) {
                if (iH4 > 2) {
                    a10.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    a10.r(6);
                }
                if ((iH4 & 4) != 0) {
                    a10.r(i17);
                }
                if (zG && a10.g()) {
                    a10.r(5);
                }
                if (i19 == 0) {
                    if (a10.g()) {
                        i18 = 6;
                        a10.r(6);
                    } else {
                        i18 = 6;
                    }
                    if (iH4 == 0 && a10.g()) {
                        a10.r(i18);
                    }
                    if (a10.g()) {
                        a10.r(i18);
                    }
                    int iH5 = a10.h(2);
                    if (iH5 == 1) {
                        a10.r(5);
                    } else if (iH5 == 2) {
                        a10.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = a10.h(5);
                        if (a10.g()) {
                            a10.r(5);
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                a10.r(4);
                            }
                            if (a10.g()) {
                                if (a10.g()) {
                                    a10.r(4);
                                }
                                if (a10.g()) {
                                    a10.r(4);
                                }
                            }
                        }
                        if (a10.g()) {
                            a10.r(5);
                            if (a10.g()) {
                                a10.r(7);
                                if (a10.g()) {
                                    a10.r(8);
                                }
                            }
                        }
                        a10.r((iH6 + 2) * 8);
                        a10.c();
                    }
                    if (iH4 < 2) {
                        if (a10.g()) {
                            a10.r(14);
                        }
                        if (iH4 == 0 && a10.g()) {
                            a10.r(14);
                        }
                    }
                    if (a10.g()) {
                        if (i14 == 0) {
                            a10.r(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
                                if (a10.g()) {
                                    a10.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (a10.g()) {
                a10.r(5);
                if (iH4 == 2) {
                    a10.r(4);
                }
                if (iH4 >= 6) {
                    a10.r(2);
                }
                if (a10.g()) {
                    a10.r(8);
                }
                if (iH4 == 0 && a10.g()) {
                    a10.r(8);
                }
                if (iH2 < 3) {
                    a10.q();
                }
            }
            if (i19 == 0 && i14 != 3) {
                a10.q();
            }
            if (i19 == 2 && (i14 == 3 || a10.g())) {
                i16 = 6;
                a10.r(6);
            } else {
                i16 = 6;
            }
            str = (a10.g() && a10.h(i16) == 1 && a10.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = iA;
        } else {
            a10.r(32);
            int iH7 = a10.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = a10.h(6);
            int i22 = f6659e[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            a10.r(8);
            int iH9 = a10.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                a10.r(2);
            }
            if ((iH9 & 4) != 0) {
                a10.r(2);
            }
            if (iH9 == 2) {
                a10.r(2);
            }
            int[] iArr = f6656b;
            i10 = iH7 < iArr.length ? iArr[iH7] : -1;
            i11 = f6658d[iH9] + (a10.g() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i22;
        }
        return new C0140b(str, i19, i11, i10, iC, i12, i13);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return c((b10 & 192) >> 6, b10 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static C2212t h(p191o0.B b10, String str, String str2, C2208o c2208o) {
        String str3;
        p191o0.A a10 = new p191o0.A();
        a10.m(b10);
        int iH = a10.h(13) * 1000;
        a10.r(3);
        int i10 = f6656b[a10.h(2)];
        a10.r(10);
        int i11 = f6658d[a10.h(3)];
        if (a10.h(1) != 0) {
            i11++;
        }
        a10.r(3);
        int iH2 = a10.h(4);
        a10.r(1);
        if (iH2 > 0) {
            a10.r(6);
            if (a10.h(1) != 0) {
                i11 += 2;
            }
            a10.r(1);
        }
        if (a10.b() > 7) {
            a10.r(7);
            if (a10.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        a10.c();
        b10.U(a10.d());
        return new C2212t.b().a0(str).o0(str3).N(i11).p0(i10).U(c2208o).e0(str2).j0(iH).K();
    }

    public static int i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
