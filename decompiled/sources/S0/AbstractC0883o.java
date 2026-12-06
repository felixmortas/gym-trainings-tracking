package S0;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import p152l0.C2208o;
import p152l0.C2212t;

/* JADX INFO: renamed from: S0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0883o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f6755a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f6756b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6757c = {64, 112, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f6758d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f6759e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f6760f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f6761g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f6762h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f6763i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: S0.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f6768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6769f;

        private b(String str, int i10, int i11, int i12, long j10, int i13) {
            this.f6764a = str;
            this.f6766c = i10;
            this.f6765b = i11;
            this.f6767d = i12;
            this.f6768e = j10;
            this.f6769f = i13;
        }
    }

    private static void a(byte[] bArr, int i10) throws p152l0.C {
        int i11 = i10 - 2;
        if (((bArr[i10 - 1] & 255) | ((bArr[i11] << 8) & 65535)) != p191o0.N.v(bArr, 0, i11, 65535)) {
            throw p152l0.C.a("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int b(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            if (z10) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (z10) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    public static int c(int i10) {
        if (i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368) {
            return 1;
        }
        if (i10 == 1683496997 || i10 == 622876772) {
            return 2;
        }
        if (i10 == 1078008818 || i10 == -233094848) {
            return 3;
        }
        return (i10 == 1908687592 || i10 == -398277519) ? 4 : 0;
    }

    private static p191o0.A d(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new p191o0.A(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b11 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b11;
            }
        }
        p191o0.A a10 = new p191o0.A(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            p191o0.A a11 = new p191o0.A(bArrCopyOf);
            while (a11.b() >= 16) {
                a11.r(2);
                a10.f(a11.h(14), 14);
            }
        }
        a10.n(bArrCopyOf);
        return a10;
    }

    private static boolean e(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1 || b10 == 37 || b10 == -14 || b10 == -24;
    }

    public static int f(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static int g(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static C2212t h(byte[] bArr, String str, String str2, int i10, C2208o c2208o) {
        p191o0.A aD = d(bArr);
        aD.r(60);
        int i11 = f6755a[aD.h(6)];
        int i12 = f6756b[aD.h(4)];
        int iH = aD.h(5);
        int[] iArr = f6757c;
        int i13 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        aD.r(10);
        return new C2212t.b().a0(str).o0("audio/vnd.dts").M(i13).N(i11 + (aD.h(2) > 0 ? 1 : 0)).p0(i12).U(c2208o).e0(str2).m0(i10).K();
    }

    public static b i(byte[] bArr) throws p152l0.C {
        int i10;
        int i11;
        int iH;
        int i12;
        long jH1;
        int i13;
        p191o0.A aD = d(bArr);
        aD.r(40);
        int iH2 = aD.h(2);
        if (aD.g()) {
            i10 = 20;
            i11 = 12;
        } else {
            i10 = 16;
            i11 = 8;
        }
        aD.r(i11);
        int iH3 = aD.h(i10) + 1;
        boolean zG = aD.g();
        int iH4 = -1;
        int i14 = 0;
        if (zG) {
            iH = aD.h(2);
            int iH5 = (aD.h(3) + 1) * 512;
            if (aD.g()) {
                aD.r(36);
            }
            int iH6 = aD.h(3) + 1;
            int iH7 = aD.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw p152l0.C.d("Multiple audio presentations or assets not supported");
            }
            int i15 = iH2 + 1;
            int iH8 = aD.h(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                if (((iH8 >> i16) & 1) == 1) {
                    aD.r(8);
                }
            }
            if (aD.g()) {
                aD.r(2);
                int iH9 = (aD.h(2) + 1) << 2;
                int iH10 = aD.h(2) + 1;
                while (i14 < iH10) {
                    aD.r(iH9);
                    i14++;
                }
            }
            i14 = iH5;
        } else {
            iH = -1;
        }
        aD.r(i10);
        aD.r(12);
        if (zG) {
            if (aD.g()) {
                aD.r(4);
            }
            if (aD.g()) {
                aD.r(24);
            }
            if (aD.g()) {
                aD.s(aD.h(10) + 1);
            }
            aD.r(5);
            i12 = f6758d[aD.h(4)];
            iH4 = aD.h(8) + 1;
        } else {
            i12 = -2147483647;
        }
        int i17 = i12;
        if (zG) {
            if (iH == 0) {
                i13 = 32000;
            } else if (iH == 1) {
                i13 = 44100;
            } else {
                if (iH != 2) {
                    throw p152l0.C.a("Unsupported reference clock code in DTS HD header: " + iH, null);
                }
                i13 = 48000;
            }
            jH1 = p191o0.N.h1(i14, 1000000L, i13);
        } else {
            jH1 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", iH4, i17, iH3, jH1, 0);
    }

    public static int j(byte[] bArr) {
        p191o0.A aD = d(bArr);
        aD.r(42);
        return aD.h(aD.g() ? 12 : 8) + 1;
    }

    public static b k(byte[] bArr, AtomicInteger atomicInteger) throws p152l0.C {
        int iH;
        long jH1;
        AtomicInteger atomicInteger2;
        int i10;
        int i11;
        p191o0.A aD = d(bArr);
        int i12 = aD.h(32) == 1078008818 ? 1 : 0;
        int iM = m(aD, f6759e, true) + 1;
        if (i12 == 0) {
            iH = -2147483647;
            jH1 = -9223372036854775807L;
        } else {
            if (!aD.g()) {
                throw p152l0.C.d("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iM);
            int iH2 = aD.h(2);
            if (iH2 == 0) {
                i10 = 512;
            } else if (iH2 == 1) {
                i10 = 480;
            } else {
                if (iH2 != 2) {
                    throw p152l0.C.a("Unsupported base duration index in DTS UHD header: " + iH2, null);
                }
                i10 = 384;
            }
            int iH3 = i10 * (aD.h(3) + 1);
            int iH4 = aD.h(2);
            if (iH4 == 0) {
                i11 = 32000;
            } else if (iH4 == 1) {
                i11 = 44100;
            } else {
                if (iH4 != 2) {
                    throw p152l0.C.a("Unsupported clock rate index in DTS UHD header: " + iH4, null);
                }
                i11 = 48000;
            }
            if (aD.g()) {
                aD.r(36);
            }
            iH = (1 << aD.h(2)) * i11;
            jH1 = p191o0.N.h1(iH3, 1000000L, i11);
        }
        int i13 = iH;
        long j10 = jH1;
        int iM2 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            iM2 += m(aD, f6760f, true);
        }
        if (i12 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m(aD, f6761g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i13, iM + iM2 + (atomicInteger2.get() != 0 ? m(aD, f6762h, true) : 0), j10, 0);
    }

    public static int l(byte[] bArr) {
        p191o0.A aD = d(bArr);
        aD.r(32);
        return m(aD, f6763i, true) + 1;
    }

    private static int m(p191o0.A a10, int[] iArr, boolean z10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && a10.g(); i12++) {
            i11++;
        }
        if (z10) {
            int i13 = 0;
            while (i10 < i11) {
                i13 += 1 << iArr[i10];
                i10++;
            }
            i10 = i13;
        }
        return i10 + a10.h(iArr[i11]);
    }
}
