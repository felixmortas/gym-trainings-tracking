package p320y;

import p307x.d;
import p307x.e;
import p307x.i;

/* JADX INFO: loaded from: classes.dex */
public class l extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f38405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f38406l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38407a;

        static {
            int[] iArr = new int[m.b.values().length];
            f38407a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38407a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38407a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f38405k = fVar;
        this.f38406l = null;
        this.f38415h.f38377e = f.a.TOP;
        this.f38416i.f38377e = f.a.BOTTOM;
        fVar.f38377e = f.a.BASELINE;
        this.f38413f = 1;
    }

    @Override // p320y.m, p320y.d
    public void a(d dVar) {
        float f10;
        float fT;
        float fT2;
        int i10;
        int i11 = a.f38407a[this.f38417j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            e eVar = this.f38409b;
            n(dVar, eVar.f37565C, eVar.f37567E, 1);
            return;
        }
        g gVar = this.f38412e;
        if (gVar.f38375c && !gVar.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f38409b;
            int i12 = eVar2.f37613m;
            if (i12 == 2) {
                e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar2 = eVarG.f37599f.f38412e;
                    if (gVar2.f38382j) {
                        this.f38412e.d((int) ((gVar2.f38379g * this.f38409b.f37627t) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f37597e.f38412e.f38382j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        e eVar3 = this.f38409b;
                        fT2 = eVar3.f37597e.f38412e.f38379g * eVar3.t();
                        i10 = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i10 = 0;
                    } else {
                        e eVar4 = this.f38409b;
                        f10 = eVar4.f37597e.f38412e.f38379g;
                        fT = eVar4.t();
                    }
                    this.f38412e.d(i10);
                } else {
                    e eVar5 = this.f38409b;
                    f10 = eVar5.f37597e.f38412e.f38379g;
                    fT = eVar5.t();
                }
                fT2 = f10 / fT;
                i10 = (int) (fT2 + 0.5f);
                this.f38412e.d(i10);
            }
        }
        f fVar = this.f38415h;
        if (fVar.f38375c) {
            f fVar2 = this.f38416i;
            if (fVar2.f38375c) {
                if (fVar.f38382j && fVar2.f38382j && this.f38412e.f38382j) {
                    return;
                }
                if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT) {
                    e eVar6 = this.f38409b;
                    if (eVar6.f37611l == 0 && !eVar6.X()) {
                        f fVar3 = (f) this.f38415h.f38384l.get(0);
                        f fVar4 = (f) this.f38416i.f38384l.get(0);
                        int i13 = fVar3.f38379g;
                        f fVar5 = this.f38415h;
                        int i14 = i13 + fVar5.f38378f;
                        int i15 = fVar4.f38379g + this.f38416i.f38378f;
                        fVar5.d(i14);
                        this.f38416i.d(i15);
                        this.f38412e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT && this.f38408a == 1 && this.f38415h.f38384l.size() > 0 && this.f38416i.f38384l.size() > 0) {
                    f fVar6 = (f) this.f38415h.f38384l.get(0);
                    int i16 = (((f) this.f38416i.f38384l.get(0)).f38379g + this.f38416i.f38378f) - (fVar6.f38379g + this.f38415h.f38378f);
                    g gVar3 = this.f38412e;
                    int i17 = gVar3.f38394m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f38412e.f38382j && this.f38415h.f38384l.size() > 0 && this.f38416i.f38384l.size() > 0) {
                    f fVar7 = (f) this.f38415h.f38384l.get(0);
                    f fVar8 = (f) this.f38416i.f38384l.get(0);
                    int i18 = fVar7.f38379g + this.f38415h.f38378f;
                    int i19 = fVar8.f38379g + this.f38416i.f38378f;
                    float fK = this.f38409b.K();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f38379g;
                        i19 = fVar8.f38379g;
                        fK = 0.5f;
                    }
                    this.f38415h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f38412e.f38379g) * fK)));
                    this.f38416i.d(this.f38415h.f38379g + this.f38412e.f38379g);
                }
            }
        }
    }

    @Override // p320y.m
    void d() {
        e eVarG;
        e eVarG2;
        e eVar = this.f38409b;
        if (eVar.f37589a) {
            this.f38412e.d(eVar.v());
        }
        if (!this.f38412e.f38382j) {
            this.f38411d = this.f38409b.M();
            if (this.f38409b.S()) {
                this.f38406l = new p320y.a(this);
            }
            e.b bVar = this.f38411d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVarG2 = this.f38409b.G()) != null && eVarG2.M() == e.b.FIXED) {
                    int iV = (eVarG2.v() - this.f38409b.f37565C.c()) - this.f38409b.f37567E.c();
                    b(this.f38415h, eVarG2.f37599f.f38415h, this.f38409b.f37565C.c());
                    b(this.f38416i, eVarG2.f37599f.f38416i, -this.f38409b.f37567E.c());
                    this.f38412e.d(iV);
                    return;
                }
                if (this.f38411d == e.b.FIXED) {
                    this.f38412e.d(this.f38409b.v());
                }
            }
        } else if (this.f38411d == e.b.MATCH_PARENT && (eVarG = this.f38409b.G()) != null && eVarG.M() == e.b.FIXED) {
            b(this.f38415h, eVarG.f37599f.f38415h, this.f38409b.f37565C.c());
            b(this.f38416i, eVarG.f37599f.f38416i, -this.f38409b.f37567E.c());
            return;
        }
        g gVar = this.f38412e;
        boolean z10 = gVar.f38382j;
        if (z10) {
            e eVar2 = this.f38409b;
            if (eVar2.f37589a) {
                d[] dVarArr = eVar2.f37572J;
                d dVar = dVarArr[2];
                d dVar2 = dVar.f37547d;
                if (dVar2 != null && dVarArr[3].f37547d != null) {
                    if (eVar2.X()) {
                        this.f38415h.f38378f = this.f38409b.f37572J[2].c();
                        this.f38416i.f38378f = -this.f38409b.f37572J[3].c();
                    } else {
                        f fVarH = h(this.f38409b.f37572J[2]);
                        if (fVarH != null) {
                            b(this.f38415h, fVarH, this.f38409b.f37572J[2].c());
                        }
                        f fVarH2 = h(this.f38409b.f37572J[3]);
                        if (fVarH2 != null) {
                            b(this.f38416i, fVarH2, -this.f38409b.f37572J[3].c());
                        }
                        this.f38415h.f38374b = true;
                        this.f38416i.f38374b = true;
                    }
                    if (this.f38409b.S()) {
                        b(this.f38405k, this.f38415h, this.f38409b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f38415h, fVarH3, this.f38409b.f37572J[2].c());
                        b(this.f38416i, this.f38415h, this.f38412e.f38379g);
                        if (this.f38409b.S()) {
                            b(this.f38405k, this.f38415h, this.f38409b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[3];
                if (dVar3.f37547d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f38416i, fVarH4, -this.f38409b.f37572J[3].c());
                        b(this.f38415h, this.f38416i, -this.f38412e.f38379g);
                    }
                    if (this.f38409b.S()) {
                        b(this.f38405k, this.f38415h, this.f38409b.n());
                        return;
                    }
                    return;
                }
                d dVar4 = dVarArr[4];
                if (dVar4.f37547d != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f38405k, fVarH5, 0);
                        b(this.f38415h, this.f38405k, -this.f38409b.n());
                        b(this.f38416i, this.f38415h, this.f38412e.f38379g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof i) || eVar2.G() == null || this.f38409b.m(d.b.CENTER).f37547d != null) {
                    return;
                }
                b(this.f38415h, this.f38409b.G().f37599f.f38415h, this.f38409b.R());
                b(this.f38416i, this.f38415h, this.f38412e.f38379g);
                if (this.f38409b.S()) {
                    b(this.f38405k, this.f38415h, this.f38409b.n());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f38411d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e eVar3 = this.f38409b;
            int i10 = eVar3.f37613m;
            if (i10 == 2) {
                e eVarG3 = eVar3.G();
                if (eVarG3 != null) {
                    g gVar2 = eVarG3.f37599f.f38412e;
                    this.f38412e.f38384l.add(gVar2);
                    gVar2.f38383k.add(this.f38412e);
                    g gVar3 = this.f38412e;
                    gVar3.f38374b = true;
                    gVar3.f38383k.add(this.f38415h);
                    this.f38412e.f38383k.add(this.f38416i);
                }
            } else if (i10 == 3 && !eVar3.X()) {
                e eVar4 = this.f38409b;
                if (eVar4.f37611l != 3) {
                    g gVar4 = eVar4.f37597e.f38412e;
                    this.f38412e.f38384l.add(gVar4);
                    gVar4.f38383k.add(this.f38412e);
                    g gVar5 = this.f38412e;
                    gVar5.f38374b = true;
                    gVar5.f38383k.add(this.f38415h);
                    this.f38412e.f38383k.add(this.f38416i);
                }
            }
        }
        e eVar5 = this.f38409b;
        d[] dVarArr2 = eVar5.f37572J;
        d dVar5 = dVarArr2[2];
        d dVar6 = dVar5.f37547d;
        if (dVar6 != null && dVarArr2[3].f37547d != null) {
            if (eVar5.X()) {
                this.f38415h.f38378f = this.f38409b.f37572J[2].c();
                this.f38416i.f38378f = -this.f38409b.f37572J[3].c();
            } else {
                f fVarH6 = h(this.f38409b.f37572J[2]);
                f fVarH7 = h(this.f38409b.f37572J[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.f38417j = m.b.CENTER;
            }
            if (this.f38409b.S()) {
                c(this.f38405k, this.f38415h, 1, this.f38406l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f38415h, fVarH8, this.f38409b.f37572J[2].c());
                c(this.f38416i, this.f38415h, 1, this.f38412e);
                if (this.f38409b.S()) {
                    c(this.f38405k, this.f38415h, 1, this.f38406l);
                }
                e.b bVar2 = this.f38411d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f38409b.t() > 0.0f) {
                    j jVar = this.f38409b.f37597e;
                    if (jVar.f38411d == bVar3) {
                        jVar.f38412e.f38383k.add(this.f38412e);
                        this.f38412e.f38384l.add(this.f38409b.f37597e.f38412e);
                        this.f38412e.f38373a = this;
                    }
                }
            }
        } else {
            d dVar7 = dVarArr2[3];
            if (dVar7.f37547d != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f38416i, fVarH9, -this.f38409b.f37572J[3].c());
                    c(this.f38415h, this.f38416i, -1, this.f38412e);
                    if (this.f38409b.S()) {
                        c(this.f38405k, this.f38415h, 1, this.f38406l);
                    }
                }
            } else {
                d dVar8 = dVarArr2[4];
                if (dVar8.f37547d != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f38405k, fVarH10, 0);
                        c(this.f38415h, this.f38405k, -1, this.f38406l);
                        c(this.f38416i, this.f38415h, 1, this.f38412e);
                    }
                } else if (!(eVar5 instanceof i) && eVar5.G() != null) {
                    b(this.f38415h, this.f38409b.G().f37599f.f38415h, this.f38409b.R());
                    c(this.f38416i, this.f38415h, 1, this.f38412e);
                    if (this.f38409b.S()) {
                        c(this.f38405k, this.f38415h, 1, this.f38406l);
                    }
                    e.b bVar4 = this.f38411d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f38409b.t() > 0.0f) {
                        j jVar2 = this.f38409b.f37597e;
                        if (jVar2.f38411d == bVar5) {
                            jVar2.f38412e.f38383k.add(this.f38412e);
                            this.f38412e.f38384l.add(this.f38409b.f37597e.f38412e);
                            this.f38412e.f38373a = this;
                        }
                    }
                }
            }
        }
        if (this.f38412e.f38384l.size() == 0) {
            this.f38412e.f38375c = true;
        }
    }

    @Override // p320y.m
    public void e() {
        f fVar = this.f38415h;
        if (fVar.f38382j) {
            this.f38409b.G0(fVar.f38379g);
        }
    }

    @Override // p320y.m
    void f() {
        this.f38410c = null;
        this.f38415h.c();
        this.f38416i.c();
        this.f38405k.c();
        this.f38412e.c();
        this.f38414g = false;
    }

    @Override // p320y.m
    boolean m() {
        return this.f38411d != e.b.MATCH_CONSTRAINT || this.f38409b.f37613m == 0;
    }

    void q() {
        this.f38414g = false;
        this.f38415h.c();
        this.f38415h.f38382j = false;
        this.f38416i.c();
        this.f38416i.f38382j = false;
        this.f38405k.c();
        this.f38405k.f38382j = false;
        this.f38412e.f38382j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f38409b.r();
    }
}
