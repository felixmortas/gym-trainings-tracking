package androidx.media3.exoplayer.smoothstreaming;

import A0.t;
import A0.u;
import J0.C;
import J0.InterfaceC0793j;
import J0.K;
import J0.b0;
import J0.c0;
import J0.l0;
import K6.f;
import L0.h;
import N0.x;
import O0.e;
import O0.k;
import O0.m;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import java.util.ArrayList;
import p152l0.C2212t;
import p152l0.L;
import p191o0.AbstractC2240a;
import p282v0.F;

/* JADX INFO: loaded from: classes.dex */
final class d implements C, c0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.a f15069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p230r0.C f15070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f15071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f15072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f15073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.a f15074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k f15075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final K.a f15076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O0.b f15077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l0 f15078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0793j f15079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C.a f15080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private I0.a f15081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private h[] f15082n = r(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c0 f15083o;

    public d(I0.a aVar, b.a aVar2, p230r0.C c10, InterfaceC0793j interfaceC0793j, e eVar, u uVar, t.a aVar3, k kVar, K.a aVar4, m mVar, O0.b bVar) {
        this.f15081m = aVar;
        this.f15069a = aVar2;
        this.f15070b = c10;
        this.f15071c = mVar;
        this.f15073e = eVar;
        this.f15072d = uVar;
        this.f15074f = aVar3;
        this.f15075g = kVar;
        this.f15076h = aVar4;
        this.f15077i = bVar;
        this.f15079k = interfaceC0793j;
        this.f15078j = p(aVar, uVar, aVar2);
        this.f15083o = interfaceC0793j.b();
    }

    private h j(x xVar, long j10) {
        int iD = this.f15078j.d(xVar.m());
        return new h(this.f15081m.f3528f[iD].f3534a, null, null, this.f15069a.d(this.f15071c, this.f15081m, iD, xVar, this.f15070b, this.f15073e), this, this.f15077i, j10, this.f15072d, this.f15074f, this.f15075g, this.f15076h);
    }

    private static l0 p(I0.a aVar, u uVar, b.a aVar2) {
        L[] lArr = new L[aVar.f3528f.length];
        int i10 = 0;
        while (true) {
            I0.a.b[] bVarArr = aVar.f3528f;
            if (i10 >= bVarArr.length) {
                return new l0(lArr);
            }
            C2212t[] c2212tArr = bVarArr[i10].f3543j;
            C2212t[] c2212tArr2 = new C2212t[c2212tArr.length];
            for (int i11 = 0; i11 < c2212tArr.length; i11++) {
                C2212t c2212t = c2212tArr[i11];
                c2212tArr2[i11] = aVar2.c(c2212t.a().R(uVar.e(c2212t)).K());
            }
            lArr[i10] = new L(Integer.toString(i10), c2212tArr2);
            i10++;
        }
    }

    private static h[] r(int i10) {
        return new h[i10];
    }

    @Override // J0.C, J0.c0
    public boolean a(W w10) {
        return this.f15083o.a(w10);
    }

    @Override // J0.C, J0.c0
    public long d() {
        return this.f15083o.d();
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f15083o.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f15083o.f();
    }

    @Override // J0.C
    public long g(long j10, F f10) {
        for (h hVar : this.f15082n) {
            if (hVar.f4376a == 2) {
                return hVar.g(j10, f10);
            }
        }
        return j10;
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f15083o.h(j10);
    }

    @Override // J0.C
    public long k(long j10) throws Throwable {
        for (h hVar : this.f15082n) {
            hVar.S(j10);
        }
        return j10;
    }

    @Override // J0.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // J0.C
    public long n(x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        x xVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if (b0Var != null) {
                h hVar = (h) b0Var;
                if (xVarArr[i10] == null || !zArr[i10]) {
                    hVar.P();
                    b0VarArr[i10] = null;
                } else {
                    ((b) hVar.E()).a((x) AbstractC2240a.e(xVarArr[i10]));
                    arrayList.add(hVar);
                }
            }
            if (b0VarArr[i10] == null && (xVar = xVarArr[i10]) != null) {
                h hVarJ = j(xVar, j10);
                arrayList.add(hVarJ);
                b0VarArr[i10] = hVarJ;
                zArr2[i10] = true;
            }
        }
        h[] hVarArrR = r(arrayList.size());
        this.f15082n = hVarArrR;
        arrayList.toArray(hVarArrR);
        this.f15083o = this.f15079k.c(arrayList, com.google.common.collect.F.k(arrayList, new f() { // from class: androidx.media3.exoplayer.smoothstreaming.c
            @Override // K6.f
            public final Object apply(Object obj) {
                return AbstractC1768x.x(Integer.valueOf(((h) obj).f4376a));
            }
        }));
        return j10;
    }

    @Override // J0.C
    public void q() {
        this.f15071c.c();
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f15080l = aVar;
        aVar.m(this);
    }

    @Override // J0.C
    public l0 t() {
        return this.f15078j;
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        for (h hVar : this.f15082n) {
            hVar.u(j10, z10);
        }
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(h hVar) {
        ((C.a) AbstractC2240a.e(this.f15080l)).b(this);
    }

    public void w() {
        for (h hVar : this.f15082n) {
            hVar.P();
        }
        this.f15080l = null;
    }

    public void x(I0.a aVar) {
        this.f15081m = aVar;
        for (h hVar : this.f15082n) {
            ((b) hVar.E()).f(aVar);
        }
        ((C.a) AbstractC2240a.e(this.f15080l)).b(this);
    }
}
