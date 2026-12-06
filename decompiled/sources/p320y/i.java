package p320y;

import java.util.Iterator;
import p307x.a;
import p307x.e;

/* JADX INFO: loaded from: classes.dex */
class i extends m {
    public i(e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f38415h.f38383k.add(fVar);
        fVar.f38384l.add(this.f38415h);
    }

    @Override // p320y.m, p320y.d
    public void a(d dVar) {
        a aVar = (a) this.f38409b;
        int iL0 = aVar.L0();
        Iterator it = this.f38415h.f38384l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f38379g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iL0 == 0 || iL0 == 2) {
            this.f38415h.d(i11 + aVar.M0());
        } else {
            this.f38415h.d(i10 + aVar.M0());
        }
    }

    @Override // p320y.m
    void d() {
        e eVar = this.f38409b;
        if (eVar instanceof a) {
            this.f38415h.f38374b = true;
            a aVar = (a) eVar;
            int iL0 = aVar.L0();
            boolean zK0 = aVar.K0();
            int i10 = 0;
            if (iL0 == 0) {
                this.f38415h.f38377e = f.a.LEFT;
                while (i10 < aVar.f37717x0) {
                    e eVar2 = aVar.f37716w0[i10];
                    if (zK0 || eVar2.O() != 8) {
                        f fVar = eVar2.f37597e.f38415h;
                        fVar.f38383k.add(this.f38415h);
                        this.f38415h.f38384l.add(fVar);
                    }
                    i10++;
                }
                q(this.f38409b.f37597e.f38415h);
                q(this.f38409b.f37597e.f38416i);
                return;
            }
            if (iL0 == 1) {
                this.f38415h.f38377e = f.a.RIGHT;
                while (i10 < aVar.f37717x0) {
                    e eVar3 = aVar.f37716w0[i10];
                    if (zK0 || eVar3.O() != 8) {
                        f fVar2 = eVar3.f37597e.f38416i;
                        fVar2.f38383k.add(this.f38415h);
                        this.f38415h.f38384l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f38409b.f37597e.f38415h);
                q(this.f38409b.f37597e.f38416i);
                return;
            }
            if (iL0 == 2) {
                this.f38415h.f38377e = f.a.TOP;
                while (i10 < aVar.f37717x0) {
                    e eVar4 = aVar.f37716w0[i10];
                    if (zK0 || eVar4.O() != 8) {
                        f fVar3 = eVar4.f37599f.f38415h;
                        fVar3.f38383k.add(this.f38415h);
                        this.f38415h.f38384l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f38409b.f37599f.f38415h);
                q(this.f38409b.f37599f.f38416i);
                return;
            }
            if (iL0 != 3) {
                return;
            }
            this.f38415h.f38377e = f.a.BOTTOM;
            while (i10 < aVar.f37717x0) {
                e eVar5 = aVar.f37716w0[i10];
                if (zK0 || eVar5.O() != 8) {
                    f fVar4 = eVar5.f37599f.f38416i;
                    fVar4.f38383k.add(this.f38415h);
                    this.f38415h.f38384l.add(fVar4);
                }
                i10++;
            }
            q(this.f38409b.f37599f.f38415h);
            q(this.f38409b.f37599f.f38416i);
        }
    }

    @Override // p320y.m
    public void e() {
        e eVar = this.f38409b;
        if (eVar instanceof a) {
            int iL0 = ((a) eVar).L0();
            if (iL0 == 0 || iL0 == 1) {
                this.f38409b.F0(this.f38415h.f38379g);
            } else {
                this.f38409b.G0(this.f38415h.f38379g);
            }
        }
    }

    @Override // p320y.m
    void f() {
        this.f38410c = null;
        this.f38415h.c();
    }

    @Override // p320y.m
    boolean m() {
        return false;
    }
}
