package T0;

import S0.C0876h;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import S0.u;
import java.io.EOFException;
import java.util.Arrays;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0884p {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f7530r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f7533u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f7534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f7541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f7544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f7545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private O f7546m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private J f7547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7548o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f7528p = new u() { // from class: T0.a
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f7529q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f7531s = N.z0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f7532t = N.z0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f7530r = iArr;
        f7533u = iArr[8];
    }

    public b() {
        this(0);
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new b()};
    }

    private void e() {
        AbstractC2240a.i(this.f7546m);
        N.i(this.f7545l);
    }

    private static int g(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private J h(long j10, boolean z10) {
        return new C0876h(j10, this.f7541h, g(this.f7542i, 20000L), this.f7542i, z10);
    }

    private int k(int i10) throws C {
        if (m(i10)) {
            return this.f7536c ? f7530r[i10] : f7529q[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f7536c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw C.a(sb2.toString(), null);
    }

    private boolean l(int i10) {
        if (this.f7536c) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    private boolean m(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return n(i10) || l(i10);
    }

    private boolean n(int i10) {
        if (this.f7536c) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    private void o() {
        if (this.f7548o) {
            return;
        }
        this.f7548o = true;
        boolean z10 = this.f7536c;
        this.f7546m.d(new C2212t.b().o0(z10 ? "audio/amr-wb" : "audio/3gpp").f0(f7533u).N(1).p0(z10 ? 16000 : 8000).K());
    }

    private void p(long j10, int i10) {
        int i11;
        if (this.f7540g) {
            return;
        }
        int i12 = this.f7535b;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.f7542i) == -1 || i11 == this.f7538e)) {
            J.b bVar = new J.b(-9223372036854775807L);
            this.f7547n = bVar;
            this.f7545l.j(bVar);
            this.f7540g = true;
            return;
        }
        if (this.f7543j >= 20 || i10 == -1) {
            J jH = h(j10, (i12 & 2) != 0);
            this.f7547n = jH;
            this.f7545l.j(jH);
            this.f7540g = true;
        }
    }

    private static boolean q(InterfaceC0885q interfaceC0885q, byte[] bArr) {
        interfaceC0885q.e();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC0885q.n(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int r(InterfaceC0885q interfaceC0885q) throws C {
        interfaceC0885q.e();
        interfaceC0885q.n(this.f7534a, 0, 1);
        byte b10 = this.f7534a[0];
        if ((b10 & 131) <= 0) {
            return k((b10 >> 3) & 15);
        }
        throw C.a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean s(InterfaceC0885q interfaceC0885q) {
        byte[] bArr = f7531s;
        if (q(interfaceC0885q, bArr)) {
            this.f7536c = false;
            interfaceC0885q.j(bArr.length);
            return true;
        }
        byte[] bArr2 = f7532t;
        if (!q(interfaceC0885q, bArr2)) {
            return false;
        }
        this.f7536c = true;
        interfaceC0885q.j(bArr2.length);
        return true;
    }

    private int t(InterfaceC0885q interfaceC0885q) throws C {
        if (this.f7539f == 0) {
            try {
                int iR = r(interfaceC0885q);
                this.f7538e = iR;
                this.f7539f = iR;
                if (this.f7542i == -1) {
                    this.f7541h = interfaceC0885q.getPosition();
                    this.f7542i = this.f7538e;
                }
                if (this.f7542i == this.f7538e) {
                    this.f7543j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iF = this.f7546m.f(interfaceC0885q, this.f7539f, true);
        if (iF == -1) {
            return -1;
        }
        int i10 = this.f7539f - iF;
        this.f7539f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f7546m.a(this.f7544k + this.f7537d, 1, this.f7538e, 0, null);
        this.f7537d += 20000;
        return 0;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f7537d = 0L;
        this.f7538e = 0;
        this.f7539f = 0;
        if (j10 != 0) {
            J j12 = this.f7547n;
            if (j12 instanceof C0876h) {
                this.f7544k = ((C0876h) j12).b(j10);
                return;
            }
        }
        this.f7544k = 0L;
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f7545l = rVar;
        this.f7546m = rVar.b(0, 1);
        rVar.r();
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        e();
        if (interfaceC0885q.getPosition() == 0 && !s(interfaceC0885q)) {
            throw C.a("Could not find AMR header.", null);
        }
        o();
        int iT = t(interfaceC0885q);
        p(interfaceC0885q.getLength(), iT);
        return iT;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return s(interfaceC0885q);
    }

    public b(int i10) {
        this.f7535b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f7534a = new byte[1];
        this.f7542i = -1;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
