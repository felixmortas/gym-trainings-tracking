package p307x;

import java.util.ArrayList;
import p294w.d;

/* JADX INFO: loaded from: classes.dex */
public class g extends l {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private e[] f37689i1;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f37666L0 = -1;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f37667M0 = -1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f37668N0 = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f37669O0 = -1;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f37670P0 = -1;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f37671Q0 = -1;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private float f37672R0 = 0.5f;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private float f37673S0 = 0.5f;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private float f37674T0 = 0.5f;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private float f37675U0 = 0.5f;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private float f37676V0 = 0.5f;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private float f37677W0 = 0.5f;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f37678X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private int f37679Y0 = 0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private int f37680Z0 = 2;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f37681a1 = 2;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f37682b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f37683c1 = -1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f37684d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private ArrayList f37685e1 = new ArrayList();

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private e[] f37686f1 = null;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private e[] f37687g1 = null;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int[] f37688h1 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private int f37690j1 = 0;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f37691a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f37694d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f37695e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f37696f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f37697g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f37698h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f37699i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f37700j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f37701k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f37707q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f37692b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f37693c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f37702l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f37703m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f37704n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f37705o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f37706p = 0;

        public a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f37698h = 0;
            this.f37699i = 0;
            this.f37700j = 0;
            this.f37701k = 0;
            this.f37707q = 0;
            this.f37691a = i10;
            this.f37694d = dVar;
            this.f37695e = dVar2;
            this.f37696f = dVar3;
            this.f37697g = dVar4;
            this.f37698h = g.this.P0();
            this.f37699i = g.this.R0();
            this.f37700j = g.this.Q0();
            this.f37701k = g.this.O0();
            this.f37707q = i11;
        }

        private void h() {
            this.f37702l = 0;
            this.f37703m = 0;
            this.f37692b = null;
            this.f37693c = 0;
            int i10 = this.f37705o;
            for (int i11 = 0; i11 < i10 && this.f37704n + i11 < g.this.f37690j1; i11++) {
                e eVar = g.this.f37689i1[this.f37704n + i11];
                if (this.f37691a == 0) {
                    int iP = eVar.P();
                    int i12 = g.this.f37678X0;
                    if (eVar.O() == 8) {
                        i12 = 0;
                    }
                    this.f37702l += iP + i12;
                    int iA1 = g.this.A1(eVar, this.f37707q);
                    if (this.f37692b == null || this.f37693c < iA1) {
                        this.f37692b = eVar;
                        this.f37693c = iA1;
                        this.f37703m = iA1;
                    }
                } else {
                    int iB1 = g.this.B1(eVar, this.f37707q);
                    int iA2 = g.this.A1(eVar, this.f37707q);
                    int i13 = g.this.f37679Y0;
                    if (eVar.O() == 8) {
                        i13 = 0;
                    }
                    this.f37703m += iA2 + i13;
                    if (this.f37692b == null || this.f37693c < iB1) {
                        this.f37692b = eVar;
                        this.f37693c = iB1;
                        this.f37702l = iB1;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f37691a == 0) {
                int iB1 = g.this.B1(eVar, this.f37707q);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    this.f37706p++;
                    iB1 = 0;
                }
                this.f37702l += iB1 + (eVar.O() != 8 ? g.this.f37678X0 : 0);
                int iA1 = g.this.A1(eVar, this.f37707q);
                if (this.f37692b == null || this.f37693c < iA1) {
                    this.f37692b = eVar;
                    this.f37693c = iA1;
                    this.f37703m = iA1;
                }
            } else {
                int iB2 = g.this.B1(eVar, this.f37707q);
                int iA2 = g.this.A1(eVar, this.f37707q);
                if (eVar.M() == e.b.MATCH_CONSTRAINT) {
                    this.f37706p++;
                    iA2 = 0;
                }
                this.f37703m += iA2 + (eVar.O() != 8 ? g.this.f37679Y0 : 0);
                if (this.f37692b == null || this.f37693c < iB2) {
                    this.f37692b = eVar;
                    this.f37693c = iB2;
                    this.f37702l = iB2;
                }
            }
            this.f37705o++;
        }

        public void c() {
            this.f37693c = 0;
            this.f37692b = null;
            this.f37702l = 0;
            this.f37703m = 0;
            this.f37704n = 0;
            this.f37705o = 0;
            this.f37706p = 0;
        }

        public void d(boolean z10, int i10, boolean z11) {
            e eVar;
            int i11;
            char c10;
            int i12 = this.f37705o;
            for (int i13 = 0; i13 < i12 && this.f37704n + i13 < g.this.f37690j1; i13++) {
                e eVar2 = g.this.f37689i1[this.f37704n + i13];
                if (eVar2 != null) {
                    eVar2.Z();
                }
            }
            if (i12 == 0 || this.f37692b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f37704n + i17 >= g.this.f37690j1) {
                    break;
                }
                if (g.this.f37689i1[this.f37704n + i17].O() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            e eVar3 = null;
            if (this.f37691a != 0) {
                e eVar4 = this.f37692b;
                eVar4.j0(g.this.f37666L0);
                int i18 = this.f37698h;
                if (i10 > 0) {
                    i18 += g.this.f37678X0;
                }
                if (z10) {
                    eVar4.f37566D.a(this.f37696f, i18);
                    if (z11) {
                        eVar4.f37564B.a(this.f37694d, this.f37700j);
                    }
                    if (i10 > 0) {
                        this.f37696f.f37545b.f37564B.a(eVar4.f37566D, 0);
                    }
                } else {
                    eVar4.f37564B.a(this.f37694d, i18);
                    if (z11) {
                        eVar4.f37566D.a(this.f37696f, this.f37700j);
                    }
                    if (i10 > 0) {
                        this.f37694d.f37545b.f37566D.a(eVar4.f37564B, 0);
                    }
                }
                int i19 = 0;
                while (i19 < i12 && this.f37704n + i19 < g.this.f37690j1) {
                    e eVar5 = g.this.f37689i1[this.f37704n + i19];
                    if (i19 == 0) {
                        eVar5.j(eVar5.f37565C, this.f37695e, this.f37699i);
                        int i20 = g.this.f37667M0;
                        float f10 = g.this.f37673S0;
                        if (this.f37704n == 0 && g.this.f37669O0 != -1) {
                            i20 = g.this.f37669O0;
                            f10 = g.this.f37675U0;
                        } else if (z11 && g.this.f37671Q0 != -1) {
                            i20 = g.this.f37671Q0;
                            f10 = g.this.f37677W0;
                        }
                        eVar5.y0(i20);
                        eVar5.x0(f10);
                    }
                    if (i19 == i12 - 1) {
                        eVar5.j(eVar5.f37567E, this.f37697g, this.f37701k);
                    }
                    if (eVar3 != null) {
                        eVar5.f37565C.a(eVar3.f37567E, g.this.f37679Y0);
                        if (i19 == i14) {
                            eVar5.f37565C.n(this.f37699i);
                        }
                        eVar3.f37567E.a(eVar5.f37565C, 0);
                        if (i19 == i15 + 1) {
                            eVar3.f37567E.n(this.f37701k);
                        }
                    }
                    if (eVar5 != eVar4) {
                        if (z10) {
                            int i21 = g.this.f37680Z0;
                            if (i21 == 0) {
                                eVar5.f37566D.a(eVar4.f37566D, 0);
                            } else if (i21 == 1) {
                                eVar5.f37564B.a(eVar4.f37564B, 0);
                            } else if (i21 == 2) {
                                eVar5.f37564B.a(eVar4.f37564B, 0);
                                eVar5.f37566D.a(eVar4.f37566D, 0);
                            }
                        } else {
                            int i22 = g.this.f37680Z0;
                            if (i22 == 0) {
                                eVar5.f37564B.a(eVar4.f37564B, 0);
                            } else if (i22 == 1) {
                                eVar5.f37566D.a(eVar4.f37566D, 0);
                            } else if (i22 == 2) {
                                if (z12) {
                                    eVar5.f37564B.a(this.f37694d, this.f37698h);
                                    eVar5.f37566D.a(this.f37696f, this.f37700j);
                                } else {
                                    eVar5.f37564B.a(eVar4.f37564B, 0);
                                    eVar5.f37566D.a(eVar4.f37566D, 0);
                                }
                            }
                        }
                    }
                    i19++;
                    eVar3 = eVar5;
                }
                return;
            }
            e eVar6 = this.f37692b;
            eVar6.y0(g.this.f37667M0);
            int i23 = this.f37699i;
            if (i10 > 0) {
                i23 += g.this.f37679Y0;
            }
            eVar6.f37565C.a(this.f37695e, i23);
            if (z11) {
                eVar6.f37567E.a(this.f37697g, this.f37701k);
            }
            if (i10 > 0) {
                this.f37695e.f37545b.f37567E.a(eVar6.f37565C, 0);
            }
            if (g.this.f37681a1 != 3 || eVar6.S()) {
                eVar = eVar6;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i12) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.f37704n + i25 < g.this.f37690j1) {
                        eVar = g.this.f37689i1[this.f37704n + i25];
                        if (eVar.S()) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                eVar = eVar6;
                break;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.f37704n + i27 >= g.this.f37690j1) {
                    return;
                }
                e eVar7 = g.this.f37689i1[this.f37704n + i27];
                if (i26 == 0) {
                    i11 = 1;
                    eVar7.j(eVar7.f37564B, this.f37694d, this.f37698h);
                } else {
                    i11 = 1;
                }
                if (i27 == 0) {
                    int i28 = g.this.f37666L0;
                    float f11 = g.this.f37672R0;
                    if (this.f37704n == 0 && g.this.f37668N0 != -1) {
                        i28 = g.this.f37668N0;
                        f11 = g.this.f37674T0;
                    } else if (z11 && g.this.f37670P0 != -1) {
                        i28 = g.this.f37670P0;
                        f11 = g.this.f37676V0;
                    }
                    eVar7.j0(i28);
                    eVar7.i0(f11);
                }
                if (i26 == i12 - 1) {
                    eVar7.j(eVar7.f37566D, this.f37696f, this.f37700j);
                }
                if (eVar3 != null) {
                    eVar7.f37564B.a(eVar3.f37566D, g.this.f37678X0);
                    if (i26 == i14) {
                        eVar7.f37564B.n(this.f37698h);
                    }
                    eVar3.f37566D.a(eVar7.f37564B, 0);
                    if (i26 == i15 + 1) {
                        eVar3.f37566D.n(this.f37700j);
                    }
                }
                if (eVar7 != eVar6) {
                    c10 = 3;
                    if (g.this.f37681a1 == 3 && eVar.S() && eVar7 != eVar && eVar7.S()) {
                        eVar7.f37568F.a(eVar.f37568F, 0);
                    } else {
                        int i29 = g.this.f37681a1;
                        if (i29 == 0) {
                            eVar7.f37565C.a(eVar6.f37565C, 0);
                        } else if (i29 == i11) {
                            eVar7.f37567E.a(eVar6.f37567E, 0);
                        } else if (z12) {
                            eVar7.f37565C.a(this.f37695e, this.f37699i);
                            eVar7.f37567E.a(this.f37697g, this.f37701k);
                        } else {
                            eVar7.f37565C.a(eVar6.f37565C, 0);
                            eVar7.f37567E.a(eVar6.f37567E, 0);
                        }
                    }
                } else {
                    c10 = 3;
                }
                i26++;
                eVar3 = eVar7;
            }
        }

        public int e() {
            return this.f37691a == 1 ? this.f37703m - g.this.f37679Y0 : this.f37703m;
        }

        public int f() {
            return this.f37691a == 0 ? this.f37702l - g.this.f37678X0 : this.f37702l;
        }

        public void g(int i10) {
            int i11 = this.f37706p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f37705o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f37704n + i14 < g.this.f37690j1; i14++) {
                e eVar = g.this.f37689i1[this.f37704n + i14];
                if (this.f37691a == 0) {
                    if (eVar != null && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f37611l == 0) {
                        g.this.T0(eVar, e.b.FIXED, i13, eVar.M(), eVar.v());
                    }
                } else if (eVar != null && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f37613m == 0) {
                    int i15 = i13;
                    g.this.T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i15);
                    i13 = i15;
                }
            }
            h();
        }

        public void i(int i10) {
            this.f37704n = i10;
        }

        public void j(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f37691a = i10;
            this.f37694d = dVar;
            this.f37695e = dVar2;
            this.f37696f = dVar3;
            this.f37697g = dVar4;
            this.f37698h = i11;
            this.f37699i = i12;
            this.f37700j = i13;
            this.f37701k = i14;
            this.f37707q = i15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A1(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.M() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f37613m;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f37627t * i10);
                if (i12 != eVar.v()) {
                    T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i12);
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.v();
            }
            if (i11 == 3) {
                return (int) ((eVar2.P() * eVar2.f37579Q) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B1(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.y() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f37611l;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f37621q * i10);
                if (i12 != eVar.P()) {
                    T0(eVar, e.b.FIXED, i12, eVar.M(), eVar.v());
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.P();
            }
            if (i11 == 3) {
                return (int) ((eVar2.v() * eVar2.f37579Q) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.P();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void C1(p307x.e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p307x.g.C1(x.e[], int, int, int, int[]):void");
    }

    private void D1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        g gVar;
        int i14;
        d dVar;
        int i15;
        g gVar2 = this;
        if (i10 == 0) {
            return;
        }
        gVar2.f37685e1.clear();
        int i16 = i12;
        a aVar = gVar2.new a(i11, gVar2.f37564B, gVar2.f37565C, gVar2.f37566D, gVar2.f37567E, i16);
        gVar2.f37685e1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                e eVar = eVarArr[i18];
                int iB1 = gVar2.B1(eVar, i16);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (gVar2.f37678X0 + i17) + iB1 > i16) && aVar.f37692b != null;
                if (!z10 && i18 > 0 && (i15 = gVar2.f37683c1) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = gVar2.new a(i11, gVar2.f37564B, gVar2.f37565C, gVar2.f37566D, gVar2.f37567E, i16);
                    aVar.i(i18);
                    gVar2.f37685e1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += gVar2.f37678X0 + iB1;
                    }
                    aVar.b(eVar);
                    i18++;
                    i13 = i19;
                }
                i17 = iB1;
                aVar.b(eVar);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                e eVar2 = eVarArr[i21];
                int iA1 = gVar2.A1(eVar2, i16);
                if (eVar2.M() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (gVar2.f37679Y0 + i20) + iA1 > i16) && aVar.f37692b != null;
                if (!z11 && i21 > 0 && (i14 = gVar2.f37683c1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = gVar2.new a(i11, gVar2.f37564B, gVar2.f37565C, gVar2.f37566D, gVar2.f37567E, i16);
                    gVar = gVar2;
                    aVar.i(i21);
                    gVar.f37685e1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i21 > 0) {
                        i20 += gVar.f37679Y0 + iA1;
                    }
                    aVar.b(eVar2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    gVar2 = gVar;
                }
                i20 = iA1;
                aVar.b(eVar2);
                i21++;
                i16 = i12;
                i13 = i22;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f37685e1.size();
        d dVar2 = gVar3.f37564B;
        d dVar3 = gVar3.f37565C;
        d dVar4 = gVar3.f37566D;
        d dVar5 = gVar3.f37567E;
        int iP0 = gVar3.P0();
        int iR0 = gVar3.R0();
        int iQ0 = gVar3.Q0();
        int iO0 = gVar3.O0();
        e.b bVarY = gVar3.y();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z12 = bVarY == bVar || gVar3.M() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = (a) gVar3.f37685e1.get(i23);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar2;
        int iO1 = iO0;
        int i24 = 0;
        int iQ1 = iQ0;
        int i25 = iR0;
        int i26 = iP0;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = (a) gVar3.f37685e1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    dVar7 = ((a) gVar3.f37685e1.get(i28 + 1)).f37692b.f37565C;
                    iO1 = 0;
                } else {
                    dVar7 = gVar3.f37567E;
                    iO1 = gVar3.O0();
                }
                d dVar10 = aVar3.f37692b.f37567E;
                int i29 = i27;
                aVar3.j(i11, dVar6, dVar9, dVar8, dVar7, i26, i25, iQ1, iO1, i12);
                int iMax = Math.max(i24, aVar3.f());
                int iE = aVar3.e() + i29;
                if (i28 > 0) {
                    iE += gVar3.f37679Y0;
                }
                i27 = iE;
                i24 = iMax;
                dVar9 = dVar10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    dVar = ((a) gVar3.f37685e1.get(i28 + 1)).f37692b.f37564B;
                    iQ1 = 0;
                } else {
                    dVar = gVar3.f37566D;
                    iQ1 = gVar3.Q0();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f37692b.f37566D;
                aVar3.j(i11, dVar6, dVar9, dVar8, dVar7, i26, i25, iQ1, iO1, i12);
                int iF = aVar3.f() + i30;
                int iMax2 = Math.max(i31, aVar3.e());
                if (i28 > 0) {
                    iF += gVar3.f37678X0;
                }
                int i32 = iF;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                dVar6 = dVar11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    private void E1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f37685e1.size() == 0) {
            aVar = new a(i11, this.f37564B, this.f37565C, this.f37566D, this.f37567E, i12);
            this.f37685e1.add(aVar);
        } else {
            a aVar2 = (a) this.f37685e1.get(0);
            aVar2.c();
            aVar2.j(i11, this.f37564B, this.f37565C, this.f37566D, this.f37567E, P0(), R0(), Q0(), O0(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(eVarArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    private void z1(boolean z10) {
        e eVar;
        if (this.f37688h1 == null || this.f37687g1 == null || this.f37686f1 == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f37690j1; i10++) {
            this.f37689i1[i10].Z();
        }
        int[] iArr = this.f37688h1;
        int i11 = iArr[0];
        int i12 = iArr[1];
        e eVar2 = null;
        for (int i13 = 0; i13 < i11; i13++) {
            e eVar3 = this.f37687g1[z10 ? (i11 - i13) - 1 : i13];
            if (eVar3 != null && eVar3.O() != 8) {
                if (i13 == 0) {
                    eVar3.j(eVar3.f37564B, this.f37564B, P0());
                    eVar3.j0(this.f37666L0);
                    eVar3.i0(this.f37672R0);
                }
                if (i13 == i11 - 1) {
                    eVar3.j(eVar3.f37566D, this.f37566D, Q0());
                }
                if (i13 > 0) {
                    eVar3.j(eVar3.f37564B, eVar2.f37566D, this.f37678X0);
                    eVar2.j(eVar2.f37566D, eVar3.f37564B, 0);
                }
                eVar2 = eVar3;
            }
        }
        for (int i14 = 0; i14 < i12; i14++) {
            e eVar4 = this.f37686f1[i14];
            if (eVar4 != null && eVar4.O() != 8) {
                if (i14 == 0) {
                    eVar4.j(eVar4.f37565C, this.f37565C, R0());
                    eVar4.y0(this.f37667M0);
                    eVar4.x0(this.f37673S0);
                }
                if (i14 == i12 - 1) {
                    eVar4.j(eVar4.f37567E, this.f37567E, O0());
                }
                if (i14 > 0) {
                    eVar4.j(eVar4.f37565C, eVar2.f37567E, this.f37679Y0);
                    eVar2.j(eVar2.f37567E, eVar4.f37565C, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = (i16 * i11) + i15;
                if (this.f37684d1 == 1) {
                    i17 = (i15 * i12) + i16;
                }
                e[] eVarArr = this.f37689i1;
                if (i17 < eVarArr.length && (eVar = eVarArr[i17]) != null && eVar.O() != 8) {
                    e eVar5 = this.f37687g1[i15];
                    e eVar6 = this.f37686f1[i16];
                    if (eVar != eVar5) {
                        eVar.j(eVar.f37564B, eVar5.f37564B, 0);
                        eVar.j(eVar.f37566D, eVar5.f37566D, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.j(eVar.f37565C, eVar6.f37565C, 0);
                        eVar.j(eVar.f37567E, eVar6.f37567E, 0);
                    }
                }
            }
        }
    }

    public void F1(float f10) {
        this.f37674T0 = f10;
    }

    public void G1(int i10) {
        this.f37668N0 = i10;
    }

    public void H1(float f10) {
        this.f37675U0 = f10;
    }

    public void I1(int i10) {
        this.f37669O0 = i10;
    }

    public void J1(int i10) {
        this.f37680Z0 = i10;
    }

    public void K1(float f10) {
        this.f37672R0 = f10;
    }

    public void L1(int i10) {
        this.f37678X0 = i10;
    }

    public void M1(int i10) {
        this.f37666L0 = i10;
    }

    public void N1(float f10) {
        this.f37676V0 = f10;
    }

    public void O1(int i10) {
        this.f37670P0 = i10;
    }

    public void P1(float f10) {
        this.f37677W0 = f10;
    }

    public void Q1(int i10) {
        this.f37671Q0 = i10;
    }

    public void R1(int i10) {
        this.f37683c1 = i10;
    }

    @Override // p307x.l
    public void S0(int i10, int i11, int i12, int i13) {
        int i14;
        e[] eVarArr;
        if (this.f37717x0 > 0 && !U0()) {
            X0(0, 0);
            W0(false);
            return;
        }
        int iP0 = P0();
        int iQ0 = Q0();
        int iR0 = R0();
        int iO0 = O0();
        int[] iArr = new int[2];
        int i15 = (i11 - iP0) - iQ0;
        int i16 = this.f37684d1;
        if (i16 == 1) {
            i15 = (i13 - iR0) - iO0;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.f37666L0 == -1) {
                this.f37666L0 = 0;
            }
            if (this.f37667M0 == -1) {
                this.f37667M0 = 0;
            }
        } else {
            if (this.f37666L0 == -1) {
                this.f37666L0 = 0;
            }
            if (this.f37667M0 == -1) {
                this.f37667M0 = 0;
            }
        }
        e[] eVarArr2 = this.f37716w0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.f37717x0;
            if (i18 >= i14) {
                break;
            }
            if (this.f37716w0[i18].O() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            e[] eVarArr3 = new e[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.f37717x0) {
                e eVar = this.f37716w0[i20];
                e[] eVarArr4 = eVarArr3;
                if (eVar.O() != 8) {
                    eVarArr4[i14] = eVar;
                    i14++;
                }
                i20++;
                eVarArr3 = eVarArr4;
            }
            eVarArr = eVarArr3;
        } else {
            eVarArr = eVarArr2;
        }
        int i21 = i14;
        this.f37689i1 = eVarArr;
        this.f37690j1 = i21;
        int i22 = this.f37682b1;
        if (i22 == 0) {
            E1(eVarArr, i21, this.f37684d1, i17, iArr);
        } else if (i22 == 1) {
            D1(eVarArr, i21, this.f37684d1, i17, iArr);
        } else if (i22 == 2) {
            C1(eVarArr, i21, this.f37684d1, i17, iArr);
        }
        int iMin = iArr[0] + iP0 + iQ0;
        int iMin2 = iArr[1] + iR0 + iO0;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        X0(iMin, iMin2);
        E0(iMin);
        h0(iMin2);
        W0(this.f37717x0 > 0);
    }

    public void S1(int i10) {
        this.f37684d1 = i10;
    }

    public void T1(int i10) {
        this.f37681a1 = i10;
    }

    public void U1(float f10) {
        this.f37673S0 = f10;
    }

    public void V1(int i10) {
        this.f37679Y0 = i10;
    }

    public void W1(int i10) {
        this.f37667M0 = i10;
    }

    public void X1(int i10) {
        this.f37682b1 = i10;
    }

    @Override // p307x.e
    public void f(d dVar) {
        super.f(dVar);
        boolean zA1 = G() != null ? ((f) G()).a1() : false;
        int i10 = this.f37682b1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f37685e1.size();
                int i11 = 0;
                while (i11 < size) {
                    ((a) this.f37685e1.get(i11)).d(zA1, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                z1(zA1);
            }
        } else if (this.f37685e1.size() > 0) {
            ((a) this.f37685e1.get(0)).d(zA1, 0, true);
        }
        W0(false);
    }
}
