package S0;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.nio.ByteBuffer;
import p152l0.C2208o;
import p152l0.C2212t;

/* JADX INFO: renamed from: S0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0871c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f6668a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE};

    /* JADX INFO: renamed from: S0.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6673e;

        private b(int i10, int i11, int i12, int i13, int i14) {
            this.f6669a = i10;
            this.f6671c = i11;
            this.f6670b = i12;
            this.f6672d = i13;
            this.f6673e = i14;
        }
    }

    public static void a(int i10, p191o0.B b10) {
        b10.Q(7);
        byte[] bArrE = b10.e();
        bArrE[0] = -84;
        bArrE[1] = 64;
        bArrE[2] = -1;
        bArrE[3] = -1;
        bArrE[4] = (byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArrE[5] = (byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArrE[6] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
    }

    public static C2212t b(p191o0.B b10, String str, String str2, C2208o c2208o) {
        b10.V(1);
        return new C2212t.b().a0(str).o0("audio/ac4").N(2).p0(((b10.H() & 32) >> 5) == 1 ? 48000 : 44100).U(c2208o).e0(str2).K();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new p191o0.A(bArr)).f6673e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static b d(p191o0.A a10) {
        int i10;
        int i11;
        int i12;
        int iH = a10.h(16);
        int iH2 = a10.h(16);
        if (iH2 == 65535) {
            iH2 = a10.h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iH2 + i10;
        if (iH == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iH3 = a10.h(2);
        if (iH3 == 3) {
            iH3 += f(a10, 2);
        }
        int i15 = iH3;
        int iH4 = a10.h(10);
        if (a10.g() && a10.h(3) > 0) {
            a10.r(2);
        }
        int i16 = 48000;
        if (!a10.g()) {
            i16 = 44100;
        }
        int iH5 = a10.h(4);
        if (i16 != 44100 || iH5 != 13) {
            if (i16 == 48000) {
                int[] iArr = f6668a;
                if (iH5 < iArr.length) {
                    int i17 = iArr[iH5];
                    int i18 = iH4 % 5;
                    if (i18 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iH5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new b(i15, 2, i16, i14, i12);
        }
        i11 = f6668a[iH5];
        i12 = i11;
        return new b(i15, 2, i16, i14, i12);
    }

    public static int e(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static int f(p191o0.A a10, int i10) {
        int i11 = 0;
        while (true) {
            int iH = i11 + a10.h(i10);
            if (!a10.g()) {
                return iH;
            }
            i11 = (iH + 1) << i10;
        }
    }
}
