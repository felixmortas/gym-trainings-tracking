package p322y1;

import S0.C0876h;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import S0.u;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.io.EOFException;
import p152l0.C;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: renamed from: y1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2439h implements InterfaceC0884p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f38560m = new u() { // from class: y1.g
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return C2439h.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2440i f38562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f38564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A f38565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f38566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f38572l;

    public C2439h() {
        this(0);
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new C2439h()};
    }

    private void e(InterfaceC0885q interfaceC0885q) throws C {
        if (this.f38570j) {
            return;
        }
        this.f38569i = -1;
        interfaceC0885q.e();
        long j10 = 0;
        if (interfaceC0885q.getPosition() == 0) {
            l(interfaceC0885q);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC0885q.c(this.f38564d.e(), 0, 2, true)) {
                    this.f38564d.U(0);
                    if (!C2440i.m(this.f38564d.N())) {
                        break;
                    }
                    if (interfaceC0885q.c(this.f38564d.e(), 0, 4, true)) {
                        this.f38565e.p(14);
                        int iH = this.f38565e.h(13);
                        if (iH <= 6) {
                            this.f38570j = true;
                            throw C.a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iH;
                        i11++;
                        if (i11 != 1000 && interfaceC0885q.k(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC0885q.e();
        if (i10 > 0) {
            this.f38569i = (int) (j10 / ((long) i10));
        } else {
            this.f38569i = -1;
        }
        this.f38570j = true;
    }

    private static int g(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private J h(long j10, boolean z10) {
        return new C0876h(j10, this.f38568h, g(this.f38569i, this.f38562b.k()), this.f38569i, z10);
    }

    private void k(long j10, boolean z10) {
        if (this.f38572l) {
            return;
        }
        boolean z11 = (this.f38561a & 1) != 0 && this.f38569i > 0;
        if (z11 && this.f38562b.k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f38562b.k() == -9223372036854775807L) {
            this.f38566f.j(new J.b(-9223372036854775807L));
        } else {
            this.f38566f.j(h(j10, (this.f38561a & 2) != 0));
        }
        this.f38572l = true;
    }

    private int l(InterfaceC0885q interfaceC0885q) {
        int i10 = 0;
        while (true) {
            interfaceC0885q.n(this.f38564d.e(), 0, 10);
            this.f38564d.U(0);
            if (this.f38564d.K() != 4801587) {
                break;
            }
            this.f38564d.V(3);
            int iG = this.f38564d.G();
            i10 += iG + 10;
            interfaceC0885q.h(iG);
        }
        interfaceC0885q.e();
        interfaceC0885q.h(i10);
        if (this.f38568h == -1) {
            this.f38568h = i10;
        }
        return i10;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f38571k = false;
        this.f38562b.c();
        this.f38567g = j11;
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f38566f = rVar;
        this.f38562b.e(rVar, new K.d(0, 1));
        rVar.r();
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        AbstractC2240a.i(this.f38566f);
        long length = interfaceC0885q.getLength();
        int i11 = this.f38561a;
        if ((i11 & 2) != 0 || ((i11 & 1) != 0 && length != -1)) {
            e(interfaceC0885q);
        }
        int i12 = interfaceC0885q.read(this.f38563c.e(), 0, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        boolean z10 = i12 == -1;
        k(length, z10);
        if (z10) {
            return -1;
        }
        this.f38563c.U(0);
        this.f38563c.T(i12);
        if (!this.f38571k) {
            this.f38562b.f(this.f38567g, 4);
            this.f38571k = true;
        }
        this.f38562b.b(this.f38563c);
        return 0;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        int iL = l(interfaceC0885q);
        int i10 = iL;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC0885q.n(this.f38564d.e(), 0, 2);
            this.f38564d.U(0);
            if (C2440i.m(this.f38564d.N())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC0885q.n(this.f38564d.e(), 0, 4);
                this.f38565e.p(14);
                int iH = this.f38565e.h(13);
                if (iH <= 6) {
                    i10++;
                    interfaceC0885q.e();
                    interfaceC0885q.h(i10);
                } else {
                    interfaceC0885q.h(iH - 6);
                    i12 += iH;
                }
            } else {
                i10++;
                interfaceC0885q.e();
                interfaceC0885q.h(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iL < 8192);
        return false;
    }

    public C2439h(int i10) {
        this.f38561a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f38562b = new C2440i(true);
        this.f38563c = new B(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        this.f38569i = -1;
        this.f38568h = -1L;
        B b10 = new B(10);
        this.f38564d = b10;
        this.f38565e = new A(b10.e());
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
