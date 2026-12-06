package p322y1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import S0.u;
import android.util.SparseArray;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import io.sentry.SentryOptions;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0884p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f38440l = new u() { // from class: y1.B
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return C.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f38441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f38442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f38444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z f38449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f38450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38451k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2444m f38452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final H f38453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final A f38454c = new A(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f38455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f38456e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f38457f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f38458g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f38459h;

        public a(InterfaceC2444m interfaceC2444m, H h10) {
            this.f38452a = interfaceC2444m;
            this.f38453b = h10;
        }

        private void b() {
            this.f38454c.r(8);
            this.f38455d = this.f38454c.g();
            this.f38456e = this.f38454c.g();
            this.f38454c.r(6);
            this.f38458g = this.f38454c.h(8);
        }

        private void c() {
            this.f38459h = 0L;
            if (this.f38455d) {
                this.f38454c.r(4);
                long jH = ((long) this.f38454c.h(3)) << 30;
                this.f38454c.r(1);
                long jH2 = jH | ((long) (this.f38454c.h(15) << 15));
                this.f38454c.r(1);
                long jH3 = jH2 | ((long) this.f38454c.h(15));
                this.f38454c.r(1);
                if (!this.f38457f && this.f38456e) {
                    this.f38454c.r(4);
                    long jH4 = ((long) this.f38454c.h(3)) << 30;
                    this.f38454c.r(1);
                    long jH5 = jH4 | ((long) (this.f38454c.h(15) << 15));
                    this.f38454c.r(1);
                    long jH6 = jH5 | ((long) this.f38454c.h(15));
                    this.f38454c.r(1);
                    this.f38453b.b(jH6);
                    this.f38457f = true;
                }
                this.f38459h = this.f38453b.b(jH3);
            }
        }

        public void a(B b10) {
            b10.l(this.f38454c.f33082a, 0, 3);
            this.f38454c.p(0);
            b();
            b10.l(this.f38454c.f33082a, 0, this.f38458g);
            this.f38454c.p(0);
            c();
            this.f38452a.f(this.f38459h, 4);
            this.f38452a.b(b10);
            this.f38452a.d(false);
        }

        public void d() {
            this.f38457f = false;
            this.f38452a.c();
        }
    }

    public C() {
        this(new H(0L));
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new C()};
    }

    private void e(long j10) {
        if (this.f38451k) {
            return;
        }
        this.f38451k = true;
        if (this.f38444d.c() == -9223372036854775807L) {
            this.f38450j.j(new J.b(this.f38444d.c()));
            return;
        }
        z zVar = new z(this.f38444d.d(), this.f38444d.c(), j10);
        this.f38449i = zVar;
        this.f38450j.j(zVar.b());
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        boolean z10 = this.f38441a.f() == -9223372036854775807L;
        if (!z10) {
            long jD = this.f38441a.d();
            z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            this.f38441a.i(j11);
        }
        z zVar = this.f38449i;
        if (zVar != null) {
            zVar.h(j11);
        }
        for (int i10 = 0; i10 < this.f38442b.size(); i10++) {
            ((a) this.f38442b.valueAt(i10)).d();
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f38450j = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        InterfaceC2444m nVar;
        AbstractC2240a.i(this.f38450j);
        long length = interfaceC0885q.getLength();
        if (length != -1 && !this.f38444d.e()) {
            return this.f38444d.g(interfaceC0885q, i10);
        }
        e(length);
        z zVar = this.f38449i;
        if (zVar != null && zVar.d()) {
            return this.f38449i.c(interfaceC0885q, i10);
        }
        interfaceC0885q.e();
        long jG = length != -1 ? length - interfaceC0885q.g() : -1L;
        if ((jG != -1 && jG < 4) || !interfaceC0885q.c(this.f38443c.e(), 0, 4, true)) {
            return -1;
        }
        this.f38443c.U(0);
        int iQ = this.f38443c.q();
        if (iQ == 441) {
            return -1;
        }
        if (iQ == 442) {
            interfaceC0885q.n(this.f38443c.e(), 0, 10);
            this.f38443c.U(9);
            interfaceC0885q.j((this.f38443c.H() & 7) + 14);
            return 0;
        }
        if (iQ == 443) {
            interfaceC0885q.n(this.f38443c.e(), 0, 2);
            this.f38443c.U(0);
            interfaceC0885q.j(this.f38443c.N() + 6);
            return 0;
        }
        if (((iQ & (-256)) >> 8) != 1) {
            interfaceC0885q.j(1);
            return 0;
        }
        int i11 = iQ & SetSpanOperation.SPAN_MAX_PRIORITY;
        a aVar = (a) this.f38442b.get(i11);
        if (!this.f38445e) {
            if (aVar == null) {
                if (i11 == 189) {
                    nVar = new C2434c();
                    this.f38446f = true;
                    this.f38448h = interfaceC0885q.getPosition();
                } else if ((iQ & 224) == 192) {
                    nVar = new t();
                    this.f38446f = true;
                    this.f38448h = interfaceC0885q.getPosition();
                } else if ((iQ & 240) == 224) {
                    nVar = new n();
                    this.f38447g = true;
                    this.f38448h = interfaceC0885q.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.e(this.f38450j, new K.d(i11, 256));
                    aVar = new a(nVar, this.f38441a);
                    this.f38442b.put(i11, aVar);
                }
            }
            if (interfaceC0885q.getPosition() > ((this.f38446f && this.f38447g) ? this.f38448h + 8192 : SentryOptions.MAX_EVENT_SIZE_BYTES)) {
                this.f38445e = true;
                this.f38450j.r();
            }
        }
        interfaceC0885q.n(this.f38443c.e(), 0, 2);
        this.f38443c.U(0);
        int iN = this.f38443c.N() + 6;
        if (aVar == null) {
            interfaceC0885q.j(iN);
        } else {
            this.f38443c.Q(iN);
            interfaceC0885q.readFully(this.f38443c.e(), 0, iN);
            this.f38443c.U(6);
            aVar.a(this.f38443c);
            B b10 = this.f38443c;
            b10.T(b10.b());
        }
        return 0;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        byte[] bArr = new byte[14];
        interfaceC0885q.n(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC0885q.h(bArr[13] & 7);
        interfaceC0885q.n(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public C(H h10) {
        this.f38441a = h10;
        this.f38443c = new B(4096);
        this.f38442b = new SparseArray();
        this.f38444d = new A();
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
