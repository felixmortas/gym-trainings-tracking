package N0;

import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.J;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p152l0.C2212t;
import p152l0.K;
import p152l0.L;
import p191o0.InterfaceC2243d;
import p191o0.N;

/* JADX INFO: renamed from: N0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0819a extends AbstractC0821c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O0.d f4954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f4955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f4956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f4957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4959m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f4960n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f4961o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC1768x f4962p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2243d f4963q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f4964r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4965s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4966t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f4967u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private L0.m f4968v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f4969w;

    /* JADX INFO: renamed from: N0.a$a, reason: collision with other inner class name */
    public static final class C0104a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4971b;

        public C0104a(long j10, long j11) {
            this.f4970a = j10;
            this.f4971b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0104a)) {
                return false;
            }
            C0104a c0104a = (C0104a) obj;
            return this.f4970a == c0104a.f4970a && this.f4971b == c0104a.f4971b;
        }

        public int hashCode() {
            return (((int) this.f4970a) * 31) + ((int) this.f4971b);
        }
    }

    /* JADX INFO: renamed from: N0.a$b */
    public static class b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f4975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f4977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f4978g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC2243d f4979h;

        public b() {
            this(MetricsBatchProcessor.MAX_QUEUE_SIZE, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // N0.x.b
        public final x[] a(x.a[] aVarArr, O0.d dVar, J0.D.b bVar, K k10) {
            O0.d dVar2;
            x xVarB;
            AbstractC1768x abstractC1768xZ = C0819a.z(aVarArr);
            x[] xVarArr = new x[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                x.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f5118b;
                    if (iArr.length == 0) {
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            xVarB = new y(aVar.f5117a, iArr[0], aVar.f5119c);
                            dVar2 = dVar;
                        } else {
                            dVar2 = dVar;
                            xVarB = b(aVar.f5117a, iArr, aVar.f5119c, dVar2, (AbstractC1768x) abstractC1768xZ.get(i10));
                        }
                        xVarArr[i10] = xVarB;
                    }
                } else {
                    dVar2 = dVar;
                }
                i10++;
                dVar = dVar2;
            }
            return xVarArr;
        }

        protected C0819a b(L l10, int[] iArr, int i10, O0.d dVar, AbstractC1768x abstractC1768x) {
            return new C0819a(l10, iArr, i10, dVar, this.f4972a, this.f4973b, this.f4974c, this.f4975d, this.f4976e, this.f4977f, this.f4978g, abstractC1768x, this.f4979h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC2243d.f33130a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC2243d interfaceC2243d) {
            this.f4972a = i10;
            this.f4973b = i11;
            this.f4974c = i12;
            this.f4975d = i13;
            this.f4976e = i14;
            this.f4977f = f10;
            this.f4978g = f11;
            this.f4979h = interfaceC2243d;
        }
    }

    protected C0819a(L l10, int[] iArr, int i10, O0.d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, InterfaceC2243d interfaceC2243d) {
        long j13;
        super(l10, iArr, i10);
        if (j12 < j10) {
            p191o0.q.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f4954h = dVar;
        this.f4955i = j10 * 1000;
        this.f4956j = j11 * 1000;
        this.f4957k = j13 * 1000;
        this.f4958l = i11;
        this.f4959m = i12;
        this.f4960n = f10;
        this.f4961o = f11;
        this.f4962p = AbstractC1768x.r(list);
        this.f4963q = interfaceC2243d;
        this.f4964r = 1.0f;
        this.f4966t = 0;
        this.f4967u = -9223372036854775807L;
        this.f4969w = -2147483647L;
    }

    private long A(long j10) {
        long jG = G(j10);
        if (this.f4962p.isEmpty()) {
            return jG;
        }
        int i10 = 1;
        while (i10 < this.f4962p.size() - 1 && ((C0104a) this.f4962p.get(i10)).f4970a < jG) {
            i10++;
        }
        C0104a c0104a = (C0104a) this.f4962p.get(i10 - 1);
        C0104a c0104a2 = (C0104a) this.f4962p.get(i10);
        long j11 = c0104a.f4970a;
        float f10 = (jG - j11) / (c0104a2.f4970a - j11);
        long j12 = c0104a.f4971b;
        return j12 + ((long) (f10 * (c0104a2.f4971b - j12)));
    }

    private long B(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        L0.m mVar = (L0.m) com.google.common.collect.C.d(list);
        long j10 = mVar.f4371g;
        if (j10 != -9223372036854775807L) {
            long j11 = mVar.f4372h;
            if (j11 != -9223372036854775807L) {
                return j11 - j10;
            }
        }
        return -9223372036854775807L;
    }

    private long D(L0.n[] nVarArr, List list) {
        int i10 = this.f4965s;
        if (i10 < nVarArr.length && nVarArr[i10].next()) {
            L0.n nVar = nVarArr[this.f4965s];
            return nVar.b() - nVar.a();
        }
        for (L0.n nVar2 : nVarArr) {
            if (nVar2.next()) {
                return nVar2.b() - nVar2.a();
            }
        }
        return B(list);
    }

    private static long[][] E(x.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            x.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f5118b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f5118b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f5117a.a(iArr[i11]).f31415i;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static AbstractC1768x F(long[][] jArr) {
        com.google.common.collect.E e10 = J.c().a().e();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    e10.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return AbstractC1768x.r(e10.values());
    }

    private long G(long j10) {
        long jD = this.f4954h.d();
        this.f4969w = jD;
        long j11 = (long) (jD * this.f4960n);
        long jB = this.f4954h.b();
        if (jB == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (j11 / this.f4964r);
        }
        float f10 = j10;
        return (long) ((j11 * Math.max((f10 / this.f4964r) - jB, 0.0f)) / f10);
    }

    private long H(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f4955i;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f4961o), this.f4955i);
    }

    private static void w(List list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC1768x.a aVar = (AbstractC1768x.a) list.get(i10);
            if (aVar != null) {
                aVar.a(new C0104a(j10, jArr[i10]));
            }
        }
    }

    private int y(long j10, long j11) {
        long jA = A(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f4981b; i11++) {
            if (j10 == Long.MIN_VALUE || !b(i11, j10)) {
                C2212t c2212tF = f(i11);
                if (x(c2212tF, c2212tF.f31415i, jA)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1768x z(x.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (x.a aVar : aVarArr) {
            if (aVar == null || aVar.f5118b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC1768x.a aVarN = AbstractC1768x.n();
                aVarN.a(new C0104a(0L, 0L));
                arrayList.add(aVarN);
            }
        }
        long[][] jArrE = E(aVarArr);
        int[] iArr = new int[jArrE.length];
        long[] jArr = new long[jArrE.length];
        for (int i10 = 0; i10 < jArrE.length; i10++) {
            long[] jArr2 = jArrE[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        w(arrayList, jArr);
        AbstractC1768x abstractC1768xF = F(jArrE);
        for (int i11 = 0; i11 < abstractC1768xF.size(); i11++) {
            int iIntValue = ((Integer) abstractC1768xF.get(i11)).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrE[iIntValue][i12];
            w(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        w(arrayList, jArr);
        AbstractC1768x.a aVarN2 = AbstractC1768x.n();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC1768x.a aVar2 = (AbstractC1768x.a) arrayList.get(i14);
            aVarN2.a(aVar2 == null ? AbstractC1768x.w() : aVar2.k());
        }
        return aVarN2.k();
    }

    protected long C() {
        return this.f4957k;
    }

    protected boolean I(long j10, List list) {
        long j11 = this.f4967u;
        if (j11 == -9223372036854775807L || j10 - j11 >= 1000) {
            return true;
        }
        return (list.isEmpty() || ((L0.m) com.google.common.collect.C.d(list)).equals(this.f4968v)) ? false : true;
    }

    @Override // N0.x
    public long a() {
        return this.f4969w;
    }

    @Override // N0.x
    public int d() {
        return this.f4965s;
    }

    @Override // N0.AbstractC0821c, N0.x
    public void disable() {
        this.f4968v = null;
    }

    @Override // N0.x
    public void e(long j10, long j11, long j12, List list, L0.n[] nVarArr) {
        long jC = this.f4963q.c();
        long jD = D(nVarArr, list);
        int i10 = this.f4966t;
        if (i10 == 0) {
            this.f4966t = 1;
            this.f4965s = y(jC, jD);
            return;
        }
        int i11 = this.f4965s;
        int iC = list.isEmpty() ? -1 : c(((L0.m) com.google.common.collect.C.d(list)).f4368d);
        if (iC != -1) {
            i10 = ((L0.m) com.google.common.collect.C.d(list)).f4369e;
            i11 = iC;
        }
        int iY = y(jC, jD);
        if (iY != i11 && !b(i11, jC)) {
            C2212t c2212tF = f(i11);
            C2212t c2212tF2 = f(iY);
            long jH = H(j12, jD);
            int i12 = c2212tF2.f31415i;
            int i13 = c2212tF.f31415i;
            if ((i12 > i13 && j11 < jH) || (i12 < i13 && j11 >= this.f4956j)) {
                iY = i11;
            }
        }
        if (iY != i11) {
            i10 = 3;
        }
        this.f4966t = i10;
        this.f4965s = iY;
    }

    @Override // N0.AbstractC0821c, N0.x
    public void enable() {
        this.f4967u = -9223372036854775807L;
        this.f4968v = null;
    }

    @Override // N0.AbstractC0821c, N0.x
    public void i(float f10) {
        this.f4964r = f10;
    }

    @Override // N0.x
    public Object j() {
        return null;
    }

    @Override // N0.AbstractC0821c, N0.x
    public int o(long j10, List list) {
        int i10;
        int i11;
        long jC = this.f4963q.c();
        if (!I(jC, list)) {
            return list.size();
        }
        this.f4967u = jC;
        this.f4968v = list.isEmpty() ? null : (L0.m) com.google.common.collect.C.d(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jO0 = N.o0(((L0.m) list.get(size - 1)).f4371g - j10, this.f4964r);
        long jC2 = C();
        if (jO0 >= jC2) {
            C2212t c2212tF = f(y(jC, B(list)));
            for (int i12 = 0; i12 < size; i12++) {
                L0.m mVar = (L0.m) list.get(i12);
                C2212t c2212t = mVar.f4368d;
                if (N.o0(mVar.f4371g - j10, this.f4964r) >= jC2 && c2212t.f31415i < c2212tF.f31415i && (i10 = c2212t.f31427u) != -1 && i10 <= this.f4959m && (i11 = c2212t.f31426t) != -1 && i11 <= this.f4958l && i10 < c2212tF.f31427u) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // N0.x
    public int r() {
        return this.f4966t;
    }

    protected boolean x(C2212t c2212t, int i10, long j10) {
        return ((long) i10) <= j10;
    }
}
