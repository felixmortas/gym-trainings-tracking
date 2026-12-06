package D0;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.AbstractC1217d;
import androidx.media3.exoplayer.C1221h;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.u0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.I;
import p282v0.A;

/* JADX INFO: loaded from: classes.dex */
public class f extends AbstractC1217d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f1501A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C2212t f1502B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private c f1503C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p269u0.f f1504D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ImageOutput f1505E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Bitmap f1506F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f1507G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private b f1508H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private b f1509I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f1510Q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c.a f1511r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p269u0.f f1512s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayDeque f1513t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1514u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1515v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f1516w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f1517x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f1518y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1519z;

    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f1520c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1522b;

        public a(long j10, long j11) {
            this.f1521a = j10;
            this.f1522b = j11;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f1524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f1525c;

        public b(int i10, long j10) {
            this.f1523a = i10;
            this.f1524b = j10;
        }

        public long a() {
            return this.f1524b;
        }

        public Bitmap b() {
            return this.f1525c;
        }

        public int c() {
            return this.f1523a;
        }

        public boolean d() {
            return this.f1525c != null;
        }

        public void e(Bitmap bitmap) {
            this.f1525c = bitmap;
        }
    }

    public f(c.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f1511r = aVar;
        this.f1505E = t0(imageOutput);
        this.f1512s = p269u0.f.u();
        this.f1516w = a.f1520c;
        this.f1513t = new ArrayDeque();
        this.f1518y = -9223372036854775807L;
        this.f1517x = -9223372036854775807L;
        this.f1519z = 0;
        this.f1501A = 1;
    }

    private void A0() {
        this.f1504D = null;
        this.f1519z = 0;
        this.f1518y = -9223372036854775807L;
        c cVar = this.f1503C;
        if (cVar != null) {
            cVar.release();
            this.f1503C = null;
        }
    }

    private void B0(ImageOutput imageOutput) {
        this.f1505E = t0(imageOutput);
    }

    private boolean C0() {
        boolean z10 = getState() == 2;
        int i10 = this.f1501A;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean p0(C2212t c2212t) {
        int iA = this.f1511r.a(c2212t);
        return iA == u0.s(4) || iA == u0.s(3);
    }

    private Bitmap q0(int i10) {
        AbstractC2240a.i(this.f1506F);
        int width = this.f1506F.getWidth() / ((C2212t) AbstractC2240a.i(this.f1502B)).f31403I;
        int height = this.f1506F.getHeight() / ((C2212t) AbstractC2240a.i(this.f1502B)).f31404J;
        int i11 = this.f1502B.f31403I;
        return Bitmap.createBitmap(this.f1506F, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    private boolean r0(long j10, long j11) throws C1221h {
        if (this.f1506F != null && this.f1508H == null) {
            return false;
        }
        if (this.f1501A == 0 && getState() != 2) {
            return false;
        }
        if (this.f1506F == null) {
            AbstractC2240a.i(this.f1503C);
            e eVarA = this.f1503C.a();
            if (eVarA == null) {
                return false;
            }
            if (((e) AbstractC2240a.i(eVarA)).k()) {
                if (this.f1519z == 3) {
                    A0();
                    AbstractC2240a.i(this.f1502B);
                    u0();
                } else {
                    ((e) AbstractC2240a.i(eVarA)).q();
                    if (this.f1513t.isEmpty()) {
                        this.f1515v = true;
                    }
                }
                return false;
            }
            AbstractC2240a.j(eVarA.f1500e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f1506F = eVarA.f1500e;
            ((e) AbstractC2240a.i(eVarA)).q();
        }
        if (!this.f1507G || this.f1506F == null || this.f1508H == null) {
            return false;
        }
        AbstractC2240a.i(this.f1502B);
        C2212t c2212t = this.f1502B;
        int i10 = c2212t.f31403I;
        boolean z10 = ((i10 == 1 && c2212t.f31404J == 1) || i10 == -1 || c2212t.f31404J == -1) ? false : true;
        if (!this.f1508H.d()) {
            b bVar = this.f1508H;
            bVar.e(z10 ? q0(bVar.c()) : (Bitmap) AbstractC2240a.i(this.f1506F));
        }
        if (!z0(j10, j11, (Bitmap) AbstractC2240a.i(this.f1508H.b()), this.f1508H.a())) {
            return false;
        }
        y0(((b) AbstractC2240a.i(this.f1508H)).a());
        this.f1501A = 3;
        if (!z10 || ((b) AbstractC2240a.i(this.f1508H)).c() == (((C2212t) AbstractC2240a.i(this.f1502B)).f31404J * ((C2212t) AbstractC2240a.i(this.f1502B)).f31403I) - 1) {
            this.f1506F = null;
        }
        this.f1508H = this.f1509I;
        this.f1509I = null;
        return true;
    }

    private boolean s0(long j10) {
        if (this.f1507G && this.f1508H != null) {
            return false;
        }
        A aV = V();
        c cVar = this.f1503C;
        if (cVar == null || this.f1519z == 3 || this.f1514u) {
            return false;
        }
        if (this.f1504D == null) {
            p269u0.f fVar = (p269u0.f) cVar.f();
            this.f1504D = fVar;
            if (fVar == null) {
                return false;
            }
        }
        if (this.f1519z == 2) {
            AbstractC2240a.i(this.f1504D);
            this.f1504D.p(4);
            ((c) AbstractC2240a.i(this.f1503C)).c(this.f1504D);
            this.f1504D = null;
            this.f1519z = 3;
            return false;
        }
        int iM0 = m0(aV, this.f1504D, 0);
        if (iM0 == -5) {
            this.f1502B = (C2212t) AbstractC2240a.i(aV.f36293b);
            this.f1519z = 2;
            return true;
        }
        if (iM0 != -4) {
            if (iM0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f1504D.s();
        boolean z10 = ((ByteBuffer) AbstractC2240a.i(this.f1504D.f36089d)).remaining() > 0 || ((p269u0.f) AbstractC2240a.i(this.f1504D)).k();
        if (z10) {
            ((c) AbstractC2240a.i(this.f1503C)).c((p269u0.f) AbstractC2240a.i(this.f1504D));
            this.f1510Q = 0;
        }
        x0(j10, (p269u0.f) AbstractC2240a.i(this.f1504D));
        if (((p269u0.f) AbstractC2240a.i(this.f1504D)).k()) {
            this.f1514u = true;
            this.f1504D = null;
            return false;
        }
        this.f1518y = Math.max(this.f1518y, ((p269u0.f) AbstractC2240a.i(this.f1504D)).f36091f);
        if (z10) {
            this.f1504D = null;
        } else {
            ((p269u0.f) AbstractC2240a.i(this.f1504D)).g();
        }
        return !this.f1507G;
    }

    private static ImageOutput t0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f14927a : imageOutput;
    }

    private void u0() throws C1221h {
        if (!p0(this.f1502B)) {
            throw R(new d("Provided decoder factory can't create decoder for format."), this.f1502B, 4005);
        }
        c cVar = this.f1503C;
        if (cVar != null) {
            cVar.release();
        }
        this.f1503C = this.f1511r.b();
    }

    private boolean v0(b bVar) {
        return ((C2212t) AbstractC2240a.i(this.f1502B)).f31403I == -1 || this.f1502B.f31404J == -1 || bVar.c() == (((C2212t) AbstractC2240a.i(this.f1502B)).f31404J * this.f1502B.f31403I) - 1;
    }

    private void w0(int i10) {
        this.f1501A = Math.min(this.f1501A, i10);
    }

    private void x0(long j10, p269u0.f fVar) {
        boolean z10 = true;
        if (fVar.k()) {
            this.f1507G = true;
            return;
        }
        b bVar = new b(this.f1510Q, fVar.f36091f);
        this.f1509I = bVar;
        this.f1510Q++;
        if (!this.f1507G) {
            long jA = bVar.a();
            boolean z11 = jA - 30000 <= j10 && j10 <= 30000 + jA;
            b bVar2 = this.f1508H;
            boolean z12 = bVar2 != null && bVar2.a() <= j10 && j10 < jA;
            boolean zV0 = v0((b) AbstractC2240a.i(this.f1509I));
            if (!z11 && !z12 && !zV0) {
                z10 = false;
            }
            this.f1507G = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.f1508H = this.f1509I;
        this.f1509I = null;
    }

    private void y0(long j10) {
        this.f1517x = j10;
        while (!this.f1513t.isEmpty() && j10 >= ((a) this.f1513t.peek()).f1521a) {
            this.f1516w = (a) this.f1513t.removeFirst();
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public int a(C2212t c2212t) {
        return this.f1511r.a(c2212t);
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean b() {
        int i10 = this.f1501A;
        if (i10 != 3) {
            return i10 == 0 && this.f1507G;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f1502B = null;
        this.f1516w = a.f1520c;
        this.f1513t.clear();
        A0();
        this.f1505E.a();
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean c() {
        return this.f1515v;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void c0(boolean z10, boolean z11) {
        this.f1501A = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) {
        w0(1);
        this.f1515v = false;
        this.f1514u = false;
        this.f1506F = null;
        this.f1508H = null;
        this.f1509I = null;
        this.f1507G = false;
        this.f1504D = null;
        c cVar = this.f1503C;
        if (cVar != null) {
            cVar.flush();
        }
        this.f1513t.clear();
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void f0() {
        A0();
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.t0
    public void h(long j10, long j11) throws C1221h {
        if (this.f1515v) {
            return;
        }
        if (this.f1502B == null) {
            A aV = V();
            this.f1512s.g();
            int iM0 = m0(aV, this.f1512s, 2);
            if (iM0 != -5) {
                if (iM0 == -4) {
                    AbstractC2240a.g(this.f1512s.k());
                    this.f1514u = true;
                    this.f1515v = true;
                    return;
                }
                return;
            }
            this.f1502B = (C2212t) AbstractC2240a.i(aV.f36293b);
            u0();
        }
        try {
            I.a("drainAndFeedDecoder");
            while (r0(j10, j11)) {
            }
            while (s0(j10)) {
            }
            I.b();
        } catch (d e10) {
            throw R(e10, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void h0() {
        A0();
        w0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC1217d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k0(p152l0.C2212t[] r5, long r6, long r8, J0.D.b r10) {
        /*
            r4 = this;
            super.k0(r5, r6, r8, r10)
            r5 = r4
            D0.f$a r6 = r5.f1516w
            long r6 = r6.f1522b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L37
            java.util.ArrayDeque r6 = r5.f1513t
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2a
            long r6 = r5.f1518y
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L37
            long r2 = r5.f1517x
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L2a
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L2a
            goto L37
        L2a:
            java.util.ArrayDeque r6 = r5.f1513t
            D0.f$a r7 = new D0.f$a
            long r0 = r5.f1518y
            r7.<init>(r0, r8)
            r6.add(r7)
            return
        L37:
            D0.f$a r6 = new D0.f$a
            r6.<init>(r0, r8)
            r5.f1516w = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.f.k0(l0.t[], long, long, J0.D$b):void");
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) {
        if (i10 != 15) {
            super.v(i10, obj);
        } else {
            B0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    protected boolean z0(long j10, long j11, Bitmap bitmap, long j12) {
        long j13 = j12 - j10;
        if (!C0() && j13 >= 30000) {
            return false;
        }
        this.f1505E.onImageAvailable(j12 - this.f1516w.f1522b, bitmap);
        return true;
    }
}
