package p294w;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f37122e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f37118a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f37119b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f37120c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f37121d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f37123f = false;

    public interface a {
        boolean a(i iVar);

        i b(int i10);

        void c();

        void clear();

        void d(i iVar, float f10);

        float e(b bVar, boolean z10);

        float f(i iVar);

        float g(i iVar, boolean z10);

        void h(i iVar, float f10, boolean z10);

        int i();

        float j(int i10);

        void k(float f10);
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f37174m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int i10 = this.f37122e.i();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < i10; i11++) {
            float fJ = this.f37122e.j(i11);
            if (fJ < 0.0f) {
                i iVarB = this.f37122e.b(i11);
                if ((zArr == null || !zArr[iVarB.f37164c]) && iVarB != iVar && (((aVar = iVarB.f37171j) == i.a.SLACK || aVar == i.a.ERROR) && fJ < f10)) {
                    f10 = fJ;
                    iVar2 = iVarB;
                }
            }
        }
        return iVar2;
    }

    String A() {
        boolean z10;
        String str = (this.f37118a == null ? "0" : "" + this.f37118a) + " = ";
        if (this.f37119b != 0.0f) {
            str = str + this.f37119b;
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = this.f37122e.i();
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = this.f37122e.b(i11);
            if (iVarB != null) {
                float fJ = this.f37122e.j(i11);
                if (fJ != 0.0f) {
                    String string = iVarB.toString();
                    if (z10) {
                        if (fJ > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fJ *= -1.0f;
                        }
                    } else if (fJ < 0.0f) {
                        str = str + "- ";
                        fJ *= -1.0f;
                    }
                    str = fJ == 1.0f ? str + string : str + fJ + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public void B(d dVar, i iVar, boolean z10) {
        if (iVar.f37168g) {
            this.f37119b += iVar.f37167f * this.f37122e.f(iVar);
            this.f37122e.g(iVar, z10);
            if (z10) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z10) {
        this.f37119b += bVar.f37119b * this.f37122e.e(bVar, z10);
        if (z10) {
            bVar.f37118a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f37137f.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int i10 = this.f37122e.i();
            for (int i11 = 0; i11 < i10; i11++) {
                i iVarB = this.f37122e.b(i11);
                if (iVarB.f37165d != -1 || iVarB.f37168g) {
                    this.f37121d.add(iVarB);
                }
            }
            if (this.f37121d.size() > 0) {
                for (i iVar : this.f37121d) {
                    if (iVar.f37168g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f37137f[iVar.f37165d], true);
                    }
                }
                this.f37121d.clear();
            } else {
                z10 = true;
            }
        }
    }

    @Override // w.d.a
    public i a(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // w.d.a
    public void b(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f37118a = null;
            this.f37122e.clear();
            for (int i10 = 0; i10 < bVar.f37122e.i(); i10++) {
                this.f37122e.h(bVar.f37122e.b(i10), bVar.f37122e.j(i10), true);
            }
        }
    }

    @Override // w.d.a
    public void c(i iVar) {
        int i10 = iVar.f37166e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f37122e.d(iVar, f10);
    }

    @Override // w.d.a
    public void clear() {
        this.f37122e.clear();
        this.f37118a = null;
        this.f37119b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f37122e.d(dVar.o(i10, "ep"), 1.0f);
        this.f37122e.d(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f37122e.d(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z10 = true;
        } else {
            y(iVarG);
            z10 = false;
        }
        if (this.f37122e.i() == 0) {
            this.f37123f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int i10 = this.f37122e.i();
        i iVar = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        i iVar2 = null;
        for (int i11 = 0; i11 < i10; i11++) {
            float fJ = this.f37122e.j(i11);
            i iVarB = this.f37122e.b(i11);
            if (iVarB.f37171j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > fJ) {
                    boolean zV = v(iVarB, dVar);
                    z10 = zV;
                    f10 = fJ;
                    iVar = iVarB;
                } else if (!z10 && v(iVarB, dVar)) {
                    f10 = fJ;
                    iVar = iVarB;
                    z10 = true;
                }
            } else if (iVar == null && fJ < 0.0f) {
                if (iVar2 == null || f11 > fJ) {
                    boolean zV2 = v(iVarB, dVar);
                    z11 = zV2;
                    f11 = fJ;
                    iVar2 = iVarB;
                } else if (!z11 && v(iVarB, dVar)) {
                    f11 = fJ;
                    iVar2 = iVarB;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // w.d.a
    public i getKey() {
        return this.f37118a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar4, 1.0f);
            this.f37122e.d(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            this.f37122e.d(iVar3, -1.0f);
            this.f37122e.d(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f37119b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f37122e.d(iVar, -1.0f);
                this.f37122e.d(iVar2, 1.0f);
                this.f37119b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f37122e.d(iVar4, -1.0f);
                this.f37122e.d(iVar3, 1.0f);
                this.f37119b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f37122e.d(iVar, f11 * 1.0f);
            this.f37122e.d(iVar2, f11 * (-1.0f));
            this.f37122e.d(iVar3, (-1.0f) * f10);
            this.f37122e.d(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f37119b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i10) {
        this.f37118a = iVar;
        float f10 = i10;
        iVar.f37167f = f10;
        this.f37119b = f10;
        this.f37123f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f37122e.d(iVar, -1.0f);
        this.f37122e.d(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f37122e.d(iVar, -1.0f);
        this.f37122e.d(iVar2, 1.0f);
        this.f37122e.d(iVar3, f10);
        this.f37122e.d(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f37119b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            this.f37122e.d(iVar4, 1.0f);
            this.f37122e.d(iVar3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f37122e.d(iVar3, 1.0f);
            this.f37122e.d(iVar4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f37122e.d(iVar, 1.0f);
        this.f37122e.d(iVar2, -1.0f);
        this.f37122e.d(iVar4, f13);
        this.f37122e.d(iVar3, -f13);
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f37119b = i10 * (-1);
            this.f37122e.d(iVar, 1.0f);
            return this;
        }
        this.f37119b = i10;
        this.f37122e.d(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f37119b = i10;
        }
        if (z10) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            return this;
        }
        this.f37122e.d(iVar, -1.0f);
        this.f37122e.d(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f37119b = i10;
        }
        if (z10) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            this.f37122e.d(iVar3, -1.0f);
            return this;
        }
        this.f37122e.d(iVar, -1.0f);
        this.f37122e.d(iVar2, 1.0f);
        this.f37122e.d(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f37119b = i10;
        }
        if (z10) {
            this.f37122e.d(iVar, 1.0f);
            this.f37122e.d(iVar2, -1.0f);
            this.f37122e.d(iVar3, 1.0f);
            return this;
        }
        this.f37122e.d(iVar, -1.0f);
        this.f37122e.d(iVar2, 1.0f);
        this.f37122e.d(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f37122e.d(iVar3, 0.5f);
        this.f37122e.d(iVar4, 0.5f);
        this.f37122e.d(iVar, -0.5f);
        this.f37122e.d(iVar2, -0.5f);
        this.f37119b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f37119b;
        if (f10 < 0.0f) {
            this.f37119b = f10 * (-1.0f);
            this.f37122e.c();
        }
    }

    boolean s() {
        i iVar = this.f37118a;
        if (iVar != null) {
            return iVar.f37171j == i.a.UNRESTRICTED || this.f37119b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f37122e.a(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f37118a == null && this.f37119b == 0.0f && this.f37122e.i() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f37118a;
        if (iVar2 != null) {
            this.f37122e.d(iVar2, -1.0f);
            this.f37118a = null;
        }
        float fG = this.f37122e.g(iVar, true) * (-1.0f);
        this.f37118a = iVar;
        if (fG == 1.0f) {
            return;
        }
        this.f37119b /= fG;
        this.f37122e.k(fG);
    }

    public void z() {
        this.f37118a = null;
        this.f37122e.clear();
        this.f37119b = 0.0f;
        this.f37123f = false;
    }

    public b(c cVar) {
        this.f37122e = new p294w.a(this, cVar);
    }
}
