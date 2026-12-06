package ic;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: ic.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2059v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f29769e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f29770f = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p097gc.e f29771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f29772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f29773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f29774d;

    /* JADX INFO: renamed from: ic.v$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2059v(p097gc.e descriptor, Function2 readIfAbsent) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(readIfAbsent, "readIfAbsent");
        this.f29771a = descriptor;
        this.f29772b = readIfAbsent;
        int iE = descriptor.e();
        if (iE <= 64) {
            this.f29773c = iE != 64 ? (-1) << iE : 0L;
            this.f29774d = f29770f;
        } else {
            this.f29773c = 0L;
            this.f29774d = e(iE);
        }
    }

    private final void b(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f29774d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    private final int c() {
        int length = this.f29774d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f29774d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.f29772b.invoke(this.f29771a, Integer.valueOf(i13))).booleanValue()) {
                    this.f29774d[i10] = j10;
                    return i13;
                }
            }
            this.f29774d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    private final long[] e(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[AbstractC2392i.G(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final void a(int i10) {
        if (i10 < 64) {
            this.f29773c |= 1 << i10;
        } else {
            b(i10);
        }
    }

    public final int d() {
        int iNumberOfTrailingZeros;
        int iE = this.f29771a.e();
        do {
            long j10 = this.f29773c;
            if (j10 == -1) {
                if (iE > 64) {
                    return c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f29773c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f29772b.invoke(this.f29771a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
