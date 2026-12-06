package androidx.media3.exoplayer.hls;

import A0.t;
import A0.u;
import J0.C;
import J0.InterfaceC0793j;
import J0.K;
import J0.b0;
import J0.c0;
import J0.l0;
import N0.x;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import com.revenuecat.purchases.common.Constants;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p152l0.A;
import p152l0.B;
import p152l0.C2208o;
import p152l0.C2212t;
import p152l0.L;
import p191o0.AbstractC2240a;
import p191o0.N;
import p282v0.F;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
final class g implements C, C0.k.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private c0 f14825A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0.e f14826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0.k f14827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B0.d f14828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p230r0.C f14829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final O0.e f14830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f14831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t.a f14832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O0.k f14833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final K.a f14834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0.b f14835j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC0793j f14838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f14839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f14840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x1 f14842q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f14844s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C.a f14845t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14846u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l0 f14847v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f14851z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l.b f14843r = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final IdentityHashMap f14836k = new IdentityHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final B0.j f14837l = new B0.j();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l[] f14848w = new l[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l[] f14849x = new l[0];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int[][] f14850y = new int[0][];

    private class b implements l.b {
        private b() {
        }

        @Override // J0.c0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(l lVar) {
            g.this.f14845t.b(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void i() {
            if (g.j(g.this) > 0) {
                return;
            }
            int i10 = 0;
            for (l lVar : g.this.f14848w) {
                i10 += lVar.t().f4046a;
            }
            L[] lArr = new L[i10];
            int i11 = 0;
            for (l lVar2 : g.this.f14848w) {
                int i12 = lVar2.t().f4046a;
                int i13 = 0;
                while (i13 < i12) {
                    lArr[i11] = lVar2.t().b(i13);
                    i13++;
                    i11++;
                }
            }
            g.this.f14847v = new l0(lArr);
            g.this.f14845t.m(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void o(Uri uri) {
            g.this.f14827b.f(uri);
        }
    }

    public g(B0.e eVar, C0.k kVar, B0.d dVar, p230r0.C c10, O0.e eVar2, u uVar, t.a aVar, O0.k kVar2, K.a aVar2, O0.b bVar, InterfaceC0793j interfaceC0793j, boolean z10, int i10, boolean z11, x1 x1Var, long j10) {
        this.f14826a = eVar;
        this.f14827b = kVar;
        this.f14828c = dVar;
        this.f14829d = c10;
        this.f14830e = eVar2;
        this.f14831f = uVar;
        this.f14832g = aVar;
        this.f14833h = kVar2;
        this.f14834i = aVar2;
        this.f14835j = bVar;
        this.f14838m = interfaceC0793j;
        this.f14839n = z10;
        this.f14840o = i10;
        this.f14841p = z11;
        this.f14842q = x1Var;
        this.f14844s = j10;
        this.f14825A = interfaceC0793j.b();
    }

    private static Map A(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C2208o c2208oX = (C2208o) list.get(i10);
            String str = c2208oX.f31351c;
            i10++;
            int i11 = i10;
            while (i11 < arrayList.size()) {
                C2208o c2208o = (C2208o) arrayList.get(i11);
                if (TextUtils.equals(c2208o.f31351c, str)) {
                    c2208oX = c2208oX.x(c2208o);
                    arrayList.remove(i11);
                } else {
                    i11++;
                }
            }
            map.put(str, c2208oX);
        }
        return map;
    }

    private static C2212t B(C2212t c2212t) {
        String strU = N.U(c2212t.f31416j, 2);
        return new C2212t.b().a0(c2212t.f31407a).c0(c2212t.f31408b).d0(c2212t.f31409c).Q(c2212t.f31419m).o0(B.g(strU)).O(strU).h0(c2212t.f31417k).M(c2212t.f31413g).j0(c2212t.f31414h).v0(c2212t.f31426t).Y(c2212t.f31427u).X(c2212t.f31428v).q0(c2212t.f31411e).m0(c2212t.f31412f).K();
    }

    static /* synthetic */ int j(g gVar) {
        int i10 = gVar.f14846u - 1;
        gVar.f14846u = i10;
        return i10;
    }

    private void v(long j10, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = ((C0.g.a) list.get(i10)).f1019d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z10 = true;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (N.c(str, ((C0.g.a) list.get(i11)).f1019d)) {
                        C0.g.a aVar = (C0.g.a) list.get(i11);
                        arrayList3.add(Integer.valueOf(i11));
                        arrayList.add(aVar.f1016a);
                        arrayList2.add(aVar.f1017b);
                        z10 &= N.T(aVar.f1017b.f31416j, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                l lVarY = y(str2, 1, (Uri[]) arrayList.toArray((Uri[]) N.j(new Uri[0])), (C2212t[]) arrayList2.toArray(new C2212t[0]), null, Collections.EMPTY_LIST, map, j10);
                list3.add(com.google.common.primitives.f.m(arrayList3));
                list2.add(lVarY);
                if (this.f14839n && z10) {
                    lVarY.e0(new L[]{new L(str2, (C2212t[]) arrayList2.toArray(new C2212t[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void w(C0.g gVar, long j10, List list, List list2, Map map) {
        int i10;
        boolean z10;
        boolean z11;
        int size = gVar.f1007e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < gVar.f1007e.size(); i13++) {
            C2212t c2212t = ((C0.g.b) gVar.f1007e.get(i13)).f1021b;
            if (c2212t.f31427u > 0 || N.U(c2212t.f31416j, 2) != null) {
                iArr[i13] = 2;
                i11++;
            } else if (N.U(c2212t.f31416j, 1) != null) {
                iArr[i13] = 1;
                i12++;
            } else {
                iArr[i13] = -1;
            }
        }
        if (i11 > 0) {
            i10 = i11;
            z11 = false;
            z10 = true;
        } else if (i12 < size) {
            i10 = size - i12;
            z10 = false;
            z11 = true;
        } else {
            i10 = size;
            z10 = false;
            z11 = false;
        }
        Uri[] uriArr = new Uri[i10];
        C2212t[] c2212tArr = new C2212t[i10];
        int[] iArr2 = new int[i10];
        int i14 = 0;
        for (int i15 = 0; i15 < gVar.f1007e.size(); i15++) {
            if ((!z10 || iArr[i15] == 2) && (!z11 || iArr[i15] != 1)) {
                C0.g.b bVar = (C0.g.b) gVar.f1007e.get(i15);
                uriArr[i14] = bVar.f1020a;
                c2212tArr[i14] = bVar.f1021b;
                iArr2[i14] = i15;
                i14++;
            }
        }
        String str = c2212tArr[0].f31416j;
        int iT = N.T(str, 2);
        int iT2 = N.T(str, 1);
        boolean z12 = (iT2 == 1 || (iT2 == 0 && gVar.f1009g.isEmpty())) && iT <= 1 && iT2 + iT > 0;
        l lVarY = y(SentryThread.JsonKeys.MAIN, (z10 || iT2 <= 0) ? 0 : 1, uriArr, c2212tArr, gVar.f1012j, gVar.f1013k, map, j10);
        list.add(lVarY);
        list2.add(iArr2);
        if (this.f14839n && z12) {
            ArrayList arrayList = new ArrayList();
            if (iT > 0) {
                C2212t[] c2212tArr2 = new C2212t[i10];
                for (int i16 = 0; i16 < i10; i16++) {
                    c2212tArr2[i16] = B(c2212tArr[i16]);
                }
                arrayList.add(new L(SentryThread.JsonKeys.MAIN, c2212tArr2));
                if (iT2 > 0 && (gVar.f1012j != null || gVar.f1009g.isEmpty())) {
                    arrayList.add(new L(SentryThread.JsonKeys.MAIN + ":audio", z(c2212tArr[0], gVar.f1012j, false)));
                }
                List list3 = gVar.f1013k;
                if (list3 != null) {
                    for (int i17 = 0; i17 < list3.size(); i17++) {
                        arrayList.add(new L(SentryThread.JsonKeys.MAIN + ":cc:" + i17, this.f14826a.c((C2212t) list3.get(i17))));
                    }
                }
            } else {
                C2212t[] c2212tArr3 = new C2212t[i10];
                for (int i18 = 0; i18 < i10; i18++) {
                    c2212tArr3[i18] = z(c2212tArr[i18], gVar.f1012j, true);
                }
                arrayList.add(new L(SentryThread.JsonKeys.MAIN, c2212tArr3));
            }
            L l10 = new L(SentryThread.JsonKeys.MAIN + ":id3", new C2212t.b().a0("ID3").o0("application/id3").K());
            arrayList.add(l10);
            lVarY.e0((L[]) arrayList.toArray(new L[0]), 0, arrayList.indexOf(l10));
        }
    }

    private void x(long j10) {
        C0.g gVar = (C0.g) AbstractC2240a.e(this.f14827b.e());
        Map mapA = this.f14841p ? A(gVar.f1015m) : Collections.EMPTY_MAP;
        boolean zIsEmpty = gVar.f1007e.isEmpty();
        List list = gVar.f1009g;
        List list2 = gVar.f1010h;
        this.f14846u = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            w(gVar, j10, arrayList, arrayList2, mapA);
        }
        v(j10, list, arrayList, arrayList2, mapA);
        this.f14851z = arrayList.size();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            C0.g.a aVar = (C0.g.a) list2.get(i10);
            String str = "subtitle:" + i10 + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + aVar.f1019d;
            C2212t c2212t = aVar.f1017b;
            Map map = mapA;
            l lVarY = y(str, 3, new Uri[]{aVar.f1016a}, new C2212t[]{c2212t}, null, Collections.EMPTY_LIST, map, j10);
            mapA = map;
            arrayList2.add(new int[]{i10});
            arrayList.add(lVarY);
            lVarY.e0(new L[]{new L(str, this.f14826a.c(c2212t))}, 0, new int[0]);
        }
        this.f14848w = (l[]) arrayList.toArray(new l[0]);
        this.f14850y = (int[][]) arrayList2.toArray(new int[0][]);
        this.f14846u = this.f14848w.length;
        for (int i11 = 0; i11 < this.f14851z; i11++) {
            this.f14848w[i11].n0(true);
        }
        for (l lVar : this.f14848w) {
            lVar.C();
        }
        this.f14849x = this.f14848w;
    }

    private l y(String str, int i10, Uri[] uriArr, C2212t[] c2212tArr, C2212t c2212t, List list, Map map, long j10) {
        return new l(str, i10, this.f14843r, new c(this.f14826a, this.f14827b, uriArr, c2212tArr, this.f14828c, this.f14829d, this.f14837l, this.f14844s, list, this.f14842q, this.f14830e), map, this.f14835j, j10, c2212t, this.f14831f, this.f14832g, this.f14833h, this.f14834i, this.f14840o);
    }

    private static C2212t z(C2212t c2212t, C2212t c2212t2, boolean z10) {
        A a10;
        int i10;
        String str;
        String str2;
        List list;
        int i11;
        int i12;
        String str3;
        AbstractC1768x abstractC1768xW = AbstractC1768x.w();
        if (c2212t2 != null) {
            str2 = c2212t2.f31416j;
            a10 = c2212t2.f31417k;
            i11 = c2212t2.f31396B;
            i10 = c2212t2.f31411e;
            i12 = c2212t2.f31412f;
            str = c2212t2.f31410d;
            str3 = c2212t2.f31408b;
            list = c2212t2.f31409c;
        } else {
            String strU = N.U(c2212t.f31416j, 1);
            a10 = c2212t.f31417k;
            if (z10) {
                i11 = c2212t.f31396B;
                i10 = c2212t.f31411e;
                i12 = c2212t.f31412f;
                str = c2212t.f31410d;
                str3 = c2212t.f31408b;
                str2 = strU;
                list = c2212t.f31409c;
            } else {
                i10 = 0;
                str = null;
                str2 = strU;
                list = abstractC1768xW;
                i11 = -1;
                i12 = 0;
                str3 = null;
            }
        }
        return new C2212t.b().a0(c2212t.f31407a).c0(str3).d0(list).Q(c2212t.f31419m).o0(B.g(str2)).O(str2).h0(a10).M(z10 ? c2212t.f31413g : -1).j0(z10 ? c2212t.f31414h : -1).N(i11).q0(i10).m0(i12).e0(str).K();
    }

    public void C() {
        this.f14827b.g(this);
        for (l lVar : this.f14848w) {
            lVar.g0();
        }
        this.f14845t = null;
    }

    @Override // J0.C, J0.c0
    public boolean a(W w10) {
        if (this.f14847v != null) {
            return this.f14825A.a(w10);
        }
        for (l lVar : this.f14848w) {
            lVar.C();
        }
        return false;
    }

    @Override // C0.k.b
    public boolean b(Uri uri, O0.k.c cVar, boolean z10) {
        boolean zB0 = true;
        for (l lVar : this.f14848w) {
            zB0 &= lVar.b0(uri, cVar, z10);
        }
        this.f14845t.b(this);
        return zB0;
    }

    @Override // C0.k.b
    public void c() {
        for (l lVar : this.f14848w) {
            lVar.c0();
        }
        this.f14845t.b(this);
    }

    @Override // J0.C, J0.c0
    public long d() {
        return this.f14825A.d();
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f14825A.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f14825A.f();
    }

    @Override // J0.C
    public long g(long j10, F f10) {
        for (l lVar : this.f14849x) {
            if (lVar.S()) {
                return lVar.g(j10, f10);
            }
        }
        return j10;
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f14825A.h(j10);
    }

    @Override // J0.C
    public long k(long j10) {
        l[] lVarArr = this.f14849x;
        if (lVarArr.length > 0) {
            boolean zJ0 = lVarArr[0].j0(j10, false);
            int i10 = 1;
            while (true) {
                l[] lVarArr2 = this.f14849x;
                if (i10 >= lVarArr2.length) {
                    break;
                }
                lVarArr2[i10].j0(j10, zJ0);
                i10++;
            }
            if (zJ0) {
                this.f14837l.b();
            }
        }
        return j10;
    }

    @Override // J0.C
    public long l() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    @Override // J0.C
    public long n(x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[xVarArr.length];
        int[] iArr2 = new int[xVarArr.length];
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            iArr[i10] = b0Var == null ? -1 : ((Integer) this.f14836k.get(b0Var)).intValue();
            iArr2[i10] = -1;
            x xVar = xVarArr[i10];
            if (xVar != null) {
                L lM = xVar.m();
                int i11 = 0;
                while (true) {
                    l[] lVarArr = this.f14848w;
                    if (i11 >= lVarArr.length) {
                        break;
                    }
                    if (lVarArr[i11].t().d(lM) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
        }
        this.f14836k.clear();
        int length = xVarArr.length;
        b0[] b0VarArr2 = new b0[length];
        b0[] b0VarArr3 = new b0[xVarArr.length];
        x[] xVarArr2 = new x[xVarArr.length];
        l[] lVarArr2 = new l[this.f14848w.length];
        int i12 = 0;
        int i13 = 0;
        boolean z10 = false;
        while (i12 < this.f14848w.length) {
            for (int i14 = 0; i14 < xVarArr.length; i14++) {
                x xVar2 = null;
                b0VarArr3[i14] = iArr[i14] == i12 ? b0VarArr[i14] : null;
                if (iArr2[i14] == i12) {
                    xVar2 = xVarArr[i14];
                }
                xVarArr2[i14] = xVar2;
            }
            l lVar = this.f14848w[i12];
            int[] iArr3 = iArr;
            int i15 = i12;
            int i16 = i13;
            boolean zK0 = lVar.k0(xVarArr2, zArr, b0VarArr3, zArr2, j10, z10);
            boolean z11 = false;
            for (int i17 = 0; i17 < xVarArr.length; i17++) {
                b0 b0Var2 = b0VarArr3[i17];
                if (iArr2[i17] == i15) {
                    AbstractC2240a.e(b0Var2);
                    b0VarArr2[i17] = b0Var2;
                    this.f14836k.put(b0Var2, Integer.valueOf(i15));
                    z11 = true;
                } else if (iArr3[i17] == i15) {
                    AbstractC2240a.g(b0Var2 == null);
                }
            }
            if (z11) {
                lVarArr2[i16] = lVar;
                i13 = i16 + 1;
                if (i16 == 0) {
                    lVar.n0(true);
                    if (zK0) {
                        this.f14837l.b();
                        z10 = true;
                    } else {
                        l[] lVarArr3 = this.f14849x;
                        if (lVarArr3.length == 0 || lVar != lVarArr3[0]) {
                            this.f14837l.b();
                            z10 = true;
                        }
                    }
                } else {
                    lVar.n0(i15 < this.f14851z);
                }
            } else {
                i13 = i16;
            }
            i12 = i15 + 1;
            iArr = iArr3;
        }
        System.arraycopy(b0VarArr2, 0, b0VarArr, 0, length);
        l[] lVarArr4 = (l[]) N.Z0(lVarArr2, i13);
        this.f14849x = lVarArr4;
        AbstractC1768x abstractC1768xS = AbstractC1768x.s(lVarArr4);
        this.f14825A = this.f14838m.c(abstractC1768xS, com.google.common.collect.F.k(abstractC1768xS, new K6.f() { // from class: androidx.media3.exoplayer.hls.f
            @Override // K6.f
            public final Object apply(Object obj) {
                return ((l) obj).t().c();
            }
        }));
        return j10;
    }

    @Override // J0.C
    public void q() throws p152l0.C {
        for (l lVar : this.f14848w) {
            lVar.q();
        }
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f14845t = aVar;
        this.f14827b.c(this);
        x(j10);
    }

    @Override // J0.C
    public l0 t() {
        return (l0) AbstractC2240a.e(this.f14847v);
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        for (l lVar : this.f14849x) {
            lVar.u(j10, z10);
        }
    }
}
