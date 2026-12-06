package p320y;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import p294w.d;
import p307x.e;
import p307x.f;
import p307x.h;
import p307x.i;
import p307x.k;
import p307x.l;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f38349a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f38350b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f38351c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f38352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f38353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f38354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f38356e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f38357f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f38358g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f38359h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f38360i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f38361j;
    }

    /* JADX INFO: renamed from: y.b$b, reason: collision with other inner class name */
    public interface InterfaceC0663b {
        void a();

        void b(e eVar, a aVar);
    }

    public b(f fVar) {
        this.f38351c = fVar;
    }

    private boolean a(InterfaceC0663b interfaceC0663b, e eVar, boolean z10) {
        this.f38350b.f38352a = eVar.y();
        this.f38350b.f38353b = eVar.M();
        this.f38350b.f38354c = eVar.P();
        this.f38350b.f38355d = eVar.v();
        a aVar = this.f38350b;
        aVar.f38360i = false;
        aVar.f38361j = z10;
        e.b bVar = aVar.f38352a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f38353b == bVar2;
        boolean z13 = z11 && eVar.f37579Q > 0.0f;
        boolean z14 = z12 && eVar.f37579Q > 0.0f;
        if (z13 && eVar.f37615n[0] == 4) {
            aVar.f38352a = e.b.FIXED;
        }
        if (z14 && eVar.f37615n[1] == 4) {
            aVar.f38353b = e.b.FIXED;
        }
        interfaceC0663b.b(eVar, aVar);
        eVar.E0(this.f38350b.f38356e);
        eVar.h0(this.f38350b.f38357f);
        eVar.g0(this.f38350b.f38359h);
        eVar.b0(this.f38350b.f38358g);
        a aVar2 = this.f38350b;
        aVar2.f38361j = false;
        return aVar2.f38360i;
    }

    private void b(f fVar) {
        int size = fVar.f37732w0.size();
        InterfaceC0663b interfaceC0663bU0 = fVar.U0();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) fVar.f37732w0.get(i10);
            if (!(eVar instanceof h) && (!eVar.f37597e.f38412e.f38382j || !eVar.f37599f.f38412e.f38382j)) {
                e.b bVarS = eVar.s(0);
                e.b bVarS2 = eVar.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar.f37611l == 1 || bVarS2 != bVar || eVar.f37613m == 1) {
                    a(interfaceC0663bU0, eVar, false);
                }
            }
        }
        interfaceC0663bU0.a();
    }

    private void c(f fVar, String str, int i10, int i11) {
        int iE = fVar.E();
        int iD = fVar.D();
        fVar.u0(0);
        fVar.t0(0);
        fVar.E0(i10);
        fVar.h0(i11);
        fVar.u0(iE);
        fVar.t0(iD);
        this.f38351c.K0();
    }

    public long d(f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        boolean zR0;
        int i20;
        long j10;
        boolean z10;
        boolean z11;
        int i21;
        InterfaceC0663b interfaceC0663b;
        boolean z12;
        int i22;
        boolean z13;
        boolean z14;
        boolean zT0;
        int i23;
        InterfaceC0663b interfaceC0663bU0 = fVar.U0();
        int size = fVar.f37732w0.size();
        int iP = fVar.P();
        int iV = fVar.v();
        boolean zB = k.b(i10, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        int i24 = (zB || k.b(i10, 64)) ? 1 : 0;
        if (i24 != 0) {
            int i25 = 0;
            while (true) {
                if (i25 < size) {
                    e eVar = (e) fVar.f37732w0.get(i25);
                    e.b bVarY = eVar.y();
                    e.b bVar = e.b.MATCH_CONSTRAINT;
                    i19 = 1;
                    boolean z15 = (bVarY == bVar) && (eVar.M() == bVar) && eVar.t() > 0.0f;
                    if ((eVar.V() && z15) || ((eVar.X() && z15) || (eVar instanceof l) || eVar.V() || eVar.X())) {
                        i24 = 0;
                    } else {
                        i25++;
                    }
                } else {
                    i19 = 1;
                }
            }
        } else {
            i19 = 1;
        }
        if (i24 != 0) {
            boolean z16 = d.f37129r;
        }
        int i26 = 2;
        if ((i24 & (((i13 == 1073741824 && i15 == 1073741824) || zB) ? i19 : 0)) != 0) {
            int iMin = Math.min(fVar.C(), i14);
            int iMin2 = Math.min(fVar.B(), i16);
            if (i13 == 1073741824 && fVar.P() != iMin) {
                fVar.E0(iMin);
                fVar.X0();
            }
            if (i15 == 1073741824 && fVar.v() != iMin2) {
                fVar.h0(iMin2);
                fVar.X0();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zR0 = fVar.R0(zB);
                i20 = 2;
            } else {
                boolean zS0 = fVar.S0(zB);
                if (i13 == 1073741824) {
                    zT0 = zS0 & fVar.T0(zB, 0);
                    i23 = i19;
                } else {
                    zT0 = zS0;
                    i23 = 0;
                }
                if (i15 == 1073741824) {
                    int i27 = i19;
                    boolean zT1 = fVar.T0(zB, i27) & zT0;
                    i20 = i23 + i27;
                    zR0 = zT1;
                } else {
                    i20 = i23;
                    zR0 = zT0;
                }
            }
            if (zR0) {
                fVar.I0(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zR0 = false;
            i20 = 0;
        }
        long j11 = 0;
        if (zR0 && i20 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int iV0 = fVar.V0();
        int size2 = this.f38349a.size();
        if (size > 0) {
            c(fVar, "First pass", iP, iV);
        }
        if (size2 > 0) {
            e.b bVarY2 = fVar.y();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z17 = bVarY2 == bVar2;
            boolean z18 = fVar.M() == bVar2;
            int iMax = Math.max(fVar.P(), this.f38351c.E());
            int iMax2 = Math.max(fVar.v(), this.f38351c.D());
            int i28 = 0;
            boolean zV0 = false;
            while (i28 < size2) {
                long j12 = j11;
                e eVar2 = (e) this.f38349a.get(i28);
                if (eVar2 instanceof l) {
                    int iP2 = eVar2.P();
                    int iV2 = eVar2.v();
                    boolean zA = zV0 | a(interfaceC0663bU0, eVar2, true);
                    z13 = z18;
                    int iP3 = eVar2.P();
                    int iV3 = eVar2.v();
                    if (iP3 != iP2) {
                        eVar2.E0(iP3);
                        if (z17 && eVar2.I() > iMax) {
                            iMax = Math.max(iMax, eVar2.I() + eVar2.m(x.d.b.RIGHT).c());
                        }
                        z14 = true;
                    } else {
                        z14 = zA;
                    }
                    if (iV3 != iV2) {
                        eVar2.h0(iV3);
                        if (z13 && eVar2.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.p() + eVar2.m(x.d.b.BOTTOM).c());
                        }
                        z14 = true;
                    }
                    zV0 = z14 | ((l) eVar2).V0();
                } else {
                    z13 = z18;
                }
                i28++;
                j11 = j12;
                z18 = z13;
                i26 = 2;
            }
            j10 = j11;
            boolean z19 = z18;
            int i29 = 0;
            for (int i30 = i26; i29 < i30; i30 = 2) {
                int i31 = 0;
                while (i31 < size2) {
                    e eVar3 = (e) this.f38349a.get(i31);
                    if (((eVar3 instanceof i) && !(eVar3 instanceof l)) || (eVar3 instanceof h) || eVar3.O() == 8 || ((eVar3.f37597e.f38412e.f38382j && eVar3.f37599f.f38412e.f38382j) || (eVar3 instanceof l))) {
                        i21 = i29;
                        interfaceC0663b = interfaceC0663bU0;
                    } else {
                        int iP4 = eVar3.P();
                        int iV4 = eVar3.v();
                        int iN = eVar3.n();
                        i21 = i29;
                        boolean zA2 = zV0 | a(interfaceC0663bU0, eVar3, true);
                        int iP5 = eVar3.P();
                        interfaceC0663b = interfaceC0663bU0;
                        int iV5 = eVar3.v();
                        if (iP5 != iP4) {
                            eVar3.E0(iP5);
                            if (z17 && eVar3.I() > iMax) {
                                iMax = Math.max(iMax, eVar3.I() + eVar3.m(x.d.b.RIGHT).c());
                            }
                            z12 = true;
                        } else {
                            z12 = zA2;
                        }
                        if (iV5 != iV4) {
                            eVar3.h0(iV5);
                            if (z19 && eVar3.p() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(x.d.b.BOTTOM).c());
                            }
                            z12 = true;
                        }
                        if (!eVar3.S() || iN == eVar3.n()) {
                            zV0 = z12;
                        } else {
                            i22 = 1;
                            zV0 = true;
                        }
                        i31 += i22;
                        interfaceC0663bU0 = interfaceC0663b;
                        i29 = i21;
                    }
                    i22 = 1;
                    i31 += i22;
                    interfaceC0663bU0 = interfaceC0663b;
                    i29 = i21;
                }
                int i32 = i29;
                InterfaceC0663b interfaceC0663b2 = interfaceC0663bU0;
                if (zV0) {
                    c(fVar, "intermediate pass", iP, iV);
                    zV0 = false;
                }
                i29 = i32 + 1;
                interfaceC0663bU0 = interfaceC0663b2;
            }
            if (zV0) {
                c(fVar, "2nd pass", iP, iV);
                if (fVar.P() < iMax) {
                    fVar.E0(iMax);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (fVar.v() < iMax2) {
                    fVar.h0(iMax2);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    c(fVar, "3rd pass", iP, iV);
                }
            }
        } else {
            j10 = 0;
        }
        fVar.g1(iV0);
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public void e(f fVar) {
        this.f38349a.clear();
        int size = fVar.f37732w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) fVar.f37732w0.get(i10);
            e.b bVarY = eVar.y();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (bVarY != bVar) {
                e.b bVarY2 = eVar.y();
                e.b bVar2 = e.b.MATCH_PARENT;
                if (bVarY2 == bVar2 || eVar.M() == bVar || eVar.M() == bVar2) {
                    this.f38349a.add(eVar);
                }
            } else {
                this.f38349a.add(eVar);
            }
        }
        fVar.X0();
    }
}
