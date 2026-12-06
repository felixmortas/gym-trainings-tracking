package p307x;

import p294w.d;
import p294w.i;

/* JADX INFO: loaded from: classes.dex */
public class a extends j {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f37520y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f37521z0 = true;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f37519A0 = 0;

    public boolean K0() {
        return this.f37521z0;
    }

    public int L0() {
        return this.f37520y0;
    }

    public int M0() {
        return this.f37519A0;
    }

    protected void N0() {
        for (int i10 = 0; i10 < this.f37717x0; i10++) {
            e eVar = this.f37716w0[i10];
            int i11 = this.f37520y0;
            if (i11 == 0 || i11 == 1) {
                eVar.o0(0, true);
            } else if (i11 == 2 || i11 == 3) {
                eVar.o0(1, true);
            }
        }
    }

    public void O0(boolean z10) {
        this.f37521z0 = z10;
    }

    public void P0(int i10) {
        this.f37520y0 = i10;
    }

    public void Q0(int i10) {
        this.f37519A0 = i10;
    }

    @Override // p307x.e
    public void f(d dVar) {
        d[] dVarArr;
        boolean z10;
        int i10;
        int i11;
        int i12;
        d[] dVarArr2 = this.f37572J;
        dVarArr2[0] = this.f37564B;
        dVarArr2[2] = this.f37565C;
        dVarArr2[1] = this.f37566D;
        dVarArr2[3] = this.f37567E;
        int i13 = 0;
        while (true) {
            dVarArr = this.f37572J;
            if (i13 >= dVarArr.length) {
                break;
            }
            d dVar2 = dVarArr[i13];
            dVar2.f37550g = dVar.q(dVar2);
            i13++;
        }
        int i14 = this.f37520y0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        d dVar3 = dVarArr[i14];
        int i15 = 0;
        while (true) {
            if (i15 >= this.f37717x0) {
                z10 = false;
                break;
            }
            e eVar = this.f37716w0[i15];
            if ((this.f37521z0 || eVar.g()) && ((((i11 = this.f37520y0) == 0 || i11 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f37564B.f37547d != null && eVar.f37566D.f37547d != null) || (((i12 = this.f37520y0) == 2 || i12 == 3) && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f37565C.f37547d != null && eVar.f37567E.f37547d != null))) {
                z10 = true;
                break;
            }
            i15++;
        }
        boolean z11 = this.f37564B.i() || this.f37566D.i();
        boolean z12 = this.f37565C.i() || this.f37567E.i();
        int i16 = !(!z10 && (((i10 = this.f37520y0) == 0 && z11) || ((i10 == 2 && z12) || ((i10 == 1 && z11) || (i10 == 3 && z12))))) ? 4 : 5;
        for (int i17 = 0; i17 < this.f37717x0; i17++) {
            e eVar2 = this.f37716w0[i17];
            if (this.f37521z0 || eVar2.g()) {
                i iVarQ = dVar.q(eVar2.f37572J[this.f37520y0]);
                d[] dVarArr3 = eVar2.f37572J;
                int i18 = this.f37520y0;
                d dVar4 = dVarArr3[i18];
                dVar4.f37550g = iVarQ;
                d dVar5 = dVar4.f37547d;
                int i19 = (dVar5 == null || dVar5.f37545b != this) ? 0 : dVar4.f37548e;
                if (i18 == 0 || i18 == 2) {
                    dVar.i(dVar3.f37550g, iVarQ, this.f37519A0 - i19, z10);
                } else {
                    dVar.g(dVar3.f37550g, iVarQ, this.f37519A0 + i19, z10);
                }
                dVar.e(dVar3.f37550g, iVarQ, this.f37519A0 + i19, i16);
            }
        }
        int i20 = this.f37520y0;
        if (i20 == 0) {
            dVar.e(this.f37566D.f37550g, this.f37564B.f37550g, 0, 8);
            dVar.e(this.f37564B.f37550g, this.f37576N.f37566D.f37550g, 0, 4);
            dVar.e(this.f37564B.f37550g, this.f37576N.f37564B.f37550g, 0, 0);
            return;
        }
        if (i20 == 1) {
            dVar.e(this.f37564B.f37550g, this.f37566D.f37550g, 0, 8);
            dVar.e(this.f37564B.f37550g, this.f37576N.f37564B.f37550g, 0, 4);
            dVar.e(this.f37564B.f37550g, this.f37576N.f37566D.f37550g, 0, 0);
        } else if (i20 == 2) {
            dVar.e(this.f37567E.f37550g, this.f37565C.f37550g, 0, 8);
            dVar.e(this.f37565C.f37550g, this.f37576N.f37567E.f37550g, 0, 4);
            dVar.e(this.f37565C.f37550g, this.f37576N.f37565C.f37550g, 0, 0);
        } else if (i20 == 3) {
            dVar.e(this.f37565C.f37550g, this.f37567E.f37550g, 0, 8);
            dVar.e(this.f37565C.f37550g, this.f37576N.f37565C.f37550g, 0, 4);
            dVar.e(this.f37565C.f37550g, this.f37576N.f37567E.f37550g, 0, 0);
        }
    }

    @Override // p307x.e
    public boolean g() {
        return true;
    }

    @Override // p307x.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i10 = 0; i10 < this.f37717x0; i10++) {
            e eVar = this.f37716w0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }
}
