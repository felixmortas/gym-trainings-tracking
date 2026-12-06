package p320y;

import p307x.d;
import p307x.e;
import p307x.i;

/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f38395k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38396a;

        static {
            int[] iArr = new int[m.b.values().length];
            f38396a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38396a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38396a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(e eVar) {
        super(eVar);
        this.f38415h.f38377e = f.a.LEFT;
        this.f38416i.f38377e = f.a.RIGHT;
        this.f38413f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // p320y.m, p320y.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fT;
        float fT2;
        int i11;
        int i12 = a.f38396a[this.f38417j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            e eVar = this.f38409b;
            n(dVar, eVar.f37564B, eVar.f37566D, 0);
            return;
        }
        if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f38409b;
            int i13 = eVar2.f37611l;
            if (i13 == 2) {
                e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar = eVarG.f37597e.f38412e;
                    if (gVar.f38382j) {
                        this.f38412e.d((int) ((gVar.f38379g * this.f38409b.f37621q) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f37613m;
                if (i14 == 0 || i14 == 3) {
                    l lVar = eVar2.f37599f;
                    f fVar = lVar.f38415h;
                    f fVar2 = lVar.f38416i;
                    boolean z10 = eVar2.f37564B.f37547d != null;
                    boolean z11 = eVar2.f37565C.f37547d != null;
                    boolean z12 = eVar2.f37566D.f37547d != null;
                    boolean z13 = eVar2.f37567E.f37547d != null;
                    int iU = eVar2.u();
                    if (z10 && z11 && z12 && z13) {
                        float fT3 = this.f38409b.t();
                        if (fVar.f38382j && fVar2.f38382j) {
                            f fVar3 = this.f38415h;
                            if (fVar3.f38375c && this.f38416i.f38375c) {
                                q(f38395k, this.f38415h.f38378f + ((f) fVar3.f38384l.get(0)).f38379g, ((f) this.f38416i.f38384l.get(0)).f38379g - this.f38416i.f38378f, fVar.f38378f + fVar.f38379g, fVar2.f38379g - fVar2.f38378f, fT3, iU);
                                this.f38412e.d(f38395k[0]);
                                this.f38409b.f37599f.f38412e.d(f38395k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f38415h;
                        if (fVar4.f38382j) {
                            f fVar5 = this.f38416i;
                            if (fVar5.f38382j) {
                                if (!fVar.f38375c || !fVar2.f38375c) {
                                    return;
                                }
                                q(f38395k, fVar4.f38379g + fVar4.f38378f, fVar5.f38379g - fVar5.f38378f, fVar.f38378f + ((f) fVar.f38384l.get(0)).f38379g, ((f) fVar2.f38384l.get(0)).f38379g - fVar2.f38378f, fT3, iU);
                                this.f38412e.d(f38395k[0]);
                                this.f38409b.f37599f.f38412e.d(f38395k[1]);
                            }
                        }
                        f fVar6 = this.f38415h;
                        if (!fVar6.f38375c || !this.f38416i.f38375c || !fVar.f38375c || !fVar2.f38375c) {
                            return;
                        }
                        q(f38395k, this.f38415h.f38378f + ((f) fVar6.f38384l.get(0)).f38379g, ((f) this.f38416i.f38384l.get(0)).f38379g - this.f38416i.f38378f, fVar.f38378f + ((f) fVar.f38384l.get(0)).f38379g, ((f) fVar2.f38384l.get(0)).f38379g - fVar2.f38378f, fT3, iU);
                        this.f38412e.d(f38395k[0]);
                        this.f38409b.f37599f.f38412e.d(f38395k[1]);
                    } else if (z10 && z12) {
                        if (!this.f38415h.f38375c || !this.f38416i.f38375c) {
                            return;
                        }
                        float fT4 = this.f38409b.t();
                        int i15 = ((f) this.f38415h.f38384l.get(0)).f38379g + this.f38415h.f38378f;
                        int i16 = ((f) this.f38416i.f38384l.get(0)).f38379g - this.f38416i.f38378f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f38412e.d(iG3);
                            this.f38409b.f37599f.f38412e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f38412e.d(iG5);
                            this.f38409b.f37599f.f38412e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f38375c || !fVar2.f38375c) {
                            return;
                        }
                        float fT5 = this.f38409b.t();
                        int i19 = ((f) fVar.f38384l.get(0)).f38379g + fVar.f38378f;
                        int i20 = ((f) fVar2.f38384l.get(0)).f38379g - fVar2.f38378f;
                        if (iU == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f38412e.d(iG2);
                            this.f38409b.f37599f.f38412e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f38412e.d(iG8);
                            this.f38409b.f37599f.f38412e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f38412e.d(iG2);
                            this.f38409b.f37599f.f38412e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            e eVar3 = this.f38409b;
                            fT2 = eVar3.f37599f.f38412e.f38379g / eVar3.t();
                            i11 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i11 = 0;
                        } else {
                            e eVar4 = this.f38409b;
                            f10 = eVar4.f37599f.f38412e.f38379g;
                            fT = eVar4.t();
                        }
                        this.f38412e.d(i11);
                    } else {
                        e eVar5 = this.f38409b;
                        f10 = eVar5.f37599f.f38412e.f38379g;
                        fT = eVar5.t();
                    }
                    fT2 = f10 * fT;
                    i11 = (int) (fT2 + 0.5f);
                    this.f38412e.d(i11);
                }
            }
        }
        f fVar7 = this.f38415h;
        if (fVar7.f38375c) {
            f fVar8 = this.f38416i;
            if (fVar8.f38375c) {
                if (fVar7.f38382j && fVar8.f38382j && this.f38412e.f38382j) {
                    return;
                }
                if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT) {
                    e eVar6 = this.f38409b;
                    if (eVar6.f37611l == 0 && !eVar6.V()) {
                        f fVar9 = (f) this.f38415h.f38384l.get(0);
                        f fVar10 = (f) this.f38416i.f38384l.get(0);
                        int i22 = fVar9.f38379g;
                        f fVar11 = this.f38415h;
                        int i23 = i22 + fVar11.f38378f;
                        int i24 = fVar10.f38379g + this.f38416i.f38378f;
                        fVar11.d(i23);
                        this.f38416i.d(i24);
                        this.f38412e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT && this.f38408a == 1 && this.f38415h.f38384l.size() > 0 && this.f38416i.f38384l.size() > 0) {
                    int iMin = Math.min((((f) this.f38416i.f38384l.get(0)).f38379g + this.f38416i.f38378f) - (((f) this.f38415h.f38384l.get(0)).f38379g + this.f38415h.f38378f), this.f38412e.f38394m);
                    e eVar7 = this.f38409b;
                    int i25 = eVar7.f37619p;
                    int iMax = Math.max(eVar7.f37617o, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f38412e.d(iMax);
                }
                if (this.f38412e.f38382j) {
                    f fVar12 = (f) this.f38415h.f38384l.get(0);
                    f fVar13 = (f) this.f38416i.f38384l.get(0);
                    int i26 = fVar12.f38379g + this.f38415h.f38378f;
                    int i27 = fVar13.f38379g + this.f38416i.f38378f;
                    float fW = this.f38409b.w();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f38379g;
                        i27 = fVar13.f38379g;
                        fW = 0.5f;
                    }
                    this.f38415h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f38412e.f38379g) * fW)));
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
            this.f38412e.d(eVar.P());
        }
        if (this.f38412e.f38382j) {
            e.b bVar = this.f38411d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((eVarG = this.f38409b.G()) != null && eVarG.y() == e.b.FIXED) || eVarG.y() == bVar2)) {
                b(this.f38415h, eVarG.f37597e.f38415h, this.f38409b.f37564B.c());
                b(this.f38416i, eVarG.f37597e.f38416i, -this.f38409b.f37566D.c());
                return;
            }
        } else {
            e.b bVarY = this.f38409b.y();
            this.f38411d = bVarY;
            if (bVarY != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (((eVarG2 = this.f38409b.G()) != null && eVarG2.y() == e.b.FIXED) || eVarG2.y() == bVar3)) {
                    int iP = (eVarG2.P() - this.f38409b.f37564B.c()) - this.f38409b.f37566D.c();
                    b(this.f38415h, eVarG2.f37597e.f38415h, this.f38409b.f37564B.c());
                    b(this.f38416i, eVarG2.f37597e.f38416i, -this.f38409b.f37566D.c());
                    this.f38412e.d(iP);
                    return;
                }
                if (this.f38411d == e.b.FIXED) {
                    this.f38412e.d(this.f38409b.P());
                }
            }
        }
        g gVar = this.f38412e;
        if (gVar.f38382j) {
            e eVar2 = this.f38409b;
            if (eVar2.f37589a) {
                d[] dVarArr = eVar2.f37572J;
                d dVar = dVarArr[0];
                d dVar2 = dVar.f37547d;
                if (dVar2 != null && dVarArr[1].f37547d != null) {
                    if (eVar2.V()) {
                        this.f38415h.f38378f = this.f38409b.f37572J[0].c();
                        this.f38416i.f38378f = -this.f38409b.f37572J[1].c();
                        return;
                    }
                    f fVarH = h(this.f38409b.f37572J[0]);
                    if (fVarH != null) {
                        b(this.f38415h, fVarH, this.f38409b.f37572J[0].c());
                    }
                    f fVarH2 = h(this.f38409b.f37572J[1]);
                    if (fVarH2 != null) {
                        b(this.f38416i, fVarH2, -this.f38409b.f37572J[1].c());
                    }
                    this.f38415h.f38374b = true;
                    this.f38416i.f38374b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f38415h, fVarH3, this.f38409b.f37572J[0].c());
                        b(this.f38416i, this.f38415h, this.f38412e.f38379g);
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[1];
                if (dVar3.f37547d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f38416i, fVarH4, -this.f38409b.f37572J[1].c());
                        b(this.f38415h, this.f38416i, -this.f38412e.f38379g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof i) || eVar2.G() == null || this.f38409b.m(d.b.CENTER).f37547d != null) {
                    return;
                }
                b(this.f38415h, this.f38409b.G().f37597e.f38415h, this.f38409b.Q());
                b(this.f38416i, this.f38415h, this.f38412e.f38379g);
                return;
            }
        }
        if (this.f38411d == e.b.MATCH_CONSTRAINT) {
            e eVar3 = this.f38409b;
            int i10 = eVar3.f37611l;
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
            } else if (i10 == 3) {
                if (eVar3.f37613m == 3) {
                    this.f38415h.f38373a = this;
                    this.f38416i.f38373a = this;
                    l lVar = eVar3.f37599f;
                    lVar.f38415h.f38373a = this;
                    lVar.f38416i.f38373a = this;
                    gVar.f38373a = this;
                    if (eVar3.X()) {
                        this.f38412e.f38384l.add(this.f38409b.f37599f.f38412e);
                        this.f38409b.f37599f.f38412e.f38383k.add(this.f38412e);
                        l lVar2 = this.f38409b.f37599f;
                        lVar2.f38412e.f38373a = this;
                        this.f38412e.f38384l.add(lVar2.f38415h);
                        this.f38412e.f38384l.add(this.f38409b.f37599f.f38416i);
                        this.f38409b.f37599f.f38415h.f38383k.add(this.f38412e);
                        this.f38409b.f37599f.f38416i.f38383k.add(this.f38412e);
                    } else if (this.f38409b.V()) {
                        this.f38409b.f37599f.f38412e.f38384l.add(this.f38412e);
                        this.f38412e.f38383k.add(this.f38409b.f37599f.f38412e);
                    } else {
                        this.f38409b.f37599f.f38412e.f38384l.add(this.f38412e);
                    }
                } else {
                    g gVar4 = eVar3.f37599f.f38412e;
                    gVar.f38384l.add(gVar4);
                    gVar4.f38383k.add(this.f38412e);
                    this.f38409b.f37599f.f38415h.f38383k.add(this.f38412e);
                    this.f38409b.f37599f.f38416i.f38383k.add(this.f38412e);
                    g gVar5 = this.f38412e;
                    gVar5.f38374b = true;
                    gVar5.f38383k.add(this.f38415h);
                    this.f38412e.f38383k.add(this.f38416i);
                    this.f38415h.f38384l.add(this.f38412e);
                    this.f38416i.f38384l.add(this.f38412e);
                }
            }
        }
        e eVar4 = this.f38409b;
        d[] dVarArr2 = eVar4.f37572J;
        d dVar4 = dVarArr2[0];
        d dVar5 = dVar4.f37547d;
        if (dVar5 != null && dVarArr2[1].f37547d != null) {
            if (eVar4.V()) {
                this.f38415h.f38378f = this.f38409b.f37572J[0].c();
                this.f38416i.f38378f = -this.f38409b.f37572J[1].c();
                return;
            }
            f fVarH5 = h(this.f38409b.f37572J[0]);
            f fVarH6 = h(this.f38409b.f37572J[1]);
            fVarH5.b(this);
            fVarH6.b(this);
            this.f38417j = m.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f38415h, fVarH7, this.f38409b.f37572J[0].c());
                c(this.f38416i, this.f38415h, 1, this.f38412e);
                return;
            }
            return;
        }
        d dVar6 = dVarArr2[1];
        if (dVar6.f37547d != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f38416i, fVarH8, -this.f38409b.f37572J[1].c());
                c(this.f38415h, this.f38416i, -1, this.f38412e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof i) || eVar4.G() == null) {
            return;
        }
        b(this.f38415h, this.f38409b.G().f37597e.f38415h, this.f38409b.Q());
        c(this.f38416i, this.f38415h, 1, this.f38412e);
    }

    @Override // p320y.m
    public void e() {
        f fVar = this.f38415h;
        if (fVar.f38382j) {
            this.f38409b.F0(fVar.f38379g);
        }
    }

    @Override // p320y.m
    void f() {
        this.f38410c = null;
        this.f38415h.c();
        this.f38416i.c();
        this.f38412e.c();
        this.f38414g = false;
    }

    @Override // p320y.m
    boolean m() {
        return this.f38411d != e.b.MATCH_CONSTRAINT || this.f38409b.f37611l == 0;
    }

    void r() {
        this.f38414g = false;
        this.f38415h.c();
        this.f38415h.f38382j = false;
        this.f38416i.c();
        this.f38416i.f38382j = false;
        this.f38412e.f38382j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f38409b.r();
    }
}
