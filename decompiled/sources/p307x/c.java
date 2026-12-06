package p307x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f37522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f37523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f37524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f37525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f37526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f37527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f37528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f37529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f37530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f37531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f37532k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f37533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f37534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f37535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f37536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f37537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f37538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f37539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f37540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f37541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f37542u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f37543v;

    public c(e eVar, int i10, boolean z10) {
        this.f37522a = eVar;
        this.f37537p = i10;
        this.f37538q = z10;
    }

    private void b() {
        int i10 = this.f37537p * 2;
        e eVar = this.f37522a;
        this.f37536o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f37530i++;
            e[] eVarArr = eVar.f37626s0;
            int i11 = this.f37537p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f37624r0[i11] = null;
            if (eVar.O() != 8) {
                this.f37533l++;
                e.b bVarS = eVar.s(this.f37537p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.f37534m += eVar.A(this.f37537p);
                }
                int iC = this.f37534m + eVar.f37572J[i10].c();
                this.f37534m = iC;
                int i12 = i10 + 1;
                this.f37534m = iC + eVar.f37572J[i12].c();
                int iC2 = this.f37535n + eVar.f37572J[i10].c();
                this.f37535n = iC2;
                this.f37535n = iC2 + eVar.f37572J[i12].c();
                if (this.f37523b == null) {
                    this.f37523b = eVar;
                }
                this.f37525d = eVar;
                e.b[] bVarArr = eVar.f37575M;
                int i13 = this.f37537p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f37615n[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f37531j++;
                        float f10 = eVar.f37622q0[i13];
                        if (f10 > 0.0f) {
                            this.f37532k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f37539r = true;
                            } else {
                                this.f37540s = true;
                            }
                            if (this.f37529h == null) {
                                this.f37529h = new ArrayList();
                            }
                            this.f37529h.add(eVar);
                        }
                        if (this.f37527f == null) {
                            this.f37527f = eVar;
                        }
                        e eVar4 = this.f37528g;
                        if (eVar4 != null) {
                            eVar4.f37624r0[this.f37537p] = eVar;
                        }
                        this.f37528g = eVar;
                    }
                    if (this.f37537p == 0) {
                        if (eVar.f37611l != 0 || eVar.f37617o != 0 || eVar.f37619p != 0) {
                            this.f37536o = false;
                        }
                    } else if (eVar.f37613m != 0 || eVar.f37623r != 0 || eVar.f37625s != 0) {
                        this.f37536o = false;
                    }
                    if (eVar.f37579Q != 0.0f) {
                        this.f37536o = false;
                        this.f37542u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f37626s0[this.f37537p] = eVar;
            }
            d dVar = eVar.f37572J[i10 + 1].f37547d;
            if (dVar != null) {
                e eVar5 = dVar.f37545b;
                d dVar2 = eVar5.f37572J[i10].f37547d;
                if (dVar2 != null && dVar2.f37545b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f37523b;
        if (eVar6 != null) {
            this.f37534m -= eVar6.f37572J[i10].c();
        }
        e eVar7 = this.f37525d;
        if (eVar7 != null) {
            this.f37534m -= eVar7.f37572J[i10 + 1].c();
        }
        this.f37524c = eVar;
        if (this.f37537p == 0 && this.f37538q) {
            this.f37526e = eVar;
        } else {
            this.f37526e = this.f37522a;
        }
        this.f37541t = this.f37540s && this.f37539r;
    }

    private static boolean c(e eVar, int i10) {
        if (eVar.O() == 8 || eVar.f37575M[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f37615n[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f37543v) {
            b();
        }
        this.f37543v = true;
    }
}
