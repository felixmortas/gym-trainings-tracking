package p294w;

import java.util.Arrays;
import java.util.HashMap;
import p307x.e;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f37128q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f37129r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f37130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f37131t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f37134c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p294w.b[] f37137f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final c f37144m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f37147p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f37132a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f37133b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37135d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37136e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37138g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37139h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean[] f37140i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f37141j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f37142k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37143l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i[] f37145n = new i[f37128q];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f37146o = 0;

    interface a {
        i a(d dVar, boolean[] zArr);

        void b(a aVar);

        void c(i iVar);

        void clear();

        i getKey();
    }

    class b extends p294w.b {
        public b(c cVar) {
            this.f37122e = new j(this, cVar);
        }
    }

    public d() {
        this.f37137f = null;
        this.f37137f = new p294w.b[32];
        C();
        c cVar = new c();
        this.f37144m = cVar;
        this.f37134c = new h(cVar);
        if (f37129r) {
            this.f37147p = new b(cVar);
        } else {
            this.f37147p = new p294w.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f37141j; i10++) {
            this.f37140i[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f37141j * 2) {
                if (aVar.getKey() != null) {
                    this.f37140i[aVar.getKey().f37164c] = true;
                }
                i iVarA = aVar.a(this, this.f37140i);
                if (iVarA != null) {
                    boolean[] zArr = this.f37140i;
                    int i12 = iVarA.f37164c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (iVarA != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f37142k; i14++) {
                        p294w.b bVar = this.f37137f[i14];
                        if (bVar.f37118a.f37171j != i.a.UNRESTRICTED && !bVar.f37123f && bVar.t(iVarA)) {
                            float f11 = bVar.f37122e.f(iVarA);
                            if (f11 < 0.0f) {
                                float f12 = (-bVar.f37119b) / f11;
                                if (f12 < f10) {
                                    i13 = i14;
                                    f10 = f12;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        p294w.b bVar2 = this.f37137f[i13];
                        bVar2.f37118a.f37165d = -1;
                        bVar2.y(iVarA);
                        i iVar = bVar2.f37118a;
                        iVar.f37165d = i13;
                        iVar.g(bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f37129r) {
            while (true) {
                p294w.b[] bVarArr = this.f37137f;
                if (i10 >= bVarArr.length) {
                    return;
                }
                p294w.b bVar = bVarArr[i10];
                if (bVar != null) {
                    this.f37144m.f37124a.release(bVar);
                }
                this.f37137f[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                p294w.b[] bVarArr2 = this.f37137f;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                p294w.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    this.f37144m.f37125b.release(bVar2);
                }
                this.f37137f[i10] = null;
                i10++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f37144m.f37126c.acquire();
        if (iVar == null) {
            iVar = new i(aVar, str);
            iVar.f(aVar, str);
        } else {
            iVar.d();
            iVar.f(aVar, str);
        }
        int i10 = this.f37146o;
        int i11 = f37128q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f37128q = i12;
            this.f37145n = (i[]) Arrays.copyOf(this.f37145n, i12);
        }
        i[] iVarArr = this.f37145n;
        int i13 = this.f37146o;
        this.f37146o = i13 + 1;
        iVarArr[i13] = iVar;
        return iVar;
    }

    private final void l(p294w.b bVar) {
        if (f37129r) {
            p294w.b bVar2 = this.f37137f[this.f37142k];
            if (bVar2 != null) {
                this.f37144m.f37124a.release(bVar2);
            }
        } else {
            p294w.b bVar3 = this.f37137f[this.f37142k];
            if (bVar3 != null) {
                this.f37144m.f37125b.release(bVar3);
            }
        }
        p294w.b[] bVarArr = this.f37137f;
        int i10 = this.f37142k;
        bVarArr[i10] = bVar;
        i iVar = bVar.f37118a;
        iVar.f37165d = i10;
        this.f37142k = i10 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i10 = 0; i10 < this.f37142k; i10++) {
            p294w.b bVar = this.f37137f[i10];
            bVar.f37118a.f37167f = bVar.f37119b;
        }
    }

    public static p294w.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        for (int i10 = 0; i10 < this.f37142k; i10++) {
            p294w.b bVar = this.f37137f[i10];
            if (bVar.f37118a.f37171j != i.a.UNRESTRICTED && bVar.f37119b < 0.0f) {
                boolean z10 = false;
                int i11 = 0;
                while (!z10) {
                    i11++;
                    float f10 = Float.MAX_VALUE;
                    int i12 = -1;
                    int i13 = -1;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        if (i14 >= this.f37142k) {
                            break;
                        }
                        p294w.b bVar2 = this.f37137f[i14];
                        if (bVar2.f37118a.f37171j != i.a.UNRESTRICTED && !bVar2.f37123f && bVar2.f37119b < 0.0f) {
                            for (int i16 = 1; i16 < this.f37141j; i16++) {
                                i iVar = this.f37144m.f37127d[i16];
                                float f11 = bVar2.f37122e.f(iVar);
                                if (f11 > 0.0f) {
                                    for (int i17 = 0; i17 < 9; i17++) {
                                        float f12 = iVar.f37169h[i17] / f11;
                                        if ((f12 < f10 && i17 == i15) || i17 > i15) {
                                            f10 = f12;
                                            i12 = i14;
                                            i13 = i16;
                                            i15 = i17;
                                        }
                                    }
                                }
                            }
                        }
                        i14++;
                    }
                    if (i12 != -1) {
                        p294w.b bVar3 = this.f37137f[i12];
                        bVar3.f37118a.f37165d = -1;
                        bVar3.y(this.f37144m.f37127d[i13]);
                        i iVar2 = bVar3.f37118a;
                        iVar2.f37165d = i12;
                        iVar2.g(bVar3);
                    } else {
                        z10 = true;
                    }
                    if (i11 > this.f37141j / 2) {
                        z10 = true;
                    }
                }
                return i11;
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f37135d * 2;
        this.f37135d = i10;
        this.f37137f = (p294w.b[]) Arrays.copyOf(this.f37137f, i10);
        c cVar = this.f37144m;
        cVar.f37127d = (i[]) Arrays.copyOf(cVar.f37127d, this.f37135d);
        int i11 = this.f37135d;
        this.f37140i = new boolean[i11];
        this.f37136e = i11;
        this.f37143l = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f37144m;
            i[] iVarArr = cVar.f37127d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.d();
            }
            i10++;
        }
        cVar.f37126c.a(this.f37145n, this.f37146o);
        this.f37146o = 0;
        Arrays.fill(this.f37144m.f37127d, (Object) null);
        HashMap map = this.f37133b;
        if (map != null) {
            map.clear();
        }
        this.f37132a = 0;
        this.f37134c.clear();
        this.f37141j = 1;
        for (int i11 = 0; i11 < this.f37142k; i11++) {
            this.f37137f[i11].f37120c = false;
        }
        C();
        this.f37142k = 0;
        if (f37129r) {
            this.f37147p = new b(this.f37144m);
        } else {
            this.f37147p = new p294w.b(this.f37144m);
        }
    }

    public void b(e eVar, e eVar2, float f10, int i10) {
        x.d.b bVar = x.d.b.LEFT;
        i iVarQ = q(eVar.m(bVar));
        x.d.b bVar2 = x.d.b.TOP;
        i iVarQ2 = q(eVar.m(bVar2));
        x.d.b bVar3 = x.d.b.RIGHT;
        i iVarQ3 = q(eVar.m(bVar3));
        x.d.b bVar4 = x.d.b.BOTTOM;
        i iVarQ4 = q(eVar.m(bVar4));
        i iVarQ5 = q(eVar2.m(bVar));
        i iVarQ6 = q(eVar2.m(bVar2));
        i iVarQ7 = q(eVar2.m(bVar3));
        i iVarQ8 = q(eVar2.m(bVar4));
        p294w.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        p294w.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        p294w.b bVarR = r();
        bVarR.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    public void d(p294w.b bVar) {
        i iVarW;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f37142k + 1 >= this.f37143l || this.f37141j + 1 >= this.f37136e) {
            y();
        }
        boolean z11 = false;
        if (!bVar.f37123f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f37118a = iVarP;
                l(bVar);
                this.f37147p.b(bVar);
                B(this.f37147p, true);
                if (iVarP.f37165d == -1) {
                    if (bVar.f37118a == iVarP && (iVarW = bVar.w(iVarP)) != null) {
                        bVar.y(iVarW);
                    }
                    if (!bVar.f37123f) {
                        bVar.f37118a.g(bVar);
                    }
                    this.f37142k--;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public p294w.b e(i iVar, i iVar2, int i10, int i11) {
        if (i11 == 8 && iVar2.f37168g && iVar.f37165d == -1) {
            iVar.e(this, iVar2.f37167f + i10);
            return null;
        }
        p294w.b bVarR = r();
        bVarR.n(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i10) {
        int i11 = iVar.f37165d;
        if (i11 == -1) {
            iVar.e(this, i10);
            return;
        }
        if (i11 == -1) {
            p294w.b bVarR = r();
            bVarR.i(iVar, i10);
            d(bVarR);
            return;
        }
        p294w.b bVar = this.f37137f[i11];
        if (bVar.f37123f) {
            bVar.f37119b = i10;
            return;
        }
        if (bVar.f37122e.i() == 0) {
            bVar.f37123f = true;
            bVar.f37119b = i10;
        } else {
            p294w.b bVarR2 = r();
            bVarR2.m(iVar, i10);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        p294w.b bVarR = r();
        i iVarT = t();
        iVarT.f37166e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        p294w.b bVarR = r();
        i iVarT = t();
        iVarT.f37166e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f37122e.f(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        p294w.b bVarR = r();
        i iVarT = t();
        iVarT.f37166e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        p294w.b bVarR = r();
        i iVarT = t();
        iVarT.f37166e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f37122e.f(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        p294w.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(p294w.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f37141j + 1 >= this.f37136e) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f37132a + 1;
        this.f37132a = i11;
        this.f37141j++;
        iVarA.f37164c = i11;
        iVarA.f37166e = i10;
        this.f37144m.f37127d[i11] = iVarA;
        this.f37134c.c(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f37141j + 1 >= this.f37136e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f37132a + 1;
        this.f37132a = i10;
        this.f37141j++;
        iVarA.f37164c = i10;
        this.f37144m.f37127d[i10] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarF = null;
        if (obj == null) {
            return null;
        }
        if (this.f37141j + 1 >= this.f37136e) {
            y();
        }
        if (obj instanceof p307x.d) {
            p307x.d dVar = (p307x.d) obj;
            iVarF = dVar.f();
            if (iVarF == null) {
                dVar.m(this.f37144m);
                iVarF = dVar.f();
            }
            int i10 = iVarF.f37164c;
            if (i10 != -1 && i10 <= this.f37132a && this.f37144m.f37127d[i10] != null) {
                return iVarF;
            }
            if (i10 != -1) {
                iVarF.d();
            }
            int i11 = this.f37132a + 1;
            this.f37132a = i11;
            this.f37141j++;
            iVarF.f37164c = i11;
            iVarF.f37171j = i.a.UNRESTRICTED;
            this.f37144m.f37127d[i11] = iVarF;
        }
        return iVarF;
    }

    public p294w.b r() {
        p294w.b bVar;
        if (f37129r) {
            bVar = (p294w.b) this.f37144m.f37124a.acquire();
            if (bVar == null) {
                bVar = new b(this.f37144m);
                f37131t++;
            } else {
                bVar.z();
            }
        } else {
            bVar = (p294w.b) this.f37144m.f37125b.acquire();
            if (bVar == null) {
                bVar = new p294w.b(this.f37144m);
                f37130s++;
            } else {
                bVar.z();
            }
        }
        i.b();
        return bVar;
    }

    public i t() {
        if (this.f37141j + 1 >= this.f37136e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f37132a + 1;
        this.f37132a = i10;
        this.f37141j++;
        iVarA.f37164c = i10;
        this.f37144m.f37127d[i10] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f37144m;
    }

    public int x(Object obj) {
        i iVarF = ((p307x.d) obj).f();
        if (iVarF != null) {
            return (int) (iVarF.f37167f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.f37138g && !this.f37139h) {
            A(this.f37134c);
            return;
        }
        for (int i10 = 0; i10 < this.f37142k; i10++) {
            if (!this.f37137f[i10].f37123f) {
                A(this.f37134c);
                return;
            }
        }
        n();
    }
}
