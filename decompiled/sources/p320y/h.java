package p320y;

import p307x.e;

/* JADX INFO: loaded from: classes.dex */
class h extends m {
    public h(e eVar) {
        super(eVar);
        eVar.f37597e.f();
        eVar.f37599f.f();
        this.f38413f = ((p307x.h) eVar).K0();
    }

    private void q(f fVar) {
        this.f38415h.f38383k.add(fVar);
        fVar.f38384l.add(this.f38415h);
    }

    @Override // p320y.m, p320y.d
    public void a(d dVar) {
        f fVar = this.f38415h;
        if (fVar.f38375c && !fVar.f38382j) {
            this.f38415h.d((int) ((((f) fVar.f38384l.get(0)).f38379g * ((p307x.h) this.f38409b).N0()) + 0.5f));
        }
    }

    @Override // p320y.m
    void d() {
        p307x.h hVar = (p307x.h) this.f38409b;
        int iL0 = hVar.L0();
        int iM0 = hVar.M0();
        hVar.N0();
        if (hVar.K0() == 1) {
            if (iL0 != -1) {
                this.f38415h.f38384l.add(this.f38409b.f37576N.f37597e.f38415h);
                this.f38409b.f37576N.f37597e.f38415h.f38383k.add(this.f38415h);
                this.f38415h.f38378f = iL0;
            } else if (iM0 != -1) {
                this.f38415h.f38384l.add(this.f38409b.f37576N.f37597e.f38416i);
                this.f38409b.f37576N.f37597e.f38416i.f38383k.add(this.f38415h);
                this.f38415h.f38378f = -iM0;
            } else {
                f fVar = this.f38415h;
                fVar.f38374b = true;
                fVar.f38384l.add(this.f38409b.f37576N.f37597e.f38416i);
                this.f38409b.f37576N.f37597e.f38416i.f38383k.add(this.f38415h);
            }
            q(this.f38409b.f37597e.f38415h);
            q(this.f38409b.f37597e.f38416i);
            return;
        }
        if (iL0 != -1) {
            this.f38415h.f38384l.add(this.f38409b.f37576N.f37599f.f38415h);
            this.f38409b.f37576N.f37599f.f38415h.f38383k.add(this.f38415h);
            this.f38415h.f38378f = iL0;
        } else if (iM0 != -1) {
            this.f38415h.f38384l.add(this.f38409b.f37576N.f37599f.f38416i);
            this.f38409b.f37576N.f37599f.f38416i.f38383k.add(this.f38415h);
            this.f38415h.f38378f = -iM0;
        } else {
            f fVar2 = this.f38415h;
            fVar2.f38374b = true;
            fVar2.f38384l.add(this.f38409b.f37576N.f37599f.f38416i);
            this.f38409b.f37576N.f37599f.f38416i.f38383k.add(this.f38415h);
        }
        q(this.f38409b.f37599f.f38415h);
        q(this.f38409b.f37599f.f38416i);
    }

    @Override // p320y.m
    public void e() {
        if (((p307x.h) this.f38409b).K0() == 1) {
            this.f38409b.F0(this.f38415h.f38379g);
        } else {
            this.f38409b.G0(this.f38415h.f38379g);
        }
    }

    @Override // p320y.m
    void f() {
        this.f38415h.c();
    }

    @Override // p320y.m
    boolean m() {
        return false;
    }
}
