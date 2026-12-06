package p322y1;

import M6.d;
import M6.e;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import p152l0.C;
import p191o0.A;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
abstract class v {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f38808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f38809c;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f38812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f38813d;

        private c(int i10, int i11, int i12, byte[] bArr) {
            this.f38810a = i10;
            this.f38811b = i11;
            this.f38812c = i12;
            this.f38813d = bArr;
        }
    }

    private static int a(int i10) throws C {
        if (i10 == 0) {
            return 768;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw C.d("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    private static double b(int i10) throws C {
        switch (i10) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw C.d("Unsupported sampling rate " + i10);
        }
    }

    private static int c(int i10) throws C {
        switch (i10) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case Spacing.BLOCK /* 9 */:
                return 12000;
            case Spacing.BLOCK_END /* 10 */:
                return 11025;
            case Spacing.BLOCK_START /* 11 */:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw C.d("Unsupported sampling rate index " + i10);
            case SentryLockReason.ANY /* 15 */:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int d(int i10) throws C {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw C.d("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    public static boolean e(int i10) {
        return (i10 & 16777215) == 12583333;
    }

    public static int f(A a10) {
        if (!a10.g()) {
            return 0;
        }
        a10.r(2);
        return a10.h(13);
    }

    public static boolean g(A a10, b bVar) throws C {
        a10.d();
        int iK = k(a10, 3, 8, 8);
        bVar.f38807a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(a10, 2, 8, 32);
        bVar.f38808b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw C.d("Contains sub-stream with an invalid packet label " + bVar.f38808b);
        }
        if (jL == 0) {
            int i10 = bVar.f38807a;
            if (i10 == 1) {
                throw C.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw C.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw C.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(a10, 11, 24, 24);
        bVar.f38809c = iK2;
        return iK2 != -1;
    }

    public static c h(A a10) throws C {
        int iH = a10.h(8);
        int iH2 = a10.h(5);
        int iH3 = iH2 == 31 ? a10.h(24) : c(iH2);
        int iH4 = a10.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        a10.r(2);
        p(a10);
        m(a10, j(a10), iD);
        byte[] bArr = null;
        if (a10.g()) {
            int iK = k(a10, 2, 4, 8) + 1;
            for (int i10 = 0; i10 < iK; i10++) {
                int iK2 = k(a10, 4, 8, 16);
                int iK3 = k(a10, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = a10.h(4) + 1;
                    a10.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i11 = 0; i11 < iH5; i11++) {
                        bArr2[i11] = (byte) a10.h(8);
                    }
                    bArr = bArr2;
                } else {
                    a10.r(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3);
    }

    private static boolean i(A a10) {
        a10.r(3);
        boolean zG = a10.g();
        if (zG) {
            a10.r(13);
        }
        return zG;
    }

    private static int j(A a10) {
        int iH = a10.h(5);
        int iK = 0;
        for (int i10 = 0; i10 < iH + 1; i10++) {
            int iH2 = a10.h(3);
            iK += k(a10, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && a10.g()) {
                p(a10);
            }
        }
        return iK;
    }

    private static int k(A a10, int i10, int i11, int i12) {
        AbstractC2240a.a(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        d.a(d.a(i13, i14), 1 << i12);
        if (a10.b() < i10) {
            return -1;
        }
        int iH = a10.h(i10);
        if (iH != i13) {
            return iH;
        }
        if (a10.b() < i11) {
            return -1;
        }
        int iH2 = a10.h(i11);
        int i15 = iH + iH2;
        if (iH2 != i14) {
            return i15;
        }
        if (a10.b() < i12) {
            return -1;
        }
        return i15 + a10.h(i12);
    }

    private static long l(A a10, int i10, int i11, int i12) {
        AbstractC2240a.a(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        e.a(e.a(j10, j11), 1 << i12);
        if (a10.b() < i10) {
            return -1L;
        }
        long j12 = a10.j(i10);
        if (j12 != j10) {
            return j12;
        }
        if (a10.b() < i11) {
            return -1L;
        }
        long j13 = a10.j(i11);
        long j14 = j12 + j13;
        if (j13 != j11) {
            return j14;
        }
        if (a10.b() < i12) {
            return -1L;
        }
        return j14 + a10.j(i12);
    }

    private static void m(A a10, int i10, int i11) {
        int iH;
        int iK = k(a10, 4, 8, 16) + 1;
        a10.q();
        for (int i12 = 0; i12 < iK; i12++) {
            int iH2 = a10.h(2);
            if (iH2 == 0) {
                i(a10);
                if (i11 > 0) {
                    o(a10);
                }
            } else if (iH2 == 1) {
                if (i(a10)) {
                    a10.q();
                }
                if (i11 > 0) {
                    o(a10);
                    iH = a10.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    a10.r(6);
                    int iH3 = a10.h(2);
                    a10.r(4);
                    if (a10.g()) {
                        a10.r(5);
                    }
                    if (iH == 2 || iH == 3) {
                        a10.r(6);
                    }
                    if (iH3 == 2) {
                        a10.q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int iH4 = a10.h(2);
                if (iH4 > 0 && a10.g()) {
                    a10.r(iFloor);
                }
                if (a10.g()) {
                    a10.r(iFloor);
                }
                if (i11 == 0 && iH4 == 0) {
                    a10.q();
                }
            } else if (iH2 == 3) {
                k(a10, 4, 8, 16);
                int iK2 = k(a10, 4, 8, 16);
                if (a10.g()) {
                    k(a10, 8, 16, 0);
                }
                a10.q();
                if (iK2 > 0) {
                    a10.r(iK2 * 8);
                }
            }
        }
    }

    private static void n(A a10, int i10) {
        int iH;
        boolean zG = a10.g();
        int i11 = zG ? 1 : 5;
        int i12 = zG ? 7 : 5;
        int i13 = zG ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (a10.g()) {
                a10.r(7);
                iH = 0;
            } else {
                if (a10.h(2) == 3 && a10.h(i12) * i11 != 0) {
                    a10.q();
                }
                iH = a10.h(i13) * i11;
                if (iH != 0 && iH != 180) {
                    a10.q();
                }
                a10.q();
            }
            if (iH != 0 && iH != 180 && a10.g()) {
                i14++;
            }
            i14++;
        }
    }

    private static void o(A a10) {
        a10.r(3);
        a10.r(8);
        boolean zG = a10.g();
        boolean zG2 = a10.g();
        if (zG) {
            a10.r(5);
        }
        if (zG2) {
            a10.r(6);
        }
    }

    private static void p(A a10) {
        int iH = a10.h(2);
        if (iH == 0) {
            a10.r(6);
            return;
        }
        int iK = k(a10, 5, 8, 16) + 1;
        if (iH == 1) {
            a10.r(iK * 7);
        } else if (iH == 2) {
            n(a10, iK);
        }
    }
}
