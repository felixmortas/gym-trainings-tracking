package p320y;

import p307x.d;
import p307x.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f38409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f38410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e.b f38411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f38412e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38413f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f38414g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f38415h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f38416i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f38417j = b.NONE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38418a;

        static {
            int[] iArr = new int[d.b.values().length];
            f38418a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38418a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38418a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38418a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38418a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(e eVar) {
        this.f38409b = eVar;
    }

    private void l(int i10, int i11) {
        int i12 = this.f38408a;
        if (i12 == 0) {
            this.f38412e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f38412e.d(Math.min(g(this.f38412e.f38394m, i10), i11));
            return;
        }
        if (i12 == 2) {
            e eVarG = this.f38409b.G();
            if (eVarG != null) {
                g gVar = (i10 == 0 ? eVarG.f37597e : eVarG.f37599f).f38412e;
                if (gVar.f38382j) {
                    e eVar = this.f38409b;
                    this.f38412e.d(g((int) ((gVar.f38379g * (i10 == 0 ? eVar.f37621q : eVar.f37627t)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        e eVar2 = this.f38409b;
        m mVar = eVar2.f37597e;
        e.b bVar = mVar.f38411d;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && mVar.f38408a == 3) {
            l lVar = eVar2.f37599f;
            if (lVar.f38411d == bVar2 && lVar.f38408a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            mVar = eVar2.f37599f;
        }
        if (mVar.f38412e.f38382j) {
            float fT = eVar2.t();
            this.f38412e.d(i10 == 1 ? (int) ((mVar.f38412e.f38379g / fT) + 0.5f) : (int) ((fT * mVar.f38412e.f38379g) + 0.5f));
        }
    }

    @Override // p320y.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f38384l.add(fVar2);
        fVar.f38378f = i10;
        fVar2.f38383k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f38384l.add(fVar2);
        fVar.f38384l.add(this.f38412e);
        fVar.f38380h = i10;
        fVar.f38381i = gVar;
        fVar2.f38383k.add(fVar);
        gVar.f38383k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            e eVar = this.f38409b;
            int i12 = eVar.f37619p;
            int iMax = Math.max(eVar.f37617o, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            e eVar2 = this.f38409b;
            int i13 = eVar2.f37625s;
            int iMax2 = Math.max(eVar2.f37623r, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final f h(d dVar) {
        d dVar2 = dVar.f37547d;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f37545b;
        int i10 = a.f38418a[dVar2.f37546c.ordinal()];
        if (i10 == 1) {
            return eVar.f37597e.f38415h;
        }
        if (i10 == 2) {
            return eVar.f37597e.f38416i;
        }
        if (i10 == 3) {
            return eVar.f37599f.f38415h;
        }
        if (i10 == 4) {
            return eVar.f37599f.f38405k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f37599f.f38416i;
    }

    protected final f i(d dVar, int i10) {
        d dVar2 = dVar.f37547d;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f37545b;
        m mVar = i10 == 0 ? eVar.f37597e : eVar.f37599f;
        int i11 = a.f38418a[dVar2.f37546c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f38416i;
        }
        return mVar.f38415h;
    }

    public long j() {
        g gVar = this.f38412e;
        if (gVar.f38382j) {
            return gVar.f38379g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f38414g;
    }

    abstract boolean m();

    protected void n(d dVar, d dVar2, d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f38382j && fVarH2.f38382j) {
            int iC = fVarH.f38379g + dVar2.c();
            int iC2 = fVarH2.f38379g - dVar3.c();
            int i11 = iC2 - iC;
            if (!this.f38412e.f38382j && this.f38411d == e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f38412e;
            if (gVar.f38382j) {
                if (gVar.f38379g == i11) {
                    this.f38415h.d(iC);
                    this.f38416i.d(iC2);
                    return;
                }
                e eVar = this.f38409b;
                float fW = i10 == 0 ? eVar.w() : eVar.K();
                if (fVarH == fVarH2) {
                    iC = fVarH.f38379g;
                    iC2 = fVarH2.f38379g;
                    fW = 0.5f;
                }
                this.f38415h.d((int) (iC + 0.5f + (((iC2 - iC) - this.f38412e.f38379g) * fW)));
                this.f38416i.d(this.f38415h.f38379g + this.f38412e.f38379g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
