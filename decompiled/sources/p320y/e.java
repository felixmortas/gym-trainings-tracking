package p320y;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p307x.d;
import p307x.f;
import p307x.h;
import p307x.j;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f38364a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f38367d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f38365b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38366c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f38368e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f38369f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0663b f38370g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f38371h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f38372i = new ArrayList();

    public e(f fVar) {
        this.f38364a = fVar;
        this.f38367d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList arrayList, k kVar) {
        int i12;
        f fVar3;
        ArrayList arrayList2;
        m mVar = fVar.f38376d;
        if (mVar.f38410c == null) {
            f fVar4 = this.f38364a;
            if (mVar == fVar4.f37597e || mVar == fVar4.f37599f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i11);
                arrayList.add(kVar);
            }
            k kVar2 = kVar;
            mVar.f38410c = kVar2;
            kVar2.a(mVar);
            for (d dVar : mVar.f38415h.f38383k) {
                if (dVar instanceof f) {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i12, 0, fVar3, arrayList2, kVar2);
                } else {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            f fVar5 = fVar2;
            ArrayList arrayList3 = arrayList;
            for (d dVar2 : mVar.f38416i.f38383k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i13, 1, fVar5, arrayList3, kVar2);
                }
            }
            if (i13 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f38405k.f38383k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i13, 2, fVar5, arrayList3, kVar2);
                    }
                }
            }
            for (f fVar6 : mVar.f38415h.f38384l) {
                if (fVar6 == fVar5) {
                    kVar2.f38399b = true;
                }
                a(fVar6, i13, 0, fVar5, arrayList3, kVar2);
            }
            for (f fVar7 : mVar.f38416i.f38384l) {
                if (fVar7 == fVar5) {
                    kVar2.f38399b = true;
                }
                a(fVar7, i13, 1, fVar5, arrayList3, kVar2);
            }
            if (i13 == 1 && (mVar instanceof l)) {
                Iterator it = ((l) mVar).f38405k.f38384l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i13, 2, fVar5, arrayList3, kVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(f fVar) {
        x.e.b bVar;
        int i10;
        char c10;
        x.e.b bVar2;
        x.e.b bVar3;
        x.e.b[] bVarArr;
        x.e.b bVar4;
        x.e.b bVar5;
        x.e.b bVar6;
        x.e.b bVar7;
        for (p307x.e eVar : fVar.f37732w0) {
            x.e.b[] bVarArr2 = eVar.f37575M;
            x.e.b bVar8 = bVarArr2[0];
            x.e.b bVar9 = bVarArr2[1];
            if (eVar.O() == 8) {
                eVar.f37589a = true;
            } else {
                if (eVar.f37621q < 1.0f && bVar8 == x.e.b.MATCH_CONSTRAINT) {
                    eVar.f37611l = 2;
                }
                if (eVar.f37627t < 1.0f && bVar9 == x.e.b.MATCH_CONSTRAINT) {
                    eVar.f37613m = 2;
                }
                if (eVar.t() > 0.0f) {
                    x.e.b bVar10 = x.e.b.MATCH_CONSTRAINT;
                    if (bVar8 == bVar10 && (bVar9 == x.e.b.WRAP_CONTENT || bVar9 == x.e.b.FIXED)) {
                        eVar.f37611l = 3;
                    } else if (bVar9 == bVar10 && (bVar8 == x.e.b.WRAP_CONTENT || bVar8 == x.e.b.FIXED)) {
                        eVar.f37613m = 3;
                    } else if (bVar8 == bVar10 && bVar9 == bVar10) {
                        if (eVar.f37611l == 0) {
                            eVar.f37611l = 3;
                        }
                        if (eVar.f37613m == 0) {
                            eVar.f37613m = 3;
                        }
                    }
                }
                x.e.b bVar11 = x.e.b.MATCH_CONSTRAINT;
                if (bVar8 == bVar11 && eVar.f37611l == 1 && (eVar.f37564B.f37547d == null || eVar.f37566D.f37547d == null)) {
                    bVar8 = x.e.b.WRAP_CONTENT;
                }
                if (bVar9 == bVar11 && eVar.f37613m == 1 && (eVar.f37565C.f37547d == null || eVar.f37567E.f37547d == null)) {
                    bVar9 = x.e.b.WRAP_CONTENT;
                }
                j jVar = eVar.f37597e;
                jVar.f38411d = bVar8;
                int i11 = eVar.f37611l;
                jVar.f38408a = i11;
                l lVar = eVar.f37599f;
                lVar.f38411d = bVar9;
                int i12 = eVar.f37613m;
                lVar.f38408a = i12;
                x.e.b bVar12 = x.e.b.MATCH_PARENT;
                if ((bVar8 == bVar12 || bVar8 == x.e.b.FIXED || bVar8 == x.e.b.WRAP_CONTENT) && (bVar9 == bVar12 || bVar9 == x.e.b.FIXED || bVar9 == x.e.b.WRAP_CONTENT)) {
                    x.e.b bVar13 = bVar9;
                    x.e.b bVar14 = bVar8;
                    int iP = eVar.P();
                    if (bVar14 == bVar12) {
                        iP = (fVar.P() - eVar.f37564B.f37548e) - eVar.f37566D.f37548e;
                        bVar14 = x.e.b.FIXED;
                    }
                    int i13 = iP;
                    int iV = eVar.v();
                    if (bVar13 == bVar12) {
                        iV = (fVar.v() - eVar.f37565C.f37548e) - eVar.f37567E.f37548e;
                        bVar13 = x.e.b.FIXED;
                    }
                    l(eVar, bVar14, i13, bVar13, iV);
                    eVar.f37597e.f38412e.d(eVar.P());
                    eVar.f37599f.f38412e.d(eVar.v());
                    eVar.f37589a = true;
                } else {
                    if (bVar8 == bVar11) {
                        bVar2 = bVar11;
                        x.e.b bVar15 = x.e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar9 != bVar15 && bVar9 != x.e.b.FIXED) {
                            bVar = bVar9;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (bVar9 == bVar15) {
                                l(eVar, bVar15, 0, bVar15, 0);
                            }
                            int iV2 = eVar.v();
                            int i14 = (int) ((iV2 * eVar.f37579Q) + 0.5f);
                            x.e.b bVar16 = x.e.b.FIXED;
                            l(eVar, bVar16, i14, bVar16, iV2);
                            eVar.f37597e.f38412e.d(eVar.P());
                            eVar.f37599f.f38412e.d(eVar.v());
                            eVar.f37589a = true;
                        } else if (i11 == 1) {
                            l(eVar, bVar15, 0, bVar9, 0);
                            eVar.f37597e.f38412e.f38394m = eVar.P();
                        } else {
                            bVar = bVar9;
                            i10 = 3;
                            if (i11 == 2) {
                                x.e.b bVar17 = fVar.f37575M[0];
                                x.e.b bVar18 = x.e.b.FIXED;
                                if (bVar17 == bVar18 || bVar17 == bVar12) {
                                    l(eVar, bVar18, (int) ((eVar.f37621q * fVar.P()) + 0.5f), bVar, eVar.v());
                                    eVar.f37597e.f38412e.d(eVar.P());
                                    eVar.f37599f.f38412e.d(eVar.v());
                                    eVar.f37589a = true;
                                }
                            } else {
                                d[] dVarArr = eVar.f37572J;
                                if (dVarArr[0].f37547d == null || dVarArr[1].f37547d == null) {
                                    l(eVar, bVar15, 0, bVar, 0);
                                    eVar.f37597e.f38412e.d(eVar.P());
                                    eVar.f37599f.f38412e.d(eVar.v());
                                    eVar.f37589a = true;
                                } else if (bVar == bVar2 || !(bVar8 == (bVar6 = x.e.b.WRAP_CONTENT) || bVar8 == x.e.b.FIXED)) {
                                    bVar3 = bVar8;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i11 == 1 || i12 == 1) {
                                            x.e.b bVar19 = x.e.b.WRAP_CONTENT;
                                            l(eVar, bVar19, 0, bVar19, 0);
                                            eVar.f37597e.f38412e.f38394m = eVar.P();
                                            eVar.f37599f.f38412e.f38394m = eVar.v();
                                        } else if (i12 == 2 && i11 == 2 && ((bVar4 = (bVarArr = fVar.f37575M)[c10]) == (bVar5 = x.e.b.FIXED) || bVar4 == bVar5)) {
                                            x.e.b bVar20 = bVarArr[1];
                                            if (bVar20 == bVar5 || bVar20 == bVar5) {
                                                l(eVar, bVar5, (int) ((eVar.f37621q * fVar.P()) + 0.5f), bVar5, (int) ((eVar.f37627t * fVar.v()) + 0.5f));
                                                eVar.f37597e.f38412e.d(eVar.P());
                                                eVar.f37599f.f38412e.d(eVar.v());
                                                eVar.f37589a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (bVar8 == bVar6) {
                                        l(eVar, bVar6, 0, bVar6, 0);
                                    }
                                    int iP2 = eVar.P();
                                    float f10 = eVar.f37579Q;
                                    if (eVar.u() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    x.e.b bVar21 = x.e.b.FIXED;
                                    l(eVar, bVar21, iP2, bVar21, (int) ((iP2 * f10) + 0.5f));
                                    eVar.f37597e.f38412e.d(eVar.P());
                                    eVar.f37599f.f38412e.d(eVar.v());
                                    eVar.f37589a = true;
                                } else if (i12 == 1) {
                                    l(eVar, bVar8, 0, bVar6, 0);
                                    eVar.f37599f.f38412e.f38394m = eVar.v();
                                } else {
                                    bVar3 = bVar8;
                                    if (i12 == 2) {
                                        x.e.b bVar22 = fVar.f37575M[1];
                                        bVar7 = bVar;
                                        x.e.b bVar23 = x.e.b.FIXED;
                                        if (bVar22 == bVar23 || bVar22 == bVar12) {
                                            l(eVar, bVar3, eVar.P(), bVar23, (int) ((eVar.f37627t * fVar.v()) + 0.5f));
                                            eVar.f37597e.f38412e.d(eVar.P());
                                            eVar.f37599f.f38412e.d(eVar.v());
                                            eVar.f37589a = true;
                                        } else {
                                            bVar = bVar7;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar7 = bVar;
                                        d[] dVarArr2 = eVar.f37572J;
                                        if (dVarArr2[2].f37547d == null || dVarArr2[i10].f37547d == null) {
                                            l(eVar, bVar6, 0, bVar7, 0);
                                            eVar.f37597e.f38412e.d(eVar.P());
                                            eVar.f37599f.f38412e.d(eVar.v());
                                            eVar.f37589a = true;
                                        } else {
                                            bVar = bVar7;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        bVar = bVar9;
                        i10 = 3;
                        c10 = 0;
                        bVar2 = bVar11;
                    }
                    if (bVar == bVar2) {
                    }
                    bVar3 = bVar8;
                    if (bVar3 != bVar2) {
                    }
                }
            }
        }
        return false;
    }

    private int e(f fVar, int i10) {
        int size = this.f38372i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((k) this.f38372i.get(i11)).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void i(m mVar, int i10, ArrayList arrayList) {
        for (d dVar : mVar.f38415h.f38383k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, mVar.f38416i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f38415h, i10, 0, mVar.f38416i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f38416i.f38383k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, mVar.f38415h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f38416i, i10, 1, mVar.f38415h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (d dVar3 : ((l) mVar).f38405k.f38383k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private void l(p307x.e eVar, x.e.b bVar, int i10, x.e.b bVar2, int i11) {
        b.a aVar = this.f38371h;
        aVar.f38352a = bVar;
        aVar.f38353b = bVar2;
        aVar.f38354c = i10;
        aVar.f38355d = i11;
        this.f38370g.b(eVar, aVar);
        eVar.E0(this.f38371h.f38356e);
        eVar.h0(this.f38371h.f38357f);
        eVar.g0(this.f38371h.f38359h);
        eVar.b0(this.f38371h.f38358g);
    }

    public void c() {
        d(this.f38368e);
        this.f38372i.clear();
        k.f38397h = 0;
        i(this.f38364a.f37597e, 0, this.f38372i);
        i(this.f38364a.f37599f, 1, this.f38372i);
        this.f38365b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f38367d.f37597e.f();
        this.f38367d.f37599f.f();
        arrayList.add(this.f38367d.f37597e);
        arrayList.add(this.f38367d.f37599f);
        HashSet hashSet = null;
        for (p307x.e eVar : this.f38367d.f37732w0) {
            if (eVar instanceof h) {
                arrayList.add(new h(eVar));
            } else {
                if (eVar.V()) {
                    if (eVar.f37593c == null) {
                        eVar.f37593c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f37593c);
                } else {
                    arrayList.add(eVar.f37597e);
                }
                if (eVar.X()) {
                    if (eVar.f37595d == null) {
                        eVar.f37595d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f37595d);
                } else {
                    arrayList.add(eVar.f37599f);
                }
                if (eVar instanceof j) {
                    arrayList.add(new i(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m mVar = (m) it2.next();
            if (mVar.f38409b != this.f38367d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f38365b || this.f38366c) {
            for (p307x.e eVar : this.f38364a.f37732w0) {
                eVar.f37589a = false;
                eVar.f37597e.r();
                eVar.f37599f.q();
            }
            f fVar = this.f38364a;
            fVar.f37589a = false;
            fVar.f37597e.r();
            this.f38364a.f37599f.q();
            this.f38366c = false;
        }
        if (b(this.f38367d)) {
            return false;
        }
        this.f38364a.F0(0);
        this.f38364a.G0(0);
        x.e.b bVarS = this.f38364a.s(0);
        x.e.b bVarS2 = this.f38364a.s(1);
        if (this.f38365b) {
            c();
        }
        int iQ = this.f38364a.Q();
        int iR = this.f38364a.R();
        this.f38364a.f37597e.f38415h.d(iQ);
        this.f38364a.f37599f.f38415h.d(iR);
        m();
        x.e.b bVar = x.e.b.WRAP_CONTENT;
        if (bVarS == bVar || bVarS2 == bVar) {
            if (z10) {
                Iterator it = this.f38368e.iterator();
                while (it.hasNext()) {
                    if (!((m) it.next()).m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarS == x.e.b.WRAP_CONTENT) {
                this.f38364a.l0(x.e.b.FIXED);
                f fVar2 = this.f38364a;
                fVar2.E0(e(fVar2, 0));
                f fVar3 = this.f38364a;
                fVar3.f37597e.f38412e.d(fVar3.P());
            }
            if (z10 && bVarS2 == x.e.b.WRAP_CONTENT) {
                this.f38364a.A0(x.e.b.FIXED);
                f fVar4 = this.f38364a;
                fVar4.h0(e(fVar4, 1));
                f fVar5 = this.f38364a;
                fVar5.f37599f.f38412e.d(fVar5.v());
            }
        }
        f fVar6 = this.f38364a;
        x.e.b bVar2 = fVar6.f37575M[0];
        x.e.b bVar3 = x.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == x.e.b.MATCH_PARENT) {
            int iP = fVar6.P() + iQ;
            this.f38364a.f37597e.f38416i.d(iP);
            this.f38364a.f37597e.f38412e.d(iP - iQ);
            m();
            f fVar7 = this.f38364a;
            x.e.b bVar4 = fVar7.f37575M[1];
            if (bVar4 == bVar3 || bVar4 == x.e.b.MATCH_PARENT) {
                int iV = fVar7.v() + iR;
                this.f38364a.f37599f.f38416i.d(iV);
                this.f38364a.f37599f.f38412e.d(iV - iR);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (m mVar : this.f38368e) {
            if (mVar.f38409b != this.f38364a || mVar.f38414g) {
                mVar.e();
            }
        }
        for (m mVar2 : this.f38368e) {
            if (z11 || mVar2.f38409b != this.f38364a) {
                if (!mVar2.f38415h.f38382j || ((!mVar2.f38416i.f38382j && !(mVar2 instanceof h)) || (!mVar2.f38412e.f38382j && !(mVar2 instanceof c) && !(mVar2 instanceof h)))) {
                    this.f38364a.l0(bVarS);
                    this.f38364a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f38364a.l0(bVarS);
        this.f38364a.A0(bVarS2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f38365b) {
            for (p307x.e eVar : this.f38364a.f37732w0) {
                eVar.f37589a = false;
                j jVar = eVar.f37597e;
                jVar.f38412e.f38382j = false;
                jVar.f38414g = false;
                jVar.r();
                l lVar = eVar.f37599f;
                lVar.f38412e.f38382j = false;
                lVar.f38414g = false;
                lVar.q();
            }
            f fVar = this.f38364a;
            fVar.f37589a = false;
            j jVar2 = fVar.f37597e;
            jVar2.f38412e.f38382j = false;
            jVar2.f38414g = false;
            jVar2.r();
            l lVar2 = this.f38364a.f37599f;
            lVar2.f38412e.f38382j = false;
            lVar2.f38414g = false;
            lVar2.q();
            c();
        }
        if (b(this.f38367d)) {
            return false;
        }
        this.f38364a.F0(0);
        this.f38364a.G0(0);
        this.f38364a.f37597e.f38415h.d(0);
        this.f38364a.f37599f.f38415h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        x.e.b bVar;
        boolean z12 = false;
        x.e.b bVarS = this.f38364a.s(0);
        x.e.b bVarS2 = this.f38364a.s(1);
        int iQ = this.f38364a.Q();
        int iR = this.f38364a.R();
        if (z10 && (bVarS == (bVar = x.e.b.WRAP_CONTENT) || bVarS2 == bVar)) {
            for (m mVar : this.f38368e) {
                if (mVar.f38413f == i10 && !mVar.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarS == x.e.b.WRAP_CONTENT) {
                    this.f38364a.l0(x.e.b.FIXED);
                    f fVar = this.f38364a;
                    fVar.E0(e(fVar, 0));
                    f fVar2 = this.f38364a;
                    fVar2.f37597e.f38412e.d(fVar2.P());
                }
            } else if (z10 && bVarS2 == x.e.b.WRAP_CONTENT) {
                this.f38364a.A0(x.e.b.FIXED);
                f fVar3 = this.f38364a;
                fVar3.h0(e(fVar3, 1));
                f fVar4 = this.f38364a;
                fVar4.f37599f.f38412e.d(fVar4.v());
            }
        }
        if (i10 == 0) {
            f fVar5 = this.f38364a;
            x.e.b bVar2 = fVar5.f37575M[0];
            if (bVar2 == x.e.b.FIXED || bVar2 == x.e.b.MATCH_PARENT) {
                int iP = fVar5.P() + iQ;
                this.f38364a.f37597e.f38416i.d(iP);
                this.f38364a.f37597e.f38412e.d(iP - iQ);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            f fVar6 = this.f38364a;
            x.e.b bVar3 = fVar6.f37575M[1];
            if (bVar3 == x.e.b.FIXED || bVar3 == x.e.b.MATCH_PARENT) {
                int iV = fVar6.v() + iR;
                this.f38364a.f37599f.f38416i.d(iV);
                this.f38364a.f37599f.f38412e.d(iV - iR);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        for (m mVar2 : this.f38368e) {
            if (mVar2.f38413f == i10 && (mVar2.f38409b != this.f38364a || mVar2.f38414g)) {
                mVar2.e();
            }
        }
        for (m mVar3 : this.f38368e) {
            if (mVar3.f38413f == i10 && (z11 || mVar3.f38409b != this.f38364a)) {
                if (!mVar3.f38415h.f38382j || !mVar3.f38416i.f38382j || (!(mVar3 instanceof c) && !mVar3.f38412e.f38382j)) {
                    this.f38364a.l0(bVarS);
                    this.f38364a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f38364a.l0(bVarS);
        this.f38364a.A0(bVarS2);
        return z12;
    }

    public void j() {
        this.f38365b = true;
    }

    public void k() {
        this.f38366c = true;
    }

    public void m() {
        g gVar;
        for (p307x.e eVar : this.f38364a.f37732w0) {
            if (!eVar.f37589a) {
                x.e.b[] bVarArr = eVar.f37575M;
                boolean z10 = false;
                x.e.b bVar = bVarArr[0];
                x.e.b bVar2 = bVarArr[1];
                int i10 = eVar.f37611l;
                int i11 = eVar.f37613m;
                x.e.b bVar3 = x.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == x.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == x.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar2 = eVar.f37597e.f38412e;
                boolean z12 = gVar2.f38382j;
                g gVar3 = eVar.f37599f.f38412e;
                boolean z13 = gVar3.f38382j;
                if (z12 && z13) {
                    x.e.b bVar4 = x.e.b.FIXED;
                    l(eVar, bVar4, gVar2.f38379g, bVar4, gVar3.f38379g);
                    eVar.f37589a = true;
                } else if (z12 && z10) {
                    l(eVar, x.e.b.FIXED, gVar2.f38379g, bVar3, gVar3.f38379g);
                    if (bVar2 == x.e.b.MATCH_CONSTRAINT) {
                        eVar.f37599f.f38412e.f38394m = eVar.v();
                    } else {
                        eVar.f37599f.f38412e.d(eVar.v());
                        eVar.f37589a = true;
                    }
                } else if (z13 && z11) {
                    l(eVar, bVar3, gVar2.f38379g, x.e.b.FIXED, gVar3.f38379g);
                    if (bVar == x.e.b.MATCH_CONSTRAINT) {
                        eVar.f37597e.f38412e.f38394m = eVar.P();
                    } else {
                        eVar.f37597e.f38412e.d(eVar.P());
                        eVar.f37589a = true;
                    }
                }
                if (eVar.f37589a && (gVar = eVar.f37599f.f38406l) != null) {
                    gVar.d(eVar.n());
                }
            }
        }
    }

    public void n(b.InterfaceC0663b interfaceC0663b) {
        this.f38370g = interfaceC0663b;
    }
}
