package J0;

import com.revenuecat.purchases.common.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class N implements C, C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C[] f3765a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0793j f3767c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C.a f3770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l0 f3771g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c0 f3773i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f3768d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f3769e = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap f3766b = new IdentityHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C[] f3772h = new C[0];

    private static final class a implements N0.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N0.x f3774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p152l0.L f3775b;

        public a(N0.x xVar, p152l0.L l10) {
            this.f3774a = xVar;
            this.f3775b = l10;
        }

        @Override // N0.x
        public long a() {
            return this.f3774a.a();
        }

        @Override // N0.x
        public boolean b(int i10, long j10) {
            return this.f3774a.b(i10, j10);
        }

        @Override // N0.A
        public int c(C2212t c2212t) {
            return this.f3774a.l(this.f3775b.b(c2212t));
        }

        @Override // N0.x
        public int d() {
            return this.f3774a.d();
        }

        @Override // N0.x
        public void disable() {
            this.f3774a.disable();
        }

        @Override // N0.x
        public void e(long j10, long j11, long j12, List list, L0.n[] nVarArr) {
            this.f3774a.e(j10, j11, j12, list, nVarArr);
        }

        @Override // N0.x
        public void enable() {
            this.f3774a.enable();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3774a.equals(aVar.f3774a) && this.f3775b.equals(aVar.f3775b);
        }

        @Override // N0.A
        public C2212t f(int i10) {
            return this.f3775b.a(this.f3774a.g(i10));
        }

        @Override // N0.A
        public int g(int i10) {
            return this.f3774a.g(i10);
        }

        @Override // N0.x
        public boolean h(int i10, long j10) {
            return this.f3774a.h(i10, j10);
        }

        public int hashCode() {
            return ((527 + this.f3775b.hashCode()) * 31) + this.f3774a.hashCode();
        }

        @Override // N0.x
        public void i(float f10) {
            this.f3774a.i(f10);
        }

        @Override // N0.x
        public Object j() {
            return this.f3774a.j();
        }

        @Override // N0.x
        public void k() {
            this.f3774a.k();
        }

        @Override // N0.A
        public int l(int i10) {
            return this.f3774a.l(i10);
        }

        @Override // N0.A
        public int length() {
            return this.f3774a.length();
        }

        @Override // N0.A
        public p152l0.L m() {
            return this.f3775b;
        }

        @Override // N0.x
        public void n(boolean z10) {
            this.f3774a.n(z10);
        }

        @Override // N0.x
        public int o(long j10, List list) {
            return this.f3774a.o(j10, list);
        }

        @Override // N0.x
        public int p() {
            return this.f3774a.p();
        }

        @Override // N0.x
        public C2212t q() {
            return this.f3775b.a(this.f3774a.p());
        }

        @Override // N0.x
        public int r() {
            return this.f3774a.r();
        }

        @Override // N0.x
        public boolean s(long j10, L0.e eVar, List list) {
            return this.f3774a.s(j10, eVar, list);
        }

        @Override // N0.x
        public void t() {
            this.f3774a.t();
        }
    }

    public N(InterfaceC0793j interfaceC0793j, long[] jArr, C... cArr) {
        this.f3767c = interfaceC0793j;
        this.f3765a = cArr;
        this.f3773i = interfaceC0793j.b();
        for (int i10 = 0; i10 < cArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f3765a[i10] = new i0(cArr[i10], j10);
            }
        }
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        if (this.f3768d.isEmpty()) {
            return this.f3773i.a(w10);
        }
        int size = this.f3768d.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C) this.f3768d.get(i10)).a(w10);
        }
        return false;
    }

    @Override // J0.C, J0.c0
    public long d() {
        return this.f3773i.d();
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f3773i.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f3773i.f();
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        C[] cArr = this.f3772h;
        return (cArr.length > 0 ? cArr[0] : this.f3765a[0]).g(j10, f10);
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f3773i.h(j10);
    }

    public C j(int i10) {
        C c10 = this.f3765a[i10];
        return c10 instanceof i0 ? ((i0) c10).c() : c10;
    }

    @Override // J0.C
    public long k(long j10) {
        long jK = this.f3772h[0].k(j10);
        int i10 = 1;
        while (true) {
            C[] cArr = this.f3772h;
            if (i10 >= cArr.length) {
                return jK;
            }
            if (cArr[i10].k(jK) != jK) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // J0.C
    public long l() {
        long j10 = -9223372036854775807L;
        for (C c10 : this.f3772h) {
            long jL = c10.l();
            if (jL == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && c10.k(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (C c11 : this.f3772h) {
                    if (c11 == c10) {
                        break;
                    }
                    if (c11.k(jL) != jL) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jL;
            } else if (jL != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // J0.C.a
    public void m(C c10) {
        this.f3768d.remove(c10);
        if (!this.f3768d.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (C c11 : this.f3765a) {
            i10 += c11.t().f4046a;
        }
        p152l0.L[] lArr = new p152l0.L[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C[] cArr = this.f3765a;
            if (i11 >= cArr.length) {
                this.f3771g = new l0(lArr);
                ((C.a) AbstractC2240a.e(this.f3770f)).m(this);
                return;
            }
            l0 l0VarT = cArr[i11].t();
            int i13 = l0VarT.f4046a;
            int i14 = 0;
            while (i14 < i13) {
                p152l0.L lB = l0VarT.b(i14);
                C2212t[] c2212tArr = new C2212t[lB.f31122a];
                for (int i15 = 0; i15 < lB.f31122a; i15++) {
                    C2212t c2212tA = lB.a(i15);
                    C2212t.b bVarA = c2212tA.a();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
                    String str = c2212tA.f31407a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    c2212tArr[i15] = bVarA.a0(sb2.toString()).K();
                }
                p152l0.L l10 = new p152l0.L(i11 + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + lB.f31123b, c2212tArr);
                this.f3769e.put(l10, lB);
                lArr[i12] = l10;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[xVarArr.length];
        int[] iArr2 = new int[xVarArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < xVarArr.length; i11++) {
            b0 b0Var = b0VarArr[i11];
            Integer num = b0Var == null ? null : (Integer) this.f3766b.get(b0Var);
            iArr[i11] = num == null ? -1 : num.intValue();
            N0.x xVar = xVarArr[i11];
            if (xVar != null) {
                String str = xVar.m().f31123b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR)));
            } else {
                iArr2[i11] = -1;
            }
        }
        this.f3766b.clear();
        int length = xVarArr.length;
        b0[] b0VarArr2 = new b0[length];
        b0[] b0VarArr3 = new b0[xVarArr.length];
        N0.x[] xVarArr2 = new N0.x[xVarArr.length];
        ArrayList arrayList = new ArrayList(this.f3765a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f3765a.length) {
            for (int i13 = i10; i13 < xVarArr.length; i13++) {
                b0VarArr3[i13] = iArr[i13] == i12 ? b0VarArr[i13] : null;
                if (iArr2[i13] == i12) {
                    N0.x xVar2 = (N0.x) AbstractC2240a.e(xVarArr[i13]);
                    xVarArr2[i13] = new a(xVar2, (p152l0.L) AbstractC2240a.e((p152l0.L) this.f3769e.get(xVar2.m())));
                } else {
                    xVarArr2[i13] = null;
                }
            }
            int i14 = i12;
            long jN = this.f3765a[i12].n(xVarArr2, zArr, b0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jN;
            } else if (jN != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < xVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    b0 b0Var2 = (b0) AbstractC2240a.e(b0VarArr3[i15]);
                    b0VarArr2[i15] = b0VarArr3[i15];
                    this.f3766b.put(b0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    AbstractC2240a.g(b0VarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.f3765a[i14]);
            }
            i12 = i14 + 1;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(b0VarArr2, i16, b0VarArr, i16, length);
        this.f3772h = (C[]) arrayList.toArray(new C[i16]);
        this.f3773i = this.f3767c.c(arrayList, com.google.common.collect.F.k(arrayList, new K6.f() { // from class: J0.M
            @Override // K6.f
            public final Object apply(Object obj) {
                return ((C) obj).t().c();
            }
        }));
        return j11;
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void b(C c10) {
        ((C.a) AbstractC2240a.e(this.f3770f)).b(this);
    }

    @Override // J0.C
    public void q() {
        for (C c10 : this.f3765a) {
            c10.q();
        }
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f3770f = aVar;
        Collections.addAll(this.f3768d, this.f3765a);
        for (C c10 : this.f3765a) {
            c10.s(this, j10);
        }
    }

    @Override // J0.C
    public l0 t() {
        return (l0) AbstractC2240a.e(this.f3771g);
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        for (C c10 : this.f3772h) {
            c10.u(j10, z10);
        }
    }
}
