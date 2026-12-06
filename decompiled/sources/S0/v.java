package S0;

import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f6772a;
    }

    private static boolean a(p191o0.B b10, y yVar, int i10) {
        int iJ = j(b10, i10);
        return iJ != -1 && iJ <= yVar.f6777b;
    }

    private static boolean b(p191o0.B b10, int i10) {
        return b10.H() == p191o0.N.y(b10.e(), i10, b10.f() - 1, 0);
    }

    private static boolean c(p191o0.B b10, y yVar, boolean z10, a aVar) {
        try {
            long jO = b10.O();
            if (!z10) {
                jO *= (long) yVar.f6777b;
            }
            aVar.f6772a = jO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(p191o0.B b10, y yVar, int i10, a aVar) {
        int iF = b10.f();
        long J10 = b10.J();
        long j10 = J10 >>> 16;
        if (j10 != i10) {
            return false;
        }
        return g((int) ((J10 >> 4) & 15), yVar) && f((int) ((J10 >> 1) & 7), yVar) && !(((J10 & 1) > 1L ? 1 : ((J10 & 1) == 1L ? 0 : -1)) == 0) && c(b10, yVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(b10, yVar, (int) ((J10 >> 12) & 15)) && e(b10, yVar, (int) ((J10 >> 8) & 15)) && b(b10, iF);
    }

    private static boolean e(p191o0.B b10, y yVar, int i10) {
        int i11 = yVar.f6780e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == yVar.f6781f;
        }
        if (i10 == 12) {
            return b10.H() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iN = b10.N();
            if (i10 == 14) {
                iN *= 10;
            }
            if (iN == i11) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i10, y yVar) {
        return i10 == 0 || i10 == yVar.f6784i;
    }

    private static boolean g(int i10, y yVar) {
        if (i10 <= 7) {
            return i10 == yVar.f6782g - 1;
        }
        return i10 <= 10 && yVar.f6782g == 2;
    }

    public static boolean h(InterfaceC0885q interfaceC0885q, y yVar, int i10, a aVar) {
        long jG = interfaceC0885q.g();
        byte[] bArr = new byte[2];
        interfaceC0885q.n(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC0885q.e();
            interfaceC0885q.h((int) (jG - interfaceC0885q.getPosition()));
            return false;
        }
        p191o0.B b10 = new p191o0.B(16);
        System.arraycopy(bArr, 0, b10.e(), 0, 2);
        b10.T(AbstractC0886s.c(interfaceC0885q, b10.e(), 2, 14));
        interfaceC0885q.e();
        interfaceC0885q.h((int) (jG - interfaceC0885q.getPosition()));
        return d(b10, yVar, i10, aVar);
    }

    public static long i(InterfaceC0885q interfaceC0885q, y yVar) throws p152l0.C {
        interfaceC0885q.e();
        interfaceC0885q.h(1);
        byte[] bArr = new byte[1];
        interfaceC0885q.n(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC0885q.h(2);
        int i10 = z10 ? 7 : 6;
        p191o0.B b10 = new p191o0.B(i10);
        b10.T(AbstractC0886s.c(interfaceC0885q, b10.e(), 0, i10));
        interfaceC0885q.e();
        a aVar = new a();
        if (c(b10, yVar, z10, aVar)) {
            return aVar.f6772a;
        }
        throw p152l0.C.a(null, null);
    }

    public static int j(p191o0.B b10, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return b10.H() + 1;
            case 7:
                return b10.N() + 1;
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
            case 12:
            case 13:
            case 14:
            case SentryLockReason.ANY /* 15 */:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
