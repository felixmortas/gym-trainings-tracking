package J0;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p152l0.C2212t;

/* JADX INFO: renamed from: J0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0803u implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f4086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f4087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f4088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f4089d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference f4090e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.common.util.concurrent.p f4091f;

    /* JADX INFO: renamed from: J0.u$a */
    private final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4092a = 0;

        public a() {
        }

        @Override // J0.b0
        public boolean b() {
            return C0803u.this.f4089d.get();
        }

        @Override // J0.b0
        public void c() throws IOException {
            Throwable th = (Throwable) C0803u.this.f4090e.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // J0.b0
        public int j(p282v0.A a10, p269u0.f fVar, int i10) {
            int i11 = this.f4092a;
            if (i11 == 2) {
                fVar.f(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                a10.f36293b = C0803u.this.f4087b.b(0).a(0);
                this.f4092a = 1;
                return -5;
            }
            if (!C0803u.this.f4089d.get()) {
                return -3;
            }
            int length = C0803u.this.f4088c.length;
            fVar.f(1);
            fVar.f36091f = 0L;
            if ((i10 & 4) == 0) {
                fVar.r(length);
                fVar.f36089d.put(C0803u.this.f4088c, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f4092a = 2;
            }
            return -4;
        }

        @Override // J0.b0
        public int r(long j10) {
            return 0;
        }
    }

    public C0803u(Uri uri, String str, InterfaceC0802t interfaceC0802t) {
        this.f4086a = uri;
        this.f4087b = new l0(new p152l0.L(new C2212t.b().o0(str).K()));
        this.f4088c = uri.toString().getBytes(K6.d.f4284c);
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        return !this.f4089d.get();
    }

    @Override // J0.C, J0.c0
    public long d() {
        return this.f4089d.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return !this.f4089d.get();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f4089d.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // J0.C
    public long l() {
        return -9223372036854775807L;
    }

    public void m() {
        com.google.common.util.concurrent.p pVar = this.f4091f;
        if (pVar != null) {
            pVar.cancel(false);
        }
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            if (b0VarArr[i10] != null && (xVarArr[i10] == null || !zArr[i10])) {
                b0VarArr[i10] = null;
            }
            if (b0VarArr[i10] == null && xVarArr[i10] != null) {
                b0VarArr[i10] = new a();
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        aVar.m(this);
        new InterfaceC0802t.a(this.f4086a);
        throw null;
    }

    @Override // J0.C
    public l0 t() {
        return this.f4087b;
    }

    @Override // J0.C
    public void q() {
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
    }

    @Override // J0.C
    public long k(long j10) {
        return j10;
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        return j10;
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
    }
}
