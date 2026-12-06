package p166m1;

import K6.f;
import S0.AbstractC0871c;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.K;
import S0.O;
import S0.P;
import S0.r;
import S0.u;
import com.google.common.collect.AbstractC1768x;
import io.sentry.SentryReplayEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p152l0.A;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p204p0.d;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC0884p, J {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final u f32117B = new u() { // from class: m1.l
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return m.n();
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p100h1.a f32118A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.a f32119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f32121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f32122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f32123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final B f32124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f32125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f32126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f32127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AbstractC1768x f32128j = AbstractC1768x.w();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f32130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f32131m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f32132n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private B f32133o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f32134p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f32136r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f32137s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f32138t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private r f32139u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a[] f32140v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long[][] f32141w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32142x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32143y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32144z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f32145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f32146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final O f32147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final P f32148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32149e;

        public a(s sVar, v vVar, O o10) {
            this.f32145a = sVar;
            this.f32146b = vVar;
            this.f32147c = o10;
            this.f32148d = "audio/true-hd".equals(sVar.f32169f.f31420n) ? new P() : null;
        }
    }

    public m(s.a aVar, int i10) {
        this.f32119a = aVar;
        this.f32120b = i10;
        this.f32129k = (i10 & 4) != 0 ? 3 : 0;
        this.f32126h = new p();
        this.f32127i = new ArrayList();
        this.f32124f = new B(16);
        this.f32125g = new ArrayDeque();
        this.f32121c = new B(d.f33534a);
        this.f32122d = new B(4);
        this.f32123e = new B();
        this.f32134p = -1;
        this.f32139u = r.f6770L;
        this.f32140v = new a[0];
    }

    private void A(p166m1.a.C0584a c0584a) {
        A a10;
        int i10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.f32144z == 1;
        S0.B b10 = new S0.B();
        m1.a.b bVarG = c0584a.g(1969517665);
        if (bVarG != null) {
            A aC = b.C(bVarG);
            b10.c(aC);
            a10 = aC;
        } else {
            a10 = null;
        }
        p166m1.a.C0584a c0584aF = c0584a.f(1835365473);
        A aP = c0584aF != null ? b.p(c0584aF) : null;
        A a11 = new A(b.r(((m1.a.b) AbstractC2240a.e(c0584a.g(1836476516))).f32016b));
        int i11 = 0;
        int i12 = 0;
        long j10 = -9223372036854775807L;
        int size = -1;
        for (List listB = b.B(c0584a, b10, -9223372036854775807L, null, (this.f32120b & 1) != 0, z10, new f() { // from class: m1.k
            @Override // K6.f
            public final Object apply(Object obj) {
                return m.m((s) obj);
            }
        }); i11 < listB.size(); listB = listB) {
            v vVar = (v) listB.get(i11);
            if (vVar.f32199b != 0) {
                s sVar = vVar.f32198a;
                long j11 = j10;
                long j12 = sVar.f32168e;
                if (j12 == -9223372036854775807L) {
                    j12 = vVar.f32205h;
                }
                long jMax = Math.max(j11, j12);
                int i13 = i12 + 1;
                a aVar = new a(sVar, vVar, this.f32139u.b(i12, sVar.f32165b));
                int i14 = "audio/true-hd".equals(sVar.f32169f.f31420n) ? vVar.f32202e * 16 : vVar.f32202e + 30;
                C2212t.b bVarA = sVar.f32169f.a();
                bVarA.f0(i14);
                if (sVar.f32165b == 2) {
                    if ((this.f32120b & 8) != 0) {
                        bVarA.m0(sVar.f32169f.f31412f | (size == -1 ? 1 : 2));
                    }
                    if (j12 > 0 && (i10 = vVar.f32199b) > 0) {
                        bVarA.X(i10 / (j12 / 1000000.0f));
                    }
                }
                j.k(sVar.f32165b, b10, bVarA);
                j.l(sVar.f32165b, aP, bVarA, this.f32127i.isEmpty() ? null : new A(this.f32127i), a10, a11);
                aVar.f32147c.d(bVarA.K());
                if (sVar.f32165b == 2 && size == -1) {
                    size = arrayList.size();
                }
                arrayList.add(aVar);
                i12 = i13;
                j10 = jMax;
            }
            i11++;
        }
        this.f32142x = size;
        this.f32143y = j10;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f32140v = aVarArr;
        this.f32141w = p(aVarArr);
        this.f32139u.r();
        this.f32139u.j(this);
    }

    private void B(long j10) {
        if (this.f32130l == 1836086884) {
            int i10 = this.f32132n;
            this.f32118A = new p100h1.a(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f32131m - ((long) i10));
        }
    }

    private boolean C(InterfaceC0885q interfaceC0885q) throws C {
        p166m1.a.C0584a c0584a;
        if (this.f32132n == 0) {
            if (!interfaceC0885q.f(this.f32124f.e(), 0, 8, true)) {
                y();
                return false;
            }
            this.f32132n = 8;
            this.f32124f.U(0);
            this.f32131m = this.f32124f.J();
            this.f32130l = this.f32124f.q();
        }
        long j10 = this.f32131m;
        if (j10 == 1) {
            interfaceC0885q.readFully(this.f32124f.e(), 8, 8);
            this.f32132n += 8;
            this.f32131m = this.f32124f.M();
        } else if (j10 == 0) {
            long length = interfaceC0885q.getLength();
            if (length == -1 && (c0584a = (p166m1.a.C0584a) this.f32125g.peek()) != null) {
                length = c0584a.f32013b;
            }
            if (length != -1) {
                this.f32131m = (length - interfaceC0885q.getPosition()) + ((long) this.f32132n);
            }
        }
        if (this.f32131m < this.f32132n) {
            throw C.d("Atom size less than header length (unsupported).");
        }
        if (G(this.f32130l)) {
            long position = interfaceC0885q.getPosition();
            long j11 = this.f32131m;
            int i10 = this.f32132n;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f32130l == 1835365473) {
                w(interfaceC0885q);
            }
            this.f32125g.push(new p166m1.a.C0584a(this.f32130l, j12));
            if (this.f32131m == this.f32132n) {
                x(j12);
            } else {
                q();
            }
        } else if (H(this.f32130l)) {
            AbstractC2240a.g(this.f32132n == 8);
            AbstractC2240a.g(this.f32131m <= 2147483647L);
            B b10 = new B((int) this.f32131m);
            System.arraycopy(this.f32124f.e(), 0, b10.e(), 0, 8);
            this.f32133o = b10;
            this.f32129k = 1;
        } else {
            B(interfaceC0885q.getPosition() - ((long) this.f32132n));
            this.f32133o = null;
            this.f32129k = 1;
        }
        return true;
    }

    private boolean D(InterfaceC0885q interfaceC0885q, I i10) {
        boolean z10;
        long j10 = this.f32131m - ((long) this.f32132n);
        long position = interfaceC0885q.getPosition() + j10;
        B b10 = this.f32133o;
        if (b10 == null) {
            if (!this.f32138t && this.f32130l == 1835295092) {
                this.f32144z = 1;
            }
            if (j10 < 262144) {
                interfaceC0885q.j((int) j10);
            } else {
                i10.f6601a = interfaceC0885q.getPosition() + j10;
                z10 = true;
            }
            x(position);
            return (z10 || this.f32129k == 2) ? false : true;
        }
        interfaceC0885q.readFully(b10.e(), this.f32132n, (int) j10);
        if (this.f32130l == 1718909296) {
            this.f32138t = true;
            this.f32144z = z(b10);
        } else if (!this.f32125g.isEmpty()) {
            ((p166m1.a.C0584a) this.f32125g.peek()).e(new m1.a.b(this.f32130l, b10));
        }
        z10 = false;
        x(position);
        if (z10) {
        }
    }

    private int E(InterfaceC0885q interfaceC0885q, I i10) throws C {
        int i11;
        long position = interfaceC0885q.getPosition();
        if (this.f32134p == -1) {
            int iU = u(position);
            this.f32134p = iU;
            if (iU == -1) {
                return -1;
            }
        }
        a aVar = this.f32140v[this.f32134p];
        O o10 = aVar.f32147c;
        int i12 = aVar.f32149e;
        v vVar = aVar.f32146b;
        long j10 = vVar.f32200c[i12];
        int i13 = vVar.f32201d[i12];
        P p10 = aVar.f32148d;
        long j11 = (j10 - position) + ((long) this.f32135q);
        if (j11 < 0 || j11 >= 262144) {
            i10.f6601a = j10;
            return 1;
        }
        if (aVar.f32145a.f32170g == 1) {
            j11 += 8;
            i13 -= 8;
        }
        interfaceC0885q.j((int) j11);
        s sVar = aVar.f32145a;
        if (sVar.f32173j == 0) {
            if ("audio/ac4".equals(sVar.f32169f.f31420n)) {
                if (this.f32136r == 0) {
                    AbstractC0871c.a(i13, this.f32123e);
                    o10.c(this.f32123e, 7);
                    this.f32136r += 7;
                }
                i13 += 7;
            } else if (p10 != null) {
                p10.d(interfaceC0885q);
            }
            while (true) {
                int i14 = this.f32136r;
                if (i14 >= i13) {
                    break;
                }
                int iF = o10.f(interfaceC0885q, i13 - i14, false);
                this.f32135q += iF;
                this.f32136r += iF;
                this.f32137s -= iF;
            }
        } else {
            byte[] bArrE = this.f32122d.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i15 = aVar.f32145a.f32173j;
            int i16 = 4 - i15;
            while (this.f32136r < i13) {
                int i17 = this.f32137s;
                if (i17 == 0) {
                    interfaceC0885q.readFully(bArrE, i16, i15);
                    this.f32135q += i15;
                    this.f32122d.U(0);
                    int iQ = this.f32122d.q();
                    if (iQ < 0) {
                        throw C.a("Invalid NAL length", null);
                    }
                    this.f32137s = iQ;
                    this.f32121c.U(0);
                    o10.c(this.f32121c, 4);
                    this.f32136r += 4;
                    i13 += i16;
                } else {
                    int iF2 = o10.f(interfaceC0885q, i17, false);
                    this.f32135q += iF2;
                    this.f32136r += iF2;
                    this.f32137s -= iF2;
                }
            }
        }
        int i18 = i13;
        v vVar2 = aVar.f32146b;
        long j12 = vVar2.f32203f[i12];
        int i19 = vVar2.f32204g[i12];
        if (p10 != null) {
            i11 = 0;
            p10.c(o10, j12, i19, i18, 0, null);
            if (i12 + 1 == aVar.f32146b.f32199b) {
                p10.a(o10, null);
            }
        } else {
            i11 = 0;
            o10.a(j12, i19, i18, 0, null);
        }
        aVar.f32149e++;
        this.f32134p = -1;
        this.f32135q = i11;
        this.f32136r = i11;
        this.f32137s = i11;
        return i11;
    }

    private int F(InterfaceC0885q interfaceC0885q, I i10) throws C {
        int iC = this.f32126h.c(interfaceC0885q, i10, this.f32127i);
        if (iC == 1 && i10.f6601a == 0) {
            q();
        }
        return iC;
    }

    private static boolean G(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    private static boolean H(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private void I(a aVar, long j10) {
        v vVar = aVar.f32146b;
        int iA = vVar.a(j10);
        if (iA == -1) {
            iA = vVar.b(j10);
        }
        aVar.f32149e = iA;
    }

    public static /* synthetic */ s m(s sVar) {
        return sVar;
    }

    public static /* synthetic */ InterfaceC0884p[] n() {
        return new InterfaceC0884p[]{new m(s.a.f33609a, 16)};
    }

    private static int o(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] p(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f32146b.f32199b];
            jArr2[i10] = aVarArr[i10].f32146b.f32203f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < aVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < aVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            v vVar = aVarArr[i12].f32146b;
            j10 += (long) vVar.f32201d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = vVar.f32203f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private void q() {
        this.f32129k = 0;
        this.f32132n = 0;
    }

    private static int t(v vVar, long j10) {
        int iA = vVar.a(j10);
        return iA == -1 ? vVar.b(j10) : iA;
    }

    private int u(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f32140v;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f32149e;
            v vVar = aVar.f32146b;
            if (i13 != vVar.f32199b) {
                long j14 = vVar.f32200c[i13];
                long j15 = ((long[][]) N.i(this.f32141w))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= 262144;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j12 = j15;
                    i11 = i12;
                    j13 = j16;
                }
                if (j15 < j11) {
                    z10 = z12;
                    j11 = j15;
                    i10 = i12;
                }
            }
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE) ? i11 : i10;
    }

    private static long v(v vVar, long j10, long j11) {
        int iT = t(vVar, j10);
        return iT == -1 ? j11 : Math.min(vVar.f32200c[iT], j11);
    }

    private void w(InterfaceC0885q interfaceC0885q) {
        this.f32123e.Q(8);
        interfaceC0885q.n(this.f32123e.e(), 0, 8);
        b.f(this.f32123e);
        interfaceC0885q.j(this.f32123e.f());
        interfaceC0885q.e();
    }

    private void x(long j10) {
        while (!this.f32125g.isEmpty() && ((p166m1.a.C0584a) this.f32125g.peek()).f32013b == j10) {
            p166m1.a.C0584a c0584a = (p166m1.a.C0584a) this.f32125g.pop();
            if (c0584a.f32012a == 1836019574) {
                A(c0584a);
                this.f32125g.clear();
                this.f32129k = 2;
            } else if (!this.f32125g.isEmpty()) {
                ((p166m1.a.C0584a) this.f32125g.peek()).d(c0584a);
            }
        }
        if (this.f32129k != 2) {
            q();
        }
    }

    private void y() {
        if (this.f32144z != 2 || (this.f32120b & 2) == 0) {
            return;
        }
        this.f32139u.b(0, 4).d(new C2212t.b().h0(this.f32118A == null ? null : new A(this.f32118A)).K());
        this.f32139u.r();
        this.f32139u.j(new J.b(-9223372036854775807L));
    }

    private static int z(B b10) {
        b10.U(8);
        int iO = o(b10.q());
        if (iO != 0) {
            return iO;
        }
        b10.V(4);
        while (b10.a() > 0) {
            int iO2 = o(b10.q());
            if (iO2 != 0) {
                return iO2;
            }
        }
        return 0;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f32125g.clear();
        this.f32132n = 0;
        this.f32134p = -1;
        this.f32135q = 0;
        this.f32136r = 0;
        this.f32137s = 0;
        if (j10 == 0) {
            if (this.f32129k != 3) {
                q();
                return;
            } else {
                this.f32126h.g();
                this.f32127i.clear();
                return;
            }
        }
        for (a aVar : this.f32140v) {
            I(aVar, j11);
            P p10 = aVar.f32148d;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        if ((this.f32120b & 16) == 0) {
            rVar = new p205p1.u(rVar, this.f32119a);
        }
        this.f32139u = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        while (true) {
            int i11 = this.f32129k;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return E(interfaceC0885q, i10);
                    }
                    if (i11 == 3) {
                        return F(interfaceC0885q, i10);
                    }
                    throw new IllegalStateException();
                }
                if (D(interfaceC0885q, i10)) {
                    return 1;
                }
            } else if (!C(interfaceC0885q)) {
                return -1;
            }
        }
    }

    @Override // S0.J
    public J.a e(long j10) {
        return r(j10, -1);
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        S0.N nD = r.d(interfaceC0885q, (this.f32120b & 2) != 0);
        this.f32128j = nD != null ? AbstractC1768x.x(nD) : AbstractC1768x.w();
        return nD == null;
    }

    @Override // S0.J
    public long l() {
        return this.f32143y;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    public J.a r(long j10, int i10) {
        long j11;
        long j12;
        long jV;
        long j13;
        int i11;
        a[] aVarArr;
        v vVar;
        int iB;
        a[] aVarArr2 = this.f32140v;
        if (aVarArr2.length == 0) {
            return new J.a(K.f6606c);
        }
        int i12 = i10 != -1 ? i10 : this.f32142x;
        if (i12 != -1) {
            v vVar2 = aVarArr2[i12].f32146b;
            int iT = t(vVar2, j10);
            if (iT == -1) {
                return new J.a(K.f6606c);
            }
            j12 = vVar2.f32203f[iT];
            j11 = vVar2.f32200c[iT];
            if (j12 < j10 && iT < vVar2.f32199b - 1 && (iB = vVar2.b(j10)) != -1 && iB != iT) {
                j13 = vVar2.f32203f[iB];
                jV = vVar2.f32200c[iB];
            }
            if (i10 == -1) {
                i11 = 0;
                while (true) {
                    aVarArr = this.f32140v;
                    if (i11 < aVarArr.length) {
                        break;
                    }
                    if (i11 != this.f32142x) {
                        vVar = aVarArr[i11].f32146b;
                        long jV2 = v(vVar, j12, j11);
                        if (j13 != -9223372036854775807L) {
                            jV = v(vVar, j13, jV);
                        }
                        j11 = jV2;
                    }
                    i11++;
                }
            }
            K k10 = new K(j12, j11);
            return j13 == -9223372036854775807L ? new J.a(k10) : new J.a(k10, new K(j13, jV));
        }
        j11 = Long.MAX_VALUE;
        j12 = j10;
        jV = -1;
        j13 = -9223372036854775807L;
        if (i10 == -1) {
            i11 = 0;
            while (true) {
                aVarArr = this.f32140v;
                if (i11 < aVarArr.length) {
                    break;
                    break;
                }
                if (i11 != this.f32142x) {
                    vVar = aVarArr[i11].f32146b;
                    long jV3 = v(vVar, j12, j11);
                    if (j13 != -9223372036854775807L) {
                        jV = v(vVar, j13, jV);
                    }
                    j11 = jV3;
                }
                i11++;
            }
        }
        K k11 = new K(j12, j11);
        if (j13 == -9223372036854775807L) {
        }
    }

    @Override // S0.InterfaceC0884p
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC1768x j() {
        return this.f32128j;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
