package androidx.media3.exoplayer.hls;

import L0.m;
import S0.C0877i;
import S0.InterfaceC0885q;
import android.net.Uri;
import com.google.common.collect.AbstractC1768x;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p152l0.A;
import p152l0.C2208o;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p191o0.J;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
final class e extends m {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final AtomicInteger f14795N = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f14796A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f14797B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final x1 f14798C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f14799D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private B0.f f14800E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private l f14801F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f14802G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f14803H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile boolean f14804I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f14805J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC1768x f14806K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f14807L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f14808M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f14810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f14811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f14812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f14813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p230r0.g f14814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p230r0.k f14815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B0.f f14816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f14817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f14818t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final H f14819u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B0.e f14820v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f14821w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C2208o f14822x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p086g1.h f14823y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final B f14824z;

    private e(B0.e eVar, p230r0.g gVar, p230r0.k kVar, C2212t c2212t, boolean z10, p230r0.g gVar2, p230r0.k kVar2, boolean z11, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, H h10, long j13, C2208o c2208o, B0.f fVar, p086g1.h hVar, B b10, boolean z15, x1 x1Var) {
        super(gVar, kVar, c2212t, i10, obj, j10, j11, j12);
        this.f14796A = z10;
        this.f14813o = i11;
        this.f14808M = z12;
        this.f14810l = i12;
        this.f14815q = kVar2;
        this.f14814p = gVar2;
        this.f14803H = kVar2 != null;
        this.f14797B = z11;
        this.f14811m = uri;
        this.f14817s = z14;
        this.f14819u = h10;
        this.f14799D = j13;
        this.f14818t = z13;
        this.f14820v = eVar;
        this.f14821w = list;
        this.f14822x = c2208o;
        this.f14816r = fVar;
        this.f14823y = hVar;
        this.f14824z = b10;
        this.f14812n = z15;
        this.f14798C = x1Var;
        this.f14806K = AbstractC1768x.w();
        this.f14809k = f14795N.getAndIncrement();
    }

    private static p230r0.g h(p230r0.g gVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return gVar;
        }
        AbstractC2240a.e(bArr2);
        return new a(gVar, bArr, bArr2);
    }

    public static e i(B0.e eVar, p230r0.g gVar, C2212t c2212t, long j10, C0.f fVar, c.e eVar2, Uri uri, List list, int i10, Object obj, boolean z10, B0.j jVar, long j11, e eVar3, byte[] bArr, byte[] bArr2, boolean z11, x1 x1Var, O0.f.C0109f c0109f) {
        boolean z12;
        p230r0.g gVarH;
        p230r0.k kVarA;
        boolean z13;
        Uri uri2;
        p086g1.h hVar;
        B b10;
        B0.f fVar2;
        C0.f.e eVar4 = eVar2.f14789a;
        p230r0.k kVarA2 = new r0.k.b().i(J.f(fVar.f1026a, eVar4.f989a)).h(eVar4.f997i).g(eVar4.f998j).b(eVar2.f14792d ? 8 : 0).a();
        if (c0109f != null) {
            kVarA2 = c0109f.d(eVar4.f991c).a().a(kVarA2);
        }
        p230r0.k kVar = kVarA2;
        boolean z14 = bArr != null;
        p230r0.g gVarH2 = h(gVar, bArr, z14 ? k((String) AbstractC2240a.e(eVar4.f996h)) : null);
        C0.f.d dVar = eVar4.f990b;
        if (dVar != null) {
            boolean z15 = bArr2 != null;
            byte[] bArrK = z15 ? k((String) AbstractC2240a.e(dVar.f996h)) : null;
            z12 = true;
            kVarA = new r0.k.b().i(J.f(fVar.f1026a, dVar.f989a)).h(dVar.f997i).g(dVar.f998j).a();
            if (c0109f != null) {
                kVarA = c0109f.g("i").a().a(kVarA);
            }
            gVarH = h(gVar, bArr2, bArrK);
            z13 = z15;
        } else {
            z12 = true;
            gVarH = null;
            kVarA = null;
            z13 = false;
        }
        long j12 = j10 + eVar4.f993e;
        long j13 = j12 + eVar4.f991c;
        int i11 = fVar.f969j + eVar4.f992d;
        if (eVar3 != null) {
            p230r0.k kVar2 = eVar3.f14815q;
            boolean z16 = (kVarA == kVar2 || (kVarA != null && kVar2 != null && kVarA.f34931a.equals(kVar2.f34931a) && kVarA.f34937g == eVar3.f14815q.f34937g)) ? z12 : false;
            uri2 = uri;
            boolean z17 = (uri2.equals(eVar3.f14811m) && eVar3.f14805J) ? z12 : false;
            hVar = eVar3.f14823y;
            b10 = eVar3.f14824z;
            fVar2 = (z16 && z17 && !eVar3.f14807L && eVar3.f14810l == i11) ? eVar3.f14800E : null;
        } else {
            uri2 = uri;
            hVar = new p086g1.h();
            b10 = new B(10);
            fVar2 = null;
        }
        return new e(eVar, gVarH2, kVar, c2212t, z14, gVarH, kVarA, z13, uri2, list, i10, obj, j12, j13, eVar2.f14790b, eVar2.f14791c, !eVar2.f14792d, i11, eVar4.f999k, z10, jVar.a(i11), j11, eVar4.f994f, fVar2, hVar, b10, z11, x1Var);
    }

    private void j(p230r0.g gVar, p230r0.k kVar, boolean z10, boolean z11) {
        p230r0.k kVarE;
        long position;
        long j10;
        boolean z12 = false;
        if (z10) {
            z12 = this.f14802G != 0;
            kVarE = kVar;
        } else {
            kVarE = kVar.e(this.f14802G);
        }
        try {
            C0877i c0877iT = t(gVar, kVarE, z11);
            if (z12) {
                c0877iT.j(this.f14802G);
            }
            while (!this.f14804I && this.f14800E.a(c0877iT)) {
                try {
                    try {
                    } catch (EOFException e10) {
                        if ((this.f4368d.f31412f & 16384) == 0) {
                            throw e10;
                        }
                        this.f14800E.c();
                        position = c0877iT.getPosition();
                        j10 = kVar.f34937g;
                    }
                } catch (Throwable th) {
                    this.f14802G = (int) (c0877iT.getPosition() - kVar.f34937g);
                    throw th;
                }
            }
            position = c0877iT.getPosition();
            j10 = kVar.f34937g;
            this.f14802G = (int) (position - j10);
            p230r0.j.a(gVar);
        } catch (Throwable th2) {
            p230r0.j.a(gVar);
            throw th2;
        }
    }

    private static byte[] k(String str) {
        if (K6.b.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean o(c.e eVar, C0.f fVar) {
        C0.f.e eVar2 = eVar.f14789a;
        if (!(eVar2 instanceof C0.f.b)) {
            return fVar.f1028c;
        }
        if (((C0.f.b) eVar2).f982l) {
            return true;
        }
        return eVar.f14791c == 0 && fVar.f1028c;
    }

    private void q() {
        j(this.f4373i, this.f4366b, this.f14796A, true);
    }

    private void r() {
        if (this.f14803H) {
            AbstractC2240a.e(this.f14814p);
            AbstractC2240a.e(this.f14815q);
            j(this.f14814p, this.f14815q, this.f14797B, false);
            this.f14802G = 0;
            this.f14803H = false;
        }
    }

    private long s(InterfaceC0885q interfaceC0885q) throws Throwable {
        interfaceC0885q.e();
        try {
            this.f14824z.Q(10);
            interfaceC0885q.n(this.f14824z.e(), 0, 10);
            if (this.f14824z.K() != 4801587) {
                return -9223372036854775807L;
            }
            this.f14824z.V(3);
            int iG = this.f14824z.G();
            int i10 = iG + 10;
            if (i10 > this.f14824z.b()) {
                byte[] bArrE = this.f14824z.e();
                this.f14824z.Q(i10);
                System.arraycopy(bArrE, 0, this.f14824z.e(), 0, 10);
            }
            interfaceC0885q.n(this.f14824z.e(), 10, iG);
            A aE = this.f14823y.e(this.f14824z.e(), iG);
            if (aE == null) {
                return -9223372036854775807L;
            }
            int iW = aE.w();
            for (int i11 = 0; i11 < iW; i11++) {
                A.b bVarV = aE.v(i11);
                if (bVarV instanceof p086g1.m) {
                    p086g1.m mVar = (p086g1.m) bVarV;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(mVar.f28289b)) {
                        System.arraycopy(mVar.f28290c, 0, this.f14824z.e(), 0, 8);
                        this.f14824z.U(0);
                        this.f14824z.T(8);
                        return this.f14824z.A() & 8589934591L;
                    }
                }
            }
            return -9223372036854775807L;
        } catch (EOFException unused) {
        }
    }

    private C0877i t(p230r0.g gVar, p230r0.k kVar, boolean z10) throws Throwable {
        B0.f fVarD;
        long jA = gVar.a(kVar);
        if (z10) {
            try {
                this.f14819u.j(this.f14817s, this.f4371g, this.f14799D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        C0877i c0877i = new C0877i(gVar, kVar.f34937g, jA);
        if (this.f14800E == null) {
            long jS = s(c0877i);
            c0877i.e();
            B0.f fVar = this.f14816r;
            if (fVar != null) {
                fVarD = fVar.f();
            } else {
                fVarD = this.f14820v.d(kVar.f34931a, this.f4368d, this.f14821w, this.f14819u, gVar.d(), c0877i, this.f14798C);
                c0877i = c0877i;
            }
            this.f14800E = fVarD;
            if (fVarD.e()) {
                this.f14801F.o0(jS != -9223372036854775807L ? this.f14819u.b(jS) : this.f4371g);
            } else {
                this.f14801F.o0(0L);
            }
            this.f14801F.a0();
            this.f14800E.b(this.f14801F);
        }
        this.f14801F.l0(this.f14822x);
        return c0877i;
    }

    public static boolean v(e eVar, Uri uri, C0.f fVar, c.e eVar2, long j10) {
        if (eVar == null) {
            return false;
        }
        if (uri.equals(eVar.f14811m) && eVar.f14805J) {
            return false;
        }
        return !o(eVar2, fVar) || j10 + eVar2.f14789a.f993e < eVar.f4372h;
    }

    @Override // O0.l.e
    public void b() {
        this.f14804I = true;
    }

    @Override // L0.m
    public boolean g() {
        return this.f14805J;
    }

    public int l(int i10) {
        AbstractC2240a.g(!this.f14812n);
        if (i10 >= this.f14806K.size()) {
            return 0;
        }
        return ((Integer) this.f14806K.get(i10)).intValue();
    }

    @Override // O0.l.e
    public void load() {
        B0.f fVar;
        AbstractC2240a.e(this.f14801F);
        if (this.f14800E == null && (fVar = this.f14816r) != null && fVar.d()) {
            this.f14800E = this.f14816r;
            this.f14803H = false;
        }
        r();
        if (this.f14804I) {
            return;
        }
        if (!this.f14818t) {
            q();
        }
        this.f14805J = !this.f14804I;
    }

    public void m(l lVar, AbstractC1768x abstractC1768x) {
        this.f14801F = lVar;
        this.f14806K = abstractC1768x;
    }

    public void n() {
        this.f14807L = true;
    }

    public boolean p() {
        return this.f14808M;
    }

    public void u() {
        this.f14808M = true;
    }
}
