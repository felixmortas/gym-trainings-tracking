package J0;

import A0.InterfaceC0681m;
import p152l0.C2208o;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2247h;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements S0.O {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C2212t f3897A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C2212t f3898B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f3899C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f3901E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f3902F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f3903G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y f3904a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A0.u f3907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A0.t.a f3908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f3909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2212t f3910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0681m f3911h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3919p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3920q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3921r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3922s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3926w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3929z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3905b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3912i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f3913j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f3914k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f3917n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f3916m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f3915l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private S0.O.a[] f3918o = new S0.O.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f3906c = new h0(new InterfaceC2247h() { // from class: J0.Z
        @Override // p191o0.InterfaceC2247h
        public final void accept(Object obj) {
            ((a0.c) obj).f3934b.release();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3923t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3924u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f3925v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3928y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3927x = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f3900D = true;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public S0.O.a f3932c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f3933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final A0.u.b f3934b;

        private c(C2212t c2212t, A0.u.b bVar) {
            this.f3933a = c2212t;
            this.f3934b = bVar;
        }
    }

    public interface d {
        void c(C2212t c2212t);
    }

    protected a0(O0.b bVar, A0.u uVar, A0.t.a aVar) {
        this.f3907d = uVar;
        this.f3908e = aVar;
        this.f3904a = new Y(bVar);
    }

    private long C(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iE = E(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f3917n[iE]);
            if ((this.f3916m[iE] & 1) != 0) {
                return jMax;
            }
            iE--;
            if (iE == -1) {
                iE = this.f3912i - 1;
            }
        }
        return jMax;
    }

    private int E(int i10) {
        int i11 = this.f3921r + i10;
        int i12 = this.f3912i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean I() {
        return this.f3922s != this.f3919p;
    }

    private boolean M(int i10) {
        InterfaceC0681m interfaceC0681m = this.f3911h;
        if (interfaceC0681m == null || interfaceC0681m.getState() == 4) {
            return true;
        }
        return (this.f3916m[i10] & 1073741824) == 0 && this.f3911h.b();
    }

    private void O(C2212t c2212t, p282v0.A a10) {
        C2212t c2212t2 = this.f3910g;
        boolean z10 = c2212t2 == null;
        C2208o c2208o = c2212t2 == null ? null : c2212t2.f31424r;
        this.f3910g = c2212t;
        C2208o c2208o2 = c2212t.f31424r;
        A0.u uVar = this.f3907d;
        a10.f36293b = uVar != null ? c2212t.b(uVar.e(c2212t)) : c2212t;
        a10.f36292a = this.f3911h;
        if (this.f3907d == null) {
            return;
        }
        if (z10 || !p191o0.N.c(c2208o, c2208o2)) {
            InterfaceC0681m interfaceC0681m = this.f3911h;
            InterfaceC0681m interfaceC0681mC = this.f3907d.c(this.f3908e, c2212t);
            this.f3911h = interfaceC0681mC;
            a10.f36292a = interfaceC0681mC;
            if (interfaceC0681m != null) {
                interfaceC0681m.e(this.f3908e);
            }
        }
    }

    private synchronized int P(p282v0.A a10, p269u0.f fVar, boolean z10, boolean z11, b bVar) {
        try {
            fVar.f36090e = false;
            if (!I()) {
                if (!z11 && !this.f3926w) {
                    C2212t c2212t = this.f3898B;
                    if (c2212t == null || (!z10 && c2212t == this.f3910g)) {
                        return -3;
                    }
                    O((C2212t) AbstractC2240a.e(c2212t), a10);
                    return -5;
                }
                fVar.p(4);
                fVar.f36091f = Long.MIN_VALUE;
                return -4;
            }
            C2212t c2212t2 = ((c) this.f3906c.e(D())).f3933a;
            if (!z10 && c2212t2 == this.f3910g) {
                int iE = E(this.f3922s);
                if (!M(iE)) {
                    fVar.f36090e = true;
                    return -3;
                }
                fVar.p(this.f3916m[iE]);
                if (this.f3922s == this.f3919p - 1 && (z11 || this.f3926w)) {
                    fVar.f(536870912);
                }
                fVar.f36091f = this.f3917n[iE];
                bVar.f3930a = this.f3915l[iE];
                bVar.f3931b = this.f3914k[iE];
                bVar.f3932c = this.f3918o[iE];
                return -4;
            }
            O(c2212t2, a10);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void U() {
        InterfaceC0681m interfaceC0681m = this.f3911h;
        if (interfaceC0681m != null) {
            interfaceC0681m.e(this.f3908e);
            this.f3911h = null;
            this.f3910g = null;
        }
    }

    private synchronized void X() {
        this.f3922s = 0;
        this.f3904a.o();
    }

    private synchronized boolean c0(C2212t c2212t) {
        try {
            this.f3928y = false;
            if (p191o0.N.c(c2212t, this.f3898B)) {
                return false;
            }
            if (this.f3906c.g() || !((c) this.f3906c.f()).f3933a.equals(c2212t)) {
                this.f3898B = c2212t;
            } else {
                this.f3898B = ((c) this.f3906c.f()).f3933a;
            }
            boolean z10 = this.f3900D;
            C2212t c2212t2 = this.f3898B;
            this.f3900D = z10 & p152l0.B.a(c2212t2.f31420n, c2212t2.f31416j);
            this.f3901E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean h(long j10) {
        if (this.f3919p == 0) {
            return j10 > this.f3924u;
        }
        if (B() >= j10) {
            return false;
        }
        t(this.f3920q + j(j10));
        return true;
    }

    private synchronized void i(long j10, int i10, long j11, int i11, S0.O.a aVar) {
        try {
            int i12 = this.f3919p;
            if (i12 > 0) {
                int iE = E(i12 - 1);
                AbstractC2240a.a(this.f3914k[iE] + ((long) this.f3915l[iE]) <= j11);
            }
            this.f3926w = (536870912 & i10) != 0;
            this.f3925v = Math.max(this.f3925v, j10);
            int iE2 = E(this.f3919p);
            this.f3917n[iE2] = j10;
            this.f3914k[iE2] = j11;
            this.f3915l[iE2] = i11;
            this.f3916m[iE2] = i10;
            this.f3918o[iE2] = aVar;
            this.f3913j[iE2] = this.f3899C;
            if (this.f3906c.g() || !((c) this.f3906c.f()).f3933a.equals(this.f3898B)) {
                C2212t c2212t = (C2212t) AbstractC2240a.e(this.f3898B);
                A0.u uVar = this.f3907d;
                this.f3906c.a(H(), new c(c2212t, uVar != null ? uVar.b(this.f3908e, c2212t) : A0.u.b.f230a));
            }
            int i13 = this.f3919p + 1;
            this.f3919p = i13;
            int i14 = this.f3912i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                S0.O.a[] aVarArr = new S0.O.a[i15];
                int i16 = this.f3921r;
                int i17 = i14 - i16;
                System.arraycopy(this.f3914k, i16, jArr2, 0, i17);
                System.arraycopy(this.f3917n, this.f3921r, jArr3, 0, i17);
                System.arraycopy(this.f3916m, this.f3921r, iArr, 0, i17);
                System.arraycopy(this.f3915l, this.f3921r, iArr2, 0, i17);
                System.arraycopy(this.f3918o, this.f3921r, aVarArr, 0, i17);
                System.arraycopy(this.f3913j, this.f3921r, jArr, 0, i17);
                int i18 = this.f3921r;
                System.arraycopy(this.f3914k, 0, jArr2, i17, i18);
                System.arraycopy(this.f3917n, 0, jArr3, i17, i18);
                System.arraycopy(this.f3916m, 0, iArr, i17, i18);
                System.arraycopy(this.f3915l, 0, iArr2, i17, i18);
                System.arraycopy(this.f3918o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f3913j, 0, jArr, i17, i18);
                this.f3914k = jArr2;
                this.f3917n = jArr3;
                this.f3916m = iArr;
                this.f3915l = iArr2;
                this.f3918o = aVarArr;
                this.f3913j = jArr;
                this.f3921r = 0;
                this.f3912i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int j(long j10) {
        int i10 = this.f3919p;
        int iE = E(i10 - 1);
        while (i10 > this.f3922s && this.f3917n[iE] >= j10) {
            i10--;
            iE--;
            if (iE == -1) {
                iE = this.f3912i - 1;
            }
        }
        return i10;
    }

    public static a0 k(O0.b bVar, A0.u uVar, A0.t.a aVar) {
        return new a0(bVar, (A0.u) AbstractC2240a.e(uVar), (A0.t.a) AbstractC2240a.e(aVar));
    }

    public static a0 l(O0.b bVar) {
        return new a0(bVar, null, null);
    }

    private synchronized long m(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        try {
            try {
                int i10 = this.f3919p;
                if (i10 != 0) {
                    long[] jArr = this.f3917n;
                    int i11 = this.f3921r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f3922s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iW = w(i11, i10, j10, z10);
                        if (iW == -1) {
                            return -1L;
                        }
                        return p(iW);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private synchronized long n() {
        int i10 = this.f3919p;
        if (i10 == 0) {
            return -1L;
        }
        return p(i10);
    }

    private long p(int i10) {
        this.f3924u = Math.max(this.f3924u, C(i10));
        this.f3919p -= i10;
        int i11 = this.f3920q + i10;
        this.f3920q = i11;
        int i12 = this.f3921r + i10;
        this.f3921r = i12;
        int i13 = this.f3912i;
        if (i12 >= i13) {
            this.f3921r = i12 - i13;
        }
        int i14 = this.f3922s - i10;
        this.f3922s = i14;
        if (i14 < 0) {
            this.f3922s = 0;
        }
        this.f3906c.d(i11);
        if (this.f3919p != 0) {
            return this.f3914k[this.f3921r];
        }
        int i15 = this.f3921r;
        if (i15 == 0) {
            i15 = this.f3912i;
        }
        int i16 = i15 - 1;
        return this.f3914k[i16] + ((long) this.f3915l[i16]);
    }

    private long t(int i10) {
        int iH = H() - i10;
        boolean z10 = false;
        AbstractC2240a.a(iH >= 0 && iH <= this.f3919p - this.f3922s);
        int i11 = this.f3919p - iH;
        this.f3919p = i11;
        this.f3925v = Math.max(this.f3924u, C(i11));
        if (iH == 0 && this.f3926w) {
            z10 = true;
        }
        this.f3926w = z10;
        this.f3906c.c(i10);
        int i12 = this.f3919p;
        if (i12 == 0) {
            return 0L;
        }
        int iE = E(i12 - 1);
        return this.f3914k[iE] + ((long) this.f3915l[iE]);
    }

    private int v(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f3917n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f3912i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    private int w(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f3917n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f3916m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f3912i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public final synchronized long A() {
        return this.f3925v;
    }

    public final synchronized long B() {
        return Math.max(this.f3924u, C(this.f3922s));
    }

    public final int D() {
        return this.f3920q + this.f3922s;
    }

    public final synchronized int F(long j10, boolean z10) throws Throwable {
        Throwable th;
        try {
            try {
                int iE = E(this.f3922s);
                if (!I() || j10 < this.f3917n[iE]) {
                    return 0;
                }
                if (j10 <= this.f3925v || !z10) {
                    int iW = w(iE, this.f3919p - this.f3922s, j10, true);
                    if (iW == -1) {
                        return 0;
                    }
                    return iW;
                }
                try {
                    return this.f3919p - this.f3922s;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final synchronized C2212t G() {
        return this.f3928y ? null : this.f3898B;
    }

    public final int H() {
        return this.f3920q + this.f3919p;
    }

    protected final void J() {
        this.f3929z = true;
    }

    public final synchronized boolean K() {
        return this.f3926w;
    }

    public synchronized boolean L(boolean z10) {
        C2212t c2212t;
        boolean z11 = true;
        if (I()) {
            if (((c) this.f3906c.e(D())).f3933a != this.f3910g) {
                return true;
            }
            return M(E(this.f3922s));
        }
        if (!z10 && !this.f3926w && ((c2212t = this.f3898B) == null || c2212t == this.f3910g)) {
            z11 = false;
        }
        return z11;
    }

    public void N() throws InterfaceC0681m.a {
        InterfaceC0681m interfaceC0681m = this.f3911h;
        if (interfaceC0681m != null && interfaceC0681m.getState() == 1) {
            throw ((InterfaceC0681m.a) AbstractC2240a.e(this.f3911h.getError()));
        }
    }

    public final synchronized long Q() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return I() ? this.f3913j[E(this.f3922s)] : this.f3899C;
    }

    public void R() {
        r();
        U();
    }

    public int S(p282v0.A a10, p269u0.f fVar, int i10, boolean z10) {
        int iP = P(a10, fVar, (i10 & 2) != 0, z10, this.f3905b);
        if (iP == -4 && !fVar.k()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f3904a.f(fVar, this.f3905b);
                } else {
                    this.f3904a.m(fVar, this.f3905b);
                }
            }
            if (!z11) {
                this.f3922s++;
            }
        }
        return iP;
    }

    public void T() {
        W(true);
        U();
    }

    public final void V() {
        W(false);
    }

    public void W(boolean z10) {
        this.f3904a.n();
        this.f3919p = 0;
        this.f3920q = 0;
        this.f3921r = 0;
        this.f3922s = 0;
        this.f3927x = true;
        this.f3923t = Long.MIN_VALUE;
        this.f3924u = Long.MIN_VALUE;
        this.f3925v = Long.MIN_VALUE;
        this.f3926w = false;
        this.f3906c.b();
        if (z10) {
            this.f3897A = null;
            this.f3898B = null;
            this.f3928y = true;
            this.f3900D = true;
        }
    }

    public final synchronized boolean Y(int i10) {
        X();
        int i11 = this.f3920q;
        if (i10 >= i11 && i10 <= this.f3919p + i11) {
            this.f3923t = Long.MIN_VALUE;
            this.f3922s = i10 - i11;
            return true;
        }
        return false;
    }

    public final synchronized boolean Z(long j10, boolean z10) throws Throwable {
        a0 a0Var;
        long j11;
        int iW;
        try {
            try {
                X();
                int iE = E(this.f3922s);
                if (!I() || j10 < this.f3917n[iE] || (j10 > this.f3925v && !z10)) {
                    return false;
                }
                if (this.f3900D) {
                    a0Var = this;
                    j11 = j10;
                    iW = a0Var.v(iE, this.f3919p - this.f3922s, j11, z10);
                } else {
                    a0Var = this;
                    j11 = j10;
                    iW = a0Var.w(iE, a0Var.f3919p - a0Var.f3922s, j11, true);
                }
                if (iW == -1) {
                    return false;
                }
                a0Var.f3923t = j11;
                a0Var.f3922s += iW;
                return true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // S0.O
    public void a(long j10, int i10, int i11, int i12, S0.O.a aVar) {
        int i13;
        if (this.f3929z) {
            d((C2212t) AbstractC2240a.i(this.f3897A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f3927x) {
            if (!z10) {
                return;
            } else {
                this.f3927x = false;
            }
        }
        long j11 = this.f3902F + j10;
        if (!this.f3900D) {
            i13 = i10;
        } else {
            if (j11 < this.f3923t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f3901E) {
                    p191o0.q.h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f3898B);
                    this.f3901E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f3903G) {
            if (!z10 || !h(j11)) {
                return;
            } else {
                this.f3903G = false;
            }
        }
        i(j11, i13, (this.f3904a.e() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    public final void a0(long j10) {
        if (this.f3902F != j10) {
            this.f3902F = j10;
            J();
        }
    }

    @Override // S0.O
    public final int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) {
        return this.f3904a.p(interfaceC2204k, i10, z10);
    }

    public final void b0(long j10) {
        this.f3923t = j10;
    }

    @Override // S0.O
    public final void d(C2212t c2212t) {
        C2212t c2212tX = x(c2212t);
        this.f3929z = false;
        this.f3897A = c2212t;
        boolean zC0 = c0(c2212tX);
        d dVar = this.f3909f;
        if (dVar == null || !zC0) {
            return;
        }
        dVar.c(c2212tX);
    }

    public final void d0(d dVar) {
        this.f3909f = dVar;
    }

    @Override // S0.O
    public final void e(p191o0.B b10, int i10, int i11) {
        this.f3904a.q(b10, i10);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void e0(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f3922s + i10 <= this.f3919p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z10 = false;
        }
        AbstractC2240a.a(z10);
        this.f3922s += i10;
    }

    public final void f0(long j10) {
        this.f3899C = j10;
    }

    public final void g0() {
        this.f3903G = true;
    }

    public synchronized long o() {
        int i10 = this.f3922s;
        if (i10 == 0) {
            return -1L;
        }
        return p(i10);
    }

    public final void q(long j10, boolean z10, boolean z11) {
        this.f3904a.b(m(j10, z10, z11));
    }

    public final void r() {
        this.f3904a.b(n());
    }

    public final void s() {
        this.f3904a.b(o());
    }

    public final void u(int i10) {
        this.f3904a.c(t(i10));
    }

    protected C2212t x(C2212t c2212t) {
        return (this.f3902F == 0 || c2212t.f31425s == Long.MAX_VALUE) ? c2212t : c2212t.a().s0(c2212t.f31425s + this.f3902F).K();
    }

    public final int y() {
        return this.f3920q;
    }

    public final synchronized long z() {
        return this.f3919p == 0 ? Long.MIN_VALUE : this.f3917n[this.f3921r];
    }
}
