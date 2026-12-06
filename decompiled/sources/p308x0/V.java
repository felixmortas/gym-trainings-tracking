package p308x0;

import M6.d;
import com.facebook.react.uimanager.Spacing;
import com.google.common.primitives.f;
import io.sentry.SentryLockReason;
import java.math.RoundingMode;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class V implements M.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f37893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f37894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f37895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f37896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f37897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37899h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f37900a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37901b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f37902c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f37903d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f37904e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f37905f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f37906g = 4;

        public V h() {
            return new V(this);
        }
    }

    protected V(a aVar) {
        this.f37893b = aVar.f37900a;
        this.f37894c = aVar.f37901b;
        this.f37895d = aVar.f37902c;
        this.f37896e = aVar.f37903d;
        this.f37897f = aVar.f37904e;
        this.f37898g = aVar.f37905f;
        this.f37899h = aVar.f37906g;
    }

    protected static int b(int i10, int i11, int i12) {
        return f.d(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    protected static int d(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case Spacing.BLOCK /* 9 */:
                return 40000;
            case Spacing.BLOCK_END /* 10 */:
                return 100000;
            case Spacing.BLOCK_START /* 11 */:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case SentryLockReason.ANY /* 15 */:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    @Override // x0.M.e
    public int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    protected int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return g(i10, i14, i13);
        }
        if (i12 == 1) {
            return e(i11);
        }
        if (i12 == 2) {
            return f(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i10) {
        return f.d((((long) this.f37897f) * ((long) d(i10))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i10, int i11) {
        int i12;
        int iD;
        int i13 = this.f37896e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f37899h;
            }
            if (i11 != -1) {
                iD = d.b(i11, 8, RoundingMode.CEILING);
            } else {
                iD = d(i10);
            }
            return f.d((((long) i13) * ((long) iD)) / 1000000);
        }
        i12 = this.f37898g;
        i13 *= i12;
        if (i11 != -1) {
            iD = d.b(i11, 8, RoundingMode.CEILING);
        } else {
            iD = d(i10);
        }
        return f.d((((long) i13) * ((long) iD)) / 1000000);
    }

    protected int g(int i10, int i11, int i12) {
        return N.p(i10 * this.f37895d, b(this.f37893b, i11, i12), b(this.f37894c, i11, i12));
    }
}
