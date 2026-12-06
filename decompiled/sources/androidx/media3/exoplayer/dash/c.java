package androidx.media3.exoplayer.dash;

import A0.t;
import A0.u;
import J0.C;
import J0.C0801s;
import J0.InterfaceC0793j;
import J0.K;
import J0.b0;
import J0.c0;
import J0.l0;
import L0.h;
import N0.x;
import O0.k;
import O0.m;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.H;
import com.revenuecat.purchases.common.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.C2212t;
import p152l0.L;
import p191o0.N;
import p282v0.F;
import p295w0.x1;
import p334z0.g;
import p334z0.j;

/* JADX INFO: loaded from: classes.dex */
final class c implements C, c0.a, h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f14569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0268a f14570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p230r0.C f14571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O0.e f14572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f14573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f14574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p321y0.b f14575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f14576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f14577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0.b f14578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l0 f14579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a[] f14580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC0793j f14581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f f14582n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final K.a f14584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t.a f14585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final x1 f14586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C.a f14587s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c0 f14590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p334z0.c f14591w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f14592x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f14593y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f14568z = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f14567A = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private h[] f14588t = H(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e[] f14589u = new e[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IdentityHashMap f14583o = new IdentityHashMap();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f14594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f14599f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f14600g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AbstractC1768x f14601h;

        private a(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, AbstractC1768x abstractC1768x) {
            this.f14595b = i10;
            this.f14594a = iArr;
            this.f14596c = i11;
            this.f14598e = i12;
            this.f14599f = i13;
            this.f14600g = i14;
            this.f14597d = i15;
            this.f14601h = abstractC1768x;
        }

        public static a a(int[] iArr, int i10, AbstractC1768x abstractC1768x) {
            return new a(3, 1, iArr, i10, -1, -1, -1, abstractC1768x);
        }

        public static a b(int[] iArr, int i10) {
            return new a(5, 1, iArr, i10, -1, -1, -1, AbstractC1768x.w());
        }

        public static a c(int i10) {
            return new a(5, 2, new int[0], -1, -1, -1, i10, AbstractC1768x.w());
        }

        public static a d(int i10, int[] iArr, int i11, int i12, int i13) {
            return new a(i10, 0, iArr, i11, i12, i13, -1, AbstractC1768x.w());
        }
    }

    public c(int i10, p334z0.c cVar, p321y0.b bVar, int i11, androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, p230r0.C c10, O0.e eVar, u uVar, t.a aVar, k kVar, K.a aVar2, long j10, m mVar, O0.b bVar2, InterfaceC0793j interfaceC0793j, f.b bVar3, x1 x1Var) {
        this.f14569a = i10;
        this.f14591w = cVar;
        this.f14575g = bVar;
        this.f14592x = i11;
        this.f14570b = interfaceC0268a;
        this.f14571c = c10;
        this.f14572d = eVar;
        this.f14573e = uVar;
        this.f14585q = aVar;
        this.f14574f = kVar;
        this.f14584p = aVar2;
        this.f14576h = j10;
        this.f14577i = mVar;
        this.f14578j = bVar2;
        this.f14581m = interfaceC0793j;
        this.f14586r = x1Var;
        this.f14582n = new f(cVar, bVar3, bVar2);
        this.f14590v = interfaceC0793j.b();
        g gVarD = cVar.d(i11);
        List list = gVarD.f39007d;
        this.f14593y = list;
        Pair pairW = w(uVar, interfaceC0268a, gVarD.f39006c, list);
        this.f14579k = (l0) pairW.first;
        this.f14580l = (a[]) pairW.second;
    }

    private static C2212t[] A(List list, int[] iArr) {
        for (int i10 : iArr) {
            p334z0.a aVar = (p334z0.a) list.get(i10);
            List list2 = ((p334z0.a) list.get(i10)).f38962d;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                p334z0.e eVar = (p334z0.e) list2.get(i11);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f38996a)) {
                    return J(eVar, f14568z, new C2212t.b().o0("application/cea-608").a0(aVar.f38959a + ":cea608").K());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f38996a)) {
                    return J(eVar, f14567A, new C2212t.b().o0("application/cea-708").a0(aVar.f38959a + ":cea708").K());
                }
            }
        }
        return new C2212t[0];
    }

    private static int[][] B(List list) {
        p334z0.e eVarX;
        Integer num;
        int size = list.size();
        HashMap mapF = H.f(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            mapF.put(Long.valueOf(((p334z0.a) list.get(i10)).f38959a), Integer.valueOf(i10));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i10));
            arrayList.add(arrayList2);
            sparseArray.put(i10, arrayList2);
        }
        for (int i11 = 0; i11 < size; i11++) {
            p334z0.a aVar = (p334z0.a) list.get(i11);
            p334z0.e eVarZ = z(aVar.f38963e);
            if (eVarZ == null) {
                eVarZ = z(aVar.f38964f);
            }
            int iIntValue = (eVarZ == null || (num = (Integer) mapF.get(Long.valueOf(Long.parseLong(eVarZ.f38997b)))) == null) ? i11 : num.intValue();
            if (iIntValue == i11 && (eVarX = x(aVar.f38964f)) != null) {
                for (String str : N.r1(eVarX.f38997b, com.amazon.a.a.o.b.f.f17904a)) {
                    Integer num2 = (Integer) mapF.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i11) {
                List list2 = (List) sparseArray.get(i11);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i11, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrM = com.google.common.primitives.f.m((Collection) arrayList.get(i12));
            iArr[i12] = iArrM;
            Arrays.sort(iArrM);
        }
        return iArr;
    }

    private int C(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        int i12 = this.f14580l[i11].f14598e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && this.f14580l[i14].f14596c == 0) {
                return i13;
            }
        }
        return -1;
    }

    private int[] D(x[] xVarArr) {
        int[] iArr = new int[xVarArr.length];
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            x xVar = xVarArr[i10];
            if (xVar != null) {
                iArr[i10] = this.f14579k.d(xVar.m());
            } else {
                iArr[i10] = -1;
            }
        }
        return iArr;
    }

    private static boolean E(List list, int[] iArr) {
        for (int i10 : iArr) {
            List list2 = ((p334z0.a) list.get(i10)).f38961c;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (!((j) list2.get(i11)).f39022e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int F(int i10, List list, int[][] iArr, boolean[] zArr, C2212t[][] c2212tArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (E(list, iArr[i12])) {
                zArr[i12] = true;
                i11++;
            }
            C2212t[] c2212tArrA = A(list, iArr[i12]);
            c2212tArr[i12] = c2212tArrA;
            if (c2212tArrA.length != 0) {
                i11++;
            }
        }
        return i11;
    }

    private static void G(androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, C2212t[] c2212tArr) {
        for (int i10 = 0; i10 < c2212tArr.length; i10++) {
            c2212tArr[i10] = interfaceC0268a.c(c2212tArr[i10]);
        }
    }

    private static h[] H(int i10) {
        return new h[i10];
    }

    private static C2212t[] J(p334z0.e eVar, Pattern pattern, C2212t c2212t) {
        String str = eVar.f38997b;
        if (str == null) {
            return new C2212t[]{c2212t};
        }
        String[] strArrR1 = N.r1(str, ";");
        C2212t[] c2212tArr = new C2212t[strArrR1.length];
        for (int i10 = 0; i10 < strArrR1.length; i10++) {
            Matcher matcher = pattern.matcher(strArrR1[i10]);
            if (!matcher.matches()) {
                return new C2212t[]{c2212t};
            }
            int i11 = Integer.parseInt(matcher.group(1));
            c2212tArr[i10] = c2212t.a().a0(c2212t.f31407a + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + i11).L(i11).e0(matcher.group(2)).K();
        }
        return c2212tArr;
    }

    private void L(x[] xVarArr, boolean[] zArr, b0[] b0VarArr) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            if (xVarArr[i10] == null || !zArr[i10]) {
                b0 b0Var = b0VarArr[i10];
                if (b0Var instanceof h) {
                    ((h) b0Var).Q(this);
                } else if (b0Var instanceof h.a) {
                    ((h.a) b0Var).d();
                }
                b0VarArr[i10] = null;
            }
        }
    }

    private void M(x[] xVarArr, b0[] b0VarArr, int[] iArr) {
        boolean z10;
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if ((b0Var instanceof C0801s) || (b0Var instanceof h.a)) {
                int iC = C(i10, iArr);
                if (iC == -1) {
                    z10 = b0VarArr[i10] instanceof C0801s;
                } else {
                    b0 b0Var2 = b0VarArr[i10];
                    z10 = (b0Var2 instanceof h.a) && ((h.a) b0Var2).f4399a == b0VarArr[iC];
                }
                if (!z10) {
                    b0 b0Var3 = b0VarArr[i10];
                    if (b0Var3 instanceof h.a) {
                        ((h.a) b0Var3).d();
                    }
                    b0VarArr[i10] = null;
                }
            }
        }
    }

    private void N(x[] xVarArr, b0[] b0VarArr, boolean[] zArr, long j10, int[] iArr) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            x xVar = xVarArr[i10];
            if (xVar != null) {
                b0 b0Var = b0VarArr[i10];
                if (b0Var == null) {
                    zArr[i10] = true;
                    a aVar = this.f14580l[iArr[i10]];
                    int i11 = aVar.f14596c;
                    if (i11 == 0) {
                        b0VarArr[i10] = v(aVar, xVar, j10);
                    } else if (i11 == 2) {
                        b0VarArr[i10] = new e((p334z0.f) this.f14593y.get(aVar.f14597d), xVar.m().a(0), this.f14591w.f38972d);
                    }
                } else if (b0Var instanceof h) {
                    ((androidx.media3.exoplayer.dash.a) ((h) b0Var).E()).a(xVar);
                }
            }
        }
        for (int i12 = 0; i12 < xVarArr.length; i12++) {
            if (b0VarArr[i12] == null && xVarArr[i12] != null) {
                a aVar2 = this.f14580l[iArr[i12]];
                if (aVar2.f14596c == 1) {
                    int iC = C(i12, iArr);
                    if (iC == -1) {
                        b0VarArr[i12] = new C0801s();
                    } else {
                        b0VarArr[i12] = ((h) b0VarArr[iC]).T(j10, aVar2.f14595b);
                    }
                }
            }
        }
    }

    private static void p(List list, L[] lArr, a[] aVarArr, int i10) {
        int i11 = 0;
        while (i11 < list.size()) {
            p334z0.f fVar = (p334z0.f) list.get(i11);
            lArr[i10] = new L(fVar.a() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + i11, new C2212t.b().a0(fVar.a()).o0("application/x-emsg").K());
            aVarArr[i10] = a.c(i11);
            i11++;
            i10++;
        }
    }

    private static int r(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, List list, int[][] iArr, int i10, boolean[] zArr, C2212t[][] c2212tArr, L[] lArr, a[] aVarArr) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr2 = iArr[i13];
            ArrayList arrayList = new ArrayList();
            for (int i15 : iArr2) {
                arrayList.addAll(((p334z0.a) list.get(i15)).f38961c);
            }
            int size = arrayList.size();
            C2212t[] c2212tArr2 = new C2212t[size];
            for (int i16 = 0; i16 < size; i16++) {
                C2212t c2212t = ((j) arrayList.get(i16)).f39019b;
                c2212tArr2[i16] = c2212t.a().R(uVar.e(c2212t)).K();
            }
            p334z0.a aVar = (p334z0.a) list.get(iArr2[0]);
            long j10 = aVar.f38959a;
            String string = j10 != -1 ? Long.toString(j10) : "unset:" + i13;
            int i17 = i14 + 1;
            if (zArr[i13]) {
                i11 = i14 + 2;
            } else {
                i11 = i17;
                i17 = -1;
            }
            if (c2212tArr[i13].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            G(interfaceC0268a, c2212tArr2);
            lArr[i14] = new L(string, c2212tArr2);
            aVarArr[i14] = a.d(aVar.f38960b, iArr2, i14, i17, i11);
            if (i17 != -1) {
                String str = string + ":emsg";
                lArr[i17] = new L(str, new C2212t.b().a0(str).o0("application/x-emsg").K());
                aVarArr[i17] = a.b(iArr2, i14);
            }
            if (i11 != -1) {
                aVarArr[i11] = a.a(iArr2, i14, AbstractC1768x.s(c2212tArr[i13]));
                G(interfaceC0268a, c2212tArr[i13]);
                lArr[i11] = new L(string + ":cc", c2212tArr[i13]);
            }
            i13++;
            i14 = i12;
        }
        return i14;
    }

    private h v(a aVar, x xVar, long j10) {
        int i10;
        L lB;
        int i11;
        int i12 = aVar.f14599f;
        boolean z10 = i12 != -1;
        f.c cVarK = null;
        if (z10) {
            lB = this.f14579k.b(i12);
            i10 = 1;
        } else {
            i10 = 0;
            lB = null;
        }
        int i13 = aVar.f14600g;
        AbstractC1768x abstractC1768xW = i13 != -1 ? this.f14580l[i13].f14601h : AbstractC1768x.w();
        int size = i10 + abstractC1768xW.size();
        C2212t[] c2212tArr = new C2212t[size];
        int[] iArr = new int[size];
        if (z10) {
            c2212tArr[0] = lB.a(0);
            iArr[0] = 5;
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < abstractC1768xW.size(); i14++) {
            C2212t c2212t = (C2212t) abstractC1768xW.get(i14);
            c2212tArr[i11] = c2212t;
            iArr[i11] = 3;
            arrayList.add(c2212t);
            i11++;
        }
        if (this.f14591w.f38972d && z10) {
            cVarK = this.f14582n.k();
        }
        f.c cVar = cVarK;
        h hVar = new h(aVar.f14595b, iArr, c2212tArr, this.f14570b.d(this.f14577i, this.f14591w, this.f14575g, this.f14592x, aVar.f14594a, xVar, aVar.f14595b, this.f14576h, z10, arrayList, cVar, this.f14571c, this.f14586r, this.f14572d), this, this.f14578j, j10, this.f14573e, this.f14585q, this.f14574f, this.f14584p);
        synchronized (this) {
            this.f14583o.put(hVar, cVar);
        }
        return hVar;
    }

    private static Pair w(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, List list, List list2) {
        int[][] iArrB = B(list);
        int length = iArrB.length;
        boolean[] zArr = new boolean[length];
        C2212t[][] c2212tArr = new C2212t[length][];
        int iF = F(length, list, iArrB, zArr, c2212tArr) + length + list2.size();
        L[] lArr = new L[iF];
        a[] aVarArr = new a[iF];
        p(list2, lArr, aVarArr, r(uVar, interfaceC0268a, list, iArrB, length, zArr, c2212tArr, lArr, aVarArr));
        return Pair.create(new l0(lArr), aVarArr);
    }

    private static p334z0.e x(List list) {
        return y(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static p334z0.e y(List list, String str) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            p334z0.e eVar = (p334z0.e) list.get(i10);
            if (str.equals(eVar.f38996a)) {
                return eVar;
            }
        }
        return null;
    }

    private static p334z0.e z(List list) {
        return y(list, "http://dashif.org/guidelines/trickmode");
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void b(h hVar) {
        this.f14587s.b(this);
    }

    public void K() {
        this.f14582n.o();
        for (h hVar : this.f14588t) {
            hVar.Q(this);
        }
        this.f14587s = null;
    }

    public void O(p334z0.c cVar, int i10) {
        this.f14591w = cVar;
        this.f14592x = i10;
        this.f14582n.q(cVar);
        h[] hVarArr = this.f14588t;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                ((androidx.media3.exoplayer.dash.a) hVar.E()).d(cVar, i10);
            }
            this.f14587s.b(this);
        }
        this.f14593y = cVar.d(i10).f39007d;
        for (e eVar : this.f14589u) {
            for (p334z0.f fVar : this.f14593y) {
                if (fVar.a().equals(eVar.a())) {
                    eVar.e(fVar, cVar.f38972d && i10 == cVar.e() - 1);
                    break;
                }
            }
        }
    }

    @Override // J0.C, J0.c0
    public boolean a(W w10) {
        return this.f14590v.a(w10);
    }

    @Override // L0.h.b
    public synchronized void c(h hVar) {
        f.c cVar = (f.c) this.f14583o.remove(hVar);
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // J0.C, J0.c0
    public long d() {
        return this.f14590v.d();
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f14590v.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f14590v.f();
    }

    @Override // J0.C
    public long g(long j10, F f10) {
        for (h hVar : this.f14588t) {
            if (hVar.f4376a == 2) {
                return hVar.g(j10, f10);
            }
        }
        return j10;
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f14590v.h(j10);
    }

    @Override // J0.C
    public long k(long j10) throws Throwable {
        for (h hVar : this.f14588t) {
            hVar.S(j10);
        }
        for (e eVar : this.f14589u) {
            eVar.d(j10);
        }
        return j10;
    }

    @Override // J0.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // J0.C
    public long n(x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        int[] iArrD = D(xVarArr);
        L(xVarArr, zArr, b0VarArr);
        M(xVarArr, b0VarArr, iArrD);
        N(xVarArr, b0VarArr, zArr2, j10, iArrD);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (b0 b0Var : b0VarArr) {
            if (b0Var instanceof h) {
                arrayList.add((h) b0Var);
            } else if (b0Var instanceof e) {
                arrayList2.add((e) b0Var);
            }
        }
        h[] hVarArrH = H(arrayList.size());
        this.f14588t = hVarArrH;
        arrayList.toArray(hVarArrH);
        e[] eVarArr = new e[arrayList2.size()];
        this.f14589u = eVarArr;
        arrayList2.toArray(eVarArr);
        this.f14590v = this.f14581m.c(arrayList, com.google.common.collect.F.k(arrayList, new K6.f() { // from class: androidx.media3.exoplayer.dash.b
            @Override // K6.f
            public final Object apply(Object obj) {
                return AbstractC1768x.x(Integer.valueOf(((h) obj).f4376a));
            }
        }));
        return j10;
    }

    @Override // J0.C
    public void q() {
        this.f14577i.c();
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f14587s = aVar;
        aVar.m(this);
    }

    @Override // J0.C
    public l0 t() {
        return this.f14579k;
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        for (h hVar : this.f14588t) {
            hVar.u(j10, z10);
        }
    }
}
