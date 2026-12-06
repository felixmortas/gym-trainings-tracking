package J0;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class O extends AbstractC0791h {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final p152l0.x f3776v = new l0.x.c().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f3778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final D[] f3779m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p152l0.K[] f3780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f3781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final InterfaceC0793j f3782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f3783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.common.collect.I f3784r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3785s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f3786t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f3787u;

    private static final class a extends AbstractC0805w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f3788f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f3789g;

        public a(p152l0.K k10, Map map) {
            super(k10);
            int iP = k10.p();
            this.f3789g = new long[k10.p()];
            l0.K.c cVar = new l0.K.c();
            for (int i10 = 0; i10 < iP; i10++) {
                this.f3789g[i10] = k10.n(i10, cVar).f31116m;
            }
            int i11 = k10.i();
            this.f3788f = new long[i11];
            l0.K.b bVar = new l0.K.b();
            for (int i12 = 0; i12 < i11; i12++) {
                k10.g(i12, bVar, true);
                long jLongValue = ((Long) AbstractC2240a.e((Long) map.get(bVar.f31082b))).longValue();
                long[] jArr = this.f3788f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f31084d : jLongValue;
                jArr[i12] = jLongValue;
                long j10 = bVar.f31084d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f3789g;
                    int i13 = bVar.f31083c;
                    jArr2[i13] = jArr2[i13] - (j10 - jLongValue);
                }
            }
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            super.g(i10, bVar, z10);
            bVar.f31084d = this.f3788f[i10];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            long jMin;
            super.o(i10, cVar, j10);
            long j11 = this.f3789g[i10];
            cVar.f31116m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = cVar.f31115l;
                if (j12 == -9223372036854775807L) {
                    jMin = cVar.f31115l;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = cVar.f31115l;
            }
            cVar.f31115l = jMin;
            return cVar;
        }
    }

    public static final class b extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3790a;

        public b(int i10) {
            this.f3790a = i10;
        }
    }

    public O(D... dArr) {
        this(false, dArr);
    }

    private void L() {
        l0.K.b bVar = new l0.K.b();
        for (int i10 = 0; i10 < this.f3785s; i10++) {
            long j10 = -this.f3780n[0].f(i10, bVar).o();
            int i11 = 1;
            while (true) {
                p152l0.K[] kArr = this.f3780n;
                if (i11 < kArr.length) {
                    this.f3786t[i10][i11] = j10 - (-kArr[i11].f(i10, bVar).o());
                    i11++;
                }
            }
        }
    }

    private void O() {
        p152l0.K[] kArr;
        l0.K.b bVar = new l0.K.b();
        for (int i10 = 0; i10 < this.f3785s; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                kArr = this.f3780n;
                if (i11 >= kArr.length) {
                    break;
                }
                long jK = kArr[i11].f(i10, bVar).k();
                if (jK != -9223372036854775807L) {
                    long j11 = jK + this.f3786t[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object objM = kArr[0].m(i10);
            this.f3783q.put(objM, Long.valueOf(j10));
            Iterator it = this.f3784r.get(objM).iterator();
            while (it.hasNext()) {
                ((C0788e) it.next()).w(0L, j10);
            }
        }
    }

    @Override // J0.AbstractC0791h, J0.AbstractC0784a
    protected void C(p230r0.C c10) {
        super.C(c10);
        for (int i10 = 0; i10 < this.f3779m.length; i10++) {
            K(Integer.valueOf(i10), this.f3779m[i10]);
        }
    }

    @Override // J0.AbstractC0791h, J0.AbstractC0784a
    protected void E() {
        super.E();
        Arrays.fill(this.f3780n, (Object) null);
        this.f3785s = -1;
        this.f3787u = null;
        this.f3781o.clear();
        Collections.addAll(this.f3781o, this.f3779m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public D.b G(Integer num, D.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.AbstractC0791h
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void J(Integer num, D d10, p152l0.K k10) {
        if (this.f3787u != null) {
            return;
        }
        if (this.f3785s == -1) {
            this.f3785s = k10.i();
        } else if (k10.i() != this.f3785s) {
            this.f3787u = new b(0);
            return;
        }
        if (this.f3786t.length == 0) {
            this.f3786t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f3785s, this.f3780n.length);
        }
        this.f3781o.remove(d10);
        this.f3780n[num.intValue()] = k10;
        if (this.f3781o.isEmpty()) {
            if (this.f3777k) {
                L();
            }
            p152l0.K aVar = this.f3780n[0];
            if (this.f3778l) {
                O();
                aVar = new a(aVar, this.f3783q);
            }
            D(aVar);
        }
    }

    @Override // J0.D
    public void d(C c10) {
        if (this.f3778l) {
            C0788e c0788e = (C0788e) c10;
            for (Map.Entry entry : this.f3784r.a()) {
                if (((C0788e) entry.getValue()).equals(c0788e)) {
                    this.f3784r.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            c10 = c0788e.f3941a;
        }
        N n10 = (N) c10;
        int i10 = 0;
        while (true) {
            D[] dArr = this.f3779m;
            if (i10 >= dArr.length) {
                return;
            }
            dArr[i10].d(n10.j(i10));
            i10++;
        }
    }

    @Override // J0.D
    public p152l0.x e() {
        D[] dArr = this.f3779m;
        return dArr.length > 0 ? dArr[0].e() : f3776v;
    }

    @Override // J0.D
    public C n(D.b bVar, O0.b bVar2, long j10) {
        int length = this.f3779m.length;
        C[] cArr = new C[length];
        int iB = this.f3780n[0].b(bVar.f3729a);
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = this.f3779m[i10].n(bVar.a(this.f3780n[i10].m(iB)), bVar2, j10 - this.f3786t[iB][i10]);
        }
        N n10 = new N(this.f3782p, this.f3786t[iB], cArr);
        if (!this.f3778l) {
            return n10;
        }
        C0788e c0788e = new C0788e(n10, true, 0L, ((Long) AbstractC2240a.e((Long) this.f3783q.get(bVar.f3729a))).longValue());
        this.f3784r.put(bVar.f3729a, c0788e);
        return c0788e;
    }

    @Override // J0.D
    public void p(p152l0.x xVar) {
        this.f3779m[0].p(xVar);
    }

    @Override // J0.AbstractC0791h, J0.D
    public void r() throws b {
        b bVar = this.f3787u;
        if (bVar != null) {
            throw bVar;
        }
        super.r();
    }

    public O(boolean z10, D... dArr) {
        this(z10, false, dArr);
    }

    public O(boolean z10, boolean z11, D... dArr) {
        this(z10, z11, new C0794k(), dArr);
    }

    public O(boolean z10, boolean z11, InterfaceC0793j interfaceC0793j, D... dArr) {
        this.f3777k = z10;
        this.f3778l = z11;
        this.f3779m = dArr;
        this.f3782p = interfaceC0793j;
        this.f3781o = new ArrayList(Arrays.asList(dArr));
        this.f3785s = -1;
        this.f3780n = new p152l0.K[dArr.length];
        this.f3786t = new long[0][];
        this.f3783q = new HashMap();
        this.f3784r = com.google.common.collect.J.a().a().e();
    }
}
